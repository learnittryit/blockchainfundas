package com.blockchain.app;

import com.blockchain.hash.BitcoinDoubleHashing;
import com.blockchain.hash.SHA256Healper;

import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        String input="KunalRai";
        String modified_input="KunalRai ";
        String original_input="KunalRai";

        String hexadecimalString_input = SHA256Healper.generateHash(input);
        String hexadecimalString_modified_input =SHA256Healper.generateHash(modified_input);
        String hexadecimalString_original_input =SHA256Healper.generateHash(original_input);

        String bitCoin_hexadecimalString_input = BitcoinDoubleHashing.bitcoinDoubleHashing(input);
        String bitCoin_hexadecimalString_modified_input =BitcoinDoubleHashing.bitcoinDoubleHashing(modified_input);
        String bitCoin_hexadecimalString_original_input =BitcoinDoubleHashing.bitcoinDoubleHashing(original_input);

        List<String> all_hexadecimalStrings=List.of(
                hexadecimalString_input,hexadecimalString_modified_input,hexadecimalString_original_input,
                bitCoin_hexadecimalString_input,bitCoin_hexadecimalString_modified_input,
                bitCoin_hexadecimalString_original_input
        );

        all_hexadecimalStrings.forEach(System.out::println);
    }

}