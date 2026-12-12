package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import util.Util;

@ToString
@EqualsAndHashCode
@Getter
public class Department {
    private String departmentId;
    @Setter
    private String departmentName;
    private static int nextId = 0;

    /**
     * Checks if the department name contains only letters and spaces.
     * @param departmentName The department name to validate
     * @return Returns true if the department name is valid, returns false otherwise
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            return false;
        }
        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * Creates a department with an automatically generated ID and converts the department name to title case.
     * If the name is invalid, all fields are set to null.
     * @param departmentName  The department name
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            departmentId = "D" + String.format("%02d", nextId++);
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

    /**
     * Updates the department name if valid and converts it to title case.
     * @param departmentName The new department name
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }
}