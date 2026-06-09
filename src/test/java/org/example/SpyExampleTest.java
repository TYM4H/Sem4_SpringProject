package org.example;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

class SpyExampleTest {

    @Test
    void shouldVerifyAddCallOnSpyList() {
        List<String> realList = new ArrayList<>();
        List<String> spyList = spy(realList);

        spyList.add("Spring");
        spyList.add("Boot");

        assertEquals(2, spyList.size());
        assertEquals("Spring", spyList.get(0));

        verify(spyList).add("Spring");
        verify(spyList).add("Boot");
    }
}
