/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jtvi1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class LibraryMethods extends SqlConnector {
           
    String addNewStudent (String std_id, String std_fname, String std_lname,
                        String std_course, String std_address, String std_number) {
    String messageResult = "";
    String query = "INSERT INTO student_table"
                + "(std_school_id_number, std_fname, std_lname, std_course, std_address, std_contact_num)"
                + " VALUES ( ?, ?, ?, ?, ?, ?)";
    try (Connection conn = createConnection();){
        
         PreparedStatement pstmt = conn.prepareStatement(query);
         pstmt.setString(1, std_id);
         pstmt.setString(2, std_fname);
         pstmt.setString(3, std_lname);
         pstmt.setString(4, std_course);
         pstmt.setString(5, std_address);
         pstmt.setString(6, std_number);
             
         int rowsAffected = pstmt.executeUpdate();
             
         if (rowsAffected == 1) {
            messageResult = "New Item Recorded!";
         } else {
            messageResult = "There is a problem with (" + rowsAffected +")";   
         }           
         } catch (Exception e) {
            messageResult = e.toString();

         }
        return messageResult;      
    }     
        //11, 30, 20, 20, 255, 15
    void showAllStudentData (JTable stdData) {
        DefaultTableModel dtm = (DefaultTableModel) stdData.getModel();
        dtm.setRowCount(0);
        String query = "SELECT std_school_id_number, std_fname, std_lname, std_course, std_address, std_contact_num\n"
                + "FROM `student_table`";
        try (Connection conn = createConnection();){
           PreparedStatement pstmt = conn.prepareStatement(query);
           ResultSet rs = pstmt.executeQuery();
           
          while (rs.next()) {
              Object [] newRow = {
                  rs.getString(1),
                  rs.getString(2),
                  rs.getString(3),
                  rs.getString(4),
                  rs.getString(5),
                  rs.getString(6),
              };
              dtm.addRow(newRow);
             
          }
           
        } catch (Exception e) {
            dtm.addRow(new Object [] {"Error: ", e.toString()});
        }
       
    }
    
}

