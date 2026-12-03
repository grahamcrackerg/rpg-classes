import javax.swing.*;
import javax.swing.text.AbstractDocument;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CharacterCreator extends JFrame {
    private DefaultListModel<String> listModel;
    private CardLayout cl;
    private String charname;
    private String charclass;
    private int charhp;
    private int chardef;
    private int charstren;
    private int charint;
    private JPanel mainPanel;
    private JLabel infolabel;
    private JTextField nameField, hpfield, defensefield, strengthfield, intelfield;
    private JComboBox<String> classBox;
    private JLabel total;
    public CharacterCreator() {

        setTitle("Character Creator");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel start = createstart();
        JPanel cc1 = createcc1();
        JPanel cc2 = createcc2();
        JPanel clist = createclist();

        cl = new CardLayout();
        mainPanel = new JPanel(cl);

        mainPanel.add(start,"Start");
        mainPanel.add(cc1,"Character Creator 1");
        mainPanel.add(cc2,"Character Creator 2");
        mainPanel.add(clist,"Character List");
        resetForm();

        add(mainPanel);
        setVisible(true);

    }
    private JPanel createstart() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel label = new JLabel("RPG");
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setFont(label.getFont().deriveFont(20f));
        JLabel subLabel = new JLabel("Made by Graham");
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton createButton = new JButton("Create Character");
        createButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        createButton.setMaximumSize(new Dimension(150, 30));
        createButton.addActionListener(e -> {
            cl.show(mainPanel, "Character Creator 1");
            subLabel.setText("Made by Graham");
        });

        JButton listButton = new JButton("Characters");
        listButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        listButton.setMaximumSize(new Dimension(150, 30));
        listButton.addActionListener(e -> {
            showCharacterList();
            subLabel.setText("Made by Graham");
        });

        JButton loadButton = new JButton("Load Save File");
        loadButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loadButton.setMaximumSize(new Dimension(150, 30));
        loadButton.addActionListener(e -> {
            main.load();
            subLabel.setText("Loaded!");
        });

        JButton saveButton = new JButton("Save Data");
        saveButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        saveButton.setMaximumSize(new Dimension(150, 30));
        saveButton.addActionListener(e -> {
            main.save("save.json");
            subLabel.setText("Saved!");
        });

        panel.add(Box.createVerticalStrut(15));
        panel.add(label);
        panel.add(subLabel);
        panel.add(Box.createVerticalStrut(60));
        panel.add(createButton);
        panel.add(Box.createVerticalStrut(5));
        panel.add(listButton);
        panel.add(Box.createVerticalStrut(5));
        if (Files.exists(Path.of("save.json"))) {
            panel.add(loadButton);
            panel.add(Box.createVerticalStrut(5));
        }
        panel.add(saveButton);
        return panel;
    }
    private JPanel createcc1() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Character Name:");
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = new JTextField(15);
        nameField.setAlignmentX(Component.CENTER_ALIGNMENT);
        nameField.setMaximumSize(new Dimension(400, 30));

        JLabel classLabel = new JLabel("Character Class:");
        classLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        String[] classes = {
                "Rogue",
                "Battlemage",
                "Necromancer",
                "Gunslinger",
                "Chef"
        };

        classBox = new JComboBox<>(classes);
        classBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        classBox.setMaximumSize(new Dimension(400, 30));

        JButton contButton = new JButton("Continue");
        contButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                contButton.setText("Continue");
            }
        });
        contButton.addActionListener(e -> {
            if (nameField.getText().isBlank()) {
                contButton.setText("Do not leave name blank");
                return;
            }
            charname = nameField.getText();
            charclass = (String) classBox.getSelectedItem();
            infolabel.setText("Name: " + charname + "    Class: " + charclass);
            cl.show(mainPanel, "Character Creator 2");
        });
        JButton backButton = new JButton("Back");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        backButton.addActionListener(e -> {
            resetForm();
            cl.show(mainPanel, "Start");
        });

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(classLabel);
        panel.add(classBox);
        panel.add(new JLabel(" "));
        panel.add(contButton);
        panel.add(backButton);

        return panel;
    }
    private JPanel createcc2() {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        infolabel = new JLabel();
        infolabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel hplabel = new JLabel("HP:");
        hplabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        hpfield = new JTextField(15);
        hpfield.setMaximumSize(new Dimension(400, 30));
        hpfield.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel defenselabel = new JLabel("Defense:");
        defenselabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        defensefield = new JTextField(15);
        defensefield.setMaximumSize(new Dimension(400, 30));
        defensefield.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel strengthlabel = new JLabel("Strength:");
        strengthlabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        strengthfield = new JTextField(15);
        strengthfield.setMaximumSize(new Dimension(400, 30));
        strengthfield.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel intellabel = new JLabel("Intel:");
        intellabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        intelfield = new JTextField(15);
        intelfield.setMaximumSize(new Dimension(400, 30));
        intelfield.setAlignmentX(Component.CENTER_ALIGNMENT);

        ((AbstractDocument) hpfield.getDocument())
                .setDocumentFilter(new NumericFilter());
        ((AbstractDocument) defensefield.getDocument())
                .setDocumentFilter(new NumericFilter());
        ((AbstractDocument) strengthfield.getDocument())
                .setDocumentFilter(new NumericFilter());
        ((AbstractDocument) intelfield.getDocument())
                .setDocumentFilter(new NumericFilter());
        total = new JLabel("Total stats must be 20 or less");
        total.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton createButton = new JButton("Create");
        createButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        createButton.addActionListener(e -> {
            try {
                charhp = Integer.parseInt(hpfield.getText());
                chardef = Integer.parseInt(defensefield.getText());
                charstren = Integer.parseInt(strengthfield.getText());
                charint = Integer.parseInt(intelfield.getText());
            } catch (NumberFormatException e2) {
                total.setText("Must fill out all fields");
                return;
            }

            if (charhp < 1) {
                total.setText("HP must be 1 or higher");
                return;
            }
            if (chardef < 1) {
                total.setText("Defense must be 1 or higher");
                return;
            }
            if (charstren < 1) {
                total.setText("Strength must be 1 or higher");
                return;
            }
            if (charint < 1) {
                total.setText("Intel must be 1 or higher");
                return;
            }
            if (charhp + chardef + charint + charstren > 20) {
                total.setText("Total stats must be 20 or less (Current: " + (charhp + chardef + charint + charstren) + ")");
                return;
            }
            if (charclass.equals("Rogue")) {
                main.addCharacter(new Rogue(charname,charhp,chardef,charstren,charint));
            }
            if (charclass.equals("Battlemage")) {
                main.addCharacter(new Battlemage(charname,charhp,chardef,charstren,charint));
            }
            if (charclass.equals("Necromancer")) {
                main.addCharacter(new Necromancer(charname,charhp,chardef,charstren,charint));
            }
            if (charclass.equals("Gunslinger")) {
                main.addCharacter(new Gunslinger(charname,charhp,chardef,charstren,charint));
            }
            if (charclass.equals("Chef")) {
                main.addCharacter(new Chef(charname,charhp,chardef,charstren,charint));
            }
            resetForm();
            showCharacterList();
        });
        JButton backButton = new JButton("Back");
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        backButton.addActionListener(e -> {
            cl.show(mainPanel, "Character Creator 1");
        });
        panel.add(infolabel);
        panel.add(hplabel);
        panel.add(hpfield);
        panel.add(defenselabel);
        panel.add(defensefield);
        panel.add(strengthlabel);
        panel.add(strengthfield);
        panel.add(intellabel);
        panel.add(intelfield);
        panel.add(total);
        panel.add(createButton);
        panel.add(backButton);
        return panel;
    }
    private JPanel createclist() {
        JPanel panel = new JPanel(new BorderLayout());
        listModel = new DefaultListModel<>();
        panel.add(new JScrollPane(new JList<>(listModel)), BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> cl.show(mainPanel, "Start"));
        panel.add(backButton, BorderLayout.SOUTH);
        return panel;
    }

    private void showCharacterList() {
        listModel.clear();
        for (Combatant c : main.combatants) {
            listModel.addElement(c.toString());   // quick version; see note below
        }
        cl.show(mainPanel, "Character List");
    }
    private void resetForm() {
        nameField.setText("");
        classBox.setSelectedIndex(0);
        hpfield.setText("0");
        defensefield.setText("0");
        strengthfield.setText("0");
        intelfield.setText("0");
        total.setText("Total stats must be 20 or less");
        infolabel.setText("");
    }
}