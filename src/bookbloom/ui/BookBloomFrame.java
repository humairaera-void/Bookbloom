package bookbloom.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import bookbloom.model.Book;
import bookbloom.service.BookManager;

/**
 * Main Swing window. UI components are kept here so the project stays small
 * and easy to follow for an introductory OOP course.
 */
public class BookBloomFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private static final Color NAVY = new Color(43, 37, 79);
    private static final Color PURPLE = new Color(119, 92, 230);
    private static final Color PINK = new Color(247, 112, 145);
    private static final Color TEAL = new Color(45, 183, 166);
    private static final Color GOLD = new Color(245, 183, 75);
    private static final Color BACKGROUND = new Color(247, 246, 252);
    private static final Color TEXT = new Color(54, 51, 73);
    private static final Color MUTED = new Color(125, 121, 145);
    private static final Color WHITE = Color.WHITE;

    private final BookManager manager;

    private DefaultTableModel bookTableModel;
    private JTable bookTable;
    private JTextField searchField;
    private JComboBox<String> genreFilter;
    private JComboBox<String> statusFilter;

    private DefaultTableModel recommendationTableModel;
    private JTable recommendationTable;
    private JComboBox<String> moodFilter;
    private JComboBox<String> seasonFilter;
    private JLabel moodIdeaLabel;
    private JLabel seasonIdeaLabel;
    private JLabel recommendationMessage;

    private DefaultTableModel journalTableModel;
    private JTable journalTable;
    private JTextArea journalPreview;

    private JLabel totalValue;
    private JLabel readingValue;
    private JLabel completedValue;
    private JLabel wishlistValue;
    private JLabel monthlyValue;
    private JLabel yearlyValue;
    private JLabel goalText;
    private JProgressBar goalProgress;
    private JSpinner goalSpinner;
    private GenreChartPanel genreChart;

    public BookBloomFrame() {
        manager = new BookManager();
        addSampleBooks();

        setTitle("BookBloom | Personal Reading Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050, 700));
        setSize(1220, 800);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BACKGROUND);
        root.add(createHeader(), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 14));
        tabs.setBackground(WHITE);
        tabs.setForeground(NAVY);
        tabs.addTab("  ✦ Dashboard  ", createDashboardPanel());
        tabs.addTab("  📚 My Books  ", createBookshelfPanel());
        tabs.addTab("  ✨ Discover  ", createRecommendationPanel());
        tabs.addTab("  ✎ Reading Journal  ", createJournalPanel());

        root.add(tabs, BorderLayout.CENTER);
        setContentPane(root);

        refreshAll();
    }

    private void addSampleBooks() {
        Book first = new Book("The Midnight Library", "Matt Haig", "Fantasy");
        first.setStatus("Completed");
        first.setStartDate("2026-01-03");
        first.setCompletionDate("2026-01-08");
        first.setMood("Comfort");
        first.setSeason("Winter");
        first.setReview("A thoughtful story about choices, second chances and the lives we could have lived.");
        first.setFavoriteQuote("Between life and death there is a library.");
        first.setFavoriteCharacter("Nora Seed");
        first.setRating(5);
        manager.addBook(first);

        Book second = new Book("The Silent Patient", "Alex Michaelides", "Psychological Thriller");
        second.setStatus("Currently Reading");
        second.setStartDate("2026-12-01");
        second.setMood("Mystery");
        second.setSeason("Autumn");
        second.setRating(4);
        manager.addBook(second);

        Book third = new Book("The Hobbit", "J. R. R. Tolkien", "Adventure / Fantasy");
        third.setStatus("Want to Read");
        third.setMood("Adventure");
        third.setSeason("Summer");
        manager.addBook(third);

        Book fourth = new Book("Little Women", "Louisa May Alcott", "Literary Fiction");
        fourth.setStatus("Completed");
        fourth.setStartDate("2026-03-02");
        fourth.setCompletionDate("2026-03-16");
        fourth.setMood("Emotional");
        fourth.setSeason("Spring");
        fourth.setReview("A warm classic about family, ambition and growing up.");
        fourth.setFavoriteCharacter("Jo March");
        fourth.setRating(5);
        manager.addBook(fourth);

        Book fifth = new Book("The Thursday Murder Club", "Richard Osman", "Cozy Mystery");
        fifth.setStatus("Want to Read");
        fifth.setMood("Mystery");
        fifth.setSeason("Winter");
        manager.addBook(fifth);
    }

    private JPanel createHeader() {
        GradientPanel header = new GradientPanel(NAVY, new Color(113, 75, 180));
        header.setLayout(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(22, 30, 22, 30));

        JPanel titleBlock = new JPanel();
        titleBlock.setOpaque(false);
        titleBlock.setLayout(new javax.swing.BoxLayout(titleBlock, javax.swing.BoxLayout.Y_AXIS));

        JLabel title = new JLabel("BookBloom  ✿");
        title.setForeground(WHITE);
        title.setFont(new Font("Serif", Font.BOLD, 31));

        JLabel subtitle = new JLabel("A little space for every story, every mood, every season.");
        subtitle.setForeground(new Color(232, 225, 250));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));

        titleBlock.add(title);
        titleBlock.add(javax.swing.Box.createVerticalStrut(5));
        titleBlock.add(subtitle);

        JLabel badge = new JLabel("  READ  •  GROW  •  BLOOM  ");
        badge.setOpaque(true);
        badge.setBackground(new Color(255, 255, 255, 38));
        badge.setForeground(WHITE);
        badge.setFont(new Font("SansSerif", Font.BOLD, 11));
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255, 255, 255, 90)),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        header.add(titleBlock, BorderLayout.WEST);
        header.add(badge, BorderLayout.EAST);
        return header;
    }

    private JPanel createDashboardPanel() {
        JPanel page = pagePanel();
        page.setLayout(new BorderLayout(0, 18));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(sectionHeading("Your reading dashboard", "A quick look at your personal library."), BorderLayout.WEST);

        JPanel stats = new JPanel(new java.awt.GridLayout(1, 4, 14, 0));
        stats.setOpaque(false);
        totalValue = new JLabel("0");
        readingValue = new JLabel("0");
        completedValue = new JLabel("0");
        wishlistValue = new JLabel("0");
        stats.add(createStatCard("TOTAL BOOKS", "📚", totalValue, PURPLE));
        stats.add(createStatCard("CURRENTLY READING", "📖", readingValue, TEAL));
        stats.add(createStatCard("COMPLETED", "✓", completedValue, PINK));
        stats.add(createStatCard("WANT TO READ", "♡", wishlistValue, GOLD));

        JPanel topArea = new JPanel(new BorderLayout(0, 16));
        topArea.setOpaque(false);
        topArea.add(top, BorderLayout.NORTH);
        topArea.add(stats, BorderLayout.CENTER);

        JPanel lower = new JPanel(new java.awt.GridLayout(1, 2, 14, 0));
        lower.setOpaque(false);
        lower.add(createGoalCard());
        lower.add(createGenreCard());

        JPanel bottomStats = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        bottomStats.setOpaque(false);
        monthlyValue = new JLabel("0");
        yearlyValue = new JLabel("0");
        bottomStats.add(createMiniMetric("COMPLETED THIS MONTH", monthlyValue, PINK));
        bottomStats.add(createMiniMetric("COMPLETED THIS YEAR", yearlyValue, TEAL));

        JPanel center = new JPanel(new BorderLayout(0, 16));
        center.setOpaque(false);
        center.add(lower, BorderLayout.CENTER);
        center.add(bottomStats, BorderLayout.SOUTH);

        page.add(topArea, BorderLayout.NORTH);
        page.add(center, BorderLayout.CENTER);
        return page;
    }

    private JPanel createStatCard(String label, String icon, JLabel value, Color accent) {
        JPanel card = cardPanel();
        card.setLayout(new BorderLayout(8, 8));
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel name = new JLabel(label);
        name.setForeground(MUTED);
        name.setFont(new Font("SansSerif", Font.BOLD, 10));

        JLabel iconLabel = new JLabel(icon);
        iconLabel.setForeground(accent);
        iconLabel.setFont(new Font("SansSerif", Font.BOLD, 22));

        top.add(name, BorderLayout.WEST);
        top.add(iconLabel, BorderLayout.EAST);

        value.setForeground(NAVY);
        value.setFont(new Font("SansSerif", Font.BOLD, 32));

        JPanel stripe = new JPanel();
        stripe.setBackground(accent);
        stripe.setPreferredSize(new Dimension(45, 4));

        card.add(top, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);
        card.add(stripe, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createGoalCard() {
        JPanel card = cardPanel();
        card.setLayout(new BorderLayout(0, 13));

        JLabel title = new JLabel("🎯  Your yearly reading goal");
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(NAVY);

        goalText = new JLabel("0 of 12 books completed");
        goalText.setFont(new Font("SansSerif", Font.PLAIN, 13));
        goalText.setForeground(MUTED);

        goalProgress = new JProgressBar(0, 100);
        goalProgress.setValue(0);
        goalProgress.setStringPainted(true);
        goalProgress.setString("0%");
        goalProgress.setForeground(TEAL);
        goalProgress.setBackground(new Color(232, 230, 240));
        goalProgress.setPreferredSize(new Dimension(100, 20));

        goalSpinner = new JSpinner(new SpinnerNumberModel(12, 1, 200, 1));

        // Style only the Dashboard target-number input box.
        JTextField targetField =
                ((JSpinner.DefaultEditor) goalSpinner.getEditor()).getTextField();
        targetField.setBackground(new Color(248, 245, 255));
        targetField.setForeground(NAVY);
        targetField.setCaretColor(PURPLE);
        targetField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 177, 240)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));

        JButton updateGoal = makeAccentButton("Update goal", PURPLE);
        updateGoal.addActionListener(event -> refreshDashboard());

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        controls.setOpaque(false);
        JLabel targetLabel = new JLabel("Target:");
        targetLabel.setForeground(MUTED);
        controls.add(targetLabel);
        controls.add(goalSpinner);
        controls.add(updateGoal);

        JPanel middle = new JPanel(new BorderLayout(0, 9));
        middle.setOpaque(false);
        middle.add(goalText, BorderLayout.NORTH);
        middle.add(goalProgress, BorderLayout.CENTER);

        card.add(title, BorderLayout.NORTH);
        card.add(middle, BorderLayout.CENTER);
        card.add(controls, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createGenreCard() {
        JPanel card = cardPanel();
        card.setLayout(new BorderLayout(0, 8));
        JLabel title = new JLabel("🎨  Your bookshelf by genre");
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(NAVY);

        genreChart = new GenreChartPanel();
        genreChart.setPreferredSize(new Dimension(300, 190));

        card.add(title, BorderLayout.NORTH);
        card.add(genreChart, BorderLayout.CENTER);
        return card;
    }

    private JPanel createMiniMetric(String title, JLabel value, Color accent) {
        JPanel panel = cardPanel();
        panel.setLayout(new BorderLayout(12, 0));
        panel.setPreferredSize(new Dimension(220, 76));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 9));
        titleLabel.setForeground(MUTED);

        value.setFont(new Font("SansSerif", Font.BOLD, 23));
        value.setForeground(accent);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(value, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createBookshelfPanel() {
        JPanel page = pagePanel();
        page.setLayout(new BorderLayout(0, 14));

        page.add(sectionHeading("My bookshelf", "Add, organize, search and update your reading list."), BorderLayout.NORTH);

        JPanel filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 0));
        filterBar.setOpaque(false);

        searchField = new JTextField(19);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchField.setToolTipText("Search by book title or author");
        styleInput(searchField);

        genreFilter = new JComboBox<String>(new String[] {
                "All Genres", "Adventure / Fantasy", "Biography", "Cozy Mystery", "Fantasy",
                "Historical Fiction", "Literary Fiction", "Mystery", "Non-fiction", "Psychological Thriller",
                "Romance", "Science Fiction", "Self-help", "Thriller", "Other"
        });
        statusFilter = new JComboBox<String>(new String[] {
                "All Statuses", "Want to Read", "Currently Reading", "Completed", "Did Not Finish (DNF)"
        });
        styleCombo(genreFilter);
        styleCombo(statusFilter);

        filterBar.add(new JLabel("Search"));
        filterBar.add(searchField);
        filterBar.add(new JLabel("Genre"));
        filterBar.add(genreFilter);
        filterBar.add(new JLabel("Status"));
        filterBar.add(statusFilter);

        bookTableModel = createTableModel(new String[] {
                "ID", "Title", "Author", "Genre", "Status", "Started", "Completed", "Mood", "Season", "★"
        });
        bookTable = createStyledTable(bookTableModel);
        bookTable.getColumnModel().getColumn(0).setPreferredWidth(38);
        bookTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        bookTable.getColumnModel().getColumn(2).setPreferredWidth(130);
        bookTable.getColumnModel().getColumn(3).setPreferredWidth(130);

        JPanel tableCard = cardPanel();
        tableCard.setLayout(new BorderLayout());
        tableCard.add(new JScrollPane(bookTable), BorderLayout.CENTER);

        JButton addButton = makeAccentButton("+ Add a book", PURPLE);
        JButton editButton = makeAccentButton("Edit selected", TEAL);
        JButton deleteButton = makeAccentButton("Delete selected", PINK);

        addButton.addActionListener(event -> addBook());
        editButton.addActionListener(event -> editSelectedBook());
        deleteButton.addActionListener(event -> deleteSelectedBook());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 9, 0));
        actions.setOpaque(false);
        actions.add(addButton);
        actions.add(editButton);
        actions.add(deleteButton);

        JPanel north = new JPanel(new BorderLayout(0, 12));
        north.setOpaque(false);
        north.add(filterBar, BorderLayout.NORTH);
        north.add(actions, BorderLayout.SOUTH);

        page.add(north, BorderLayout.NORTH);
        page.add(tableCard, BorderLayout.CENTER);

        DocumentListener searchListener = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { refreshBookTable(); }
            public void removeUpdate(DocumentEvent e) { refreshBookTable(); }
            public void changedUpdate(DocumentEvent e) { refreshBookTable(); }
        };
        searchField.getDocument().addDocumentListener(searchListener);
        genreFilter.addActionListener(event -> refreshBookTable());
        statusFilter.addActionListener(event -> refreshBookTable());

        return page;
    }

    private JPanel createRecommendationPanel() {
        JPanel page = pagePanel();
        page.setLayout(new BorderLayout(0, 15));

        page.add(sectionHeading("A book for this moment", "Choose a mood and a season to rediscover books on your own shelf."), BorderLayout.NORTH);

        JPanel chooser = cardPanel();
        chooser.setLayout(new BorderLayout(0, 12));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        moodFilter = new JComboBox<String>(new String[] {
                "Any Mood", "Comfort", "Mystery", "Adventure", "Emotional", "Happy", "Thoughtful", "Dark"
        });
        seasonFilter = new JComboBox<String>(new String[] {
                "Any Season", "Winter", "Summer", "Autumn", "Spring"
        });
        styleCombo(moodFilter);
        styleCombo(seasonFilter);

        JButton findButton = makeAccentButton("Find my next read ✨", PURPLE);
        controls.add(new JLabel("I'm feeling:"));
        controls.add(moodFilter);
        controls.add(new JLabel("Season:"));
        controls.add(seasonFilter);
        controls.add(findButton);

        moodIdeaLabel = new JLabel("Mood genre idea: Choose a mood to see a genre idea");
        seasonIdeaLabel = new JLabel("Season genre idea: Choose a season to see a genre idea");
        moodIdeaLabel.setForeground(PURPLE);
        seasonIdeaLabel.setForeground(TEAL);
        moodIdeaLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        seasonIdeaLabel.setFont(new Font("SansSerif", Font.BOLD, 12));

        JPanel ideas = new JPanel(new java.awt.GridLayout(2, 1, 0, 5));
        ideas.setOpaque(false);
        ideas.add(moodIdeaLabel);
        ideas.add(seasonIdeaLabel);

        chooser.add(controls, BorderLayout.NORTH);
        chooser.add(ideas, BorderLayout.CENTER);

        recommendationTableModel = createTableModel(new String[] {
                "Title", "Author", "Genre", "Reading Status", "Mood", "Season", "Rating"
        });
        recommendationTable = createStyledTable(recommendationTableModel);

        JPanel results = cardPanel();
        results.setLayout(new BorderLayout(0, 8));
        recommendationMessage = new JLabel("Choose your mood and season, then find a book from your shelf.");
        recommendationMessage.setForeground(MUTED);
        results.add(recommendationMessage, BorderLayout.NORTH);
        results.add(new JScrollPane(recommendationTable), BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setOpaque(false);
        center.add(chooser, BorderLayout.NORTH);
        center.add(results, BorderLayout.CENTER);

        page.add(center, BorderLayout.CENTER);

        findButton.addActionListener(event -> refreshRecommendations());
        moodFilter.addActionListener(event -> updateRecommendationIdeas());
        seasonFilter.addActionListener(event -> updateRecommendationIdeas());
        updateRecommendationIdeas();

        return page;
    }

    private JPanel createJournalPanel() {
        JPanel page = pagePanel();
        page.setLayout(new BorderLayout(0, 14));
        page.add(sectionHeading("Reading journal", "Keep the thoughts, quotes and characters you want to remember."), BorderLayout.NORTH);

        journalTableModel = createTableModel(new String[] { "ID", "Book", "Author", "Rating", "Favourite Character" });
        journalTable = createStyledTable(journalTableModel);
        journalTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        journalTable.getColumnModel().getColumn(1).setPreferredWidth(170);

        journalPreview = new JTextArea();
        journalPreview.setEditable(false);
        journalPreview.setLineWrap(true);
        journalPreview.setWrapStyleWord(true);
        journalPreview.setFont(new Font("SansSerif", Font.PLAIN, 13));
        journalPreview.setForeground(TEXT);
        journalPreview.setBackground(new Color(251, 249, 255));
        journalPreview.setBorder(BorderFactory.createEmptyBorder(13, 13, 13, 13));

        JPanel left = cardPanel();
        left.setLayout(new BorderLayout());
        left.add(new JScrollPane(journalTable), BorderLayout.CENTER);

        JPanel right = cardPanel();
        right.setLayout(new BorderLayout(0, 10));
        JLabel previewTitle = new JLabel("✎  Book memories");
        previewTitle.setFont(new Font("SansSerif", Font.BOLD, 17));
        previewTitle.setForeground(NAVY);
        right.add(previewTitle, BorderLayout.NORTH);
        right.add(new JScrollPane(journalPreview), BorderLayout.CENTER);

        JButton editJournal = makeButton("Edit journal entry", PURPLE);
        editJournal.addActionListener(event -> editSelectedJournal());
        right.add(editJournal, BorderLayout.SOUTH);

        JPanel split = new JPanel(new java.awt.GridLayout(1, 2, 14, 0));
        split.setOpaque(false);
        split.add(left);
        split.add(right);

        page.add(split, BorderLayout.CENTER);

        journalTable.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                updateJournalPreview();
            }
        });

        return page;
    }

    private JPanel pagePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));
        return panel;
    }

    private JPanel cardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(231, 228, 241)),
                BorderFactory.createEmptyBorder(17, 17, 17, 17)));
        return panel;
    }

    private JPanel sectionHeading(String title, String subtitle) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 23));
        titleLabel.setForeground(NAVY);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitleLabel.setForeground(MUTED);

        panel.add(titleLabel);
        panel.add(javax.swing.Box.createVerticalStrut(4));
        panel.add(subtitleLabel);
        return panel;
    }

    private DefaultTableModel createTableModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setForeground(TEXT);
        table.setBackground(WHITE);
        table.setRowHeight(31);
        table.setSelectionBackground(new Color(232, 226, 255));
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(239, 237, 245));
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("SansSerif", Font.BOLD, 11));
        header.setBackground(new Color(242, 239, 251));
        header.setForeground(NAVY);
        header.setPreferredSize(new Dimension(100, 36));
        return table;
    }

    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);

        // Use Swing's basic button painter so the chosen background and
        // foreground colors remain visible across different operating systems.
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return button;
    }

    /**
     * Styles only the five primary action buttons requested for the dashboard,
     * bookshelf and discovery screens. Other buttons keep the normal style.
     */
    private JButton makeAccentButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return button;
    }

    private void styleInput(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 216, 234)),
                BorderFactory.createEmptyBorder(8, 9, 8, 9)));
        field.setBackground(WHITE);
        field.setForeground(TEXT);
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(new Font("SansSerif", Font.PLAIN, 12));
        combo.setBackground(WHITE);
        combo.setForeground(TEXT);
        combo.setPreferredSize(new Dimension(150, 34));
    }

    private void addBook() {
        BookDialog dialog = new BookDialog(this, null);
        dialog.setVisible(true);
        Book result = dialog.getResult();
        if (result != null) {
            manager.addBook(result);
            refreshAll();
        }
    }

    private void editSelectedBook() {
        int id = getSelectedBookId(bookTable);
        if (id == -1) {
            showSelectBookMessage();
            return;
        }

        Book selected = manager.getBookById(id);
        BookDialog dialog = new BookDialog(this, selected);
        dialog.setVisible(true);
        Book result = dialog.getResult();
        if (result != null) {
            manager.updateBook(id, result);
            refreshAll();
        }
    }

    private void deleteSelectedBook() {
        int id = getSelectedBookId(bookTable);
        if (id == -1) {
            showSelectBookMessage();
            return;
        }

        int answer = JOptionPane.showConfirmDialog(this,
                "Delete this book from your bookshelf?", "Confirm deletion",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer == JOptionPane.YES_OPTION) {
            manager.deleteBook(id);
            refreshAll();
        }
    }

    private void editSelectedJournal() {
        int id = getSelectedBookId(journalTable);
        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Select a book from the journal table first.");
            return;
        }

        Book selected = manager.getBookById(id);
        BookDialog dialog = new BookDialog(this, selected);
        dialog.setVisible(true);
        Book result = dialog.getResult();
        if (result != null) {
            manager.updateBook(id, result);
            refreshAll();
        }
    }

    private int getSelectedBookId(JTable table) {
        int row = table.getSelectedRow();
        if (row < 0) {
            return -1;
        }
        int modelRow = table.convertRowIndexToModel(row);
        Object value = table.getModel().getValueAt(modelRow, 0);
        return Integer.parseInt(value.toString());
    }

    private void showSelectBookMessage() {
        JOptionPane.showMessageDialog(this, "Please select a book from the table first.",
                "No book selected", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshAll() {
        refreshBookTable();
        refreshJournalTable();
        refreshDashboard();
        refreshRecommendations();
    }

    private void refreshBookTable() {
        if (bookTableModel == null) {
            return;
        }

        bookTableModel.setRowCount(0);
        String query = searchField == null ? "" : searchField.getText();
        String genre = genreFilter == null ? "All Genres" : (String) genreFilter.getSelectedItem();
        String status = statusFilter == null ? "All Statuses" : (String) statusFilter.getSelectedItem();

        for (Book book : manager.searchAndFilter(query, genre, status)) {
            bookTableModel.addRow(new Object[] {
                    book.getId(), book.getTitle(), book.getAuthor(), book.getGenre(), book.getStatus(),
                    book.getStartDate(), book.getCompletionDate(), book.getMood(), book.getSeason(),
                    book.getRating() == 0 ? "—" : book.getRating() + "/5"
            });
        }
    }

    private void refreshDashboard() {
        if (totalValue == null) {
            return;
        }

        totalValue.setText(String.valueOf(manager.getTotalBooks()));
        readingValue.setText(String.valueOf(manager.countByStatus("Currently Reading")));
        completedValue.setText(String.valueOf(manager.countByStatus("Completed")));
        wishlistValue.setText(String.valueOf(manager.countByStatus("Want to Read")));
        monthlyValue.setText(String.valueOf(manager.getCompletedThisMonth()));
        yearlyValue.setText(String.valueOf(manager.getCompletedThisYear()));

        int goal = ((Number) goalSpinner.getValue()).intValue();
        int completed = manager.getCompletedThisYear();
        int percent = goal == 0 ? 0 : Math.min(100, (completed * 100) / goal);
        goalText.setText(completed + " of " + goal + " books completed this year");
        goalProgress.setValue(percent);
        goalProgress.setString(percent + "%");
        genreChart.repaint();
    }

    private void refreshRecommendations() {
        if (recommendationTableModel == null) {
            return;
        }

        recommendationTableModel.setRowCount(0);
        String mood = moodFilter == null ? "Any Mood" : (String) moodFilter.getSelectedItem();
        String season = seasonFilter == null ? "Any Season" : (String) seasonFilter.getSelectedItem();

        ArrayList<Book> matches = manager.getRecommendations(mood, season);
        for (Book book : matches) {
            recommendationTableModel.addRow(new Object[] {
                    book.getTitle(), book.getAuthor(), book.getGenre(), book.getStatus(),
                    book.getMood(), book.getSeason(), book.getRating() == 0 ? "—" : book.getRating() + "/5"
            });
        }

        if (recommendationMessage != null) {
            if (matches.isEmpty()) {
                recommendationMessage.setText("No books match both selected tags yet. Add these tags to a book in My Books.");
            } else {
                recommendationMessage.setText(matches.size() + " book(s) found on your shelf for this mood and season.");
            }
        }
        updateRecommendationIdeas();
    }

    private void updateRecommendationIdeas() {
        if (moodIdeaLabel == null) {
            return;
        }
        String mood = (String) moodFilter.getSelectedItem();
        String season = (String) seasonFilter.getSelectedItem();

        String moodGenre = "Any Mood".equals(mood)
                ? "Choose a mood to see a genre idea"
                : BookManager.getSuggestedGenreForMood(mood);
        String seasonGenre = "Any Season".equals(season)
                ? "Choose a season to see a genre idea"
                : BookManager.getSuggestedGenreForSeason(season);

        moodIdeaLabel.setText("Mood genre idea: " + moodGenre);
        seasonIdeaLabel.setText("Season genre idea: " + seasonGenre);
    }

    private void refreshJournalTable() {
        if (journalTableModel == null) {
            return;
        }

        journalTableModel.setRowCount(0);
        for (Book book : manager.getAllBooks()) {
            if (!book.getReview().trim().isEmpty()
                    || !book.getFavoriteQuote().trim().isEmpty()
                    || !book.getFavoriteCharacter().trim().isEmpty()
                    || book.getRating() > 0) {
                journalTableModel.addRow(new Object[] {
                        book.getId(), book.getTitle(), book.getAuthor(),
                        book.getRating() == 0 ? "—" : book.getRating() + "/5",
                        book.getFavoriteCharacter()
                });
            }
        }

        if (journalPreview != null) {
            journalPreview.setText("Select a book to view its review, favourite quote and favourite character.\n\nTip: Add journal memories using Edit selected in My Books.");
        }
    }

    private void updateJournalPreview() {
        int id = getSelectedBookIdSafe(journalTable);
        if (id == -1) {
            return;
        }
        Book book = manager.getBookById(id);
        if (book == null) {
            return;
        }

        StringBuilder text = new StringBuilder();
        text.append(book.getTitle()).append("\n");
        text.append("by ").append(book.getAuthor()).append("\n\n");
        text.append("Personal rating: ").append(book.getRating() == 0 ? "Not rated" : book.getRating() + "/5").append("\n\n");
        text.append("MY REVIEW\n");
        text.append(book.getReview().isEmpty() ? "No review saved yet." : book.getReview()).append("\n\n");
        text.append("FAVOURITE QUOTE\n");
        text.append(book.getFavoriteQuote().isEmpty() ? "No quote saved yet." : "“" + book.getFavoriteQuote() + "”").append("\n\n");
        text.append("FAVOURITE CHARACTER\n");
        text.append(book.getFavoriteCharacter().isEmpty() ? "Not added yet." : book.getFavoriteCharacter());

        journalPreview.setText(text.toString());
        journalPreview.setCaretPosition(0);
    }

    private int getSelectedBookIdSafe(JTable table) {
        if (table == null || table.getSelectedRow() < 0) {
            return -1;
        }
        return getSelectedBookId(table);
    }

    private void addFormRow(JPanel form, GridBagConstraints gbc, int row, String label, Component component) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 5, 6, 12);

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        fieldLabel.setForeground(NAVY);
        form.add(fieldLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 5);
        form.add(component, gbc);
    }

    /**
     * Small modal form. It is an inner class so the project still has only
     * the five main Java source files shown in the package structure.
     */
    private class BookDialog extends JDialog {
        private static final long serialVersionUID = 1L;

        private final JTextField titleField = new JTextField(24);
        private final JTextField authorField = new JTextField(24);
        private final JTextField startDateField = new JTextField(24);
        private final JTextField completionDateField = new JTextField(24);
        private final JComboBox<String> genreBox = new JComboBox<String>(new String[] {
                "Adventure / Fantasy", "Biography", "Cozy Mystery", "Fantasy", "Historical Fiction",
                "Literary Fiction", "Mystery", "Non-fiction", "Psychological Thriller",
                "Romance", "Science Fiction", "Self-help", "Thriller", "Other"
        });
        private final JComboBox<String> statusBox = new JComboBox<String>(new String[] {
                "Want to Read", "Currently Reading", "Completed", "Did Not Finish (DNF)"
        });
        private final JComboBox<String> moodBox = new JComboBox<String>(new String[] {
                "None", "Comfort", "Mystery", "Adventure", "Emotional", "Happy", "Thoughtful", "Dark"
        });
        private final JComboBox<String> seasonBox = new JComboBox<String>(new String[] {
                "None", "Winter", "Summer", "Autumn", "Spring"
        });
        private final JTextField characterField = new JTextField(24);
        private final JTextArea quoteArea = new JTextArea(2, 24);
        private final JTextArea reviewArea = new JTextArea(4, 24);
        private final JSlider ratingSlider = new JSlider(0, 5, 0);
        private Book result;

        BookDialog(JFrame owner, Book existing) {
            super(owner, existing == null ? "Add a new book" : "Edit book details", true);
            setSize(650, 760);
            setMinimumSize(new Dimension(600, 650));
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout(0, 0));
            getContentPane().setBackground(BACKGROUND);

            JPanel heading = new JPanel(new BorderLayout());
            heading.setBackground(NAVY);
            heading.setBorder(BorderFactory.createEmptyBorder(17, 22, 17, 22));
            JLabel headingLabel = new JLabel(existing == null ? "Add a new story ✿" : "Update your book ✿");
            headingLabel.setForeground(WHITE);
            headingLabel.setFont(new Font("Serif", Font.BOLD, 22));
            heading.add(headingLabel, BorderLayout.WEST);

            JPanel form = new JPanel(new GridBagLayout());
            form.setBackground(WHITE);
            form.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 4, 5, 4);

            styleInput(titleField);
            styleInput(authorField);
            styleInput(startDateField);
            styleInput(completionDateField);
            styleInput(characterField);
            styleCombo(genreBox);
            styleCombo(statusBox);
            styleCombo(moodBox);
            styleCombo(seasonBox);

            startDateField.setToolTipText("Use yyyy-MM-dd, for example 2026-12-13");
            completionDateField.setToolTipText("Use yyyy-MM-dd, for example 2026-12-13");

            quoteArea.setLineWrap(true);
            quoteArea.setWrapStyleWord(true);
            reviewArea.setLineWrap(true);
            reviewArea.setWrapStyleWord(true);
            quoteArea.setFont(new Font("SansSerif", Font.PLAIN, 12));
            reviewArea.setFont(new Font("SansSerif", Font.PLAIN, 12));

            int row = 0;
            addFormRow(form, gbc, row++, "Book title *", titleField);
            addFormRow(form, gbc, row++, "Author *", authorField);
            addFormRow(form, gbc, row++, "Genre", genreBox);
            addFormRow(form, gbc, row++, "Reading status", statusBox);
            addFormRow(form, gbc, row++, "Start date", startDateField);
            addFormRow(form, gbc, row++, "Completion date", completionDateField);
            addFormRow(form, gbc, row++, "Mood tag", moodBox);
            addFormRow(form, gbc, row++, "Season tag", seasonBox);
            addFormRow(form, gbc, row++, "Favourite character", characterField);
            addFormRow(form, gbc, row++, "Favourite quote", new JScrollPane(quoteArea));
            addFormRow(form, gbc, row++, "Personal review", new JScrollPane(reviewArea));

            ratingSlider.setMajorTickSpacing(1);
            ratingSlider.setPaintTicks(true);
            ratingSlider.setPaintLabels(true);
            ratingSlider.setBackground(WHITE);
            addFormRow(form, gbc, row++, "Personal rating (0–5)", ratingSlider);

            JScrollPane formScroll = new JScrollPane(form);
            formScroll.setBorder(BorderFactory.createEmptyBorder());
            formScroll.getViewport().setBackground(WHITE);

            JButton saveButton = makeButton("Save book", PURPLE);
            JButton cancelButton = makeButton("Cancel", MUTED);
            saveButton.addActionListener(event -> saveBook());
            cancelButton.addActionListener(event -> dispose());

            JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
            footer.setBackground(BACKGROUND);
            footer.setBorder(BorderFactory.createEmptyBorder(0, 14, 4, 14));
            footer.add(cancelButton);
            footer.add(saveButton);

            add(heading, BorderLayout.NORTH);
            add(formScroll, BorderLayout.CENTER);
            add(footer, BorderLayout.SOUTH);

            if (existing != null) {
                populateFields(existing);
            } else {
                genreBox.setSelectedItem("Fantasy");
                statusBox.setSelectedItem("Want to Read");
            }
        }

        private void populateFields(Book book) {
            titleField.setText(book.getTitle());
            authorField.setText(book.getAuthor());
            genreBox.setSelectedItem(book.getGenre());
            statusBox.setSelectedItem(book.getStatus());
            startDateField.setText(book.getStartDate());
            completionDateField.setText(book.getCompletionDate());
            moodBox.setSelectedItem(book.getMood());
            seasonBox.setSelectedItem(book.getSeason());
            characterField.setText(book.getFavoriteCharacter());
            quoteArea.setText(book.getFavoriteQuote());
            reviewArea.setText(book.getReview());
            ratingSlider.setValue(book.getRating());
        }

        private void saveBook() {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String startDate = startDateField.getText().trim();
            String completionDate = completionDateField.getText().trim();

            if (title.isEmpty() || author.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Book title and author are required.",
                        "Missing information", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (!isValidDate(startDate) || !isValidDate(completionDate)) {
                JOptionPane.showMessageDialog(this,
                        "Dates must use yyyy-MM-dd format (example: 2026-12-13), or be left blank.",
                        "Invalid date", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Book book = new Book(title, author, (String) genreBox.getSelectedItem());
            book.setStatus((String) statusBox.getSelectedItem());
            book.setStartDate(startDate);
            book.setCompletionDate(completionDate);
            book.setMood((String) moodBox.getSelectedItem());
            book.setSeason((String) seasonBox.getSelectedItem());
            book.setFavoriteCharacter(characterField.getText().trim());
            book.setFavoriteQuote(quoteArea.getText().trim());
            book.setReview(reviewArea.getText().trim());
            book.setRating(ratingSlider.getValue());

            result = book;
            dispose();
        }

        private boolean isValidDate(String value) {
            if (value.isEmpty()) {
                return true;
            }
            try {
                LocalDate.parse(value);
                return true;
            } catch (DateTimeParseException exception) {
                return false;
            }
        }

        Book getResult() {
            return result;
        }
    }

    private class GenreChartPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private final Color[] colors = new Color[] { PURPLE, TEAL, PINK, GOLD, new Color(100, 157, 224) };

        GenreChartPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Map<String, Integer> counts = manager.getGenreCounts();
            if (counts.isEmpty()) {
                g2.setColor(MUTED);
                g2.drawString("Add books to see your genre mix.", 8, 35);
                g2.dispose();
                return;
            }

            int max = 1;
            for (Integer count : counts.values()) {
                max = Math.max(max, count);
            }

            int y = 13;
            int barX = 130;
            int barWidth = Math.max(90, getWidth() - barX - 28);
            int index = 0;

            for (Map.Entry<String, Integer> entry : counts.entrySet()) {
                if (index >= 6) {
                    break;
                }
                String genre = entry.getKey();
                int count = entry.getValue();

                g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
                g2.setColor(MUTED);
                String shortGenre = genre.length() > 17 ? genre.substring(0, 15) + "…" : genre;
                g2.drawString(shortGenre, 0, y + 12);

                g2.setColor(new Color(239, 237, 246));
                g2.fillRoundRect(barX, y, barWidth, 15, 9, 9);

                int fillWidth = Math.max(12, (barWidth * count) / max);
                g2.setColor(colors[index % colors.length]);
                g2.fillRoundRect(barX, y, fillWidth, 15, 9, 9);

                g2.setColor(NAVY);
                g2.setFont(new Font("SansSerif", Font.BOLD, 10));
                g2.drawString(String.valueOf(count), barX + barWidth + 7, y + 12);

                y += 29;
                index++;
            }

            g2.dispose();
        }
    }

    private class GradientPanel extends JPanel {
        private static final long serialVersionUID = 1L;
        private final Color start;
        private final Color end;

        GradientPanel(Color start, Color end) {
            this.start = start;
            this.end = end;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setPaint(new GradientPaint(0, 0, start, getWidth(), getHeight(), end));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(graphics);
        }
    }
}
