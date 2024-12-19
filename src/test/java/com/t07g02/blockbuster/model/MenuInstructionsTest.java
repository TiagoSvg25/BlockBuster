package com.t07g02.blockbuster.model;

import com.t07g02.blockbuster.model.menu.Menu;
import com.t07g02.blockbuster.model.menu.MenuInstructions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MenuInstructionsTest {
    private Menu menu;

    @BeforeEach
    public void setUp(){
        menu = new MenuInstructions() {};
    }

    @Test
    public void nextEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.nextEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }

    @Test
    public void previousEntryTest(){
        Assertions.assertEquals(0, menu.getCurrentEntry());
        menu.previousEntry();
        Assertions.assertEquals(0, menu.getCurrentEntry());
    }

    @Test
    public void isSelectedTest(){
        Assertions.assertTrue(menu.isSelected(0));
    }

    @Test
    public void getNumberEntriesTest(){
        Assertions.assertEquals(1, menu.getNumberEntries());
    }

    @Test
    public void getEntryTest(){
        Assertions.assertEquals("Voltar", menu.getEntry(0));
    }

}
