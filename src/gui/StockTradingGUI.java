package gui;

import model.User;
import model.Stock;
import model.Portfolio;
import service.TradingPlatform;
import service.FileManager;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.awt.event.*;
import java.util.Map;
import java.util.List;

public class StockTradingGUI extends JFrame {

    private TradingPlatform platform;
    private User currentUser;

    private JLabel balanceLabel;
    private JLabel welcomeLabel;

    private JTable stockTable;
    private JTable portfolioTable;

    private DefaultTableModel stockModel;
    private DefaultTableModel portfolioModel;

    private JPanel contentPanel;
    private CardLayout cardLayout;

    private JButton dashboardButton;
    private JButton marketButton;
    private JButton portfolioButton;
    private JButton transactionButton;


    private static final Color NAVY =
            new Color(15, 23, 42);

    private static final Color NAVY_LIGHT =
            new Color(30, 41, 59);

    private static final Color BLUE =
            new Color(37, 99, 235);

    private static final Color BLUE_LIGHT =
            new Color(239, 246, 255);

    private static final Color BLUE_SOFT =
            new Color(219, 234, 254);

    private static final Color WHITE =
            Color.WHITE;

    private static final Color BACKGROUND =
            new Color(245, 247, 251);

    private static final Color CARD =
            Color.WHITE;

    private static final Color TEXT =
            new Color(30, 41, 59);

    private static final Color TEXT_LIGHT =
            new Color(100, 116, 139);

    private static final Color BORDER =
            new Color(226, 232, 240);

    private static final Color GREEN =
            new Color(22, 163, 74);

    private static final Color GREEN_LIGHT =
            new Color(240, 253, 244);

    private static final Color RED =
            new Color(220, 38, 38);

    private static final Color RED_LIGHT =
            new Color(254, 242, 242);

    private static final Color PURPLE =
            new Color(124, 58, 237);

    
    public StockTradingGUI(
            TradingPlatform platform,
            User user) {

        this.platform = platform;
        this.currentUser = user;

        setTitle("Stockify - Stock Trading Platform");

        setSize(1250, 760);

        setMinimumSize(
                new Dimension(1050, 680)
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        createGUI();

        showPage("dashboard");
    }


    private void createGUI() {

        JPanel root =
                new JPanel(new BorderLayout());

        root.setBackground(BACKGROUND);

        root.add(
                createSidebar(),
                BorderLayout.WEST
        );

        root.add(
                createMainContent(),
                BorderLayout.CENTER
        );

        setContentPane(root);
    }


    private JPanel createSidebar() {

        JPanel sidebar =
                new JPanel(new BorderLayout());

        sidebar.setPreferredSize(
                new Dimension(245, 760)
        );

        sidebar.setBackground(NAVY);


        JPanel logoPanel =
                new JPanel();

        logoPanel.setOpaque(false);

        logoPanel.setLayout(
                new BoxLayout(
                        logoPanel,
                        BoxLayout.Y_AXIS
                )
        );

        logoPanel.setBorder(
                new EmptyBorder(
                        35, 28, 30, 25
                )
        );

        JLabel logo =
                new JLabel("STOCKIFY");

        logo.setForeground(WHITE);

        logo.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28
                )
        );

        logo.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel tagline =
                new JLabel(
                        "SMART  •  SIMPLE  •  SECURE"
                );

        tagline.setForeground(
                new Color(148, 163, 184)
        );

        tagline.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        10
                )
        );

        tagline.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        logoPanel.add(logo);

        logoPanel.add(
                Box.createVerticalStrut(7)
        );

        logoPanel.add(tagline);

        sidebar.add(
                logoPanel,
                BorderLayout.NORTH
        );


        JPanel menu =
                new JPanel();

        menu.setOpaque(false);

        menu.setLayout(
                new BoxLayout(
                        menu,
                        BoxLayout.Y_AXIS
                )
        );

        menu.setBorder(
                new EmptyBorder(
                        10, 16, 10, 16
                )
        );

        dashboardButton =
                menuButton("Dashboard");

        marketButton =
                menuButton("Market");

        portfolioButton =
                menuButton("Portfolio");

        transactionButton =
                menuButton("Transactions");

        menu.add(dashboardButton);

        menu.add(
                Box.createVerticalStrut(7)
        );

        menu.add(marketButton);

        menu.add(
                Box.createVerticalStrut(7)
        );

        menu.add(portfolioButton);

        menu.add(
                Box.createVerticalStrut(7)
        );

        menu.add(transactionButton);

        dashboardButton.addActionListener(e -> {
            showPage("dashboard");
        });

        marketButton.addActionListener(e -> {
            refreshStocks();
            showPage("market");
        });

        portfolioButton.addActionListener(e -> {
            refreshPortfolio();
            showPage("portfolio");
        });

        transactionButton.addActionListener(e -> {
            showTransactions();
        });

        sidebar.add(
                menu,
                BorderLayout.CENTER
        );
        
        
        JPanel bottom =
                new JPanel();

        bottom.setOpaque(false);

        bottom.setLayout(
                new BoxLayout(
                        bottom,
                        BoxLayout.Y_AXIS
                )
        );

        bottom.setBorder(
                new EmptyBorder(
                        15, 18, 25, 18
                )
        );

        JPanel userCard =
                new JPanel(new BorderLayout(10, 0));

        userCard.setBackground(
                NAVY_LIGHT
        );

        userCard.setBorder(
                new EmptyBorder(
                        12, 12, 12, 12
                )
        );

        JLabel userIcon =
                new JLabel("●");

        userIcon.setForeground(
                new Color(96, 165, 250)
        );

        userIcon.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        18
                )
        );

        JLabel userName =
                new JLabel(
                        currentUser.getUsername()
                );

        userName.setForeground(WHITE);

        userName.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        13
                )
        );

        userCard.add(
                userIcon,
                BorderLayout.WEST
        );

        userCard.add(
                userName,
                BorderLayout.CENTER
        );

        bottom.add(userCard);

        bottom.add(
                Box.createVerticalStrut(12)
        );

        JButton logout =
                menuButton("Logout");

        logout.addActionListener(e -> logout());

        bottom.add(logout);

        sidebar.add(
                bottom,
                BorderLayout.SOUTH
        );

        return sidebar;
    }

    private JButton menuButton(String text) {

        JButton button =
                new JButton(text);

        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        48
                )
        );

        button.setPreferredSize(
                new Dimension(
                        205,
                        48
                )
        );

        button.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setBorder(
                new EmptyBorder(
                        10, 18, 10, 10
                )
        );

        button.setForeground(
                new Color(203, 213, 225)
        );

        button.setBackground(NAVY);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        14
                )
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e) {

                        if (button.getBackground()
                                .equals(NAVY)) {

                            button.setBackground(
                                    NAVY_LIGHT
                            );
                        }
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e) {

                        if (!button.getBackground()
                                .equals(BLUE)) {

                            button.setBackground(
                                    NAVY
                            );
                        }
                    }
                }
        );

        return button;
    }


    private JPanel createMainContent() {

        JPanel main =
                new JPanel(new BorderLayout());

        main.setBackground(BACKGROUND);

        main.add(
                createHeader(),
                BorderLayout.NORTH
        );

        cardLayout =
                new CardLayout();

        contentPanel =
                new JPanel(cardLayout);

        contentPanel.setBackground(
                BACKGROUND
        );

        contentPanel.add(
                dashboardPage(),
                "dashboard"
        );

        contentPanel.add(
                marketPage(),
                "market"
        );

        contentPanel.add(
                portfolioPage(),
                "portfolio"
        );

        main.add(
                contentPanel,
                BorderLayout.CENTER
        );

        return main;
    }


    private JPanel createHeader() {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(WHITE);

        header.setBorder(
                new CompoundBorder(
                        new MatteBorder(
                                0, 0, 1, 0,
                                BORDER
                        ),
                        new EmptyBorder(
                                18, 30, 18, 30
                        )
                )
        );

        JPanel left =
                new JPanel();

        left.setOpaque(false);

        left.setLayout(
                new BoxLayout(
                        left,
                        BoxLayout.Y_AXIS
                )
        );

        welcomeLabel =
                new JLabel(
                        "Welcome, "
                        + currentUser.getUsername()
                );

        welcomeLabel.setForeground(TEXT);

        welcomeLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        20
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Manage your investments with confidence"
                );

        subtitle.setForeground(
                TEXT_LIGHT
        );

        subtitle.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        left.add(welcomeLabel);

        left.add(
                Box.createVerticalStrut(3)
        );

        left.add(subtitle);


        JPanel balanceCard =
                new JPanel(
                        new BorderLayout()
                );

        balanceCard.setBackground(
                GREEN_LIGHT
        );

        balanceCard.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                new Color(
                                        187, 247, 208
                                ),
                                1,
                                true
                        ),
                        new EmptyBorder(
                                8, 15, 8, 15
                        )
                )
        );

        JLabel balanceTitle =
                new JLabel("Balance");

        balanceTitle.setForeground(
                new Color(21, 128, 61)
        );

        balanceTitle.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        11
                )
        );

        balanceLabel =
                new JLabel();

        balanceLabel.setForeground(
                GREEN
        );

        balanceLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        16
                )
        );

        balanceCard.add(
                balanceTitle,
                BorderLayout.NORTH
        );

        balanceCard.add(
                balanceLabel,
                BorderLayout.CENTER
        );

        updateBalance();

        header.add(
                left,
                BorderLayout.WEST
        );

        header.add(
                balanceCard,
                BorderLayout.EAST
        );

        return header;
    }


    private JPanel dashboardPage() {

        JPanel page =
                new JPanel(
                        new BorderLayout(
                                20, 20
                        )
                );

        page.setBackground(
                BACKGROUND
        );

        page.setBorder(
                new EmptyBorder(
                        30, 35, 30, 35
                )
        );


        JPanel titlePanel =
                new JPanel();

        titlePanel.setOpaque(false);

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel heading =
                new JLabel(
                        "Trading Dashboard"
                );

        heading.setForeground(TEXT);

        heading.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28
                )
        );

        JLabel sub =
                new JLabel(
                        "Overview of your trading account"
                );

        sub.setForeground(TEXT_LIGHT);

        sub.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        14
                )
        );

        titlePanel.add(heading);

        titlePanel.add(
                Box.createVerticalStrut(5)
        );

        titlePanel.add(sub);

        page.add(
                titlePanel,
                BorderLayout.NORTH
        );


        JPanel center =
                new JPanel(
                        new BorderLayout(
                                18, 18
                        )
                );

        center.setOpaque(false);

        Portfolio portfolio =
                platform.getPortfolio(
                        currentUser.getUsername()
                );

        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1, 3, 18, 0
                        )
                );

        cards.setOpaque(false);

        cards.add(
                infoCard(
                        "Available Balance",
                        "$" + String.format(
                                "%.2f",
                                currentUser.getBalance()
                        ),
                        GREEN,
                        "Cash available for trading"
                )
        );

        cards.add(
                infoCard(
                        "Market Stocks",
                        String.valueOf(
                                platform.getStocks().size()
                        ),
                        BLUE,
                        "Stocks currently available"
                )
        );

        cards.add(
                infoCard(
                        "Owned Stocks",
                        String.valueOf(
                                portfolio
                                        .getHoldings()
                                        .size()
                        ),
                        PURPLE,
                        "Different stocks in portfolio"
                )
        );

        center.add(
                cards,
                BorderLayout.NORTH
        );


        JPanel welcomeCard =
                new JPanel(
                        new BorderLayout(
                                20, 10
                        )
                );

        welcomeCard.setBackground(WHITE);

        welcomeCard.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                BORDER,
                                1,
                                true
                        ),
                        new EmptyBorder(
                                25, 28, 25, 28
                        )
                )
        );

        JPanel welcomeText =
                new JPanel();

        welcomeText.setOpaque(false);

        welcomeText.setLayout(
                new BoxLayout(
                        welcomeText,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel(
                        "Ready to trade?"
                );

        title.setForeground(TEXT);

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        21
                )
        );

        JLabel description =
                new JLabel(
                        "<html>Explore the market, buy stocks, "
                        + "manage your portfolio and track your transactions.</html>"
                );

        description.setForeground(
                TEXT_LIGHT
        );

        description.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        welcomeText.add(title);

        welcomeText.add(
                Box.createVerticalStrut(7)
        );

        welcomeText.add(description);

        JButton start =
                actionButton(
                        "Start Trading",
                        BLUE
                );

        start.setPreferredSize(
                new Dimension(
                        145, 44
                )
        );

        start.addActionListener(e -> {

            refreshStocks();

            showPage("market");
        });

        welcomeCard.add(
                welcomeText,
                BorderLayout.CENTER
        );

        welcomeCard.add(
                start,
                BorderLayout.EAST
        );

        center.add(
                welcomeCard,
                BorderLayout.CENTER
        );

        page.add(
                center,
                BorderLayout.CENTER
        );

        return page;
    }

    private JPanel infoCard(
            String title,
            String value,
            Color valueColor,
            String description) {

        JPanel card =
                new JPanel(
                        new BorderLayout(
                                0, 8
                        )
                );

        card.setBackground(CARD);

        card.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                BORDER,
                                1,
                                true
                        ),
                        new EmptyBorder(
                                20, 22, 20, 22
                        )
                )
        );

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setForeground(
                TEXT_LIGHT
        );

        titleLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        JLabel valueLabel =
                new JLabel(value);

        valueLabel.setForeground(
                valueColor
        );

        valueLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        27
                )
        );

        JLabel descLabel =
                new JLabel(description);

        descLabel.setForeground(
                TEXT_LIGHT
        );

        descLabel.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        11
                )
        );

        JPanel valuePanel =
                new JPanel();

        valuePanel.setOpaque(false);

        valuePanel.setLayout(
                new BoxLayout(
                        valuePanel,
                        BoxLayout.Y_AXIS
                )
        );

        valuePanel.add(valueLabel);

        valuePanel.add(
                Box.createVerticalStrut(3)
        );

        valuePanel.add(descLabel);

        card.add(
                titleLabel,
                BorderLayout.NORTH
        );

        card.add(
                valuePanel,
                BorderLayout.CENTER
        );

        return card;
    }

    private JPanel marketPage() {

        JPanel page =
                new JPanel(
                        new BorderLayout(
                                15, 18
                        )
                );

        page.setBackground(
                BACKGROUND
        );

        page.setBorder(
                new EmptyBorder(
                        25, 30, 25, 30
                )
        );

        JPanel titlePanel =
                new JPanel(
                        new BorderLayout()
                );

        titlePanel.setOpaque(false);

        JPanel titleText =
                new JPanel();

        titleText.setOpaque(false);

        titleText.setLayout(
                new BoxLayout(
                        titleText,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel("Market");

        title.setForeground(TEXT);

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Browse available stocks and place trades"
                );

        subtitle.setForeground(
                TEXT_LIGHT
        );

        subtitle.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        titleText.add(title);

        titleText.add(
                Box.createVerticalStrut(4)
        );

        titleText.add(subtitle);

        titlePanel.add(
                titleText,
                BorderLayout.WEST
        );

        page.add(
                titlePanel,
                BorderLayout.NORTH
        );

        String[] columns = {
                "Symbol",
                "Company",
                "Price",
                "Change",
                "Available Shares"
        };

        stockModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        stockTable =
                new JTable(stockModel);

        styleTable(stockTable);

        stockTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );

        stockTable.getColumnModel()
                .getColumn(0)
                .setPreferredWidth(90);

        stockTable.getColumnModel()
                .getColumn(1)
                .setPreferredWidth(230);

        stockTable.getColumnModel()
                .getColumn(2)
                .setPreferredWidth(120);

        stockTable.getColumnModel()
                .getColumn(3)
                .setPreferredWidth(120);

        stockTable.getColumnModel()
                .getColumn(4)
                .setPreferredWidth(150);

        JScrollPane scroll =
                new JScrollPane(stockTable);

        scroll.setBorder(
                new LineBorder(
                        BORDER,
                        1,
                        true
                )
        );

        scroll.getViewport()
                .setBackground(WHITE);

        page.add(
                scroll,
                BorderLayout.CENTER
        );
        

        JPanel actionArea =
                new JPanel(
                        new BorderLayout()
                );

        actionArea.setOpaque(false);

        JLabel hint =
                new JLabel(
                        "Select a stock from the table to buy or sell."
                );

        hint.setForeground(
                TEXT_LIGHT
        );

        hint.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        12
                )
        );

        JPanel buttons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                10,
                                0
                        )
                );

        buttons.setOpaque(false);

        JButton buy =
                actionButton(
                        "BUY STOCK",
                        GREEN
                );

        JButton sell =
                actionButton(
                        "SELL STOCK",
                        RED
                );

        buy.addActionListener(
                e -> buyStock()
        );

        sell.addActionListener(
                e -> sellStock()
        );

        buttons.add(buy);
        buttons.add(sell);

        actionArea.add(
                hint,
                BorderLayout.WEST
        );

        actionArea.add(
                buttons,
                BorderLayout.EAST
        );

        page.add(
                actionArea,
                BorderLayout.SOUTH
        );

        return page;
    }

    private void refreshStocks() {

        if (stockModel == null) {
            return;
        }

        stockModel.setRowCount(0);

        for (Stock stock :
                platform.getStocks()) {

            stockModel.addRow(
                    new Object[]{
                            stock.getSymbol(),
                            stock.getCompanyName(),
                            "$" + String.format(
                                    "%.2f",
                                    stock.getPrice()
                            ),
                            stock.getPriceChange()
                                    + "%",
                            stock.getAvailableShares()
                    }
            );
        }
    }


    private void buyStock() {

        int row =
                stockTable.getSelectedRow();

        if (row == -1) {

            showWarning(
                    "Please select a stock first.",
                    "Select Stock"
            );

            return;
        }

        String symbol =
                stockModel.getValueAt(
                        row, 0
                ).toString();

        Stock stock =
                platform.findStock(symbol);

        if (stock == null) {

            showError(
                    "Stock could not be found.",
                    "Error"
            );

            return;
        }

        String quantityText =
                JOptionPane.showInputDialog(
                        this,
                        "<html>"
                        + "<b>" + symbol + "</b><br>"
                        + "Current Price: $"
                        + String.format(
                                "%.2f",
                                stock.getPrice()
                        )
                        + "<br><br>"
                        + "Enter quantity:"
                        + "</html>",
                        "Buy Stock",
                        JOptionPane.PLAIN_MESSAGE
                );

        if (quantityText == null) {
            return;
        }

        try {

            int quantity =
                    Integer.parseInt(
                            quantityText.trim()
                    );

            if (quantity <= 0) {
                throw new NumberFormatException();
            }

            double total =
                    stock.getPrice()
                    * quantity;

            int confirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "<html>"
                            + "Buy <b>"
                            + quantity
                            + "</b> shares of <b>"
                            + symbol
                            + "</b>?<br><br>"
                            + "Total cost: <b>$"
                            + String.format(
                                    "%.2f",
                                    total
                            )
                            + "</b>"
                            + "</html>",
                            "Confirm Purchase",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE
                    );

            if (confirm !=
                    JOptionPane.YES_OPTION) {

                return;
            }

            boolean success =
                    platform.buyStock(
                            currentUser,
                            symbol,
                            quantity
                    );

            if (success) {

                updateBalance();

                refreshStocks();

                refreshPortfolio();

                showSuccess(
                        "Purchase successful!",
                        "Trade Complete"
                );

            } else {

                showError(
                        "<html>"
                        + "Purchase failed.<br><br>"
                        + "Possible reasons:<br>"
                        + "• Insufficient balance<br>"
                        + "• Not enough shares available"
                        + "</html>",
                        "Purchase Failed"
                );
            }

        } catch (NumberFormatException ex) {

            showWarning(
                    "Please enter a valid whole number.",
                    "Invalid Quantity"
            );
        }
    }


    private void sellStock() {

        int row =
                stockTable.getSelectedRow();

        if (row == -1) {

            showWarning(
                    "Please select a stock first.",
                    "Select Stock"
            );

            return;
        }

        String symbol =
                stockModel.getValueAt(
                        row, 0
                ).toString();

        Portfolio portfolio =
                platform.getPortfolio(
                        currentUser.getUsername()
                );

        int owned =
                portfolio.getShares(symbol);

        if (owned <= 0) {

            showWarning(
                    "You don't own any "
                    + symbol
                    + " shares.",
                    "Cannot Sell"
            );

            return;
        }

        String quantityText =
                JOptionPane.showInputDialog(
                        this,
                        "<html>"
                        + "You currently own <b>"
                        + owned
                        + "</b> shares of <b>"
                        + symbol
                        + "</b>.<br><br>"
                        + "Enter quantity to sell:"
                        + "</html>",
                        "Sell Stock",
                        JOptionPane.PLAIN_MESSAGE
                );

        if (quantityText == null) {
            return;
        }

        try {

            int quantity =
                    Integer.parseInt(
                            quantityText.trim()
                    );

            if (quantity <= 0 ||
                    quantity > owned) {

                throw new NumberFormatException();
            }

            Stock stock =
                    platform.findStock(symbol);

            if (stock == null) {

                showError(
                        "Stock could not be found.",
                        "Error"
                );

                return;
            }

            double total =
                    stock.getPrice()
                    * quantity;

            int confirm =
                    JOptionPane.showConfirmDialog(
                            this,
                            "<html>"
                            + "Sell <b>"
                            + quantity
                            + "</b> shares of <b>"
                            + symbol
                            + "</b>?<br><br>"
                            + "You will receive: <b>$"
                            + String.format(
                                    "%.2f",
                                    total
                            )
                            + "</b>"
                            + "</html>",
                            "Confirm Sale",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.QUESTION_MESSAGE
                    );

            if (confirm !=
                    JOptionPane.YES_OPTION) {

                return;
            }

            boolean success =
                    platform.sellStock(
                            currentUser,
                            symbol,
                            quantity
                    );

            if (success) {

                updateBalance();

                refreshStocks();

                refreshPortfolio();

                showSuccess(
                        "Sale successful!",
                        "Trade Complete"
                );

            } else {

                showError(
                        "Sale failed.",
                        "Transaction Error"
                );
            }

        } catch (NumberFormatException ex) {

            showWarning(
                    "Enter a valid quantity.\n"
                    + "Maximum: "
                    + owned,
                    "Invalid Quantity"
            );
        }
    }


    private JPanel portfolioPage() {

        JPanel page =
                new JPanel(
                        new BorderLayout(
                                15, 18
                        )
                );

        page.setBackground(
                BACKGROUND
        );

        page.setBorder(
                new EmptyBorder(
                        25, 30, 25, 30
                )
        );

        JPanel titlePanel =
                new JPanel();

        titlePanel.setOpaque(false);

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel(
                        "My Portfolio"
                );

        title.setForeground(TEXT);

        title.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        28
                )
        );

        JLabel subtitle =
                new JLabel(
                        "Track the stocks you currently own"
                );

        subtitle.setForeground(
                TEXT_LIGHT
        );

        subtitle.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        titlePanel.add(title);

        titlePanel.add(
                Box.createVerticalStrut(4)
        );

        titlePanel.add(subtitle);

        page.add(
                titlePanel,
                BorderLayout.NORTH
        );

        String[] columns = {
                "Stock",
                "Shares Owned",
                "Current Price",
                "Current Value"
        };

        portfolioModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column) {

                        return false;
                    }
                };

        portfolioTable =
                new JTable(
                        portfolioModel
                );

        styleTable(
                portfolioTable
        );

        JScrollPane scroll =
                new JScrollPane(
                        portfolioTable
                );

        scroll.setBorder(
                new LineBorder(
                        BORDER,
                        1,
                        true
                )
        );

        scroll.getViewport()
                .setBackground(WHITE);

        page.add(
                scroll,
                BorderLayout.CENTER
        );

        return page;
    }

    private void refreshPortfolio() {

        if (portfolioModel == null) {
            return;
        }

        portfolioModel.setRowCount(0);

        Portfolio portfolio =
                platform.getPortfolio(
                        currentUser.getUsername()
                );

        for (Map.Entry<String, Integer> entry :
                portfolio.getHoldings()
                        .entrySet()) {

            Stock stock =
                    platform.findStock(
                            entry.getKey()
                    );

            if (stock != null) {

                int quantity =
                        entry.getValue();

                double value =
                        quantity
                        * stock.getPrice();

                portfolioModel.addRow(
                        new Object[]{
                                stock.getSymbol(),
                                quantity,
                                "$" + String.format(
                                        "%.2f",
                                        stock.getPrice()
                                ),
                                "$" + String.format(
                                        "%.2f",
                                        value
                                )
                        }
                );
            }
        }
    }

    private void showTransactions() {

        List<String> transactions =
                FileManager.loadTransactions();

        JTextArea area =
                new JTextArea();

        area.setEditable(false);

        area.setLineWrap(false);

        area.setFont(
                new Font(
                        "Monospaced",
                        Font.PLAIN,
                        13
                )
        );

        area.setForeground(TEXT);

        area.setBackground(
                new Color(
                        248, 250, 252
                )
        );

        area.setBorder(
                new EmptyBorder(
                        18, 18, 18, 18
                )
        );

        StringBuilder result =
                new StringBuilder();

        result.append(
                "STOCKIFY TRANSACTION HISTORY\n"
        );

        result.append(
                "============================================\n\n"
        );

        boolean found = false;

        for (String transaction :
                transactions) {

            if (transaction.startsWith(
                    currentUser.getUsername()
                    + "|")) {

                result.append(
                        transaction.replace(
                                "|",
                                "    |    "
                        )
                );

                result.append("\n\n");

                found = true;
            }
        }

        if (!found) {

            result.append(
                    "No transactions found."
            );
        }

        area.setText(
                result.toString()
        );

        JScrollPane scroll =
                new JScrollPane(area);

        scroll.setPreferredSize(
                new Dimension(
                        780, 430
                )
        );

        scroll.setBorder(
                new LineBorder(
                        BORDER,
                        1,
                        true
                )
        );

        JOptionPane.showMessageDialog(
                this,
                scroll,
                "Transaction History",
                JOptionPane.INFORMATION_MESSAGE
        );
    }


    private void styleTable(
            JTable table) {

        table.setRowHeight(43);

        table.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        table.setForeground(TEXT);

        table.setBackground(WHITE);

        table.setGridColor(
                BORDER
        );

        table.setShowVerticalLines(false);

        table.setShowHorizontalLines(true);

        table.setIntercellSpacing(
                new Dimension(
                        0, 1
                )
        );

        table.setSelectionBackground(
                BLUE_LIGHT
        );

        table.setSelectionForeground(
                TEXT
        );

        table.setFillsViewportHeight(true);

        table.setAutoCreateRowSorter(true);

        JTableHeaderStyle(table);
    }

    private void JTableHeaderStyle(
            JTable table) {

        table.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                0, 44
                        )
                );

        table.getTableHeader()
                .setFont(
                        new Font(
                                "SansSerif",
                                Font.BOLD,
                                13
                        )
                );

        table.getTableHeader()
                .setBackground(
                        NAVY
                );

        table.getTableHeader()
                .setForeground(
                        WHITE
                );

        table.getTableHeader()
                .setBorder(
                        new EmptyBorder(
                                0, 0, 0, 0
                        )
                );

        table.getTableHeader()
                .setReorderingAllowed(false);
    }


    private JButton actionButton(
            String text,
            Color color) {

        JButton button =
                new JButton(text);

        button.setPreferredSize(
                new Dimension(
                        145, 44
                )
        );

        button.setBackground(color);

        button.setForeground(WHITE);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(
                        10, 18, 10, 18
                )
        );

        button.setOpaque(true);

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e) {

                        button.setBackground(
                                color.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e) {

                        button.setBackground(
                                color
                        );
                    }
                }
        );

        return button;
    }


    private void updateBalance() {

        if (balanceLabel != null) {

            balanceLabel.setText(
                    "$"
                    + String.format(
                            "%.2f",
                            currentUser.getBalance()
                    )
            );
        }
    }


    private void showPage(
            String page) {

        cardLayout.show(
                contentPanel,
                page
        );

        resetMenuButtons();

        if (page.equals("dashboard")) {

            activateMenuButton(
                    dashboardButton
            );

        } else if (page.equals("market")) {

            activateMenuButton(
                    marketButton
            );

        } else if (page.equals("portfolio")) {

            activateMenuButton(
                    portfolioButton
            );
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void resetMenuButtons() {

        JButton[] buttons = {
                dashboardButton,
                marketButton,
                portfolioButton,
                transactionButton
        };

        for (JButton button : buttons) {

            if (button != null) {

                button.setBackground(NAVY);

                button.setForeground(
                        new Color(
                                203, 213, 225
                        )
                );
            }
        }
    }

    private void activateMenuButton(
            JButton button) {

        if (button != null) {

            button.setBackground(BLUE);

            button.setForeground(WHITE);
        }
    }



    private void logout() {

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to logout?",
                        "Logout",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

        if (result ==
                JOptionPane.YES_OPTION) {

            dispose();

            new LoginFrame(
                    platform
            ).setVisible(true);
        }
    }

    // =========================================================
    // MESSAGE HELPERS
    // =========================================================

    private void showWarning(
            String message,
            String title) {

        JOptionPane.showMessageDialog(
                this,
                message,
                title,
                JOptionPane.WARNING_MESSAGE
        );
    }

    private void showError(
            String message,
            String title) {

        JOptionPane.showMessageDialog(
                this,
                message,
                title,
                JOptionPane.ERROR_MESSAGE
        );
    }

    private void showSuccess(
            String message,
            String title) {

        JOptionPane.showMessageDialog(
                this,
                message,
                title,
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static class LoginFrame
            extends JFrame {

        private TradingPlatform platform;

        private JTextField usernameField;
        private JPasswordField passwordField;

        public LoginFrame(
                TradingPlatform platform) {

            this.platform = platform;

            setTitle(
                    "Stockify - Login"
            );

            setSize(
                    950, 590
            );

            setMinimumSize(
                    new Dimension(
                            850, 540
                    )
            );

            setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE
            );

            setLocationRelativeTo(null);

            createLoginGUI();
        }

        private void createLoginGUI() {

            JPanel root =
                    new JPanel(
                            new GridLayout(
                                    1, 2
                            )
                    );

            root.add(
                    createBrandPanel()
            );

            root.add(
                    createLoginPanel()
            );

            setContentPane(root);
        }

        private JPanel createBrandPanel() {

            JPanel panel =
                    new JPanel();

            panel.setBackground(NAVY);

            panel.setLayout(
                    new GridBagLayout()
            );

            JPanel content =
                    new JPanel();

            content.setOpaque(false);

            content.setLayout(
                    new BoxLayout(
                            content,
                            BoxLayout.Y_AXIS
                    )
            );

            JLabel logo =
                    new JLabel(
                            "STOCKIFY"
                    );

            logo.setForeground(WHITE);

            logo.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            38
                    )
            );

            logo.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            JLabel line1 =
                    new JLabel(
                            "Your Market."
                    );

            line1.setForeground(
                    new Color(
                            96, 165, 250
                    )
            );

            line1.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            27
                    )
            );

            line1.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            JLabel line2 =
                    new JLabel(
                            "Your Portfolio."
                    );

            line2.setForeground(WHITE);

            line2.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            27
                    )
            );

            line2.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            JLabel desc =
                    new JLabel(
                            "<html>"
                            + "Trade stocks, manage your portfolio,<br>"
                            + "and track transactions from one<br>"
                            + "simple platform."
                            + "</html>"
                    );

            desc.setForeground(
                    new Color(
                            148, 163, 184
                    )
            );

            desc.setFont(
                    new Font(
                            "SansSerif",
                            Font.PLAIN,
                            14
                    )
            );

            desc.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            content.add(logo);

            content.add(
                    Box.createVerticalStrut(50)
            );

            content.add(line1);

            content.add(
                    Box.createVerticalStrut(3)
            );

            content.add(line2);

            content.add(
                    Box.createVerticalStrut(22)
            );

            content.add(desc);

            panel.add(content);

            return panel;
        }


        private JPanel createLoginPanel() {

            JPanel panel =
                    new JPanel(
                            new GridBagLayout()
                    );

            panel.setBackground(WHITE);

            JPanel form =
                    new JPanel();

            form.setOpaque(false);

            form.setLayout(
                    new BoxLayout(
                            form,
                            BoxLayout.Y_AXIS
                    )
            );

            form.setBorder(
                    new EmptyBorder(
                            20, 45, 20, 45
                    )
            );

            JLabel title =
                    new JLabel(
                            "Welcome Back"
                    );

            title.setForeground(TEXT);

            title.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            29
                    )
            );

            title.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            JLabel subtitle =
                    new JLabel(
                            "Login to continue trading"
                    );

            subtitle.setForeground(
                    TEXT_LIGHT
            );

            subtitle.setFont(
                    new Font(
                            "SansSerif",
                            Font.PLAIN,
                            13
                    )
            );

            subtitle.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            usernameField =
                    new JTextField();

            passwordField =
                    new JPasswordField();

            styleField(usernameField);

            styleField(passwordField);

            form.add(title);

            form.add(
                    Box.createVerticalStrut(6)
            );

            form.add(subtitle);

            form.add(
                    Box.createVerticalStrut(32)
            );

            form.add(
                    fieldLabel("Username")
            );

            form.add(
                    Box.createVerticalStrut(7)
            );

            form.add(usernameField);

            form.add(
                    Box.createVerticalStrut(18)
            );

            form.add(
                    fieldLabel("Password")
            );

            form.add(
                    Box.createVerticalStrut(7)
            );

            form.add(passwordField);

            form.add(
                    Box.createVerticalStrut(27)
            );

            JButton login =
                    formButton(
                            "LOGIN",
                            BLUE
                    );

            login.addActionListener(
                    e -> login()
            );

            form.add(login);

            form.add(
                    Box.createVerticalStrut(15)
            );

            JButton register =
                    linkButton(
                            "Create New Account"
                    );

            register.addActionListener(e -> {

                dispose();

                new RegisterFrame(
                        platform
                ).setVisible(true);
            });

            form.add(register);

            panel.add(form);

            return panel;
        }

        private void login() {

            String username =
                    usernameField
                            .getText()
                            .trim();

            String password =
                    new String(
                            passwordField
                                    .getPassword()
                    );

            if (username.isEmpty()
                    || password.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter username and password.",
                        "Missing Information",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            User user =
                    platform.login(
                            username,
                            password
                    );

            if (user == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            dispose();

            new StockTradingGUI(
                    platform,
                    user
            ).setVisible(true);
        }
    }


    public static class RegisterFrame
            extends JFrame {

        private TradingPlatform platform;

        private JTextField usernameField;
        private JPasswordField passwordField;
        private JPasswordField confirmField;
        private JTextField balanceField;

        public RegisterFrame(
                TradingPlatform platform) {

            this.platform = platform;

            setTitle(
                    "Stockify - Create Account"
            );

            setSize(
                    950, 650
            );

            setMinimumSize(
                    new Dimension(
                            850, 600
                    )
            );

            setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE
            );

            setLocationRelativeTo(null);

            createRegisterGUI();
        }

        private void createRegisterGUI() {

            JPanel root =
                    new JPanel(
                            new GridLayout(
                                    1, 2
                            )
                    );

            root.add(
                    createBrandPanel()
            );

            root.add(
                    createFormPanel()
            );

            setContentPane(root);
        }

        private JPanel createBrandPanel() {

            JPanel panel =
                    new JPanel(
                            new GridBagLayout()
                    );

            panel.setBackground(NAVY);

            JPanel content =
                    new JPanel();

            content.setOpaque(false);

            content.setLayout(
                    new BoxLayout(
                            content,
                            BoxLayout.Y_AXIS
                    )
            );

            JLabel logo =
                    new JLabel(
                            "STOCKIFY"
                    );

            logo.setForeground(WHITE);

            logo.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            36
                    )
            );

            JLabel title =
                    new JLabel(
                            "Start Trading"
                    );

            title.setForeground(
                    new Color(
                            96, 165, 250
                    )
            );

            title.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            27
                    )
            );

            JLabel text =
                    new JLabel(
                            "<html>"
                            + "Create your account,<br>"
                            + "set your starting balance,<br>"
                            + "and start exploring the market."
                            + "</html>"
                    );

            text.setForeground(
                    new Color(
                            148, 163, 184
                    )
            );

            text.setFont(
                    new Font(
                            "SansSerif",
                            Font.PLAIN,
                            14
                    )
            );

            content.add(logo);

            content.add(
                    Box.createVerticalStrut(50)
            );

            content.add(title);

            content.add(
                    Box.createVerticalStrut(20)
            );

            content.add(text);

            panel.add(content);

            return panel;
        }


        private JPanel createFormPanel() {

            JPanel panel =
                    new JPanel(
                            new GridBagLayout()
                    );

            panel.setBackground(WHITE);

            JPanel form =
                    new JPanel();

            form.setOpaque(false);

            form.setLayout(
                    new BoxLayout(
                            form,
                            BoxLayout.Y_AXIS
                    )
            );

            form.setBorder(
                    new EmptyBorder(
                            15, 45, 15, 45
                    )
            );

            JLabel title =
                    new JLabel(
                            "Create Account"
                    );

            title.setForeground(TEXT);

            title.setFont(
                    new Font(
                            "SansSerif",
                            Font.BOLD,
                            28
                    )
            );

            title.setAlignmentX(
                    Component.LEFT_ALIGNMENT
            );

            usernameField =
                    new JTextField();

            passwordField =
                    new JPasswordField();

            confirmField =
                    new JPasswordField();

            balanceField =
                    new JTextField();

            styleField(usernameField);
            styleField(passwordField);
            styleField(confirmField);
            styleField(balanceField);

            form.add(title);

            form.add(
                    Box.createVerticalStrut(20)
            );

            addField(
                    form,
                    "Username",
                    usernameField
            );

            addField(
                    form,
                    "Password",
                    passwordField
            );

            addField(
                    form,
                    "Confirm Password",
                    confirmField
            );

            addField(
                    form,
                    "Starting Balance ($)",
                    balanceField
            );

            form.add(
                    Box.createVerticalStrut(7)
            );

            JButton create =
                    formButton(
                            "CREATE ACCOUNT",
                            GREEN
                    );

            create.addActionListener(
                    e -> register()
            );

            form.add(create);

            form.add(
                    Box.createVerticalStrut(9)
            );

            JButton back =
                    linkButton(
                            "Back to Login"
                    );

            back.addActionListener(e -> {

                dispose();

                new LoginFrame(
                        platform
                ).setVisible(true);
            });

            form.add(back);

            panel.add(form);

            return panel;
        }

        private void addField(
                JPanel panel,
                String name,
                JTextField field) {

            JLabel label =
                    fieldLabel(name);

            panel.add(label);

            panel.add(
                    Box.createVerticalStrut(6)
            );

            panel.add(field);

            panel.add(
                    Box.createVerticalStrut(11)
            );
        }

        private void register() {

            String username =
                    usernameField
                            .getText()
                            .trim();

            String password =
                    new String(
                            passwordField
                                    .getPassword()
                    );

            String confirm =
                    new String(
                            confirmField
                                    .getPassword()
                    );

            String balanceText =
                    balanceField
                            .getText()
                            .trim();

            if (username.isEmpty()
                    || password.isEmpty()
                    || confirm.isEmpty()
                    || balanceText.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields.",
                        "Missing Information",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (!password.equals(confirm)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Passwords do not match.",
                        "Registration Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            try {

                double balance =
                        Double.parseDouble(
                                balanceText
                        );

                if (balance < 100) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Starting balance must be at least $100.",
                            "Invalid Balance",
                            JOptionPane.WARNING_MESSAGE
                    );

                    return;
                }

                boolean success =
                        platform.registerUser(
                                username,
                                password,
                                balance
                        );

                if (!success) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Username already exists.",
                            "Registration Failed",
                            JOptionPane.ERROR_MESSAGE
                    );

                    return;
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Account created successfully!",
                        "Welcome to Stockify",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

                new LoginFrame(
                        platform
                ).setVisible(true);

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter a valid starting balance.",
                        "Invalid Balance",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        }
    }

    private static JLabel fieldLabel(
            String text) {

        JLabel label =
                new JLabel(text);

        label.setForeground(TEXT);

        label.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        label.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        return label;
    }

    private static void styleField(
            JTextField field) {

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        43
                )
        );

        field.setPreferredSize(
                new Dimension(
                        300, 43
                )
        );

        field.setFont(
                new Font(
                        "SansSerif",
                        Font.PLAIN,
                        13
                )
        );

        field.setForeground(TEXT);

        field.setBackground(
                new Color(
                        248, 250, 252
                )
        );

        field.setBorder(
                new CompoundBorder(
                        new LineBorder(
                                BORDER,
                                1,
                                true
                        ),
                        new EmptyBorder(
                                8, 12, 8, 12
                        )
                )
        );

        field.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );
    }

    private static JButton formButton(
            String text,
            Color color) {

        JButton button =
                new JButton(text);

        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );

        button.setPreferredSize(
                new Dimension(
                        300, 45
                )
        );

        button.setBackground(color);

        button.setForeground(WHITE);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        13
                )
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e) {

                        button.setBackground(
                                color.darker()
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e) {

                        button.setBackground(
                                color
                        );
                    }
                }
        );

        return button;
    }

    private static JButton linkButton(
            String text) {

        JButton button =
                new JButton(text);

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        button.setForeground(BLUE);

        button.setFont(
                new Font(
                        "SansSerif",
                        Font.BOLD,
                        12
                )
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setContentAreaFilled(false);

        return button;
    }
}