import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Assignment extends JFrame implements ActionListener {
    private JTextField firstId;
    private JTextField secondId;
    private JTextArea displayArea;

    private JButton doctorPatient;
    private JButton patientWard;
    private JButton doctorWard;
    private JButton nurseWard;

    public Assignment() {
        setTitle("Assign");
        setLayout(new BorderLayout(10, 10));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel();

        JPanel gridPanel = new JPanel(new GridLayout(4, 2, 5, 10));

        gridPanel.add(new JLabel("First ID:"));
        firstId = new JTextField(15);
        gridPanel.add(firstId);

        gridPanel.add(new JLabel("Second ID:"));
        secondId = new JTextField(15);
        gridPanel.add(secondId);

        doctorPatient = new JButton("Doctor-Patient");
        doctorPatient.addActionListener(this);
        gridPanel.add(doctorPatient);

        patientWard = new JButton("Patient-Ward");
        patientWard.addActionListener(this);
        gridPanel.add(patientWard);

        doctorWard = new JButton("Doctor-Ward");
        doctorWard.addActionListener(this);
        gridPanel.add(doctorWard);

        nurseWard = new JButton("Nurse-Ward");
        nurseWard.addActionListener(this);
        gridPanel.add(nurseWard);

        inputPanel.add(gridPanel);
        add(inputPanel, BorderLayout.WEST);

        displayArea = new JTextArea(8, 35);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        displayArea.setMargin(new Insets(10, 10, 10, 10));
        displayArea.setText("Enter the IDs in the order shown on each button:\n" +
                "Doctor-Patient: Doctor ID, then Patient ID\n" +
                "Patient-Ward: Patient ID, then Ward ID\n" +
                "Doctor-Ward: Doctor ID, then Ward ID\n" +
                "Nurse-Ward: Nurse ID, then Ward ID");
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Assignment Status"));
        add(scrollPane, BorderLayout.EAST);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String first = firstId.getText();
        String second = secondId.getText();
        if (first.isEmpty() || second.isEmpty()) {
            displayArea.setText("Enter both IDs to make an assignment.");
            return;
        }

        if (e.getSource() == doctorPatient) {
            if (!Doctor.exists(first)) {
                displayArea.setText("Doctor not found.");
            }
            else if (!Patient.exists(second)) {
                displayArea.setText("Patient not found.");
            }
            else if (!Doctor.assignPatient(first, second)) {
                displayArea.setText("This doctor is already assigned to this patient.");
            } else {
                displayArea.setText("Doctor " + first + " now has " + Doctor.patientCount(first)
                        + " patient(s).");
            }
        }
        else if (e.getSource() == patientWard) {
            if (!Patient.exists(first)) {
                displayArea.setText("Patient not found.");
            }
            else if (!Ward.exists(second)) {
                displayArea.setText("Ward not found.");
            }
            else if (!Patient.assignToWard(first, second)) {
                displayArea.setText("Could not assign patient to ward.");
            }
            else {
                displayArea.setText("Patient assigned to ward " + second + ".\n"
                        + "Patients: " + Patient.countInWard(second) + "\n"
                        + "Doctors: " + Doctor.countInWard(second) + "\n"
                        + "Nurses: " + Nurse.countInWard(second));
            }
        }
        else if (e.getSource() == doctorWard) {
            if (!Doctor.exists(first)) {
                displayArea.setText("Doctor not found.");
            }
            else if (!Ward.exists(second)) {
                displayArea.setText("Ward not found.");
            }
            else if (!Doctor.assignToWard(first, second)) {
                displayArea.setText("This doctor is already assigned to this ward.");
            } else {
                displayArea.setText("Doctor assigned to ward " + second + ".\n"
                        + "Patients: " + Patient.countInWard(second) + "\n"
                        + "Doctors: " + Doctor.countInWard(second) + "\n"
                        + "Nurses: " + Nurse.countInWard(second));
            }
        }
        else if (e.getSource() == nurseWard) {
            if (!Nurse.exists(first)) {
                displayArea.setText("Nurse not found.");
            }
            else if (!Ward.exists(second)) {
                displayArea.setText("Ward not found.");
            }
            else if (!Nurse.assignToWard(first, second)) {
                displayArea.setText("Could not assign nurse to ward.");
            }
            else {
                displayArea.setText("Nurse assigned to ward " + second + ".\n"
                        + "Patients: " + Patient.countInWard(second) + "\n"
                        + "Doctors: " + Doctor.countInWard(second) + "\n"
                        + "Nurses: " + Nurse.countInWard(second));
            }
        }
    }


}
