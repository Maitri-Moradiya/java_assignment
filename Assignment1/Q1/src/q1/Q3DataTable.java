package q1;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author root
 */
import java.util.*;

public class Q3DataTable implements Q3Featurable {
    private String[][] data;
    private int rows;
    private int cols;
    private String foreground = "Black";
    private String background = "White";
    private String font = "Monospaced 12pt";

    public Q3DataTable(int rows, int cols) throws Q3TableException {
        if (rows > 200 || cols > 200) {
            throw new Q3TableException("Table dimensions cannot exceed 200x200.");
        }
        this.rows = rows;
        this.cols = cols;
        this.data = new String[rows][cols];
        initializeTable();
    }

    private void initializeTable() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (data[i][j] == null) data[i][j] = "EMPTY";
            }
        }
    }

    public void setValue(int r, int c, String value) {
        if (r >= 0 && r < rows && c >= 0 && c < cols) {
            data[r][c] = value;
        } else {
            System.out.println("Invalid cell coordinates.");
        }
    }

    public void insertRow() throws Q3TableException {
        if (rows + 1 > 200) throw new Q3TableException("Row limit reached.");
        String[][] newData = new String[rows + 1][cols];
        for (int i = 0; i < rows; i++) {
            newData[i] = data[i];
        }
        Arrays.fill(newData[rows], "NEW_ROW");
        data = newData;
        rows++;
    }

    public void deleteRow(int index) {
        if (index >= 0 && index < rows) {
            String[][] newData = new String[rows - 1][cols];
            for (int i = 0, k = 0; i < rows; i++) {
                if (i == index) continue;
                newData[k++] = data[i];
            }
            data = newData;
            rows--;
        }
    }

    public void populateFromHash(Hashtable<String, String> source) {
        for (String key : source.keySet()) {
            try {
                String[] coords = key.split(",");
                int r = Integer.parseInt(coords[0].trim());
                int c = Integer.parseInt(coords[1].trim());
                setValue(r, c, source.get(key));
            } catch (Exception e) {
                System.out.println("Skipping invalid key format: " + key);
            }
        }
    }

    // Featurable implementation
    @Override public void setForeground(String c) { this.foreground = c; }
    @Override public void setBackground(String b) { this.background = b; }
    @Override public void setFont(String f, int s) { this.font = f + " " + s + "pt"; }
    @Override public String getForeground() { return foreground; }
    @Override public String getBackground() { return background; }
    @Override public String getFont() { return font; }

    public void display() {
        System.out.println("\n[Table Settings - Font: " + font + " | FG: " + foreground + " | BG: " + background + "]");
        for (int i = 0; i < rows; i++) {
            System.out.print("| ");
            for (int j = 0; j < cols; j++) {
                System.out.print(data[i][j] + " \t| ");
            }
            System.out.println();
        }
    }
}
