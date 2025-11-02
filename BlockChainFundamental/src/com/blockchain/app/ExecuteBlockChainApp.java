package com.blockchain.app;

import java.util.stream.IntStream;

public class ExecuteBlockChainApp {

    public static void main(String[] args) {
        BlockChain blockChain=new BlockChain();

        // We can have more than one miners
        Miner miner = new Miner();

//        // Create Blocks sequentially
        Block genisisBlock=new Block(0,Constants.NO_TRANSACTION_DATA,Constants.GENISIS_PREV_HASH);
        miner.mine(genisisBlock,blockChain);

        IntStream.rangeClosed(1,3).boxed().forEach(num->{
            Block block=new Block(num,"Transaction"+String.valueOf(num),
                    blockChain.getBlockChain().get(blockChain.getSize()-1).getHash());
            miner.mine(block,blockChain);
        });

        System.out.println("\n".repeat(2));
        System.out.println("BLOCKCHAIN : "+blockChain);
        System.out.println("Miner's reward : "+miner.getReward());
    }
}
