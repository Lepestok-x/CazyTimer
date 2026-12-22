import org.example.math.DetectorBorder;
import org.example.math.Vector2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("test border")
public class TestBorder {



    @Test
    @DisplayName("Коллизия на 1 пиксель true")
    void shouldTestDetectedTrueCollision() {
        Vector2 vectorA = new Vector2(100, 100, 100, 100);
        Vector2 vectorB = new Vector2(100, 100, 100, 100);
        boolean isABorder = DetectorBorder.isBorder(vectorA, vectorB);
        assertTrue(isABorder, "Border not detect");
    }

    @Test
    @DisplayName("Коллизия 1 пиксель true")
    void shouldTestDetectedPixelCollision() {
        Vector2 vectorA = new Vector2(199, 199, 100, 100);
        Vector2 vectorB = new Vector2(100, 100, 100, 100);
        boolean isBBorder = DetectorBorder.isBorder(vectorA, vectorB);
        assertTrue(isBBorder, "Border not is detected");
    }


    @Test
    @DisplayName("Коллизия 1 пиксель false")
    void shouldTestDetectedFalseCollision() {
        Vector2 vectorA = new Vector2(200, 200, 100, 100);
        Vector2 vectorB = new Vector2(100, 100, 100, 100);
        boolean isBBorder = DetectorBorder.isBorder(vectorA, vectorB);
        assertFalse(isBBorder, "Border not is detected");
    }
}
