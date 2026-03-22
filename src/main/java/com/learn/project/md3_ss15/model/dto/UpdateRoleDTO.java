package com.learn.project.md3_ss15.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UpdateRoleDTO {
    private Set<String> roles;
}
