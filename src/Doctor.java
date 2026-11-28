import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Doctor extends JFrame implements ActionListener {
    private static ArrayList<String[]> doctors = new ArrayList<>();
    private static ArrayList<String[]> patientsUnderDoctor = new ArrayList<>();

    private JTextField id;
    private JTextField name;
    private JTextField expertise;
    private JTextField qualifications;

    private JButton search;
    private JButton save;
    private JButton delete;
    private JButton showAll;


    private JTextArea displayArea;
    private JScrollPane scrollPane;

    public Doctor() {
        setTitle("Doctor");
        setSize(400,400);

        setLayout(new BorderLayout(10, 10));
        ((JComponent) getContentPane()).setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));

        JPanel gridPanel = new JPanel(new GridLayout(6, 2, 5, 10));


        gridPanel.add(new JLabel("ID:"));
        id = new JTextField(15);
        gridPanel.add(id);

        gridPanel.add(new JLabel("Name:"));
        name = new JTextField(15);
        gridPanel.add(name);

        gridPanel.add(new JLabel("Expertise:"));
        expertise = new JTextField(15);
        gridPanel.add(expertise);

        gridPanel.add(new JLabel("Qualifications:"));
        qualifications = new JTextField(15);
        gridPanel.add(qualifications);

        save = new JButton("Add");
        save.addActionListener(this);
        gridPanel.add(save);

        delete = new JButton("Delete");
        delete.addActionListener(this);
        gridPanel.add(delete);

        search = new JButton("Search");
        search.addActionListener(this);
        gridPanel.add(search);

        showAll = new JButton("Show All");
        showAll.addActionListener(this);
        gridPanel.add(showAll);



        inputPanel.add(gridPanel);
        add(inputPanel, BorderLayout.WEST);

        displayArea = new JTextArea(10, 40);
        displayArea.setText("Fill all the fields to add doctor.\nFill only ID to Search and Delete.");

        displayArea.setEditable(false);

        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        displayArea.setMargin(new Insets(10, 10, 10, 10));


        scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Submitted Details"));


        add(scrollPane, BorderLayout.CENTER);


        pack();
        setLocationRelativeTo(null);
        setVisible(true);


    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == search) {
            String doctorId = id.getText();
            if (doctorId.isEmpty()) {
                displayArea.setText("Enter a doctor ID to search.");
                return;
            }
            int index = findDoctor(doctorId);
            if (index == -1) {
                displayArea.setText("Doctor not found.");
            } else {
                displayDoctor(doctors.get(index));
            }
        }
        if (e.getSource() == showAll) {
            showAllDoctors();
        }
        if (e.getSource() == save) {
            String[] doctor = {id.getText(), name.getText(), expertise.getText(), qualifications.getText(), " "};
            for(String s : doctor){
                if(s.isEmpty()){
                    displayArea.setText("Fill all the fields to add doctor.");
                }
            }
            if(findDoctor(doctor[0]) != -1){
                displayArea.setText("A Doctor with this ID already exists.");
                return;
            }
            doctors.add(doctor);
            displayDoctor(doctor);
            displayArea.append("\nDoctor added successfully.");
        }
        if (e.getSource() == delete) {
            String doctorId = id.getText();
            if (doctorId.isEmpty()) {
                displayArea.setText("Enter a doctor ID to delete.");
                return;
            }
            int index = findDoctor(doctorId);
            if (index == -1) {
                displayArea.setText("Doctor not found.");
            } else {
                doctors.remove(index);
                for (int i = patientsUnderDoctor.size() - 1; i >= 0; i--) {
                    if (patientsUnderDoctor.get(i)[0].equals(doctorId)) {
                        patientsUnderDoctor.remove(i);
                    }
                }
                displayArea.setText("Doctor deleted successfully.");
            }
        }
    }

    public static boolean exists(String doctorId) {
        return findDoctor(doctorId) != -1;
    }

    public static boolean assignPatient(String doctorId, String patientId) {
        for (String[] assignment : patientsUnderDoctor) {
            if (assignment[0].equals(doctorId) && assignment[1].equals(patientId)) {
                return false;
            }
        }
        if (!exists(doctorId) || !Patient.exists(patientId)) {
            return false;
        }
        patientsUnderDoctor.add(new String[]{doctorId, patientId});
        return true;
    }

    public static int patientCount(String doctorId) {
        int count = 0;
        for (String[] assignment : patientsUnderDoctor) {
            if (assignment[0].equals(doctorId)) {
                count++;
            }
        }
        return count;
    }

    public static boolean assignToWard(String doctorId, String wardId) {
        int index = findDoctor(doctorId);
        if (index == -1 || !Ward.exists(wardId)) {
            return false;
        }
        doctors.get(index)[4] = wardId;
        return true;
    }

    public static int countInWard(String wardId) {
        int count = 0;
        for (String[] doctor : doctors) {
            if (doctor[4].equals(wardId)) {
                count++;
            }
        }
        return count;
    }

    public static void removePatientAssignments(String patientId) {
        for (int i = patientsUnderDoctor.size() - 1; i >= 0; i--) {
            if (patientsUnderDoctor.get(i)[1].equals(patientId)) {
                patientsUnderDoctor.remove(i);
            }
        }
    }

    public static void clearWardAssignment(String wardId) {
        for (String[] doctor : doctors) {
            if (doctor[4].equals(wardId)) {
                doctor[4] = "";
            }
        }
    }

    private static int findDoctor(String doctorId) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i)[0].equals(doctorId)) {
                return i;
            }
        }
        return -1;
    }

    private void displayDoctor(String[] doctor) {
        displayArea.setText(String.format("ID : %s\nName : %s\nExpertise : %s\nQualifications : %s\nWard ID : %s\nPatients : %d",
                doctor[0], doctor[1], doctor[2], doctor[3], doctor[4], patientCount(doctor[0])));
    }

    private void showAllDoctors() {
        if (doctors.isEmpty()) {
            displayArea.setText("No doctors to display.");
            return;
        }

        StringBuilder text = new StringBuilder();
        for (String[] doctor : doctors) {
            text.append(String.format("ID : %s\nName : %s\nExpertise : %s\nQualifications : %s\nWard ID : %s\nPatients : %d\n\n",
                    doctor[0], doctor[1], doctor[2], doctor[3], doctor[4], patientCount(doctor[0])));
        }
        displayArea.setText(text.toString());
    }

}
