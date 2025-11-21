/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.sql.ResultSet;
import java.util.Vector;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author az
 */
public class Checker {

    public void loadTables(javax.swing.JTable tableName, String Query, String[] columnNames) {
        try {
            ResultSet rs = DBCONN.search(Query);

            DefaultTableModel dtm = (DefaultTableModel) tableName.getModel();
            dtm.setRowCount(0);

            while (rs.next()) {

                Vector v = new Vector();

                for (int i = 0; i < columnNames.length; i++) {
                    v.add(rs.getString(columnNames[i]));
                }

                dtm.addRow(v);

            }

            tableName.setModel(dtm);

        } catch (Exception e) {
            e.printStackTrace();

        }
    }

}
