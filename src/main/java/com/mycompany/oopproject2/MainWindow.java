
package com.mycompany.oopproject2;



import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import java.awt.FlowLayout;
import javax.swing.JScrollPane;

public class MainWindow extends JFrame {// bywrth el (set Title , setSize , add , setVisible)

    private Library lib = new Library();//lib ..... hwa el-raf 
    private JTextArea booksArea = new JTextArea(8, 30);

    public MainWindow() {
        setTitle("Library System");//2sm elwindow 
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());//tarteb el2dwat gnb b3d 
        booksArea.setEditable(false);//to read only not to edit on it 

        JComboBox<String> typeBox = new JComboBox<>(new String[] {"Book", "Magazine"});
        JTextField titleField = new JTextField(15);
        JTextField authorField = new JTextField(15);
        JTextField daysField = new JTextField(5);
        JButton addButton = new JButton("Add");
        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");
        JLabel statusLabel = new JLabel("");
        JButton searchButton = new JButton("Search");
        JButton removeButton = new JButton("Remove");

        addButton.addActionListener(e -> {
            if (titleField.getText().trim().isEmpty()) {//lw mktbna4 7aga fe eltitle ytl3 lya enter title m4 ydef 7aga fadya 
               statusLabel.setText("Enter a title");
               return;
            }
            LibraryItem newItem;
            if (typeBox.getSelectedItem().equals("Book")) {
                newItem = new Book(titleField.getText(), authorField.getText());
            } else {
                newItem = new Magazine(titleField.getText());
            }
            lib.addItem(newItem);
            refreshList();
            titleField.setText("");
            authorField.setText("");
        });

        borrowButton.addActionListener(e -> {
            boolean ok = lib.borrowItem(titleField.getText());
            if (ok) {
                statusLabel.setText("Borrowed!");
            } else {
                statusLabel.setText("Cannot borrow");
            }
            refreshList();
            titleField.setText("");
        });

        returnButton.addActionListener(e -> {
            try {
                int days = Integer.parseInt(daysField.getText());
                double fee = lib.returnItem(titleField.getText(), days);

                if (fee == -1) {
                    statusLabel.setText("Cannot return");
                } else {
                    statusLabel.setText("Returned! Fee: " + fee);
                }
                refreshList();
                titleField.setText("");
                daysField.setText("");
            } catch (NumberFormatException ex) {
                statusLabel.setText("Enter a number for days");
            }
        });
        
        
        searchButton.addActionListener(e -> {
               LibraryItem found = lib.findByTitle(titleField.getText());
               if (found == null) {
                   statusLabel.setText("Not found");
                } else {
                   statusLabel.setText(found.getDetails());
                }
        });
        
        
        removeButton.addActionListener(e -> {
            boolean ok = lib.removeItem(titleField.getText());
            if (ok) {
               statusLabel.setText("Removed!");
            } else {
               statusLabel.setText("Cannot remove");
            }
            refreshList();
            titleField.setText("");
        });    
        
        
        

        add(typeBox);
        add(new JLabel("Title:"));
        add(titleField);
        add(new JLabel("Author:"));
        add(authorField);
        add(addButton);
        add(borrowButton);
        add(searchButton);
        add(removeButton);
        add(new JLabel("Days late:"));
        add(daysField);
        add(returnButton);
        add(statusLabel);
        add(new JScrollPane(booksArea));

        setVisible(true);
    }

    private void refreshList() {
        booksArea.setText("");
        for (LibraryItem item : lib.getItems()) {
            String status;
            if (item.isBorrowed()) {
                status = "Borrowed";
            } else {
                status = "Available";
            }
            booksArea.append(item.getDetails() + " - " + status + "\n");        }
    }
}