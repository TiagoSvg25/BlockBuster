package com.t07g02.blockbuster.model.game.elements;

import com.googlecode.lanterna.terminal.swing.TerminalScrollController;
import com.t07g02.blockbuster.viewer.HardBlockViewer;

public class HardBlock extends Block{
    private int hits;

    public HardBlock(int x, int y) {
        super(x,y);
        this.hits = 0;
        blockViewer = new HardBlockViewer();
    }

    @Override
    public String destroy() {
        if(hits>0){
            destroyed = true;
        }
        else hits++;
        return "hard";
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }


}
