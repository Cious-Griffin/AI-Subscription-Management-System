/**
 * Write a description of class SubscriptionGUI here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.io.*;

public class SubscriptionGUI extends JFrame implements ActionListener {

    ArrayList<AIModel> subscriptions = new ArrayList<>();

    JTextField modelNameBox = new JTextField(20);
    JTextField monthlyPriceBox = new JTextField(10);
    JTextField billionParamsBox = new JTextField(12);
    JTextField ctxWindowBox = new JTextField(15);
    JTextField slotsOrTokensBox = new JTextField(10);

    JTextField planIndexBox = new JTextField(5);
    JTextField userPromptBox = new JTextField(20);
    JTextField tokenLengthBox = new JTextField(8);
    JTextField teamMemberBox = new JTextField(15);

    JTextArea outputArea = new JTextArea();

    JButton btnNewPersonal = new JButton("Add Personal Plan");
    JButton btnNewPro = new JButton("Add Pro Plan");
    JButton btnShowAll = new JButton("View Plans");
    JButton btnRunPrompt = new JButton("Use Prompt");
    JButton btnBuyTokens = new JButton("Buy Tokens");
    JButton btnJoinTeam = new JButton("Add Team Member");
    JButton btnLeaveTeam = new JButton("Remove Team Member");
    JButton btnWriteFile = new JButton("Save File");
    JButton btnReadFile = new JButton("Load File");

    public SubscriptionGUI() {
        setTitle("AI Subscription Manager");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        formPanel.add(makeSectionLabel("Model Details"));
        formPanel.add(makeRow("Model Name", modelNameBox));
        formPanel.add(makeRow("Price", monthlyPriceBox));
        formPanel.add(makeRow("Parameter Count", billionParamsBox));
        formPanel.add(makeRow("Context Window (int)", ctxWindowBox));
        formPanel.add(makeRow("Tokens / Team Slots", slotsOrTokensBox));

        formPanel.add(Box.createVerticalStrut(10));

        formPanel.add(makeSectionLabel("Actions"));
        formPanel.add(makeRow("Plan Index", planIndexBox));
        formPanel.add(makeRow("Prompt Text", userPromptBox));
        formPanel.add(makeRow("Output Tokens", tokenLengthBox));
        formPanel.add(makeRow("Member Name", teamMemberBox));

        add(formPanel, BorderLayout.NORTH);

        outputArea.setEditable(false);
        JScrollPane scroller = new JScrollPane(outputArea);
        add(scroller, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new GridLayout(0, 3, 10, 10));

        JButton[] buttons = {
            btnNewPersonal, btnNewPro, btnShowAll,
            btnRunPrompt, btnBuyTokens, btnJoinTeam,
            btnLeaveTeam, btnWriteFile, btnReadFile
        };

        for (JButton b : buttons) {
            b.addActionListener(this);
            controlPanel.add(b);
        }

        add(controlPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JLabel makeSectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        return label;
    }

    private JPanel makeRow(String labelText, JTextField field) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel label = new JLabel(labelText + ": ");
        label.setPreferredSize(new Dimension(160, 25));
        row.add(label);
        row.add(field);
        return row;
    }

    // fetches and validates the plan index from the text field
    // initializes to -1, returns -1 if there is any error
    public int fetchIndex() {
        int position = -1;
        try {
            position = Integer.parseInt(planIndexBox.getText().trim());
            if (position < 0 || position >= subscriptions.size()) {
                JOptionPane.showMessageDialog(this, "That index doesn't exist. Try again.", "Error", JOptionPane.ERROR_MESSAGE);
                return -1;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Index must be a whole number.", "Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        return position;
    }

    // uses instanceof to identify what plan type is at a given position
    public void identifyPlan(int position) {
        AIModel chosen = subscriptions.get(position);
        if (chosen instanceof PersonalPlan) {
            outputArea.append("Plan [" + position + "] -> Personal Plan\n");
        } else if (chosen instanceof ProPlan) {
            outputArea.append("Plan [" + position + "] -> Pro Plan\n");
        } else {
            outputArea.append("Plan type not recognised\n");
        }
    }


    @Override
    public void actionPerformed(ActionEvent ev) {

        if (ev.getSource() == btnNewPersonal) {
            try {
                String nm = modelNameBox.getText().trim();
                double pr = Double.parseDouble(monthlyPriceBox.getText().trim());
                int bp = Integer.parseInt(billionParamsBox.getText().trim());
                int cw = Integer.parseInt(ctxWindowBox.getText().trim());
                int tokens = Integer.parseInt(slotsOrTokensBox.getText().trim());

                if (nm.equals("")) {
                    JOptionPane.showMessageDialog(this, "Model name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                PersonalPlan newPlan = new PersonalPlan(nm, pr, bp, cw, tokens);
                subscriptions.add(newPlan);
                outputArea.append("Personal Plan saved at index " + (subscriptions.size() - 1) + "\n");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Price, Params, Context Window and Tokens must be numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if (ev.getSource() == btnNewPro) {
            try {
                String nm = modelNameBox.getText().trim();
                double pr = Double.parseDouble(monthlyPriceBox.getText().trim());
                int bp = Integer.parseInt(billionParamsBox.getText().trim());
                int cw = Integer.parseInt(ctxWindowBox.getText().trim());
                int seats = Integer.parseInt(slotsOrTokensBox.getText().trim());

                if (nm.equals("")) {
                    JOptionPane.showMessageDialog(this, "Model name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ProPlan newPro = new ProPlan(nm, pr, bp, cw, seats);
                subscriptions.add(newPro);
                outputArea.append("Pro Plan saved at index " + (subscriptions.size() - 1) + "\n");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Price, Params, Context Window and Slots must be numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        else if (ev.getSource() == btnShowAll) {
            if (subscriptions.size() == 0) {
                outputArea.append("Nothing to show yet.\n");
                return;
            }
            outputArea.append("======= Subscription List =======\n");
            for (int i = 0; i < subscriptions.size(); i++) {
                outputArea.append("[" + i + "] " + subscriptions.get(i).display() + "\n\n");
            }
        }

        else if (ev.getSource() == btnRunPrompt) {
            int pos = fetchIndex();
            if (pos != -1) {
                AIModel chosen = subscriptions.get(pos);
                String txt = userPromptBox.getText().trim();

                if (chosen instanceof PersonalPlan) {
                    PersonalPlan pp = (PersonalPlan) chosen;
                    try {
                        int tLen = Integer.parseInt(tokenLengthBox.getText().trim());
                        outputArea.append(pp.enterPrompt(txt, tLen) + "\n");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Output token length must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else if (chosen instanceof ProPlan) {
                    ProPlan pp = (ProPlan) chosen;
                    try {
                        int tLen = Integer.parseInt(tokenLengthBox.getText().trim());
                        outputArea.append(pp.enterPrompt(txt, tLen) + "\n");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Output token length must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }

        else if (ev.getSource() == btnBuyTokens) {
            int pos = fetchIndex();
            if (pos != -1) {
                AIModel chosen = subscriptions.get(pos);
                if (chosen instanceof PersonalPlan) {
                    PersonalPlan pp = (PersonalPlan) chosen;
                    try {
                        int extra = Integer.parseInt(userPromptBox.getText().trim());
                        outputArea.append(pp.purchase(extra) + "\n");
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Enter the number of tokens to buy in the Prompt Text box.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Only Personal Plans support token purchase.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        else if (ev.getSource() == btnJoinTeam) {
            int pos = fetchIndex();
            if (pos != -1) {
                AIModel chosen = subscriptions.get(pos);
                if (chosen instanceof ProPlan) {
                    ProPlan pp = (ProPlan) chosen;
                    String person = teamMemberBox.getText().trim();
                    if (person.equals("")) {
                        JOptionPane.showMessageDialog(this, "Type a name in the Member Name box.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    outputArea.append(pp.addTeamMember(person) + "\n");
                } else {
                    JOptionPane.showMessageDialog(this, "Only Pro Plans support team members.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        else if (ev.getSource() == btnLeaveTeam) {
            int pos = fetchIndex();
            if (pos != -1) {
                AIModel chosen = subscriptions.get(pos);
                if (chosen instanceof ProPlan) {
                    ProPlan pp = (ProPlan) chosen;
                    String person = teamMemberBox.getText().trim();
                    if (person.equals("")) {
                        JOptionPane.showMessageDialog(this, "Type a name in the Member Name box.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    outputArea.append(pp.removeTeamMember(person) + "\n");
                } else {
                    JOptionPane.showMessageDialog(this, "Only Pro Plans have team members to remove.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        // save all plans to a text file
        else if (ev.getSource() == btnWriteFile) {
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter("plans.txt"));
                for (int i = 0; i < subscriptions.size(); i++) {
                    writer.write("[" + i + "] " + subscriptions.get(i).display());
                    writer.newLine();
                    writer.newLine();
                }
                writer.close();
                JOptionPane.showMessageDialog(this, "Saved to plans.txt", "Done", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Could not write file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // load from file and show in popup
        else if (ev.getSource() == btnReadFile) {
            try {
                BufferedReader reader = new BufferedReader(new FileReader("plans.txt"));
                String allText = "";
                String line;
                while ((line = reader.readLine()) != null) {
                    allText = allText + line + "\n";
                }
                reader.close();

                JFrame popup = new JFrame("File Contents");
                popup.setSize(420, 380);
                JTextArea fileView = new JTextArea(allText);
                fileView.setEditable(false);
                popup.add(new JScrollPane(fileView));
                popup.setVisible(true);

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "No file found! Save first.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        new SubscriptionGUI();
    }
}
