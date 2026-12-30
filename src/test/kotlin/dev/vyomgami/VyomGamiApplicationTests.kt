package dev.vyomgami

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class VyomGamiApplicationTests {

    @Test
    fun applicationUsesExpectedPackage() {
        assertEquals("dev.vyomgami", VyomGamiApplication::class.java.packageName)
    }
}
