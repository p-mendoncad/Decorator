package org.example;

public abstract class AccessDecorator implements IAccessControl {
    protected IAccessControl wrappedAccess;

    public AccessDecorator(IAccessControl access) {
        this.wrappedAccess = access;
    }

    @Override
    public boolean hasPermission(String room) {
        return wrappedAccess.hasPermission(room);
    }

    @Override
    public String getAuthorizedRooms() {
        return wrappedAccess.getAuthorizedRooms();
    }
}