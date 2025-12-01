
package PS;

import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;


public class AES {
     private static final String key = "YourSecretKey123";
     private static final byte[] iv = new byte[16];
     
     public static String Encrypt(String plain_password){ //Aa@1 - plain_password
     
         try  {   
             SecretKeySpec sks = new SecretKeySpec(key.getBytes("UTF-8"),"AES");
             IvParameterSpec ivps = new IvParameterSpec(iv);
             
             Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
             cipher.init(Cipher.ENCRYPT_MODE, sks, ivps);
             
             byte[] cipher_encrpt_bytes = cipher.doFinal(plain_password.getBytes("UTF-8"));
             return Base64.getEncoder().encodeToString(cipher_encrpt_bytes); 
             // 8+87/AB0peA82YSfaNdR3w==  cipher_password
             
         }
         catch(Exception ex){ System.err.println(ex.getMessage()); return null;}  
     }
      
      public static String Decrypt(String cipher_password){
     
          try{
             SecretKeySpec sks = new SecretKeySpec(key.getBytes("UTF-8"),"AES");
             IvParameterSpec ivps = new IvParameterSpec(iv);
             
             Cipher  cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
             cipher.init(Cipher.DECRYPT_MODE, sks, ivps);
             
             byte[] cipher_password_bytes = Base64.getDecoder().decode(cipher_password);
              byte[] plain_password_bytes = cipher.doFinal(cipher_password_bytes); // Aa@1---101010101
                return new String(plain_password_bytes, "UTF-8"); //Aa@1
             
        }
        catch (Exception e){ System.err.println(e.getMessage());
        return null;}
          
     }
}
