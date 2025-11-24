import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.example.InventoryManager;

class InventoryManagerTest {
    
    // Caso 1: Agregar ítem nuevo
    @Test
    void testAddNewItem() {
        InventoryManager manager = new InventoryManager();
        manager.addItem("Laptop", 5);
        assertEquals(5, manager.getStock("Laptop"));
        assertTrue(manager.hasItem("Laptop"));
    }

    // Caso 2: Agregar cantidad negativa
    @Test
    void testAddItemWithNegativeQuantityThrowsException() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("Mouse", -1)
        );
        assertEquals("La cantidad debe ser mayor que 0", exception.getMessage());
    }

    // Caso 3: Agregar ítem con nombre vacío
    @Test
    void testAddItemWithEmptyNameThrowsException() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("", 5)
        );
        assertEquals("El nombre del producto no puede estar vacío", exception.getMessage());
    }

    // Caso 4: Nombre demasiado corto
    @Test
    void testAddItemWithShortNameThrowsException() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("A", 5)
        );
        assertEquals("El nombre del producto debe tener entre 2 y 50 caracteres", exception.getMessage());
    }

    // Caso 5: Nombre demasiado largo
    @Test
    void testAddItemWithLongNameThrowsException() {
        InventoryManager manager = new InventoryManager();
        String longName = "A".repeat(51);
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem(longName, 5)
        );
        assertEquals("El nombre del producto debe tener entre 2 y 50 caracteres", exception.getMessage());
    }

    // Caso 6: Cantidad mayor al máximo permitido
    @Test
    void testAddItemWithTooLargeQuantityThrowsException() {
        InventoryManager manager = new InventoryManager();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> manager.addItem("Monitor", 2001)
        );
        assertEquals("La cantidad máxima permitida es 1000", exception.getMessage());
    }
}
