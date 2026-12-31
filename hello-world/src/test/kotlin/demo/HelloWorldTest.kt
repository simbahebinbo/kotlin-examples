package demo

import kotlin.test.assertEquals
import org.junit.jupiter.api.Test

class HelloWorldTest {
    @Test fun testGetGreeting() {
        assertEquals("Hello, world!", getGreeting())
    }
}
