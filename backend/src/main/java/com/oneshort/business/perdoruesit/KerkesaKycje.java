package com.oneshort.business.perdoruesit;

import jakarta.validation.constraints.NotBlank;

public record KerkesaKycje(
        @NotBlank(message = "Shkruaje emailin.") String email,
        @NotBlank(message = "Shkruaje fjalëkalimin.") String fjalekalimi) {
}
