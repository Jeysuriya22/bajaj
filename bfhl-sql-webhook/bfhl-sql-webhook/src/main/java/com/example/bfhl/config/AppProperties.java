package com.example.bfhl.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private Candidate candidate = new Candidate();
    private boolean submitEnabled = false;
    private boolean authBearerPrefix = false;

    public Candidate getCandidate() {
        return candidate;
    }
    public void setCandidate(Candidate candidate) {
        this.candidate = candidate;
    }

    public boolean isSubmitEnabled() {
        return submitEnabled;
    }
    public void setSubmitEnabled(boolean submitEnabled) {
        this.submitEnabled = submitEnabled;
    }

    public boolean isAuthBearerPrefix() {
        return authBearerPrefix;
    }
    public void setAuthBearerPrefix(boolean authBearerPrefix) {
        this.authBearerPrefix = authBearerPrefix;
    }

    public static class Candidate {
        private String name;
        private String regNo;
        private String email;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getRegNo() { return regNo; }
        public void setRegNo(String regNo) { this.regNo = regNo; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }
}
