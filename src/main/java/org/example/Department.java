package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;


@ToString
@EqualsAndHashCode
public class Department {
    @Getter private String departmentId;
    @Getter private String departmentName;
    @Getter private static int nextId = 1;

    /**
     * Constructor with only departmentName.
     * If valid, assigns an auto-incremented ID (e.g., D01) and sets the name.
     * If invalid, sets everything to null.
     */
    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
            this.departmentName = departmentName;
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }

    /**
     * Checks if a department name is valid.
     * A valid name cannot be null/empty and can only contain letters or spaces.
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char ch = departmentName.charAt(i);

            // Check if the character is NOT a letter and NOT a space
            if (!Character.isLetter(ch) && ch != ' ') {
                return false;
            }
        }

        return true;
    }

    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        }
    }

}

