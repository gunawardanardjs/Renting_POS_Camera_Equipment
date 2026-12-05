/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dto.tm;

/**
 *
 * @author Jalina Sandaru
 */
import javafx.beans.property.*;
import java.time.LocalDate;

public class RentalTM {
    private final StringProperty rentalId = new SimpleStringProperty();
    private final StringProperty equipmentCode = new SimpleStringProperty();
    private final StringProperty customerName = new SimpleStringProperty();
    private final StringProperty branchName = new SimpleStringProperty();
    private final ObjectProperty<LocalDate> startDate = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalDate> endDate = new SimpleObjectProperty<>();
    private final DoubleProperty finalAmount = new SimpleDoubleProperty();
    private final StringProperty rentalStatus = new SimpleStringProperty();
    private final StringProperty paymentStatus = new SimpleStringProperty();

    public RentalTM(String rentalId, String equipmentCode, String customerName, String branchName,
                    LocalDate startDate, LocalDate endDate, double finalAmount, String rentalStatus, String paymentStatus) {
        this.rentalId.set(rentalId);
        this.equipmentCode.set(equipmentCode);
        this.customerName.set(customerName);
        this.branchName.set(branchName);
        this.startDate.set(startDate);
        this.endDate.set(endDate);
        this.finalAmount.set(finalAmount);
        this.rentalStatus.set(rentalStatus);
        this.paymentStatus.set(paymentStatus);
    }

    // Property getters
    public StringProperty rentalIdProperty() {
        return rentalId;
    }

    public StringProperty equipmentCodeProperty() {
        return equipmentCode;
    }

    public StringProperty customerNameProperty() {
        return customerName;
    }

    public StringProperty branchNameProperty() {
        return branchName;
    }

    public ObjectProperty<LocalDate> startDateProperty() {
        return startDate;
    }

    public ObjectProperty<LocalDate> endDateProperty() {
        return endDate;
    }

    public DoubleProperty finalAmountProperty() {
        return finalAmount;
    }

    public StringProperty rentalStatusProperty() {
        return rentalStatus;
    }

    public StringProperty paymentStatusProperty() {
        return paymentStatus;
    }

    // Value getters/setters
    public String getRentalId() {
        return rentalId.get();
    }

    public void setRentalId(String rentalId) {
        this.rentalId.set(rentalId);
    }

    public String getEquipmentCode() {
        return equipmentCode.get();
    }

    public void setEquipmentCode(String equipmentCode) {
        this.equipmentCode.set(equipmentCode);
    }

    public String getCustomerName() {
        return customerName.get();
    }

    public void setCustomerName(String customerName) {
        this.customerName.set(customerName);
    }

    public String getBranchName() {
        return branchName.get();
    }

    public void setBranchName(String branchName) {
        this.branchName.set(branchName);
    }

    public LocalDate getStartDate() {
        return startDate.get();
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate.set(startDate);
    }

    public LocalDate getEndDate() {
        return endDate.get();
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate.set(endDate);
    }

    public double getFinalAmount() {
        return finalAmount.get();
    }

    public void setFinalAmount(double finalAmount) {
        this.finalAmount.set(finalAmount);
    }

    public String getRentalStatus() {
        return rentalStatus.get();
    }

    public void setRentalStatus(String rentalStatus) {
        this.rentalStatus.set(rentalStatus);
    }

    public String getPaymentStatus() {
        return paymentStatus.get();
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus.set(paymentStatus);
    }
}