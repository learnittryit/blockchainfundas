package com.blockchain.app;

/**
 * No Third-Party
 * Handle -verify transactions
 */
public class Miner {

    private double reward;

    /**
     * finding the golden hash
     * Keep incrementing nonce till we get goldenhash
     * difficulty parameter = more difficulity note the time/resource exaustive
     */
    public void mine(Block block,BlockChain blockChain){
        /**
         * PoW-Proof Of Work- time-consuming to find valid hash
          */
        while(!isGoldenHash(block)){
                block.incrementNonce();
                block.getGenerateHash();
            }
        System.out.println("Block : "+block + " is mined");
        System.out.println("Hash is : "+block.getHash());

        blockChain.addBlock(block);
        reward+=Constants.MINER_REWARDS;

    }

    private boolean isGoldenHash(Block block) {
        String leadingZaros = String.valueOf(new char[Constants.DIFFICULTY]).replace('\0','0');
        return block.getHash().substring(0,Constants.DIFFICULTY).equals(leadingZaros);
    }

    public double getReward(){
        return this.reward;
    }
}
