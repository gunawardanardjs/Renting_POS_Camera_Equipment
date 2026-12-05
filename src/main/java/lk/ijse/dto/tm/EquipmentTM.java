/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dto.tm;

/**
 *
 * @author Jalina Sandaru
 */
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class EquipmentTM {
    private final StringProperty id = new SimpleStringProperty();
    private final StringProperty code = new SimpleStringProperty();
    private final StringProperty category = new SimpleStringProperty();
    private final StringProperty branch = new SimpleStringProperty();
    private final StringProperty brand = new SimpleStringProperty();
    private final StringProperty model = new SimpleStringProperty();
    //private final StringProperty year = new SimpleStringProperty();
    private final IntegerProperty year = new SimpleIntegerProperty();
    //private final StringProperty dailyPrice = new SimpleStringProperty();
    private final DoubleProperty dailyPrice = new SimpleDoubleProperty();
    //private final StringProperty deposit = new SimpleStringProperty();
    private final DoubleProperty deposit = new SimpleDoubleProperty();
    private final StringProperty status = new SimpleStringProperty();

    public EquipmentTM(String id, String code, String category, String branch, String brand, String model, Integer year, Double dailyPrice, Double deposit, String status) {
        this.id.set(id);
        this.code.set(code);
        this.category.set(category);
        this.branch.set(branch);
        this.brand.set(brand);
        this.model.set(model);
        this.year.set(year);
        this.dailyPrice.set(dailyPrice);
        this.deposit.set(deposit);
        this.status.set(status);
    }

    public String getId() {
        return id.get();
    }
    public String getCode() {
        return code.get();
    }
    public String getCategory() {
        return category.get();
    }
    public String getBranch() {
        return branch.get();
    }
    public String getBrand() {
        return brand.get();
    }
    public String getModel() {
        return model.get();
    }
    public Integer getYear() {
        return year.get();
    }
    public Double getDailyPrice() {
        return dailyPrice.get();
    }
    public Double getDeposit() {
        return deposit.get();
    }
    public String getStatus() {
        return status.get();
    }

    public void setId(String id) {
        this.id.set(id);
    }
    public void setCode(String code) {
        this.code.set(code);
    }
    public void setCategory(String category) {
        this.category.set(category);
    }
    public void setBranch(String branch) {
        this.branch.set(branch);
    }
    public void setBrand(String brand) {
        this.brand.set(brand);
    }
    public void setModel(String model) {
        this.model.set(model);
    }
    public void setYear(Integer year) {
        this.year.set(year);
    }
    public void setDailyPrice(Double dailyPrice) {
        this.dailyPrice.set(dailyPrice);
    }
    public void setDeposit(Double deposit) {
        this.deposit.set(deposit);
    }
    public void setStatus(String status) {
        this.status.set(status);
    }

    public StringProperty idProperty() {
        return id;
    }
    public StringProperty codeProperty() {
        return code;
    }
    public StringProperty categoryProperty() {
        return category;
    }
    public StringProperty branchProperty() {
        return branch;
    }
    public StringProperty brandProperty() {
        return brand;
    }
    public StringProperty modelProperty() {
        return model;
    }
    public IntegerProperty yearProperty() {
        return year;
    }
    public DoubleProperty dailyPriceProperty() {
        return dailyPrice;
    }
    public DoubleProperty depositProperty() {
        return deposit;
    }
    public StringProperty statusProperty() {
        return status;
    }
}
