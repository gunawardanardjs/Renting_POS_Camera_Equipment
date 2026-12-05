/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.entity;

/**
 *
 * @author Jalina Sandaru
 */
public class CategoryEntity {
    private String categoryId;
    private String categoryName;
    private String description;
    private double basePriceFactor;
    private double weekendMultiplier;
    private double lateFeePerDay;
    private String status;

    public CategoryEntity() {
    }

    public CategoryEntity(String categoryId, String categoryName, String description, double basePriceFactor, double weekendMultiplier, double lateFeePerDay, String status) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.description = description;
        this.basePriceFactor = basePriceFactor;
        this.weekendMultiplier = weekendMultiplier;
        this.lateFeePerDay = lateFeePerDay;
        this.status = status;
    }

    /**
     * @return the categoryId
     */
    public String getCategoryId() {
        return categoryId;
    }

    /**
     * @param categoryId the categoryId to set
     */
    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * @return the categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * @param categoryName the categoryName to set
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return the basePriceFactor
     */
    public double getBasePriceFactor() {
        return basePriceFactor;
    }

    /**
     * @param basePriceFactor the basePriceFactor to set
     */
    public void setBasePriceFactor(double basePriceFactor) {
        this.basePriceFactor = basePriceFactor;
    }

    /**
     * @return the weekendMultiplier
     */
    public double getWeekendMultiplier() {
        return weekendMultiplier;
    }

    /**
     * @param weekendMultiplier the weekendMultiplier to set
     */
    public void setWeekendMultiplier(double weekendMultiplier) {
        this.weekendMultiplier = weekendMultiplier;
    }

    /**
     * @return the lateFeePerDay
     */
    public double getLateFeePerDay() {
        return lateFeePerDay;
    }

    /**
     * @param lateFeePerDay the lateFeePerDay to set
     */
    public void setLateFeePerDay(double lateFeePerDay) {
        this.lateFeePerDay = lateFeePerDay;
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

    @Override
    public String toString() {
        return "CategoryEntity{" + "categoryId=" + categoryId + ", categoryName=" + categoryName + ", description=" + description + ", basePriceFactor=" + basePriceFactor + ", weekendMultiplier=" + weekendMultiplier + ", lateFeePerDay=" + lateFeePerDay + ", status=" + status + '}';
    }
    
}
