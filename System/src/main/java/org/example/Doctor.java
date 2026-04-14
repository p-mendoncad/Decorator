package org.example;

public class Doctor {
    private IAccessControl accessLevel;
    private boolean hasAccess;

    public Doctor(IAccessControl accessLevel) {
        this.accessLevel = accessLevel;
    }
    public String checkAccess(String room) {
        this.hasAccess = accessLevel.hasPermission(room);

        if (this.hasAccess) {
            return "Doctor authorized for " + room + ".";
        }
        return "Access denied for " + room + ". Current permissions: [" + accessLevel.getAuthorizedRooms() + "]";
    }
}