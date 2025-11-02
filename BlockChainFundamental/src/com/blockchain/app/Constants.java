package com.blockchain.app;

import java.util.stream.IntStream;

public class Constants {

    private Constants() {

    }

    /**
     * Becuase the difficulty is equal to 2 , hence the leading zeros are 2
     * for every Hash
     * We we increase a value to 5 or 10 - it will take a long time to calculate
     * DIFFICULTY=5; take an hours time to complete mining
     */
    public static final int DIFFICULTY=2;

    // Reward in the underlying cryptocurrency- miners get after verifying as well as after adding the block
    public static final int MINER_REWARDS=10;

    //first block(GENISIS BLOCK PREV BLOCK HASH)
    public static final String GENISIS_PREV_HASH= "0".repeat(64);

    public static final String NO_TRANSACTION_DATA = "";

}
