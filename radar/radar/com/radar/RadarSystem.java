package com.radar;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class RadarSystem {
    private final List<Rule> rules = new ArrayList<>();
    private final List<Fine> fines = new ArrayList<>();
    private final Map<String, Integer> violationCounts = new LinkedHashMap<>();

    public void addRule(Rule rule) {
        rules.add(rule);
    }

    public Fine processObservation(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {
            Violation v = rule.check(observation);
            if (v != null) {
                violations.add(v);
                violationCounts.merge(v.getRuleName(), 1, Integer::sum);
            }
        }

        if (violations.isEmpty()) {
            return null;
        }

        Fine fine = new Fine(observation.getPlateNumber(), violations);
        fines.add(fine);
        return fine;
    }

    
    public Map<String, Double> getAllFines() {
        Map<String, Double> totals = new LinkedHashMap<>();
        for (Fine f : fines) {
            totals.merge(f.getPlateNumber(), f.getTotalAmount(), Double::sum);
        }
        return totals;
    }

    public Map<String, Integer> getViolatedRulesCount() {
        return new LinkedHashMap<>(violationCounts);
    }

    public List<Fine> getFines() {
        return new ArrayList<>(fines);
    }
}
