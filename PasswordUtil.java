

package librarysystem;

import java.io.Console;
import javax.swing.*;

public class PasswordUtil {

    // Returns password as String
    public static String readPassword(String prompt) {
        Console console = System.console();
        if (console != null) {
            // Terminal available → hide input
            char[] passwordChars = console.readPassword(prompt);
            return new String(passwordChars);
        } else {
            // IDE fallback → popup
            JPasswordField pf = new JPasswordField();
            int okCxl = JOptionPane.showConfirmDialog(null, pf, prompt, JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (okCxl == JOptionPane.OK_OPTION) {
                return new String(pf.getPassword());
            } else {
                return ""; // user cancelled
            }
        }
    }
}

