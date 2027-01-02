package com.back.search.app.usecase;

import jakarta.validation.constraints.NotBlank;
import org.springframework.util.StringUtils;

public record SearchPostCondition(
        @NotBlank String keyword,
        String category
) {
    public SearchPostCondition {
        category = StringUtils.hasText(category) ? category : "ALL";
    }
}
