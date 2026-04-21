package com.sms;

import com.sms.db.DBInit;
import com.sms.ui.common.SplashScreen;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            DBInit.init();
            new SplashScreen();
        });

    }
}