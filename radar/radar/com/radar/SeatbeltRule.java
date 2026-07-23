package com.radar;



public class SeatbeltRule implements Rule {
    private final double fee;

    public SeatbeltRule(double fee) {
        this.fee = fee;
    }

    @Override
    public String getName() {
        return "Seatbelt rule";
    }

    @Override
    public Violation check(Observation observation) {
        if (!observation.isSeatbeltFastened()) {
            return new Violation(getName(), "Seatbelt not fastned", fee);
        }
        return null;
    }
}
