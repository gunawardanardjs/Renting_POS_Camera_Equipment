/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.controller;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import lk.ijse.db.DBConnection;
import lk.ijse.entity.BranchEntity;

public class ReportsController {

    @FXML
    private ComboBox<BranchEntity> branchComboBox;

    @FXML
    private ComboBox<BranchEntity> branchComboBox1;

    @FXML
    private DatePicker endDate;

    @FXML
    private DatePicker endDate1;

    @FXML
    private Button generateReport;

    @FXML
    private Button generateReport1;

    @FXML
    private TextArea reportArea;

    @FXML
    private TextArea reportArea1;

    @FXML
    private DatePicker startDate;

    @FXML
    private DatePicker startDate1;

    @FXML
    void generateReportOnAction(ActionEvent event) {
        // Determine which tab's generate button was clicked
        Object source = event.getSource();
        if (source == generateReport) {
            generateRevenueReport(reportArea, branchComboBox, startDate, endDate);
        } else if (source == generateReport1) {
            generateUtilizationReport(reportArea1, branchComboBox1, startDate1, endDate1);
        }
    }

    public ComboBox<BranchEntity> getBranchComboBox() {
        return branchComboBox;
    }

    private void generateRevenueReport(TextArea reportArea, ComboBox<BranchEntity> branchComboBox, DatePicker startDate,
            DatePicker endDate) {

        BranchEntity selectedBranch = branchComboBox.getValue();
        LocalDate start_Date = startDate != null ? startDate.getValue() : null;
        LocalDate end_Date = endDate != null ? endDate.getValue() : null;

        if (selectedBranch == null || start_Date == null || end_Date == null) {
            showWarning("Please fill in all fields");
            return;
        }

        if (end_Date.isBefore(start_Date)) {
            showWarning("End date must be after start date");
            return;
        }

        StringBuilder report = new StringBuilder();
        
        report.append("═══════════════════════════════════════════════════════════════\n");
        report.append("                    BRANCH REVENUE REPORT                      \n");
        report.append("═══════════════════════════════════════════════════════════════\n\n");

        report.append(String.format("Branch: %s\n", (selectedBranch != null && "ALL".equalsIgnoreCase(selectedBranch.getId())) ? "All Branches" : selectedBranch.getName()));
        report.append(String.format("Period: %s to %s\n", start_Date, end_Date));
        report.append(String.format("Generated: %s\n\n", LocalDate.now()));
        
        report.append("───────────────────────────────────────────────────────────────\n\n");
        
        try {
            DBConnection db = DBConnection.getInstance();
            try (Connection conn = db.getConnection()) {
                String sql;
                PreparedStatement stmt;

                if (selectedBranch != null && "ALL".equalsIgnoreCase(selectedBranch.getId())) {
                sql = "SELECT b.branch_name, " +
                      "COUNT(r.rental_id) as total_rentals, " +
                      "COALESCE(SUM(r.final_amount), 0) as total_revenue, " +
                      "COALESCE(SUM(r.late_fee), 0) as total_late_fees, " +
                      "COALESCE(SUM(r.damage_charge), 0) as total_damage_charges " +
                      "FROM Branch b " +
                      "LEFT JOIN Rental r ON b.branch_id = r.branch_id " +
                      "AND r.start_date BETWEEN ? AND ? " +
                      "GROUP BY b.branch_id, b.branch_name " +
                      "ORDER BY b.branch_name";
                    stmt = conn.prepareStatement(sql);
                    stmt.setDate(1, Date.valueOf(start_Date));
                    stmt.setDate(2, Date.valueOf(end_Date));
            } else {
                sql = "SELECT b.branch_name, " +
                      "COUNT(r.rental_id) as total_rentals, " +
                      "COALESCE(SUM(r.final_amount), 0) as total_revenue, " +
                      "COALESCE(SUM(r.late_fee), 0) as total_late_fees, " +
                      "COALESCE(SUM(r.damage_charge), 0) as total_damage_charges " +
                      "FROM Branch b " +
                      "LEFT JOIN Rental r ON b.branch_id = r.branch_id " +
                      "AND r.start_date BETWEEN ? AND ? " +
                      "WHERE b.branch_id = ? " +
                      "GROUP BY b.branch_id, b.branch_name";
                    stmt = conn.prepareStatement(sql);
                    stmt.setDate(1, Date.valueOf(start_Date));
                    stmt.setDate(2, Date.valueOf(end_Date));
                    stmt.setString(3, selectedBranch.getId());
            }
                
                ResultSet rs = stmt.executeQuery();
            
            BigDecimal grandTotal = BigDecimal.ZERO;
            int totalRentalsCount = 0;
            BigDecimal totalLateFees = BigDecimal.ZERO;
            BigDecimal totalDamageCharges = BigDecimal.ZERO;
            
            while (rs.next()) {
                String branchName = rs.getString("branch_name");
                int rentals = rs.getInt("total_rentals");
                BigDecimal revenue = rs.getBigDecimal("total_revenue");
                BigDecimal lateFees = rs.getBigDecimal("total_late_fees");
                BigDecimal damageCharges = rs.getBigDecimal("total_damage_charges");
                
                report.append(String.format("Branch: %s\n", branchName));
                report.append(String.format("  Number of Rentals: %d\n", rentals));
                report.append(String.format("  Rental Revenue: LKR %,.2f\n", revenue));
                report.append(String.format("  Late Fees: LKR %,.2f\n", lateFees));
                report.append(String.format("  Damage Charges: LKR %,.2f\n", damageCharges));
                report.append(String.format("  Total Income: LKR %,.2f\n\n", revenue.add(lateFees).add(damageCharges)));
                
                grandTotal = grandTotal.add(revenue).add(lateFees).add(damageCharges);
                totalRentalsCount += rentals;
                totalLateFees = totalLateFees.add(lateFees);
                totalDamageCharges = totalDamageCharges.add(damageCharges);
            }
            
            report.append("───────────────────────────────────────────────────────────────\n");
            report.append("SUMMARY\n");
            report.append("───────────────────────────────────────────────────────────────\n");
            report.append(String.format("Total Rentals: %d\n", totalRentalsCount));
            report.append(String.format("Total Late Fees: LKR %,.2f\n", totalLateFees));
            report.append(String.format("Total Damage Charges: LKR %,.2f\n", totalDamageCharges));
            report.append(String.format("GRAND TOTAL REVENUE: LKR %,.2f\n", grandTotal));
            report.append("═══════════════════════════════════════════════════════════════\n");
            
                reportArea.setText(report.toString());
            }
        } catch (Exception e) {
            showError("Error generating report: " + e.getMessage());
            reportArea.setText("Error generating report: " + e.getMessage());
            return;
        }
    }

    private void generateUtilizationReport(TextArea reportArea, ComboBox<BranchEntity> branchComboBox, DatePicker startDatePicker, DatePicker endDatePicker) {
        BranchEntity selectedBranch = branchComboBox.getValue();
        LocalDate start_Date = startDatePicker != null ? startDatePicker.getValue() : null;
        LocalDate end_Date = endDatePicker != null ? endDatePicker.getValue() : null;

        if (selectedBranch == null || start_Date == null || end_Date == null) {
            showWarning("Please fill in all fields");
            return;
        }

        if (end_Date.isBefore(start_Date)) {
            showWarning("End date must be after start date");
            return;
        }

        StringBuilder report = new StringBuilder();
        
        report.append("═══════════════════════════════════════════════════════════════\n");
        report.append("               EQUIPMENT UTILIZATION REPORT                    \n");
        report.append("═══════════════════════════════════════════════════════════════\n\n");
        
        report.append(String.format("Branch: %s\n", selectedBranch.getName()));
        report.append(String.format("Period: %s to %s\n", start_Date, end_Date));
        report.append(String.format("Generated: %s\n\n", LocalDate.now()));
        
        long totalDays = java.time.temporal.ChronoUnit.DAYS.between(start_Date, end_Date) + 1;
        report.append(String.format("Total Days in Period: %d\n\n", totalDays));
        
        report.append("───────────────────────────────────────────────────────────────\n\n");
        
        try {
            DBConnection db = DBConnection.getInstance();
            try (Connection conn = db.getConnection()) {
            String sql = "SELECT e.equipment_code, e.brand, e.model, c.category_name, " +
                        "COALESCE(SUM(DATEDIFF(" +
                        "  LEAST(COALESCE(r.actual_return_date, r.end_date), ?), " +
                        "  GREATEST(r.start_date, ?) " +
                        ") + 1), 0) as days_rented " +
                        "FROM Equipment e " +
                        "INNER JOIN Category c ON e.category_id = c.category_id " +
                        "LEFT JOIN Rental r ON e.equipment_id = r.equipment_id " +
                        "AND r.rental_status != 'Cancelled' " +
                        "AND r.start_date <= ? " +
                        "AND COALESCE(r.actual_return_date, r.end_date) >= ? " +
                        "WHERE e.branch_id = ? " +
                        "GROUP BY e.equipment_id, e.equipment_code, e.brand, e.model, c.category_name " +
                        "ORDER BY c.category_name, e.equipment_code";
            
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setDate(1, Date.valueOf(end_Date));
                stmt.setDate(2, Date.valueOf(start_Date));
                stmt.setDate(3, Date.valueOf(end_Date));
                stmt.setDate(4, Date.valueOf(start_Date));
                stmt.setString(5, selectedBranch.getId());
            
            ResultSet rs = stmt.executeQuery();
            
            String currentCategory = "";
            int totalEquipment = 0;
            long totalDaysRented = 0;
            
            while (rs.next()) {
                String category = rs.getString("category_name");
                String equipmentCode = rs.getString("equipment_code");
                String brand = rs.getString("brand");
                String model = rs.getString("model");
                long daysRented = rs.getLong("days_rented");
                double utilizationPercent = (daysRented * 100.0) / totalDays;
                
                if (!category.equals(currentCategory)) {
                    if (!currentCategory.isEmpty()) {
                        report.append("\n");
                    }
                    report.append(String.format("Category: %s\n", category));
                    report.append("─────────────────────────────────────────────────────\n");
                    currentCategory = category;
                }
                
                report.append(String.format("  %s - %s %s\n", equipmentCode, brand, model));
                report.append(String.format("    Days Rented: %d / %d\n", daysRented, totalDays));
                report.append(String.format("    Utilization: %.1f%%\n\n", utilizationPercent));
                
                totalEquipment++;
                totalDaysRented += daysRented;
            }
            
            double avgUtilization = totalEquipment > 0 ? 
                (totalDaysRented * 100.0) / (totalEquipment * totalDays) : 0;
            
            report.append("───────────────────────────────────────────────────────────────\n");
            report.append("SUMMARY\n");
            report.append("───────────────────────────────────────────────────────────────\n");
            report.append(String.format("Total Equipment Items: %d\n", totalEquipment));
            report.append(String.format("Average Utilization: %.1f%%\n", avgUtilization));
            report.append(String.format("Total Rental Days: %d\n", totalDaysRented));
            report.append("═══════════════════════════════════════════════════════════════\n");
            
                reportArea.setText(report.toString());
            }
        } catch (Exception e) {
            showError("Error generating report: " + e.getMessage());
            reportArea.setText("Error generating report: " + e.getMessage());
        }
    }
    
    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    

    public ReportsController() {
        // Empty constructor - JavaFX will call initialize() automatically
    }

    @FXML
    public void initialize() {
        loadBranches();
    }

    private void loadBranches() {
        try {
            lk.ijse.service.ServiceFactory serviceFactory = lk.ijse.service.ServiceFactory.getInstance();
            lk.ijse.service.custom.BranchService branchService =
                (lk.ijse.service.custom.BranchService) serviceFactory.getService(
                    lk.ijse.service.ServiceFactory.ServiceType.BRANCH);
            
            javafx.collections.ObservableList<BranchEntity> branchList = 
                javafx.collections.FXCollections.observableArrayList();
            
            for (lk.ijse.dto.BranchDto branch : branchService.getAllBranches()) {
                branchList.add(new BranchEntity(branch.getId(), branch.getName(), branch.getAddress(), branch.getContact(), branch.getStatus()));
            }
            
            branchComboBox.setItems(branchList);
            branchComboBox1.setItems(branchList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}