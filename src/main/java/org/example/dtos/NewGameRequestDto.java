package org.example.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewGameRequestDto {
    @JsonProperty("width")
    @Min(value = 2)
    @Max(value = 30)
    @NotNull
    private Integer width;
    @JsonProperty("height")
    @Min(value = 2)
    @Max(value = 30)
    @NotNull
    private Integer height;
    @JsonProperty("mines_count")
    @Min(value = 0)
    @NotNull
    private Integer minesCount;
}
