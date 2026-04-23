package una.project1.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class Hash {

    public static String HashSHA(String value){
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashByte = md.digest(value.getBytes());

            return HexFormat.of().formatHex(hashByte);

        }catch (NoSuchAlgorithmException e){
            e.printStackTrace();
        }
        return null;
    }

}
