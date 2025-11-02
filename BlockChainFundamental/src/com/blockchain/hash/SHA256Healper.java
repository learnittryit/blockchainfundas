package com.blockchain.hash;

import java.security.MessageDigest;

public class SHA256Healper {
    // Get instance of SHA-256
    //bytes-Array - to convert string to be converted to 64 bit long hash with UTF-8 characterset
    // Iterate bytes to get an hexadecimal output, byte may contain -ve value
        // we dont use -ve as it does not have a char representation --> Byte to Integer to Hexadecimal
        // 0Xff = convert -ve to +ve value
        public static String generateHash(String data)
    {
        try{
            MessageDigest digest=MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data.getBytes("UTF-8"));

            StringBuilder hexadecimalString= new StringBuilder();
            for (byte byteVal:hash) {
                    String hexadecimal = Integer.toHexString(0xff & byteVal);
                    //padding when hexadecimal is 1 char -> all the hashes must be of same length i.e 64 char
                    if(hexadecimal.length()==1) hexadecimalString.append("0");
                    hexadecimalString.append(hexadecimal);
            }
            return hexadecimalString.toString();
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
