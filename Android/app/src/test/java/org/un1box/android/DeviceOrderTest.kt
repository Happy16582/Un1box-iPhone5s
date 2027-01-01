package org.un1box.android

import org.junit.Assert.assertEquals
import org.junit.Test

class DeviceOrderTest {
    private val ids = listOf("one", "two", "three")

    @Test fun movingUpAndDownChangesOnlyTheNeighboringPosition() {
        assertEquals(listOf("two", "one", "three"), movedDeviceOrder(ids, "one", 1))
        assertEquals(listOf("one", "three", "two"), movedDeviceOrder(ids, "three", -1))
    }

    @Test fun invalidMovesLeaveTheLibraryOrderUnchanged() {
        assertEquals(ids, movedDeviceOrder(ids, "one", -1))
        assertEquals(ids, movedDeviceOrder(ids, "three", 1))
        assertEquals(ids, movedDeviceOrder(ids, "missing", -1))
        assertEquals(ids, movedDeviceOrder(ids, "two", 0))
    }

    @Test fun iphone5sModelsAreLabeledAndBothBoardsResolveToItsShell() {\n        assertEquals("iPhone 5s", shortProductName("iPhone6,1"))\n        assertEquals("iPhone 5s", shortProductName("iPhone6,2"))\n        assertEquals(DeviceHardware.PHONE_5S, DeviceHardware.forBoard("n51ap"))\n        assertEquals(DeviceHardware.PHONE_5S, DeviceHardware.forBoard("n53ap"))\n    }\n\n    @Test fun originalIpodTouchIsLabeledAsFirstGeneration() {
        assertEquals("iPod touch 1G", shortProductName("iPod1,1"))
    }
}
