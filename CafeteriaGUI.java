import javax.swing.*;
import java.io.*;
import java.time.LocalDate;

public class CafeteriaGUI {
    static final String UF = "users.txt", MF = "meals.txt";

    public static void main(String[] args) {
        JFrame f = new JFrame("Cafeteria System");
        JButton reg = new JButton("Register"), scan = new JButton("Scan");
        reg.setBounds(50,50,120,40); scan.setBounds(200,50,120,40);
        f.add(reg); f.add(scan);
        f.setSize(400,180); f.setLayout(null); f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        reg.addActionListener(e -> register());
        scan.addActionListener(e -> scan());
    }

    static void register() {
        try {
            String id = JOptionPane.showInputDialog("Enter ID:");
            String name = JOptionPane.showInputDialog("Enter Name:");
            if (exists(id)) throw new Exception("User already registered!");

            try (FileWriter fw = new FileWriter(UF, true)) {
                fw.write(id + "," + name + "\n");
            }
            JOptionPane.showMessageDialog(null, "✅ Registered!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ " + e.getMessage());
        }
    }

    static void scan() {
        try {
            String[] meals = {"breakfast","lunch","dinner"};
            String meal = (String) JOptionPane.showInputDialog(null,"Select Meal:",
                    "Meal",JOptionPane.QUESTION_MESSAGE,null,meals,meals[0]);

            String id = JOptionPane.showInputDialog("Enter ID:");

            if (!exists(id)) throw new Exception("User not registered!");
            if (eaten(id, meal)) throw new Exception("Already had " + meal + " today!");

            try (FileWriter fw = new FileWriter(MF, true)) {
                fw.write(id + "," + meal + "," + LocalDate.now() + "\n");
            }
            JOptionPane.showMessageDialog(null, "🍽️ Meal granted!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ " + e.getMessage());
        }
    }

    static boolean exists(String id) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(UF))) {
            String l;
            while ((l = br.readLine()) != null)
                if (l.split(",")[0].equals(id)) return true;
        } catch (FileNotFoundException e) { return false; }
        return false;
    }

    static boolean eaten(String id, String meal) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(MF))) {
            String l, d = LocalDate.now().toString();
            while ((l = br.readLine()) != null) {
                String[] p = l.split(",");
                if (p[0].equals(id) && p[1].equals(meal) && p[2].equals(d)) return true;
            }
        } catch (FileNotFoundException e) { return false; }
        return false;
    }
}