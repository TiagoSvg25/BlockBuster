package com.t07g02.blockbuster.model;

import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInitial;
import com.t07g02.blockbuster.model.menu.MenuPause;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MenuPauseTest {
    private Menu menu;

    @BeforeEach
    public void setUp(){
        menu = new MenuPause() {};
    }

    @Test
    public void nextEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(1, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(2, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }

    @Test
    public void previousEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.previousEntry();
        Assertions.assertEquals(2, menu.getCurrentEntry());
        menu.previousEntry();
        Assertions.assertEquals(1, menu.getCurrentEntry());
        menu.previousEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }

    @Test
    public void isSelectedTest(){
        Assertions.assertTrue(menu.isSelected(0));
        Assertions.assertFalse(menu.isSelected(1));
        Assertions.assertFalse(menu.isSelected(2));

        menu.nextEntry();
        Assertions.assertFalse(menu.isSelected(0));
        Assertions.assertTrue(menu.isSelected(1));
        Assertions.assertFalse(menu.isSelected(2));

        menu.nextEntry();
        Assertions.assertFalse(menu.isSelected(0));
        Assertions.assertFalse(menu.isSelected(1));
        Assertions.assertTrue(menu.isSelected(2));
    }

    @Test
    public void getNumberEntriesTest(){
        Assertions.assertEquals(3, menu.getNumberEntries());
    }

    @Test
    public void getEntryTest(){
        Assertions.assertEquals("Continuar", menu.getEntry(0));
        Assertions.assertEquals("Recomeçar", menu.getEntry(1));
        Assertions.assertEquals("Menu Inicial", menu.getEntry(2));
    }

    @Test
    public void getCurrentEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(1, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(2, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }
}
