package org.example.utils;

import org.example.entities.Game;

public class CopyUtils {
    public static String[][] deepCopyStringArray(String[][] original) {
        if (original == null) {
            return null;
        }
        String[][] copy = new String[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }

    public static Game copyGame(Game game) {
        Game copyGame = new Game();
        copyGame.setGameId(game.getGameId());
        copyGame.setWidth(game.getWidth());
        copyGame.setHeight(game.getHeight());
        copyGame.setMinesCount(game.getMinesCount());
        copyGame.setCompleted(game.getCompleted());
        copyGame.setCountFreeCells(game.getCountFreeCells());
        copyGame.setMainField(deepCopyStringArray(game.getMainField()));
        copyGame.setMaskField(deepCopyStringArray(game.getMaskField()));
        return copyGame;
    }
}
