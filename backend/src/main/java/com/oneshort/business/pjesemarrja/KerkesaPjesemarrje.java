package com.oneshort.business.pjesemarrja;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record KerkesaPjesemarrje(
        @NotNull(message = "Zgjidhe terminin.") Long terminiId,
        @NotBlank(message = "Zgjidhe pozitën.") String pozita) {
}
