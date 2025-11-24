import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class ExceptionTest {
    @Test
    void exception() {
        try {
            System.out.println((String)null);

            Assertions.assertTrue(false);

        } catch (AssertionError error) {

            System.out.println("Исключение обработано: " + error.getMessage());
        }

        System.out.println("Продолжение выполнения кода");
    }
}
