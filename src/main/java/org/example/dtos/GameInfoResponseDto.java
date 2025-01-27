package org.example.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.example.entities.Game;
import org.example.utils.CopyUtils;

@Data
public class GameInfoResponseDto {
    @JsonProperty("game_id")
    private Long gameId;
    @JsonProperty("width")
    private Integer width;
    @JsonProperty("height")
    private Integer height;
    @JsonProperty("mines_count")
    private Integer minesCount;
    @JsonProperty("completed")
    private Boolean completed;
    @JsonProperty("field")
    private String[][] field;

    public GameInfoResponseDto(Game game) {
        this.gameId = game.getGameId();
        this.width = game.getWidth();
        this.height = game.getHeight();
        this.minesCount = game.getMinesCount();
        this.completed = game.getCompleted();
        this.field = CopyUtils.deepCopyStringArray(game.getMaskField());
    }

}
