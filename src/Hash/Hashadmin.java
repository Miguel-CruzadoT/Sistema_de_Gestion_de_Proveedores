
package Hash;

import java.security.MessageDigest;
import javax.swing.JOptionPane;
public class Hashadmin {
    
    public static String generarHash(String password){
        try{
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hex = new StringBuilder();
            
            for(byte b: hash){
                hex.append(String.format("%02x", b));
            }
            
            return hex.toString();
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,"ERROR HASH"+e.getMessage());
            return null;
        }
    }
}
