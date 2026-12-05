/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dto;

/**
 *
 * @author Jalina Sandaru
 */
public class EquipmentDto {
    private String id;
    private String code;
    private String brand;
    private String model;
    private int year;
    private String status;
    private double dailyPrice;
    private double deposit;
    private String category;
    private String branch;

    public EquipmentDto() {
    }

    public EquipmentDto(String id, String code, String brand, String model, int year, String status, double dailyPrice, double deposit, String category, String branch) {
        this.id = id;
        this.code = code;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.status = status;
        this.dailyPrice = dailyPrice;
        this.deposit = deposit;
        this.category = category;
        this.branch = branch;
    }

    /**
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * @param code the code to set
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * @return the brand
     */
    public String getBrand() {
        return brand;
    }

    /**
     * @param brand the brand to set
     */
    public void setBrand(String brand) {
        this.brand = brand;
    }

    /**
     * @return the model
     */
    public String getModel() {
        return model;
    }

    /**
     * @param model the model to set
     */
    public void setModel(String model) {
        this.model = model;
    }

    /**
     * @return the year
     */
    public int getYear() {
        return year;
    }

    /**
     * @param year the year to set
     */
    public void setYear(int year) {
        this.year = year;
    }

    /**
     * @return the status
     */
    public String getStatus() {
        return status;
    }

    /**
     * @param status the status to set
     */
    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return the dailyPrice
     */
    public double getDailyPrice() {
        return dailyPrice;
    }

    /**
     * @param dailyPrice the dailyPrice to set
     */
    public void setDailyPrice(double dailyPrice) {
        this.dailyPrice = dailyPrice;
    }

    /**
     * @return the deposit
     */
    public double getDeposit() {
        return deposit;
    }

    /**
     * @param deposit the deposit to set
     */
    public void setDeposit(double deposit) {
        this.deposit = deposit;
    }

    /**
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    /**
     * @param category the category to set
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * @return the branch
     */
    public String getBranch() {
        return branch;
    }

    /**
     * @param branch the branch to set
     */
    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "EquipmentDto{" + "id=" + id + ", code=" + code + ", brand=" + brand + ", model=" + model + ", year=" + year + ", status=" + status + ", dailyPrice=" + dailyPrice + ", deposit=" + deposit + ", category=" + category + ", branch=" + branch + '}';
    }

    
}
