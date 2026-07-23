package ec.edu.ups.icc.labevaluation.users.dtos;

import java.util.List;

public record UserResponseDto(
    Long id,
    String fullName,
    String email,
    Integer age,
    boolean active,
    List<String> roles
) {}
