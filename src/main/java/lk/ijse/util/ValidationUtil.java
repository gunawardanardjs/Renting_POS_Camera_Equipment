/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.util;

/**
 *
 * @author Jalina Sandaru
 */
import java.util.regex.Pattern;

public class ValidationUtil {
    // ID pattern: C001, E001, B001, etc.
    private static final Pattern ID_PATTERN = Pattern.compile("^[A-Z]\\d{3}$");
    
    // Phone pattern: 10 digits, can start with 0 or +94
    private static final Pattern PHONE_PATTERN = Pattern.compile("^(0\\d{9}|\\+94\\d{9})$");
    
    // Email pattern
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    
    // NIC pattern (Sri Lankan NIC): 9 digits or 12 digits or old format with V/X
    private static final Pattern NIC_PATTERN = Pattern.compile("^((\\d{9}[VX])|\\d{12})$", Pattern.CASE_INSENSITIVE);

    public static boolean validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            return false;
        }
        return ID_PATTERN.matcher(id.trim()).matches();
    }

    public static boolean validatePhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    public static boolean validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    public static boolean validateNIC(String nic) {
        if (nic == null || nic.trim().isEmpty()) {
            return false;
        }
        return NIC_PATTERN.matcher(nic.trim()).matches();
    }

    public static String getValidationErrorMessage(String fieldName, String value) {
        if (value == null || value.trim().isEmpty()) {
            return fieldName + " cannot be empty!";
        }
        
        switch (fieldName.toLowerCase()) {
            case "id":
            case "customer id":
            case "equipment id":
            case "branch id":
            case "category id":
                if (!validateId(value)) {
                    return fieldName + " must be in format X001 (e.g., C001, E001)";
                }
                break;
            case "phone":
            case "contact":
            case "contact no":
                if (!validatePhone(value)) {
                    return fieldName + " must be 10 digits starting with 0 or +94 format";
                }
                break;
            case "email":
                if (!validateEmail(value)) {
                    return fieldName + " must be a valid email address";
                }
                break;
            case "nic":
            case "nic/passport":
                if (!validateNIC(value)) {
                    return fieldName + " must be a valid NIC (9 digits+V/X or 12 digits)";
                }
                break;
        }
        return null;
    }
}
