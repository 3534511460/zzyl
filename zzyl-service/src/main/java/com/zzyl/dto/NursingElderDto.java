package com.zzyl.dto;

import lombok.Data;

import java.util.List;

@Data
public class NursingElderDto {

    private Long id;
    private List<Long> nursingIds;
    private Long elderId;
}