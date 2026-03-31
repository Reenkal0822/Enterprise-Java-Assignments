/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que3;
import java.util.Hashtable;
/**
 *
 * @author root
 */
public class DataTable implements Featurable{
   private String[][] table;
    private int rows;
    private int cols;

    private String foreground = "Black";
    private String background = "White";
    private String font = "Arial";

    public DataTable(int rows, int cols) throws TableException {
        if (rows > 200 || cols > 200) {
            throw new TableException("Rows or Columns cannot exceed 200");
        }
        this.rows = rows;
        this.cols = cols;
        table = new String[rows][cols];
    }

    public void setValue(int row, int col, String value) {
        table[row][col] = value;
    }

    public void displayTable() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print((table[i][j] == null ? "-" : table[i][j]) + "\t");
            }
            System.out.println();
        }
    }

    public void insertRow() throws TableException {
        if (rows + 1 > 200)
            throw new TableException("Row limit exceeded");

        String[][] newTable = new String[rows + 1][cols];
        for (int i = 0; i < rows; i++)
            newTable[i] = table[i];

        table = newTable;
        rows++;
    }

    public void insertColumn() throws TableException {
        if (cols + 1 > 200)
            throw new TableException("Column limit exceeded");

        String[][] newTable = new String[rows][cols + 1];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                newTable[i][j] = table[i][j];

        table = newTable;
        cols++;
    }

    public void populate(Hashtable<Integer, String> data) {
        int index = 0;
        for (String value : data.values()) {
            table[index / cols][index % cols] = value;
            index++;
            if (index >= rows * cols) break;
        }
    }

    @Override
    public void setForeground(String color) {
        foreground = color;
    }

    @Override
    public void setBackground(String color) {
        background = color;
    }

    @Override
    public void setFont(String font) {
        this.font = font;
    }

    @Override
    public String getForeground() {
        return foreground;
    }

    @Override
    public String getBackground() {
        return background;
    }

    @Override
    public String getFont() {
        return font;
    }
}
