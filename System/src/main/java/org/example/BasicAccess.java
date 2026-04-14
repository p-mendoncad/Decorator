package org.example;

public class BasicAccess implements IAccessControl {
    @Override
    public boolean hasPermission(String room) {
        return room.equalsIgnoreCase("Reception");
    }

    @Override
    public String getAuthorizedRooms() {
        return "Reception";
    }
}