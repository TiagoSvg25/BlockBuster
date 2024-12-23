package com.t07g02.blockbuster.model;

import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuFinal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MenuFinalTest {
    private Menu menu;

    @BeforeEach
    public void setUp(){
        menu = new MenuFinal() {};
    }

    @Test
    public void nextEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(1, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }

    @Test
    public void previousEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.previousEntry();
        Assertions.assertEquals(1, menu.getCurrentEntry());
        menu.previousEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }

    @Test
    public void isSelectedTest(){
        Assertions.assertTrue(menu.isSelected(0));
        Assertions.assertFalse(menu.isSelected(1));

        menu.nextEntry();
        Assertions.assertFalse(menu.isSelected(0));
        Assertions.assertTrue(menu.isSelected(1));
    }

    @Test
    public void getNumberEntriesTest(){
        Assertions.assertEquals(2, menu.getNumberEntries());
    }

    @Test
    public void getEntryTest(){
        Assertions.assertEquals("Recomeçar", menu.getEntry(0));
        Assertions.assertEquals("Menu Inicial", menu.getEntry(1));
    }

    @Test
    public void getCurrentEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(1, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }
}
