/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.entity;

/**
 *
 * @author Jalina Sandaru
 */
public class CustomerEntity {
    private String customerId;
    private String name;
    private String nicPassport;
    private String contactNo;
    private String email;
    private String address;
    private String membershipLevelId;
    private String status;

    public CustomerEntity() {
    }

    public CustomerEntity(String customerId, String name, String nicPassport, String contactNo, String email, String address, String membershipLevelId, String status) {
        this.customerId = customerId;
        this.name = name;
        this.nicPassport = nicPassport;
        this.contactNo = contactNo;
        this.email = email;
        this.address = address;
        this.membershipLevelId = membershipLevelId;
        this.status = status;
    }

    /**
     * @return the customerId
     */
    public String getCustomerId() {
        return customerId;
    }

    /**
     * @param customerId the customerId to set
     */
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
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
     * @return the nicPassport
     */
    public String getNicPassport() {
        return nicPassport;
    }

    /**
     * @param nicPassport the nicPassport to set
     */
    public void setNicPassport(String nicPassport) {
        this.nicPassport = nicPassport;
    }

    /**
     * @return the contactNo
     */
    public String getContactNo() {
        return contactNo;
    }

    /**
     * @param contactNo the contactNo to set
     */
    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    /**
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email the email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * @return the address
     */
    public String getAddress() {
        return address;
    }

    /**
     * @param address the address to set
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * @return the membershipLevelId
     */
    public String getMembershipLevelId() {
        return membershipLevelId;
    }

    /**
     * @param membershipLevelId the membershipLevelId to set
     */
    public void setMembershipLevelId(String membershipLevelId) {
        this.membershipLevelId = membershipLevelId;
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
        return "CustomerEntity{" + "customerId=" + customerId + ", name=" + name + ", nicPassport=" + nicPassport + ", contactNo=" + contactNo + ", email=" + email + ", address=" + address + ", membershipLevelId=" + membershipLevelId + ", status=" + status + '}';
    }
    
}
