package org.example;

public class LabAccess extends AccessDecorator {
    public LabAccess(IAccessControl access) { super(access); }

    @Override
    public boolean hasPermission(String room) {
        return room.equalsIgnoreCase("Laboratory") || super.hasPermission(room);
    }

    @Override
    public String getAuthorizedRooms() {
        return super.getAuthorizedRooms() + ", Laboratory";
    }
}
