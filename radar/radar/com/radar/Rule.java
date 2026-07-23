package com.radar;


public interface Rule {

  
    String getName();

    Violation check(Observation observation);
}
