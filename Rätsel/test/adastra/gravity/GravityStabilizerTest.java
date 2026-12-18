package adastra.gravity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.*;

public class GravityStabilizerTest {
    private GravityStabilizer stab;
    private static boolean testPrecedencePassed = false;
    private static boolean testReactor = false;
    private static boolean testGyro = false;
    private static boolean testFalseCases = false;

    @BeforeEach void setUp() { stab = new GravityStabilizer(); }

    @Test
    void testPrecedenceBug() {
        boolean result = stab.validateStabilizer(false, false, true);

        assertFalse(result, "Schwerkraft darf bei inaktivem Reaktor (coreActive = false) nicht allein durch den Override starten!");
        testPrecedencePassed = true;
    }

    @Test
    void testReactorMustBeActive() {
        boolean result = stab.validateStabilizer(false, true, true);

        assertFalse(result, "Ohne aktiven Reaktor (coreActive = false) ist keine Stabilisierung möglich.");
        testReactor = true;
    }

    @Test
    void testGyroOverrideWhenReactorActive() {
        assertTrue(stab.validateStabilizer(true, true, false), "Bei aktivem Reaktor und ausgerichtetem Gyro muss true zurückgegeben werden.");
        assertTrue(stab.validateStabilizer(true, false, true), "Bei aktivem Reaktor und aktivem Override muss true zurückgegeben werden.");
        assertTrue(stab.validateStabilizer(true, true, true),  "Bei aktivem Reaktor und beiden aktiven Signalen muss true zurückgegeben werden.");
        testGyro = true;
    }

    @Test
    void testFalseCases() {
        assertFalse(
                stab.validateStabilizer(false, false, false),
                "Ohne aktive Signale muss false zurückgegeben werden."
        );
        assertFalse(
                stab.validateStabilizer(true, false, false),
                "Bei aktivem Reaktor ohne Gyro und ohne Override muss false zurückgegeben werden."
        );
        testFalseCases = true;
    }

    @AfterAll static void key() {
        if (testPrecedencePassed && testReactor && testGyro && testFalseCases) {
            byte[] enc = {71, 82, 65, 86, 73, 84, 89, 95, 79, 75, 51, 56, 48, 51};
            System.out.println("ESCAPP-SCHLÜSSEL: " + new String(enc));
        }
    }
}
