import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;

class SafeInputObjTest {

    @Test
    void testGetInt() {
        String input = "42\n";
        Scanner fakeScanner = new Scanner(input);
        SafeInputObject sio = new SafeInputObject(fakeScanner);

        int result = sio.getInt("Enter an integer");
        assertEquals(42, result);
    }

    @Test
    void testGetDouble() {
        String input = "3.14\n";
        Scanner fakeScanner = new Scanner(input);
        SafeInputObject sio = new SafeInputObject(fakeScanner);

        double result = sio.getDouble("Enter a double");
        assertEquals(3.14, result);
    }

    @Test
    void testGetNonZeroLenString() {
        String input = "Hello World\n";
        Scanner fakeScanner = new Scanner(input);
        SafeInputObject sio = new SafeInputObject(fakeScanner);

        String result = sio.getNonZeroLenString("Enter a string");
        assertEquals("Hello World", result);
    }

    @Test
    void testGetRegExString() {
        String input = "ABC123\n";
        Scanner fakeScanner = new Scanner(input);
        SafeInputObject sio = new SafeInputObject(fakeScanner);

        String result = sio.getRegExString("Enter code", "[A-Z]{3}[0-9]{3}");
        assertEquals("ABC123", result);
    }

    @Test
    void testGetRangedInt() {
        String input = "5\n";
        Scanner fakeScanner = new Scanner(input);
        SafeInputObject sio = new SafeInputObject(fakeScanner);

        int result = sio.getRangedInt("Enter an integer between 1 and 10", 1, 10);
        assertEquals(5, result);
    }

    @Test
    void testGetRangedDouble() {
        String input = "7.5\n";
        Scanner fakeScanner = new Scanner(input);
        SafeInputObject sio = new SafeInputObject(fakeScanner);

        double result = sio.getRangedDouble("Enter a double between 5.0 and 10.0", 5.0, 10.0);
        assertEquals(7.5, result);
    }

    @Test
    void testGetYNConfirm() {
        String input = "Y\n";
        Scanner fakeScanner = new Scanner(input);
        SafeInputObject sio = new SafeInputObject(fakeScanner);

        boolean result = sio.getYNConfirm("Are you sure?");
        assertTrue(result);
    }
}