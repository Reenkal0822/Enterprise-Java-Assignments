/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que2;

/**
 *
 * @author root
 */
import javax.swing.*;

public class AddressBookGUI extends JFrame {

    JTextField txtName, txtHomeAddr, txtHomePhone, txtBizAddr,
               txtBizPhone, txtFax, txtMobile, txtPager;
    JTextArea displayArea;

    AddressBook book = new AddressBook();

    public AddressBookGUI() {

        setTitle("Address Book");
        setSize(500, 600);
        setLayout(null);

        int y = 20;

        // Helper method not allowed here, so repeated code
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, y, 120, 25);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, y, 280, 25);
        add(txtName);

        y += 35;
        JLabel lblHomeAddr = new JLabel("Home Address:");
        lblHomeAddr.setBounds(20, y, 120, 25);
        add(lblHomeAddr);
        txtHomeAddr = new JTextField();
        txtHomeAddr.setBounds(160, y, 280, 25);
        add(txtHomeAddr);

        y += 35;
        JLabel lblHomePhone = new JLabel("Home Phone:");
        lblHomePhone.setBounds(20, y, 120, 25);
        add(lblHomePhone);
        txtHomePhone = new JTextField();
        txtHomePhone.setBounds(160, y, 280, 25);
        add(txtHomePhone);

        y += 35;
        JLabel lblBizAddr = new JLabel("Business Address:");
        lblBizAddr.setBounds(20, y, 120, 25);
        add(lblBizAddr);
        txtBizAddr = new JTextField();
        txtBizAddr.setBounds(160, y, 280, 25);
        add(txtBizAddr);

        y += 35;
        JLabel lblBizPhone = new JLabel("Business Phone:");
        lblBizPhone.setBounds(20, y, 120, 25);
        add(lblBizPhone);
        txtBizPhone = new JTextField();
        txtBizPhone.setBounds(160, y, 280, 25);
        add(txtBizPhone);

        y += 35;
        JLabel lblFax = new JLabel("Fax:");
        lblFax.setBounds(20, y, 120, 25);
        add(lblFax);
        txtFax = new JTextField();
        txtFax.setBounds(160, y, 280, 25);
        add(txtFax);

        y += 35;
        JLabel lblMobile = new JLabel("Mobile:");
        lblMobile.setBounds(20, y, 120, 25);
        add(lblMobile);
        txtMobile = new JTextField();
        txtMobile.setBounds(160, y, 280, 25);
        add(txtMobile);

        y += 35;
        JLabel lblPager = new JLabel("Pager:");
        lblPager.setBounds(20, y, 120, 25);
        add(lblPager);
        txtPager = new JTextField();
        txtPager.setBounds(160, y, 280, 25);
        add(txtPager);

        // Buttons
        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(50, y + 40, 100, 30);
        add(btnAdd);

        JButton btnFind = new JButton("Find");
        btnFind.setBounds(180, y + 40, 100, 30);
        add(btnFind);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(310, y + 40, 100, 30);
        add(btnDelete);

        // Display area
        displayArea = new JTextArea();
        JScrollPane sp = new JScrollPane(displayArea);
        sp.setBounds(20, y + 90, 440, 180);
        add(sp);

        // Add Action
        btnAdd.addActionListener(e -> {
            Address a = new Address(
                    txtName.getText(),
                    txtHomeAddr.getText(),
                    txtHomePhone.getText(),
                    txtBizAddr.getText(),
                    txtBizPhone.getText(),
                    txtFax.getText(),
                    txtMobile.getText(),
                    txtPager.getText()
            );
            book.add(a);
            displayArea.append("Record Added Successfully\n");
        });

        // Find Action
        btnFind.addActionListener(e -> {
            Address a = book.findByName(txtName.getText());
            displayArea.setText("");
            if (a != null) {
                displayArea.append(a.toDisplayString());
            } else {
                displayArea.append("Record Not Found\n");
            }
        });

        // Delete Action
        btnDelete.addActionListener(e -> {
            book.deleteByName(txtName.getText());
            displayArea.setText("Record Deleted (if existed)\n");
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new AddressBookGUI();
    }
}
