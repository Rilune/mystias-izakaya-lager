package rilune.izakaya;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Ein Item im Lager mit Bestand und Mindestbestand.
 * Fällt der Bestand auf oder unter den Mindestbestand, zählt er als niedrig.
 */
public class StockItem {
    private static final Logger LOG = LoggerFactory.getLogger(StockItem.class);

    private final int id;
    private final String name;
    private int stock;
    private int minStock;
    private final StockItemType type;

    /**
     * Legt einen Item mit Startwerten an.
     *
     * @param id       eindeutige Nummer
     * @param name     Anzeigename
     * @param type     Zutat oder Getränk
     * @param stock    Startbestand
     * @param minStock Mindestbestand
     */
    public StockItem(int id, String name, StockItemType type, int stock, int minStock) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.stock = stock;
        this.minStock = minStock;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public StockItemType getType() {
        return type;
    }

    public int getStock() {
        return stock;
    }

    public int getMinStock() {
        return minStock;
    }

    /**
     * Lagert eine Menge ein.
     *
     * @param amount Menge, muss größer als 0 sein
     * @throws IllegalArgumentException wenn {@code amount <= 0} ist
     */
    public void addStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Der (amount) darf nicht <= 0 sein.");
        }
        stock += amount;
        LOG.info("Eingelagert: {} +{} -> Bestand {}", name, amount, stock);
    }

    /**
     * Lagert eine Menge aus.
     *
     * @param amount Menge, muss größer als 0 sein
     * @throws IllegalArgumentException wenn {@code amount <= 0} oder größer als der
     *                                  Bestand
     *                                  ist
     */
    public void removeStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Der (amount) darf nicht <= 0 sein.");
        }
        if (amount > stock) {
            throw new IllegalArgumentException(
                    "Der (amount) der removed wird darf nicht größer als der vorhandene (stock) sein");
        }
        stock -= amount;
        LOG.info("Ausgelagert: {} -{} -> Bestand {}", name, amount, stock);
    }

    /**
     * Setzt den Mindestbestand.
     *
     * @param minStock neuer Mindestbestand, 0 ist erlaubt
     * @throws IllegalArgumentException wenn {@code minStock < 0} ist
     */
    public void setMinStock(int minStock) {
        if (minStock < 0) {
            throw new IllegalArgumentException("Der (minStock) darf nicht < als 0 sein.");
        }
        this.minStock = minStock;
        LOG.info("Mindestbestand: {} -> {}", name, minStock);
    }
}
