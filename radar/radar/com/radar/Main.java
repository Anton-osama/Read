package com.radar;

import java.time.LocalDate;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        RadarSystem radar = new RadarSystem();

       
        radar.addRule(new SpeedLimitRule(CarType.TRUCK, 60, 300));
        radar.addRule(new SpeedLimitRule(CarType.PRIVATE, 80, 300));
        radar.addRule(new SeatbeltRule(100));

        Observation[] observations = {
            new Observation("ABC1234", LocalDate.now(), CarType.PRIVATE, 94, false),
            new Observation("XYZ777", LocalDate.now(), CarType.TRUCK, 70, true),
            new Observation("CLEAN01", LocalDate.now(), CarType.PRIVATE, 60, true),
            new Observation("BUS900", LocalDate.now(), CarType.BUS, 55, false),
        };

        for (Observation obs : observations) {
            Fine fine = radar.processObservation(obs);
            if (fine != null) {
                System.out.println(fine.render());
            }
        }

        System.out.println("==== All fines (plate -> total) ====");
        for (Map.Entry<String, Double> entry : radar.getAllFines().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue().intValue() + " EGP");
        }

        System.out.println();
        System.out.println("==== Violated rules count ====");
        for (Map.Entry<String, Integer> entry : radar.getViolatedRulesCount().entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
