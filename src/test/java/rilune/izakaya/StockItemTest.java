package rilune.izakaya;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StockItemTest {
    StockItem stockItem;

    @BeforeEach
    void setUp() {
        stockItem = new StockItem(2, "Lamprey", StockItemType.INGREDIENT, 10, 6);
    }

    @Test
    void testBeforeEach() {
        assertEquals(2, stockItem.getId());
        assertEquals("Lamprey", stockItem.getName());
        assertEquals(StockItemType.INGREDIENT, stockItem.getType());
        assertEquals(10, stockItem.getStock());
        assertEquals(6, stockItem.getMinStock());
    }

    // addStock
    @Test
    void testAddStock_Normal() {
        stockItem.addStock(6);
        assertEquals(16, stockItem.getStock());
    }

    @Test
    void testAddStock_F0() {
        assertThrows(IllegalArgumentException.class, () -> stockItem.addStock(0));
        assertEquals(10, stockItem.getStock());
    }

    @Test
    void testAddStock_F1() {
        assertThrows(IllegalArgumentException.class, () -> stockItem.addStock(-1));
        assertEquals(10, stockItem.getStock());
    }

    // removeStock
    @Test
    void testRemoveStock_Normal() {
        stockItem.removeStock(4);
        assertEquals(6, stockItem.getStock());
    }

    @Test
    void testRemoveStock_Grenze() {
        stockItem.removeStock(10);
        assertEquals(0, stockItem.getStock());
    }

    @Test
    void testRemoveStock_F0() {
        assertThrows(IllegalArgumentException.class, () -> stockItem.removeStock(0));
        assertEquals(10, stockItem.getStock());
    }

    @Test
    void testRemoveStock_F1() {
        assertThrows(IllegalArgumentException.class, () -> stockItem.removeStock(-1));
        assertEquals(10, stockItem.getStock());
    }

    @Test
    void testRemoveStock_F2() {
        assertThrows(IllegalArgumentException.class, () -> stockItem.removeStock(11));
        assertEquals(10, stockItem.getStock());
    }

    // setMinStock
    @Test
    void testSetMinStock_Normal() {
        stockItem.setMinStock(16);
        assertEquals(16, stockItem.getMinStock());
    }

    @Test
    void testSetMinStock_Grenze() {
        stockItem.setMinStock(0);
        assertEquals(0, stockItem.getMinStock());
    }

    @Test
    void testSetMinStock_F() {
        assertThrows(IllegalArgumentException.class, () -> stockItem.setMinStock(-1));
        assertEquals(6, stockItem.getMinStock());
    }
}
