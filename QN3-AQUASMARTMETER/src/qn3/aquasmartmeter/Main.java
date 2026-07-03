/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn3.aquasmartmeter;

/**
 *
 * @author DELL
 */
public class Main {

    public static void main(String[] args) {

        SmartMeter meter = new SmartMeter("MTR001", 1000);

        System.out.println("Meter ID: " + meter.getMeterId());

        System.out.println("Credit Balance: UGX " + meter.getCreditBalance());

        meter.recordConsumption(10);

        System.out.println("Balance after 10 litres: UGX "
                + meter.getCreditBalance());

        meter.loadToken(500);

        System.out.println("Balance after loading token: UGX "
                + meter.getCreditBalance());

        System.out.println("Valve Open: " + meter.isValveOpen());

    }

}
