package com.blockchain.app;

import java.util.LinkedList;
import java.util.List;
import java.util.StringJoiner;

/**
 * Blocks can only be added
 * not deleted or modified
 */
public class BlockChain {

    /**
     * Immutable Ledger-cannot remove/modify block
     */
    private List<Block> blockChain;

    public BlockChain() {
        this.blockChain=new LinkedList<>();
    }

    public void addBlock(Block block){
        this.blockChain.add(block);
    }

    public List<Block> getBlockChain() {
        return this.blockChain;
    }

    public int getSize(){
        return this.blockChain.size();
    }

    @Override
    public String toString() {

        StringBuilder joiner=new StringBuilder();

        for(Block block:this.blockChain){
            joiner.append(block.toString());
        }
        return joiner.toString();
    }
}
