package ui;

import backend.User;
import backend.UserManager;

import javax.swing.*;
import java.util.Random;

public class CreateMatchUI {
    public CreateMatchUI(UserManager userManager, User currentUser) {
        String matchName = JOptionPane.showInputDialog(null, "Enter Match Name:");
        if (matchName == null || matchName.trim().isEmpty()) {
            new ModeSelectionUI(userManager, currentUser);
            return;
        }

        String code = generateCode(6);

        JOptionPane.showMessageDialog(null,
                "Match created!\n\nName: " + matchName + "\nCode: " + code + "\n\n(Online sync not implemented yet)",
                "Created Match",
                JOptionPane.INFORMATION_MESSAGE);

        new ModeSelectionUI(userManager, currentUser);
    }

    private String generateCode(int len) {
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append(chars.charAt(r.nextInt(chars.length())));
        return sb.toString();
    }
}

