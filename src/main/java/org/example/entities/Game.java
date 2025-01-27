package org.example.entities;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Type;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long gameId;
    private Integer width;
    private Integer height;
    private Integer minesCount;
    private Boolean completed;
    private Integer countFreeCells;
    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String[][] mainField;
    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private String[][] maskField;
}
