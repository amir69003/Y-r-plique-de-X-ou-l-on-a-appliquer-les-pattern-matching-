import fr.univ_lyon1.info.m1.tp_test.CharManipulator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.*;

// Pour hasKey, not, hasEntry, etc.
import static org.junit.jupiter.api.Assertions.*;
public class CharManipulatorTest {

        private CharManipulator manipulator;

        @BeforeEach
        public void setUp() {
            manipulator = new CharManipulator();
        }

        @Test
        public void orderNormalString() {
            assertThat(manipulator.invertOrder("A"),is("A"));
            assertThat(manipulator.invertOrder("AB"),is("BA"));
            assertThat(manipulator.invertOrder("ABCD"),is("DCBA"));
            assertThat(manipulator.invertOrder("321DCBA"),is("ABCD123"));
        }
        @Test
        public void invertNormalString(){
            assertThat(manipulator.invertCase("a"),is("A"));
            assertThat(manipulator.invertCase("AbCd"),is("aBcD"));
        }

        @Test
        public void invertEmptyString(){
            assertThat(manipulator.invertCase(""),is(""));

        }
        @Test
        public void orderEmptyString()
        {
            assertThat(manipulator.invertOrder(""),is(""));
        }
        @Test
        public void removePatternNormalString(){
            //assertEquals("cc", manipulator.removePattern("coucou", "ou"));
            //assertEquals("", manipulator.removePattern("coucou", "cou"));
            assertEquals("",manipulator.removePattern("aabb", "ab"));

        }

    @Test
    public void testMap() {
        // Given
        Map<String, Integer> map = new HashMap<>();

        // When
        map.put("Foo", 42);

        // Then
        //assertThat(map, hasKey("Foo"));
        //assertThat(map, not(hasKey("Bar")));
        //assertThat(map, hasEntry("Foo", 42));
    }

    @Test
    public void testList() {
        // Given
        List<String> list = new ArrayList<>();

        // When
        list.add("Bar");

        // Then
        //assertThat(list, contains("Foo"));
    }

}



