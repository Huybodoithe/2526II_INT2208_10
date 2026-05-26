import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApproveLoanTest {
    //Nhóm 1
    @Test
    void testTC_01() {
        assertEquals("Invalid Input", Bank.approveLoan(17, 100.0, 500, 'C'));
    }

    @Test
    void testTC_02() {
        assertEquals("Invalid Input", Bank.approveLoan(66, 100.0, 500, 'C'));
    }

    @Test
    void testTC_03() {
        assertEquals("Invalid Input", Bank.approveLoan(30, 4.9, 500, 'C'));
    }

    @Test
    void testTC_04() {
        assertEquals("Invalid Input", Bank.approveLoan(30, 500.1, 500, 'C'));
    }

    @Test
    void testTC_05() {
        assertEquals("Invalid Input", Bank.approveLoan(30, 100.0, 299, 'C'));
    }

    @Test
    void testTC_06() {
        assertEquals("Invalid Input", Bank.approveLoan(30, 100.0, 851, 'C'));
    }

    @Test
    void testTC_07() {
        assertEquals("Invalid Input", Bank.approveLoan(30, 100.0, 500, 'A'));
    }

    //Nhóm 2
    @Test
    void testTC_08() {
        assertEquals("REJECT", Bank.approveLoan(30, 100.0, 400, 'C'));
    }

    @Test
    void testTC_09() {
        assertEquals("REJECT", Bank.approveLoan(30, 100.0, 500, 'C'));
    }

    @Test
    void testTC_10() {
        assertEquals("REJECT", Bank.approveLoan(30, 10.0, 600, 'C'));
    }

    @Test
    void testTC_11() {
        assertEquals("MANUAL REVIEW", Bank.approveLoan(30, 100.0, 600, 'F'));
    }

    @Test
    void testTC_12() {
        assertEquals("APPROVE", Bank.approveLoan(30, 100.0, 600, 'C'));
    }

    @Test
    void testTC_13() {
        assertEquals("REJECT", Bank.approveLoan(30, 10.0, 800, 'F'));
    }

    @Test
    void testTC_14() {
        assertEquals("MANUAL REVIEW", Bank.approveLoan(30, 10.0, 800, 'C'));
    }

    @Test
    void testTC_15() {
        assertEquals("MANUAL REVIEW", Bank.approveLoan(30, 100.0, 800, 'F'));
    }

    @Test
    void testTC_16() {
        assertEquals("APPROVE", Bank.approveLoan(30, 100.0, 800, 'C'));
    }

    @Test
    void testTC_17() {
        assertEquals("APPROVE", Bank.approveLoan(30, 100.0, 850, 'C'));
    }

    @Test
    void testTC_18() {
        assertEquals("APPROVE", Bank.approveLoan(30, 500.0, 800, 'C'));
    }
}