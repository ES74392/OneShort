package com.oneshort.business.terminet;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record KerkesaFushe(
        @NotBlank(message = "Shkruaje emrin e fushës.") String emri,
        @NotBlank(message = "Shkruaje qytetin.") String qyteti,
        @NotBlank(message = "Shkruaje adresën.") String adresa,
        @NotNull(message = "Shkruaje çmimin.")
        @DecimalMin(value = "1", message = "Çmimi duhet të jetë së paku 1 euro.") BigDecimal cmimiOre,
        @Min(value = 0, message = "Ora e hapjes nuk është në rregull.") int oraHapjes,
        @Max(value = 24, message = "Ora e mbylljes nuk është në rregull.") int oraMbylljes) {
}
