import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class FireDrillThreeTest {
    @Test
    public void testTaskFour(){
        int[] inputScores = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int[] expected = {10, 30, 50, 70, 90};
        int[] result = FireDrillThree.taskFour();
        assertArrayEquals(expected, result);

    }

    }
}