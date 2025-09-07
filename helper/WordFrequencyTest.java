import org.junit.*;
import static org.junit.Assert.*;

/**
 * Class to test the WordFrequency class.
 */
public class WordFrequencyTest {
    // Object to be tested
    private WordFrequency runner;

    /**
     * setup() method, runs before each test method below.
     * Use this method to recreate the objects needed for
     * testing your class.
     */
    @Before
    public void setup() {
        runner = new WordFrequency("Hello");
    }

    /**
     * Tests getWord method.
     */
    @Test
    public void testGetWord(){
        assertEquals("Hello", runner.getWord());
    }

    /**
     * Tests getCount method.
     */
    @Test
    public void testGetCount(){
        assertEquals(1, runner.getCount());
    }

    /**
     * Tests increment method.
     */
    @Test
    public void testIncerement(){
        runner.increment();
        assertEquals(2, runner.getCount());
    }

    /**
     * Tests compareTo method with same string and count.
     */
    @Test
    public void testCompareToEqual(){
        WordFrequency test = new WordFrequency("Hello");
        assertEquals(0, runner.compareTo(test));
        assertEquals(0, runner.compareTo(runner));
    }

    /**
     * Tests compareTo method with different strings.
     */
    @Test
    public void testCompareToDifStrigns(){
        WordFrequency test = new WordFrequency("Hell");
        assertEquals(1, runner.compareTo(test));
    }

    /**
     * Tests compareTo method with different count.
     */
    @Test
    public void testCompareToTestLargeCount(){
        WordFrequency test = new WordFrequency("Hello");
        test.increment();
        assertEquals(1, runner.getCount());
        assertEquals(2, test.getCount());
        assertEquals(1, runner.compareTo(test));
    }

    /**
     * Tests compareTo method with different count.
     */
    @Test
    public void testCompareToTestSmallCount(){
        WordFrequency test = new WordFrequency("Hello");
        runner.increment();
        assertEquals(2, runner.getCount());
        assertEquals(1, test.getCount());
        assertEquals(-1, runner.compareTo(test));
    }
}