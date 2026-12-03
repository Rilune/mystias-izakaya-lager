package rilune.izakaya;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StockItemCatalogTest {
    StockItemCatalog catalog;

    @BeforeEach
    void setUp() {
        catalog = new StockItemCatalog();
    }

    @Test
    void testFindById_Found() {
        assertEquals("Lamprey", catalog.findById(2).getName());
    }

    @Test
    void testFindById_NotFound() {
        assertThrows(IllegalArgumentException.class, () -> catalog.findById(999));
    }
}
