package com.oneshort.business.perdoruesit;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record KerkesaRegjistrimi(
        @NotBlank(message = "Shkruaje emrin.") @Size(max = 50, message = "Emri është shumë i gjatë.") String emri,
        @NotBlank(message = "Shkruaje mbiemrin.") @Size(max = 50, message = "Mbiemri është shumë i gjatë.") String mbiemri,
        @NotBlank(message = "Shkruaje emailin.") @Email(message = "Emaili nuk është në rregull.") String email,
        @NotBlank(message = "Shkruaje fjalëkalimin.")
        @Size(min = 8, max = 60, message = "Fjalëkalimi duhet të ketë së paku 8 karaktere.") String fjalekalimi,
        @NotBlank(message = "Shkruaje numrin e telefonit.") @Size(max = 20, message = "Numri është shumë i gjatë.") String telefoni,
        @NotBlank(message = "Zgjidhe pozitën.") String pozita) {
}
