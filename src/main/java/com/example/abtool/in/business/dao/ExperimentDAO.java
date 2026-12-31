package com.example.abtool.in.business.dao;

import jakarta.persistence.*;

@Entity
@Table(name = "experiment")
public class ExperimentDAO {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public String id;
    @Column(name = "experiment_name")
    public String experimentName;
    @Column(name = "enabled")
    public Boolean enabled;

    public ExperimentDAO(){}


    public String id() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String experimentName() {
        return experimentName;
    }
    public void setExperimentName(String experimentName) {
        this.experimentName = experimentName;
    }

    public Boolean enabled() {
        return enabled;
    }
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
}

