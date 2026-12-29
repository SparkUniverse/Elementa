package gg.essential.elementa.unstable.state.v2.collections

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class MutableTrackedSetTest {
    @Test
    fun testAddAllWithDuplicates() {
        val original = MutableTrackedSet(mutableSetOf(1))
        val result = original.addAll(listOf(2, 1, 3, 2))

        assertEquals(listOf(1, 2, 3), result.toList())
        assertEquals(listOf(TrackedSet.Add(2), TrackedSet.Add(3)), result.getChangesSince(original).toList())
    }

    @Test
    fun testRemoveAllWithDuplicates() {
        val original = MutableTrackedSet(mutableSetOf(1, 2))
        val result = original.removeAll(listOf(2, 3, 2))

        assertEquals(listOf(TrackedSet.Remove(2)), result.getChangesSince(original).toList())
        assertEquals(listOf(TrackedSet.Add(2)), original.getChangesSince(result).toList())
    }
}
