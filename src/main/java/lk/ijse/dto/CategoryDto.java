/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.dto;

/**
 *
 * @author Jalina Sandaru
 */
public class CategoryDto {
    private String id;
    private String name;
    private String description;
    private double basePriceFactor;
    private double weekendMultiplier;
    private double lateFeePerDay;
    private String status;

    public CategoryDto() {
    }

    public CategoryDto(String id, String name, String description, double basePriceFactor, double weekendMultiplier, double lateFeePerDay, String status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.basePriceFactor = basePriceFactor;
        this.weekendMultiplier = weekendMultiplier;
        this.lateFeePerDay = lateFeePerDay;
        this.status = status;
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
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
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
        return "CategoryDto{" + "id=" + id + ", name=" + name + ", description=" + description + ", basePriceFactor=" + basePriceFactor + ", weekendMultiplier=" + weekendMultiplier + ", lateFeePerDay=" + lateFeePerDay + ", status=" + status + '}';
    }
    
}
