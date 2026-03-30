/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q1;

/**
 *
 * @author root
 */
import java.util.*;

public class Q3TableManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Q3DataTable myTable = null;

        try {
            System.out.print("Enter Rows and Columns to create table: ");
            myTable = new Q3DataTable(sc.nextInt(), sc.nextInt());

            while (true) {
                System.out.println("\n--- TABLE OPERATIONS ---");
                System.out.println("1. Insert Value\n2. Add New Row\n3. Delete Row\n4. Update Style\n5. Populate via Hashtable\n6. Show Table\n7. Exit");
                System.out.print("Select: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter row index, col index, and text: ");
                        myTable.setValue(sc.nextInt(), sc.nextInt(), sc.next());
                        break;
                    case 2:
                        myTable.insertRow();
                        break;
                    case 3:
                        System.out.print("Enter row index to delete: ");
                        myTable.deleteRow(sc.nextInt());
                        break;
                    case 4:
                        System.out.print("Enter Color and Font Size: ");
                        myTable.setForeground(sc.next());
                        myTable.setFont("Serif", sc.nextInt());
                        break;
                    case 5:
                        Hashtable<String, String> dataSet = new Hashtable<>();
                        dataSet.put("0,0", "ID");
                        dataSet.put("0,1", "NAME");
                        myTable.populateFromHash(dataSet);
                        System.out.println("Hashtable data added to top-left.");
                        break;
                    case 6:
                        myTable.display();
                        break;
                    case 7:
                        System.exit(0);
                }
            }
        } catch (Q3TableException e) {
            System.err.println("CRITICAL ERROR: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.err.println("Invalid input type. Please restart.");
        }
    }
}
