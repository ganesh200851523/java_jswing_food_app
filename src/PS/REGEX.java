
package PS;
import java.util.regex.Pattern;
public class REGEX {
    private static final String cell_regex = "^[6-9]\\d{9}$";
    private static final String email_regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+.[a-zA-Z]{2,}$";
      private static final String password_regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).{4,}$";
    private static final String eid_regex = "^(?=.*[0-9])(?=.*[e]).{2,}$";
     private static final String cid_regex = "^(?=.*[0-9])(?=.*[c]).{2,}$";
      private static final String fid_regex = "^(?=.*[0-9])(?=.*[f]).{2,}$";
       private static final String name_regex = "^[a-zA-Z]{2,}$";
      private static final String number_regex = "^(?=.*[0-9]).{1,}$";
      
       public static boolean Number_validate(String cell){
   return Pattern.matches(number_regex, cell);
   }    
      public static boolean Cell_validate(String cell){
   return Pattern.matches(cell_regex, cell);
   }      
   public static boolean Email_validate(String email){
   return Pattern.matches(email_regex, email);
   }
   public static boolean Password_validate(String password){
   return Pattern.matches(password_regex, password);
   }
   public static boolean Eid_validate(String eid){
   return Pattern.matches(eid_regex, eid);
   }
   public static boolean Name_validate(String name){
   return Pattern.matches(name_regex, name);
   }
   public static boolean Cid_validate(String cid){
   return Pattern.matches(cid_regex, cid);
   }
   public static boolean Fid_validate(String fid){
   return Pattern.matches(fid_regex, fid);
   }
}
