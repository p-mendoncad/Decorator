package org.example;

public class MasterAccess extends AccessDecorator {

    public MasterAccess(IAccessControl access) {
        super(access);
    }

    @Override
    public boolean hasPermission(String room) {
        return true;
    }

    @Override
    public String getAuthorizedRooms() {
        return "ALL AREAS (MASTER ACCESS)";
    }
}