package com.t07g02.blockbuster.view;


import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.t07g02.blockbuster.viewer.BallViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class BallViewerTest {
    private Ball ball;
    private Screen screen;
    private TextGraphics textGraphics;

    @BeforeEach
    public void setup(){
      ball = Mockito.mock(Ball.class);
      screen = Mockito.mock(Screen.class);
      textGraphics = Mockito.mock(TextGraphics.class);
      Mockito.when(ball.getPosition()).thenReturn(new Position(10,10));
      Mockito.when(screen.newTextGraphics()).thenReturn(textGraphics);
    }

    @Test
    public void drawBall(){
        BallViewer ballViewer = new BallViewer();
        ballViewer.draw(ball,screen);
        Mockito.verify(textGraphics,Mockito.times(1)).putString(10,10,"o");
    }
    //verifica se a bola é desenhada corretamente uma vez
}
