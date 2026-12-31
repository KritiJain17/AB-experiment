package com.example.abtool.in.business.dao;

import jakarta.persistence.*;

@Entity
@Table(name = "experiment")
public class ExperimentDAO {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    public boolean enabled;
}
