package com.oneshort.business.perdoruesit;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record KerkesaProfili(
        @NotBlank(message = "Shkruaje numrin e telefonit.") @Size(max = 20, message = "Numri është shumë i gjatë.") String telefoni,
        @NotBlank(message = "Zgjidhe pozitën.") String pozita) {
}
