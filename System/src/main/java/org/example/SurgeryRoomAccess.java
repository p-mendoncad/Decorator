package org.example;

public class SurgeryRoomAccess extends AccessDecorator {
    public SurgeryRoomAccess(IAccessControl access) { super(access); }

    @Override
    public boolean hasPermission(String room) {
        return room.equalsIgnoreCase("Surgery") || super.hasPermission(room);
    }

    @Override
    public String getAuthorizedRooms() {
        return super.getAuthorizedRooms() + ", Surgery";
    }
}