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
import java.sql.Date;

public class ReservationTM {
    private final StringProperty reservationId = new SimpleStringProperty();
    private final StringProperty equipmentCode = new SimpleStringProperty();
    private final StringProperty customerName = new SimpleStringProperty();
    private final StringProperty branchName = new SimpleStringProperty();
    private final ObjectProperty<Date> startDate = new SimpleObjectProperty<>();
    private final ObjectProperty<Date> endDate = new SimpleObjectProperty<>();
    private final StringProperty status = new SimpleStringProperty();

    public ReservationTM(String reservationId, String equipmentCode, String customerName,
            String branchName, Date startDate, Date endDate, String status) {
        this.reservationId.set(reservationId);
        this.equipmentCode.set(equipmentCode);
        this.customerName.set(customerName);
        this.branchName.set(branchName);
        this.startDate.set(startDate);
        this.endDate.set(endDate);
        this.status.set(status);
    }

    // Property getters
    public StringProperty reservationIdProperty() {
        return reservationId;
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

    public ObjectProperty<Date> startDateProperty() {
        return startDate;
    }

    public ObjectProperty<Date> endDateProperty() {
        return endDate;
    }

    public StringProperty statusProperty() {
        return status;
    }

    // Value getters/setters
    public String getReservationId() {
        return reservationId.get();
    }

    public void setReservationId(String reservationId) {
        this.reservationId.set(reservationId);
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

    public Date getStartDate() {
        return startDate.get();
    }

    public void setStartDate(Date startDate) {
        this.startDate.set(startDate);
    }

    public Date getEndDate() {
        return endDate.get();
    }

    public void setEndDate(Date endDate) {
        this.endDate.set(endDate);
    }

    public String getStatus() {
        return status.get();
    }

    public void setStatus(String status) {
        this.status.set(status);
    }
}