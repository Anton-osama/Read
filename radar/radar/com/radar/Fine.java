package com.radar;

import java.util.Collections;
import java.util.List;

public class Fine {
    private final String plateNumber;
    private final List<Violation> violations;
    private final double totalAmount;

    public Fine(String plateNumber, List<Violation> violations) {
        this.plateNumber = plateNumber;
        this.violations = Collections.unmodifiableList(violations);
        double total = 0;
        for (Violation v : violations) {
            total += v.getFee();
        }
        this.totalAmount = total;
    }

    public String getPlateNumber() { return plateNumber; }
    public List<Violation> getViolations() { return violations; }
    public double getTotalAmount() { return totalAmount; }

    /** Renders the fine exactly in the required report format. */
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append("Traffic fine for car ").append(plateNumber).append("\n");
        sb.append("Total amount: ").append((int) totalAmount).append(" EGP\n");
        sb.append("Violations:\n");
        for (Violation v : violations) {
            sb.append("- ").append(v.getDescription())
              .append(" : ").append((int) v.getFee()).append(" EGP\n");
        }
        return sb.toString();
    }
}
