package com.blockchain.hash;

public class BitcoinDoubleHashing {

    public static String bitcoinDoubleHashing(String data){
        return SHA256Healper.generateHash(SHA256Healper.generateHash(data));
    }
}
