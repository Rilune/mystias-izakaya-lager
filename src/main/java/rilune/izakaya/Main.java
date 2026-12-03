package rilune.izakaya;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.SwingUtilities;

/**
 * Startpunkt: lädt den Katalog, setzt die Demo-Werte und öffnet das Fenster.
 */
public class Main {
    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        LOG.info("Mystias Izakaya Lager startet");
        StockItemCatalog catalog = new StockItemCatalog();

        // ----- DEMO: TESTWERTE -----
        // Seafood
        catalog.findById(1).addStock(12); // Trout
        catalog.findById(1).setMinStock(5);
        catalog.findById(2).addStock(7); // Lamprey
        catalog.findById(2).setMinStock(3);

        // Meat
        catalog.findById(8).addStock(3); // Pork -> rot (unter Min)
        catalog.findById(8).setMinStock(6);
        catalog.findById(10).addStock(9); // Venison
        catalog.findById(10).setMinStock(4);
        catalog.findById(11).addStock(6); // Boar Meat
        catalog.findById(11).setMinStock(4);

        // Vegetable
        catalog.findById(14).addStock(4); // Tofu -> rot (genau Min)
        catalog.findById(14).setMinStock(4);
        catalog.findById(15).addStock(15); // Seaweed
        catalog.findById(15).setMinStock(5);
        catalog.findById(16).addStock(18); // Potato
        catalog.findById(16).setMinStock(8);
        catalog.findById(19).addStock(10); // Radish
        catalog.findById(19).setMinStock(5);

        // Other
        catalog.findById(24).addStock(5); // Cicada Slough
        catalog.findById(24).setMinStock(2);
        catalog.findById(25).addStock(25); // Dew
        catalog.findById(25).setMinStock(10);
        catalog.findById(30).addStock(8); // Honey
        catalog.findById(30).setMinStock(3);

        // Beverage
        catalog.findById(39).addStock(20); // Green Tea
        catalog.findById(39).setMinStock(8);
        catalog.findById(49).addStock(2); // Sparrow Sake -> rot (unter Min)
        catalog.findById(49).setMinStock(5);
        // ----- DEMO: TESTWERTE -----

        SwingUtilities.invokeLater(() -> new StockWindow(catalog.getAll()).setVisible(true));
    }
}
