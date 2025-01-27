package org.example.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameTurnRequestDto {
    @JsonProperty("game_id")
    @Positive
    @NotNull
    private Long gameId;
    @JsonProperty("row")
    @Min(value = 0)
    @Max(value = 30)
    private Integer row;
    @JsonProperty("col")
    @Min(value = 0)
    @Max(value = 30)
    private Integer col;
}
