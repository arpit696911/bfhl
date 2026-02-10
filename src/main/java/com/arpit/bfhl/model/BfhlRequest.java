package com.arpit.bfhl.model;

import java.util.List;

public class BfhlRequest {

    private Integer fibonacci;
    private List<Integer> prime;
    private List<Integer> lcm;
    private List<Integer> hcf;
    private String AI;

    public Integer getFibonacci() {
        return fibonacci;
    }

    public List<Integer> getPrime() {
        return prime;
    }

    public List<Integer> getLcm() {
        return lcm;
    }

    public List<Integer> getHcf() {
        return hcf;
    }

    public String getAI() {
        return AI;
    }
}
