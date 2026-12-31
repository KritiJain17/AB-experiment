package com.example.abtool.in.business.dto;

import com.example.abtool.in.business.dao.ExperimentDAO;

public record ExperimentDTO (
        String id,
        String name,
        Boolean enabled
){
    public ExperimentDTO(ExperimentDAO dao){
        this(dao.id(),
                dao.experimentName(),
                dao.enabled());
    }
}
