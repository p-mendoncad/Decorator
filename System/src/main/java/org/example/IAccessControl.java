package org.example;

public interface IAccessControl {
    boolean hasPermission(String room);
    String getAuthorizedRooms();
}
