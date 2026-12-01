
import java.awt.*;
import java.awt.event.*;

public class FoodOrderingSystem extends Frame implements ActionListener {

    Label l1, l2, l3, l4;
    TextField name, quantity;
    Choice food;
    Button add, order, clear;
    TextArea bill;

    int total = 0;

    FoodOrderingSystem() {

        setTitle("Food Ordering System");
        setSize(400, 450);
        setLayout(new FlowLayout());

        l1 = new Label("FOOD ORDERING SYSTEM");
        l2 = new Label("Customer Name:");
        l3 = new Label("Select Food:");
        l4 = new Label("Quantity:");

        name = new TextField(20);
        quantity = new TextField(10);

        food = new Choice();
        food.add("Burger - 100");
        food.add("Pizza - 200");
        food.add("Sandwich - 80");
        food.add("French Fries - 90");
        food.add("Cold Coffee - 70");

        add = new Button("Add to Cart");
        order = new Button("Place Order");
        clear = new Button("Clear");

        bill = new TextArea(10, 40);
        bill.setEditable(false);

        add(l1);
        add(l2);
        add(name);
        add(l3);
        add(food);
        add(l4);
        add(quantity);
        add(add);
        add(order);
        add(clear);
        add(bill);

        add.addActionListener(this);
        order.addActionListener(this);
        clear.addActionListener(this);

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == add) {

            try {
                int q = Integer.parseInt(quantity.getText());

                if (q <= 0) {
                    bill.setText("Enter quantity greater than zero.");
                    return;
                }

                int price = 0;
                String item = food.getSelectedItem();

                if (item.startsWith("Burger")) {
                    price = 100;
                } else if (item.startsWith("Pizza")) {
                    price = 200;
                } else if (item.startsWith("Sandwich")) {
                    price = 80;
                } else if (item.startsWith("French Fries")) {
                    price = 90;
                } else if (item.startsWith("Cold Coffee")) {
                    price = 70;
                }

                int amount = price * q;
                total = total + amount;

                bill.append(item + " x " + q +
                    " = Rs. " + amount + "\n");

                quantity.setText("");

            } catch (NumberFormatException ex) {
                bill.setText("Please enter a valid quantity.");
            }
        }

        else if (e.getSource() == order) {

            if (name.getText().trim().isEmpty()) {
                bill.append("\nPlease enter customer name.");
                return;
            }

            if (total == 0) {
                bill.append("\nPlease add food first.");
                return;
            }

            bill.append("\nCustomer: " + name.getText());
            bill.append("\nFinal Total: Rs. " + total);
            bill.append("\nThank you for ordering!");
        }

        else if (e.getSource() == clear) {

            name.setText("");
            quantity.setText("");
            bill.setText("");
            total = 0;
        }
    }

    public static void main(String[] args) {

        new FoodOrderingSystem();
    }
}
