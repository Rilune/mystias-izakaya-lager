package rilune.izakaya;

import java.util.ArrayList;
import java.util.List;

/**
 * Alle bekannten Artikel des Izakaya, in V1 fest im Code hinterlegt.
 */
public class StockItemCatalog {

    private final List<StockItem> all = new ArrayList<>();

    public StockItemCatalog() {
        // Seafood
        all.add(new StockItem(1, "Trout", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(2, "Lamprey", StockItemType.INGREDIENT, 0, 0));

        // Meat
        all.add(new StockItem(8, "Pork", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(10, "Venison", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(11, "Boar Meat", StockItemType.INGREDIENT, 0, 0));

        // Vegetable
        all.add(new StockItem(14, "Tofu", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(15, "Seaweed", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(16, "Potato", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(19, "Radish", StockItemType.INGREDIENT, 0, 0));

        // Other
        all.add(new StockItem(24, "Cicada Slough", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(25, "Dew", StockItemType.INGREDIENT, 0, 0));
        all.add(new StockItem(30, "Honey", StockItemType.INGREDIENT, 0, 0));

        // Beverage
        all.add(new StockItem(39, "Green Tea", StockItemType.BEVERAGE, 0, 0));
        all.add(new StockItem(49, "Sparrow Sake", StockItemType.BEVERAGE, 0, 0));
    }

    /**
     * @return alle Artikel in Katalog-Reihenfolge
     */
    public List<StockItem> getAll() {
        return all;
    }

    /**
     * Sucht einen Artikel über seine Nummer.
     *
     * @param id Artikelnummer
     * @return der gefundene Artikel
     * @throws IllegalArgumentException wenn es keinen Artikel mit dieser Nummer
     *                                  gibt
     */
    public StockItem findById(int id) {
        for (StockItem item : all) {
            if (item.getId() == id) {
                return item;
            }
        }
        throw new IllegalArgumentException("Kein Item mit ID " + id);
    }

    /*
     * // Beverage
     * StockItem greenTea = new StockItem(39, "Green Tea", 0, 0);
     * StockItem sparrowSake = new StockItem(49, "Sparrow Sake", 0, 0);
     */

    /*
     * # Seafood: (1-7)
     * Trout - Lamprey - Shrimp - Salmon - Tuna - PremiumTuna - Pufferfish
     *
     * # Meat: (8-13)
     * Pork - Beef - Venison - BoarMeat - IbericoPork - WagyuBeef
     *
     * # Vegetable: (14-22)
     * Tofu - Seaweed - Potato - Onion - Pumpkin - Radish - Mushroom - BambooShoot -
     * Truffle
     *
     * # Other: (23-38)
     * Egg - CicadaSlough - Dew - IceCube - Chili - Grapes - GinkgoNut - Honey -
     * Butter - Flour - Peach - Bamboo - StickyRice - Udumbara - LunarHerb - Raisen
     * --- --- --- --- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---
     *
     * # Beverage: (39-67)
     * GreenTea - FruityHighball - FruitySour - Mio - ZUNBeer - Sangetsusei -
     * Umeshu - TenguTango - BloodyRemy - DevineWheat - SparrowSake - ScarletTea -
     * Affogato - ScarletMist - CassiaWine - JadeDewTea - MoonRocket - Milk -
     * GrapefruitJuice - Ramune - IcebergKedamaLemonade - GIANTPopsicle - Dassai -
     * Negroni - Godfather - WindPriestess - Akatsuki - FullMoonsEve - FireRatsRobe
     *
     * !!! - (Dies sind die Zutaten und Getränke die man im BaseGame so bekommen
     * kann... Ich habe sie erstmal simpel aus dem Wiki abgeschrieben in der
     * Reihenfolge des entsprechenden Levels... Im Späterem möchte ich mich mehr am
     * Game orientieren und sie so in Reihenfolge haben wie sie dort im Inventar
     * angezeigt werden... demnach können wir die IDs so wie hier eintragen müssen
     * dann später bei der anzeige aber kucken...)
     */
}
