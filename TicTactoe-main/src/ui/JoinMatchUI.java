package ui;

import backend.User;
import backend.UserManager;

import javax.swing.*;

public class JoinMatchUI {
    public JoinMatchUI(UserManager userManager, User currentUser) {
        String matchName = JOptionPane.showInputDialog(null, "Enter Match Name:");
        if (matchName == null || matchName.trim().isEmpty()) {
            new ModeSelectionUI(userManager, currentUser);
            return;
        }

        String matchCode = JOptionPane.showInputDialog(null, "Enter Match Code:");
        if (matchCode == null || matchCode.trim().isEmpty()) {
            new ModeSelectionUI(userManager, currentUser);
            return;
        }

        JOptionPane.showMessageDialog(null,
                "Trying to join...\n\nName: " + matchName + "\nCode: " + matchCode + "\n\n(Online sync not implemented yet)",
                "Join Match",
                JOptionPane.INFORMATION_MESSAGE);

        new ModeSelectionUI(userManager, currentUser);
    }
}
