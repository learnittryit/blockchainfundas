package com.blockchain.app;

import com.blockchain.hash.SHA256Healper;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.StringJoiner;


public class Block {
    private int id;
    private int nonce;
    private long timestamp;
    private String hash;
    private String previousBlockHash;

    private String transaction;

    @Override
    public String toString() {
        return "Block{" +
                "id=" + id +
                ", hash='" + hash + '\'' +
                ", previousBlockHash='" + previousBlockHash + '\'' +
                ", transaction='" + transaction + '\'' +
                '}';
    }

    public Block(int id, String transaction, String previousBlockHash ) {
        this.id = id;
        this.transaction = transaction;
        this.previousBlockHash = previousBlockHash;
        this.timestamp = new Date().getTime();
        getGenerateHash();
    }

    public void getGenerateHash() {
        StringJoiner dataTohash=new StringJoiner(Integer.toString(id))
                .add(previousBlockHash)
                .add(Long.toString(timestamp))
                .add(Integer.toString(nonce))
                .add(transaction);

        this.hash=SHA256Healper.generateHash(dataTohash.toString());
    }

    /**
     * The miners keep incrementing the nonce
     * until the valid hash is not found
     * AIM - is to find the valid hash associated to block
     * so that the valid transaction could be stored
     */
    public void incrementNonce(){
          this.nonce++;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNonce() {
        return nonce;
    }

    public void setNonce(int nonce) {
        this.nonce = nonce;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public String getPreviousBlockHash() {
        return previousBlockHash;
    }

    public void setPreviousBlockHash(String previousBlockHash) {
        this.previousBlockHash = previousBlockHash;
    }

    public String getTransaction() {
        return transaction;
    }

    public void setTransaction(String transaction) {
        this.transaction = transaction;
    }


}
