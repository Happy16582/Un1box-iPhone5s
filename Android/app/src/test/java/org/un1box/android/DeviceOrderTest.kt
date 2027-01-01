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

    @Test fun iphone5sModelsAreLabeledAndBothBoardsResolveToItsShell() {
        assertEquals("iPhone 5s", shortProductName("iPhone6,1"))
        assertEquals("iPhone 5s", shortProductName("iPhone6,2"))
        assertEquals(DeviceHardware.PHONE_5S, DeviceHardware.forBoard("n51ap"))
        assertEquals(DeviceHardware.PHONE_5S, DeviceHardware.forBoard("n53ap"))
        assertEquals("Apple A7 + M7", boardSpecs("n51ap")?.chip)
        assertEquals("Apple A7 + M7", boardSpecs("n53ap")?.chip)
        assertEquals(DeviceHardware.PHONE_5S.skin.width, DeviceSkin.forBoard("n53ap").width)
        assertEquals(true, DeviceSkin.forBoard("n53ap").touchId)
    }

    @Test fun originalIpodTouchIsLabeledAsFirstGeneration() {
        assertEquals("iPod touch 1G", shortProductName("iPod1,1"))
    }
}
