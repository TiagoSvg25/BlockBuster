package com.t07g02.blockbuster.view;


import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t07g02.blockbuster.model.Position;
import com.t07g02.blockbuster.model.game.elements.Ball;
import com.t07g02.blockbuster.model.game.elements.Element;
import com.t07g02.blockbuster.viewer.BallViewer;
import net.jqwik.api.lifecycle.BeforeProperty;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

public class BallViewerTest {
    private Ball ball;
    private Screen screen;
    private TextGraphics graphics;
    private BallViewer ballViewer;
    @BeforeEach
    public void setup(){
        ball = new Ball(10,10);
        screen = Mockito.mock(Screen.class);
        graphics = Mockito.mock(TextGraphics.class);

        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);
    }

    @Test
    public void DrawBallTest(){
        ballViewer = new BallViewer();
        ballViewer.draw(ball,screen);
        Mockito.verify(graphics,Mockito.times(1)).putString(ball.getPosition().getX(),ball.getPosition().getY(), String.valueOf(Symbols.FACE_BLACK));
    }

    @Test
    public void ColorBallTest(){
        ballViewer = new BallViewer();
        ballViewer.draw(ball,screen);
        Mockito.verify(graphics,Mockito.times(1)).setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
    }

    @Test
    public void ColorPowerBallTest(){
        ballViewer = new BallViewer();
        ball.setPowerBall(true);
        ballViewer.draw(ball,screen);
        Mockito.verify(graphics,Mockito.times(1)).setForegroundColor(TextColor.Factory.fromString("#FFFF00"));
    }

}
