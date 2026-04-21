import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    @Test
    void testKwadrat() {
        Model model = new Model();

        assertEquals(25, model.obliczKwadrat(5));
        assertEquals(0, model.obliczKwadrat(0));
        assertEquals(16, model.obliczKwadrat(-4));
    }
}