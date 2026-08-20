package main;

import gui.StockTradingGUI;
import service.TradingPlatform;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            TradingPlatform platform =
                    new TradingPlatform();

            new StockTradingGUI.LoginFrame(
                    platform
            ).setVisible(true);
        });
    }
}