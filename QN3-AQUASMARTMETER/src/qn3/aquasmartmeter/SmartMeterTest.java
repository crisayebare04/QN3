/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn3.aquasmartmeter;

/**
 *
 * @author DELL
 */
import org.junit.Test;
import static org.junit.Assert.*;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensValve() {

        SmartMeter meter = new SmartMeter("M001", 100);

        meter.recordConsumption(2);

        meter.loadToken(500);

        assertTrue(meter.isValveOpen());

    }

    @Test
    public void testConsumptionClosesValve() {

        SmartMeter meter = new SmartMeter("M002", 100);

        meter.recordConsumption(3);

        assertFalse(meter.isValveOpen());

    }

}public class SmartMeterTest {
    
}
