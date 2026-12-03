package rilune.izakaya;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hauptfenster: zeigt alle Artikel als Tabelle und erlaubt Ein-/Auslagern
 * und das Setzen des Mindestbestands. Niedrige Bestände werden rot markiert.
 */
public class StockWindow extends JFrame {
    private static final Logger LOG = LoggerFactory.getLogger(StockWindow.class);

    public StockWindow(List<StockItem> items) {
        super("Mystia's Izakaya - Stock");

        // ===== Tabelle =====
        String[] columns = { "ID", "Name", "Type", "Stock", "Min Stock" };
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override // gesperrte Zellen
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // StockItem Zeilen
        for (StockItem item : items) {
            model.addRow(new Object[] {
                    item.getId(), item.getName(), item.getType(), item.getStock(), item.getMinStock()
            });
        }

        JTable table = new JTable(model);

        // Warnung wenn Stock <= MinStock
        DefaultTableCellRenderer warningRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                // erst einmal normal durchlassen
                Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                StockItem item = items.get(row);
                if (item.getStock() <= item.getMinStock()) {
                    cell.setForeground(Color.RED);
                } else {
                    cell.setForeground(isSelected ? table.getSelectionForeground() : table.getForeground());
                }
                setHorizontalAlignment(column == 1 ? SwingConstants.LEFT : SwingConstants.CENTER);
                return cell;
            }
        };
        table.getColumnModel().getColumn(1).setCellRenderer(warningRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(warningRenderer);
        table.getColumnModel().getColumn(4).setCellRenderer(warningRenderer);

        // Spaltenbreiten (Verhältnis, die Tabelle füllt trotzdem die Breite)
        table.getColumnModel().getColumn(0).setPreferredWidth(40); // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(200); // Name
        table.getColumnModel().getColumn(2).setPreferredWidth(100); // Type
        table.getColumnModel().getColumn(3).setPreferredWidth(70); // Stock
        table.getColumnModel().getColumn(4).setPreferredWidth(70); // Min Stock

        // Zentriert ohne Warnfarbe: ID + Type
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        // ===== Bedienung =====

        // Stock-Amount: Start 1, Min 1, Max 999, Schritte 1
        JSpinner amountField = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));
        ((JSpinner.DefaultEditor) amountField.getEditor()).getTextField().setHorizontalAlignment(SwingConstants.CENTER);
        JButton addButton = new JButton("+");
        JButton removeButton = new JButton("-");

        addButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) { // nichts ausgewählt
                return;
            }
            StockItem item = items.get(row);
            try {
                item.addStock((int) amountField.getValue());
                model.setValueAt(item.getStock(), row, 3);
                model.fireTableRowsUpdated(row, row);
            } catch (IllegalArgumentException ex) {
                LOG.warn("Abgelehnt: {} - {}", item.getName(), ex.getMessage());
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        removeButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                return;
            }
            StockItem item = items.get(row);
            try {
                item.removeStock((int) amountField.getValue());
                model.setValueAt(item.getStock(), row, 3);
                model.fireTableRowsUpdated(row, row);
            } catch (IllegalArgumentException ex) {
                LOG.warn("Abgelehnt: {} - {}", item.getName(), ex.getMessage());
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // MinStock: Start 0, Min 0, Max 999, Schritte 1
        JSpinner minField = new JSpinner(new SpinnerNumberModel(0, 0, 999, 1));
        ((JSpinner.DefaultEditor) minField.getEditor()).getTextField().setHorizontalAlignment(SwingConstants.CENTER);
        JButton setButton = new JButton("Set");

        setButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                return;
            }
            StockItem item = items.get(row);
            try {
                item.setMinStock((int) minField.getValue());
                model.setValueAt(item.getMinStock(), row, 4);
                model.fireTableRowsUpdated(row, row);
            } catch (IllegalArgumentException ex) {
                LOG.warn("Abgelehnt: {} - {}", item.getName(), ex.getMessage());
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        // Zeile gewählt → Spinner zeigt deren Mindestbestand
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                return;
            }
            minField.setValue(items.get(row).getMinStock());
        });

        // ===== Layout =====

        // Reihe:
        JPanel stockControls = new JPanel();
        stockControls.add(removeButton);
        stockControls.add(amountField);
        stockControls.add(addButton);

        JPanel minControls = new JPanel();
        minControls.add(minField);
        minControls.add(setButton);

        // Gruppe:
        JPanel stockGroup = new JPanel(new BorderLayout());
        stockGroup.add(new JLabel("Stock", SwingConstants.CENTER), BorderLayout.NORTH);
        stockGroup.add(stockControls, BorderLayout.CENTER);

        JPanel minGroup = new JPanel(new BorderLayout());
        minGroup.add(new JLabel("Min Stock", SwingConstants.CENTER), BorderLayout.NORTH);
        minGroup.add(minControls, BorderLayout.CENTER);

        // Leiste unten:
        JPanel controlBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 5));
        controlBar.add(stockGroup);
        controlBar.add(minGroup);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(controlBar, BorderLayout.SOUTH);

        // ===== Fenster =====

        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // mittig auf dem Bildschirm
    }
}
