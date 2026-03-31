import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CyberBreakerGame extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainContainer = new JPanel(cardLayout);
    private int hp = 3;
    private String playerName = "User";
    private List<String[]> randomizedTasks; 
    
    // Theme Palette
    private final Color RETRO_GREEN = new Color(51, 255, 51);
    private final Color HACKER_RED = new Color(255, 0, 0); 
    private final Color CRT_BLACK = new Color(5, 5, 5);
    private final Color HEADER_GRAY = new Color(230, 230, 235); // ปรับให้เข้ากับพื้นขาว

    // Tasks Data
    private String[][] tasks = {
        {"Access granted if User is Admin OR Security Bypass is active. Fill the operator:", "if (isAdmin [ ? ] bypassActive)", "||", "Logical OR", "The || (OR) operator returns true if at least one condition is true."},
        {"Fix the update expression to prevent an infinite loop (count up to 5):", "for (int i = 1; i <= 5; [ ? ])", "i++", "Loop Control", "The i++ (Increment) increases i by 1 each round."},
        {"Which keyword is used to create a new instance of a class?", "Server s = [ ? ] Server();", "new", "Object Creation", "The 'new' keyword allocates memory for a new Object."},
        {"Method to compare the content of two Strings correctly:", "if (userToken.[ ? ](savedToken))", "equals", "String Comparison", "'.equals()' checks if the actual characters inside the Strings are identical."},
        {"Correct the array index to access the 3rd element in a 3-element array:", "String[] cams = {\"C1\", \"C2\", \"C3\"};\nSystem.out.print(cams[[ ? ]]);", "2", "Array Indexing", "Computers use zero-based indexing. Element 3 is index [2]."},
        {"Add the block that executes when the 'if' condition is FALSE:", "if (authorized) { \n  proceed(); \n} [ ? ] { \n  deny(); \n}", "else", "Branching Logic", "The 'else' block provides an alternative path when 'if' is false."},
        {"Keyword to make a variable constant (cannot be changed):", "[ ? ] int PORT = 8080;", "final", "Constants", "Declaring a variable as 'final' prevents it from being reassigned."},
        {"Fix logic to check for NULL before checking if empty (Null Safety):", "if ([ ? ])", "token != null && token.isEmpty()", "Null Safety", "Always check for null first using '&&' to avoid NullPointerException."},
        {"Which statement exits a function and returns a result?", "public int getID() {\n  [ ? ] 1024;\n}", "return", "Method Return", "The 'return' keyword sends a value back and terminates the method."},
        {"Fill the operator for 'NOT EQUAL' to verify the master key:", "if (key [ ? ] MASTER_KEY)", "!=", "Inequality", "The '!=' operator returns true if the two values are different."}
    };

    public CyberBreakerGame() {
        setTitle("DARK_TERMINAL v6.5 - [STORY_MODE_EN]");
        setSize(1200, 850); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        mainContainer.add(createMenuPanel(), "MENU");
        mainContainer.add(createInputNamePanel(), "INPUT_NAME");
        add(mainContainer);
    }

    private void showHowToPlay() {
        String msg = "<html><body style='width: 600px; padding: 20px; font-family: Monospaced; color: white;'>" +
                     "<h1 style='color: #FF0000; text-align: center;'>[ SYSTEM_MANUAL_v2.0 ]</h1>" +
                     "<hr>" +
                     "<p style='font-size: 14px;'>1. <b>IDENTIFICATION:</b> Use your alias to bypass the initial firewall.</p>" +
                     "<p style='font-size: 14px;'>2. <b>VULNERABILITY SCAN:</b> Analyze the broken Java code modules displayed on your screen.</p>" +
                     "<p style='font-size: 14px;'>3. <b>EXPLOIT:</b> Type the exact syntax required in the command input to patch the logic gap.</p>" +
                     "<p style='font-size: 14px;'>4. <b>TRACING:</b> You have 3 'Integrity' points. Incorrect commands will trigger a trace. At 0, the session is terminated by the authorities.</p>" +
                     "<p style='font-size: 14px;'>5. <b>DYNAMIC REBOOT:</b> Tasks are randomized upon every session start to prevent pattern recognition.</p>" +
                     "<br><div style='text-align: center; border: 1px solid #33FF33; padding: 10px;'>" +
                     "<font color='#33FF33'>\"THE ONLY CRIME IS GETTING CAUGHT.\"</font></div>" +
                     "</body></html>";
        UIManager.put("OptionPane.background", CRT_BLACK);
        UIManager.put("Panel.background", CRT_BLACK);
        JOptionPane.showMessageDialog(this, msg, "HOW_TO_PLAY", JOptionPane.PLAIN_MESSAGE);
    }

    private void showHint(int idx) {
        String hintMsg = "<html><body style='width: 300px; font-family: Monospaced; color: #FFD700;'>" +
                         "<b>[ ENCRYPTED_HINT ]</b><br><br>" +
                         "Category: " + randomizedTasks.get(idx)[3] + "<br>" +
                         "Status: Analysis complete. Check syntax carefully." +
                         "</body></html>";
        UIManager.put("OptionPane.background", CRT_BLACK);
        UIManager.put("Panel.background", CRT_BLACK);
        JOptionPane.showMessageDialog(this, hintMsg, "TERMINAL_HINT", JOptionPane.WARNING_MESSAGE);
    }

    private void showSuccessExplanation(int idx) {
        String msg = "<html><body style='width: 400px; font-family: Monospaced;'>" +
                     "<h2 style='color: #33FF33;'>SUCCESS: NODE_DECRYPTED</h2>" +
                     "<hr>" +
                     "<b>COMMAND:</b> <font color='#FFD700'>" + randomizedTasks.get(idx)[2] + "</font><br><br>" +
                     "<b>ANALYSIS:</b><br>" + randomizedTasks.get(idx)[4] +
                     "</body></html>";
        UIManager.put("OptionPane.background", CRT_BLACK);
        UIManager.put("Panel.background", CRT_BLACK);
        JOptionPane.showMessageDialog(this, msg, "SYSTEM_ANALYST", JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshGameContent() {
        hp = 3;
        randomizedTasks = new ArrayList<>(Arrays.asList(tasks));
        Collections.shuffle(randomizedTasks);

        String storyText = "<b>[ 03:14 AM - SECTOR 7 DORMITORIES ]</b><br><br>" +
            "The screen flickers as you stare at your bank balance: <b>$1.25</b>.<br>" +
            "Your scholarship was revoked yesterday. Your landlord is knocking at dawn.<br><br>" +
            "As a 4th-year Computer Engineering student, you have a specific set of skills.<br>" +
            "Skills that make you a nightmare for secure databases.<br><br>" +
            "<font color='#FF5555'>[!] ALERT: A secured encrypted packet has forced its way into your private terminal...</font>";

        mainContainer.add(createStoryPanel(storyText, "STORY2", "OPEN_CONNECTION"), "STORY1");
        
        mainContainer.add(createEmailPanel("Ghost_Operator <void@shadow.net>", "CRITICAL_BUSINESS_INQUIRY", 
            "Operator <b>" + playerName + "</b>,<br><br>" +
            "We have been monitoring your recent 'extracurricular' activity. We know you are desperate.<br><br>" +
            "There are 10 critical logic gaps in our target's core infrastructure. Patch them, and your financial problems disappear forever.<br><br>" +
            "<font color='#008800'>REWARD:</font> $150,000.00 wired to your untraceable account.<br>" +
            "<font color='#CC0000'>WARNING:</font> Three failures and the Feds will be at your door before your computer reboots.<br><br>" +
            "Do we have an agreement?", "LEVEL0"), "EMAIL1");
        
        buildLevels();

        mainContainer.add(createEmailPanel("Cyber_Police_Dept <trace@feds.gov>", "URGENT_NOTICE_OF_TRACE", 
            "<font color='#CC0000'>FEDERAL WARNING!</font><br><br>Target ID: <b>" + playerName + "</b><br>" +
            "Your IP has been flagged by the National Security Gateway. Tactical units are being deployed to your Sector.<br><br>" +
            "<b>CEASE ALL ACTIVITY IMMEDIATELY OR BE ERASED.</b>", "LEVEL8"), "INTERRUPT");
        
        mainContainer.add(createStoryPanel("<font color='red' size='40'><b>SYSTEM_OVERLOADED</b></font><br><br>" +
            "The door bursts open. The bright lights of the tactical team are the last things you see.<br>" +
            "You were just another pawn in the game, <b>" + playerName + "</b>.", "MENU", "REBOOT_SYSTEM"), "GAMEOVER");
        
        mainContainer.add(createStoryPanel("<font color='#00FF00' size='40'><b>MISSION_COMPLETE</b></font><br><br>" +
            "Transaction confirmed. $150k has been deposited.<br>" +
            "Your debts are gone. Your life as a student is over. Your life in the shadows begins.<br>" +
            "Good luck, <b>" + playerName + "</b>.", "MENU", "DISCONNECT"), "WIN");
    }

    private void buildLevels() {
        for (int i = 0; i < randomizedTasks.size(); i++) {
            final int idx = i;
            JPanel p = new JPanel(new BorderLayout());
            p.setBackground(CRT_BLACK);

            JPanel header = new JPanel(new BorderLayout());
            header.setOpaque(false);
            header.setBorder(new EmptyBorder(20, 40, 10, 40));
            JLabel status = new JLabel("INTEGRITY: " + "▮ ".repeat(hp) + " | OP: " + playerName + " | TASK: " + (idx+1) + "/10");
            status.setForeground(RETRO_GREEN);
            status.setFont(new Font("Monospaced", Font.BOLD, 18));
            JButton abort = createRetroButton("ABORT_LINK");
            abort.addActionListener(e -> cardLayout.show(mainContainer, "MENU"));
            header.add(status, BorderLayout.WEST); header.add(abort, BorderLayout.EAST);
            p.add(header, BorderLayout.NORTH);

            JPanel centerPanel = new JPanel(new BorderLayout(0, 20));
            centerPanel.setOpaque(false);
            centerPanel.setBorder(new EmptyBorder(20, 60, 20, 60));
            JLabel q = new JLabel("<html><font color='#888888'>OBJECTIVE:</font><br><font color='#FFD700'>" + randomizedTasks.get(idx)[0] + "</font></html>");
            q.setFont(new Font("SansSerif", Font.ITALIC, 22));
            centerPanel.add(q, BorderLayout.NORTH);
            
            JTextPane codePane = new JTextPane();
            codePane.setBackground(new Color(10, 10, 10));
            codePane.setEditable(false);
            codePane.setFont(new Font("Monospaced", Font.PLAIN, 26));
            codePane.setBorder(new LineBorder(RETRO_GREEN, 1));
            applySyntaxHighlighting(codePane, "\n // NODE_ID: " + Integer.toHexString(randomizedTasks.get(idx).hashCode()).toUpperCase() + "\n\n " + randomizedTasks.get(idx)[1]);
            centerPanel.add(new JScrollPane(codePane), BorderLayout.CENTER);
            p.add(centerPanel, BorderLayout.CENTER);

            JPanel footer = new JPanel(new GridBagLayout());
            footer.setOpaque(false); footer.setBorder(new EmptyBorder(10, 0, 40, 0));
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(0, 10, 0, 10);
            
            JLabel prompt = new JLabel("CMD_INPUT>");
            prompt.setForeground(RETRO_GREEN); prompt.setFont(new Font("Monospaced", Font.BOLD, 18));
            
            JTextField field = new JTextField(20);
            field.setBackground(Color.BLACK); field.setForeground(RETRO_GREEN);
            field.setFont(new Font("Monospaced", Font.BOLD, 24));
            field.setBorder(new LineBorder(RETRO_GREEN, 1));
            field.setCaretColor(RETRO_GREEN);

            JButton exe = createRetroButton("EXE");
            JButton hintBtn = createRetroButton("HINT");
            hintBtn.setForeground(Color.YELLOW);
            hintBtn.setBorder(new LineBorder(Color.YELLOW, 1));

            gbc.gridx=0; footer.add(prompt, gbc); 
            gbc.gridx=1; footer.add(field, gbc); 
            gbc.gridx=2; footer.add(exe, gbc);
            gbc.gridx=3; footer.add(hintBtn, gbc);
            p.add(footer, BorderLayout.SOUTH);

            exe.addActionListener(e -> {
                if(field.getText().trim().equalsIgnoreCase(randomizedTasks.get(idx)[2])) {
                    showSuccessExplanation(idx);
                    if(idx == 7) cardLayout.show(mainContainer, "INTERRUPT");
                    else if(idx == 9) cardLayout.show(mainContainer, "WIN");
                    else cardLayout.show(mainContainer, "LEVEL" + (idx+1));
                } else {
                    hp--;
                    if(hp <= 0) cardLayout.show(mainContainer, "GAMEOVER");
                    else status.setText("INTEGRITY: " + "▮ ".repeat(hp) + " | OP: " + playerName + " | TASK: " + (idx+1) + "/10");
                }
            });

            hintBtn.addActionListener(e -> showHint(idx));
            mainContainer.add(p, "LEVEL" + i);
        }
    }

    private void applySyntaxHighlighting(JTextPane pane, String code) {
        StyledDocument doc = pane.getStyledDocument();
        Style def = StyleContext.getDefaultStyleContext().getStyle(StyleContext.DEFAULT_STYLE);
        Style key = pane.addStyle("key", def); StyleConstants.setForeground(key, new Color(255, 100, 150)); StyleConstants.setBold(key, true);
        Style com = pane.addStyle("com", def); StyleConstants.setForeground(com, new Color(100, 100, 100));
        Style norm = pane.addStyle("norm", def); StyleConstants.setForeground(norm, RETRO_GREEN);
        try {
            doc.remove(0, doc.getLength());
            String[] words = code.split("(?<=\\W)|(?=\\W)");
            boolean ic = false;
            for (String w : words) {
                if (w.equals("//")) ic = true;
                if (ic) { doc.insertString(doc.getLength(), w, com); if (w.equals("\n")) ic = false; }
                else if (w.matches("if|else|for|int|public|return|new|final|String|boolean")) doc.insertString(doc.getLength(), w, key);
                else doc.insertString(doc.getLength(), w, norm);
            }
        } catch (Exception e) {}
    }

    private JPanel createInputNamePanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(CRT_BLACK);
        JLabel l = new JLabel("IDENTIFY YOURSELF, OPERATOR");
        l.setFont(new Font("Monospaced", Font.BOLD, 35)); l.setForeground(RETRO_GREEN);
        
        JTextField f = new JTextField(15);
        f.setBackground(CRT_BLACK); f.setForeground(RETRO_GREEN); 
        f.setCaretColor(RETRO_GREEN); f.setFont(new Font("Monospaced", Font.BOLD, 40));
        f.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, RETRO_GREEN));
        f.setHorizontalAlignment(JTextField.CENTER);
        
        JButton s = createRetroButton("INITIALIZE_LINK");
        s.addActionListener(e -> {
            if (!f.getText().trim().isEmpty()) {
                playerName = f.getText().trim();
                f.setText(""); 
                refreshGameContent();
                cardLayout.show(mainContainer, "STORY1");
            }
        });
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy=0; gbc.insets=new Insets(0,0,50,0); p.add(l, gbc); 
        gbc.gridy=1; gbc.insets=new Insets(0,0,50,0); p.add(f, gbc); 
        gbc.gridy=2; p.add(s, gbc);
        return p;
    }

    private JPanel createMenuPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(CRT_BLACK);
        
        JLabel t = new JLabel("CLOSE CALL");
        t.setFont(new Font("Monospaced", Font.BOLD, 120)); 
        t.setForeground(HACKER_RED); 
        
        JButton start = createRetroButton("INITIALIZE_HACK");
        start.addActionListener(e -> cardLayout.show(mainContainer, "INPUT_NAME"));
        
        JButton howTo = createRetroButton("HOW_TO_PLAY");
        howTo.addActionListener(e -> showHowToPlay());
        
        JButton exit = createRetroButton("TERMINATE_SESSION");
        exit.addActionListener(e -> System.exit(0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy=0; p.add(t, gbc);
        gbc.gridy=1; gbc.insets=new Insets(50,0,10,0); p.add(start, gbc);
        gbc.gridy=2; gbc.insets=new Insets(5,0,10,0); p.add(howTo, gbc);
        gbc.gridy=3; p.add(exit, gbc);
        return p;
    }

    // แก้ไขใหม่: พื้นหลังสีขาว ตัวหนังสือดำ และไม่มี Scrollbar
    private JPanel createEmailPanel(String from, String subject, String body, String next) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE); 
        p.setBorder(new LineBorder(new Color(200, 200, 200), 1));

        JPanel header = new JPanel(new GridLayout(3, 1, 0, 5));
        header.setBackground(new Color(240, 240, 245));
        header.setBorder(new EmptyBorder(15, 25, 15, 25));
        
        JLabel fl = new JLabel("<html><font color='#555555'>FROM:</font> <font color='black'><b>" + from + "</b></font></html>");
        JLabel sl = new JLabel("<html><font color='#555555'>SUBJ:</font> <font color='#008800'><b>" + subject + "</b></font></html>");
        JLabel dl = new JLabel("<html><font color='#555555'>DATE:</font> <font color='#666666'>" + new java.util.Date().toString().substring(0, 16) + "</font></html>");
        
        fl.setFont(new Font("Monospaced", Font.PLAIN, 16));
        sl.setFont(new Font("Monospaced", Font.BOLD, 16));
        dl.setFont(new Font("Monospaced", Font.PLAIN, 14));

        header.add(fl); header.add(sl); header.add(dl);
        p.add(header, BorderLayout.NORTH);

        // Body Section - พื้นหลังขาว ตัวหนังสือดำ และไม่มี Scrollbar
        JLabel c = new JLabel("<html><div style='padding: 60px; color:#000000; font-family:Monospaced; font-size:20px; line-height:1.6;'>" + body + "</div></html>");
        c.setVerticalAlignment(SwingConstants.TOP);
        p.add(c, BorderLayout.CENTER); // เพิ่ม JLabel เข้าไปโดยตรง ไม่ใส่ JScrollPane

        JButton btn = createRetroButton("ACCEPT_ENCRYPTED_MESSAGE");
        btn.addActionListener(e -> cardLayout.show(mainContainer, next));
        JPanel bp = new JPanel(); 
        bp.setBackground(Color.WHITE); 
        bp.setBorder(new EmptyBorder(20,0,40,0)); 
        bp.add(btn);
        p.add(bp, BorderLayout.SOUTH);
        
        return p;
    }

    private JPanel createStoryPanel(String text, String next, String btnTxt) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(CRT_BLACK);
        JLabel lbl = new JLabel("<html><div style='text-align: center; width: 800px; font-family: Monospaced; color: white; line-height: 1.5;'>" + text + "</div></html>");
        lbl.setFont(new Font("Monospaced", Font.PLAIN, 22)); 
        JButton b = createRetroButton(btnTxt);
        b.addActionListener(e -> cardLayout.show(mainContainer, next.equals("STORY2") ? "EMAIL1" : next));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy=0; gbc.insets = new Insets(0, 0, 60, 0); p.add(lbl, gbc); 
        gbc.gridy=1; p.add(b, gbc);
        return p;
    }

    private JButton createRetroButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Monospaced", Font.BOLD, 16));
        b.setBackground(new Color(25, 25, 30)); b.setForeground(RETRO_GREEN);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(new LineBorder(RETRO_GREEN, 1), new EmptyBorder(12, 30, 12, 30)));
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(RETRO_GREEN); b.setForeground(CRT_BLACK); }
            public void mouseExited(MouseEvent e) { b.setBackground(new Color(25, 25, 30)); b.setForeground(RETRO_GREEN); }
        });
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CyberBreakerGame().setVisible(true));
    }
}