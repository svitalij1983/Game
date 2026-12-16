package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    public void testWhenSecondPlayerWin(){
        Player kolya = new Player(1289, "Коля", 140);
        Player vanya = new Player(1598765, "Ваня", 110);
        Game game = new Game();

        game.register(kolya);
        game.register(vanya);

        int actual = game.round("Ваня", "Коля");
        int expected  = 2;

        Assertions.assertEquals(expected, actual);
    }
    
    @Test
    public void testWhenFirstPlayerWin(){
        Player semen = new Player(76, "Семен", 160);
        Player sergej = new Player(70, "Сергей", 120);
        Game game = new Game();

        game.register(semen);
        game.register(sergej);

        int actual = game.round("Семен", "Сергей");
        int expected  = 1;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testWhenStrengthsEqual(){
        Player kostya = new Player(71, "Костя", 200);
        Player sasha = new Player(77, "Саша", 200);
        Game game = new Game();

        game.register(kostya);
        game.register(sasha);

        int actual = game.round("Костя", "Саша");
        int expected = 0;
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testWhenFirstPlayerNotExist(){
        Player volodya = new Player(23, "Володя", 150);
        Game game = new Game();

        game.register(volodya);
        Assertions.assertThrows(NotRegisteredException.class, ()-> game.round("Мотвей", "Володя"));
    }

    @Test
    public void testWhenSecondPlayerNotExist(){
        Player volodya = new Player(23, "Володя", 150);
        Game game = new Game();

        game.register(volodya);
        Assertions.assertThrows(NotRegisteredException.class, ()-> game.round("Володя", "Мотвей"));
    }
}