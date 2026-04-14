package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AccessTest {

    @Test
    @DisplayName("Should only allow access to Reception with BasicAccess")
    void shouldOnlyAccessReceptionWithBasicAccess() {
        IAccessControl basic = new BasicAccess();
        Doctor doc = new Doctor(basic);
        Assertions.assertTrue(doc.checkAccess("Reception").contains("authorized"));
        Assertions.assertTrue(doc.checkAccess("Laboratory").contains("Access denied"));
        Assertions.assertTrue(doc.checkAccess("Surgery").contains("Access denied"));
    }

    @Test
    @DisplayName("Should allow access to Lab and Reception when decorated")
    void shouldAccessLabAndReceptionWhenDecoratedWithLab() {
        // Decorating: PharmacyPermission -> BasicAccess
        IAccessControl access = new LabAccess(new BasicAccess());
        Doctor doc = new Doctor(access);

        Assertions.assertTrue(doc.checkAccess("Laboratory").contains("authorized"));
        Assertions.assertTrue(doc.checkAccess("Reception").contains("authorized"));
        Assertions.assertTrue(doc.checkAccess("Surgery").contains("Access denied"));
    }

    @Test
    @DisplayName("Should allow access to Surgery room and Reception when decorated")
    void shouldAccessSurgeryAndReceptionWhenDecoratedWithSurgery() {
        IAccessControl access = new SurgeryRoomAccess(new BasicAccess());
        Doctor doc = new Doctor(access);

        Assertions.assertTrue(doc.checkAccess("Laboratory").contains("Access denied"));
        Assertions.assertTrue(doc.checkAccess("Reception").contains("authorized"));
        Assertions.assertTrue(doc.checkAccess("Surgery").contains("authorized"));
    }

    @Test
    @DisplayName("Should allow access to ANY room with MasterPermission")
    void shouldHaveTotalAccessWithMasterPermission() {
        IAccessControl master = new MasterAccess(new BasicAccess());
        Doctor doc = new Doctor(master);

        Assertions.assertTrue(doc.checkAccess("Reception").contains("authorized"));
        Assertions.assertTrue(doc.checkAccess("Laboratory").contains("authorized"));
        Assertions.assertTrue(doc.checkAccess("Surgery").contains("authorized"));
    }

    @Test
    @DisplayName("Should correctly list all accumulated rooms in the log")
    void shouldListAccumulatedRoomsCorrectly() {
        IAccessControl complexAccess = new SurgeryRoomAccess( new LabAccess(new BasicAccess()));

        String roomsLog = complexAccess.getAuthorizedRooms();

        Assertions.assertTrue(roomsLog.contains("Reception"));
        Assertions.assertTrue(roomsLog.contains("Laboratory"));
        Assertions.assertTrue(roomsLog.contains("Surgery"));
    }

    @Test
    @DisplayName("Master access should return the specific total access message")
    void masterShouldReturnTotalAccessMessage() {
        IAccessControl master = new MasterAccess(new BasicAccess());
        Assertions.assertEquals("ALL AREAS (MASTER ACCESS)", master.getAuthorizedRooms());
    }
}