import Consol.Main;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Task8Form {
    private JPanel panel1;
    private JTable table1;
    private JButton btnLoad;
    private JButton btnSave;
    private JButton btnSolve;
    private JScrollPane scrollPane;

    private javax.swing.table.DefaultTableModel model;

    public Task8Form() {
        model = new javax.swing.table.DefaultTableModel();
        table1.setModel(model);

        btnLoad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int[][] m = Main.readMatrix("src/text.txt");
                    showArrayInTable(m);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Ошибка загрузки: " + ex.getMessage());
                }
            }
        });

        btnSolve.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int[][] m = getArrayFromTable();
                    int[][] result = Main.removeDuplicateColumns(m);
                    showArrayInTable(result);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Ошибка обработки: " + ex.getMessage());
                }
            }
        });

        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int[][] m = getArrayFromTable();
                    Main.writeMatrix("src/text.txt", m);
                    JOptionPane.showMessageDialog(null, "Успешно сохранено в src/text.txt");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Ошибка сохранения: " + ex.getMessage());
                }
            }
        });
    }

    private void showArrayInTable(int[][] m) {
        model.setRowCount(0);
        model.setColumnCount(0);
        if (m.length == 0) return;

        for (int j = 0; j < m[0].length; j++) {
            model.addColumn("C" + (j + 1));
        }
        for (int[] row : m) {
            Object[] objRow = new Object[row.length];
            for (int i = 0; i < row.length; i++) {
                objRow[i] = row[i];
            }
            model.addRow(objRow);
        }
    }

    private int[][] getArrayFromTable() {
        int rows = model.getRowCount();
        int cols = model.getColumnCount();
        int[][] m = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                m[i][j] = Integer.parseInt(model.getValueAt(i, j).toString());
            }
        }
        return m;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Task8Form");
        frame.setContentPane(new Task8Form().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}