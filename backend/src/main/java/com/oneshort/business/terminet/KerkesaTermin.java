package com.oneshort.business.terminet;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record KerkesaTermin(
        @NotNull(message = "Zgjidhe fushën.") Long fushaId,
        @NotNull(message = "Zgjidhe datën dhe orën.") LocalDateTime fillimi,
        @NotBlank(message = "Zgjidhe formatin.") String formati,
        @Min(value = 1, message = "Duhet të kesh së paku një lojtar (veten).") int lojtareTeSiguruar,
        @NotBlank(message = "Zgjidhe mënyrën e pranimit.") String menyraPranimit,
        @Size(max = 200, message = "Shënimi mund të ketë deri në 200 karaktere.") String shenimi) {
}
