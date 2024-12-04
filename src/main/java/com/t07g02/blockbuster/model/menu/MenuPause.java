package com.t07g02.blockbuster.model.menu;

import java.util.Arrays;
import java.util.List;

public class MenuPause {
    private final List<String> entries;
    private int currentEntry = 0;

    public MenuPause() {
        this.entries = Arrays.asList("Continuar", "Recomeçar", "Sair");
    }

    public void nextEntry() {
        currentEntry++;
        if (currentEntry > this.entries.size() - 1)
            currentEntry = 0;
    }

    public void previousEntry() {
        currentEntry--;
        if (currentEntry < 0)
            currentEntry = this.entries.size() - 1;
    }

    public String getEntry(int i) {
        return entries.get(i);
    }

    public boolean isSelected(int i) {
        return currentEntry == i;
    }

    public boolean isSelectedSair() {
        return isSelected(2);
    }

    public boolean isSelectedRecomecar() {
        return isSelected(1);
    }

    public boolean isSelectedContinuar() {
        return isSelected(0);
    }

    public int getNumberEntries() {
        return this.entries.size();
    }
}
