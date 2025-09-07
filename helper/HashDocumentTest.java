import org.junit.*;
import static org.junit.Assert.*;

/**
 * Class to test HashDocument.
 */
public class HashDocumentTest {
    // Object to be tested
    private HashDocument runner;

    /**
     * setup() method, runs before each test method below.
     * Use this method to recreate the objects needed for
     * testing your class.
     * 
     * Steup method will test process words and add word.
     */
    @Before
    public void setup() {
        runner = new HashDocument("Gettysburg",
        "Four score and seven years ago our fathers brought forth, upon this continent,"+
        " a new nation, conceived in liberty, and dedicated to the proposition that \"all"+
        " men are created equal.\"\"\nNow we are engaged in a great civil war, testing"+
        "whether that nation, or any nation so conceived, and so dedicated, can long"+
        " endure. We are met on a great battle field of that war. We have come to dedicate"+
        " a portion of it, as a final resting place for those who died here, that the"+
        " nation might live. This we may, in all propriety do. But, in a larger sense,"+
        " we can not dedicate -- we can not consecrate -- we can not hallow, this ground"+
        " -- The brave men, living and dead, who struggled here, have hallowed it, far"+
        " above our poor power to add or detract. The world will little note, nor long"+
        " remember what we say here; while it can never forget what they did here.\n It"+
        " is rather for us, the living, to stand here, we here be dedicated to the great"+
        " task remaining before us -- that, from these honored dead we take increased"+
        " devotion to that cause for which they here, gave the last full measure of"+
        " devotion -- that we here highly resolve these dead shall not have died in vain;"+
        " that the nation, shall have a new birth of freedom, and that government of the"+
        " people by the people for the people, shall not perish from the earth.\n");
    }

    /**
     * Tests getTitle method.
     */
    @Test
    public void testGetTitle(){
        assertEquals("Gettysburg", runner.getTitle());
    }

    /**
     * Tests addWord with word not in map and tests contains method.
     */
    @Test
    public void testAddWord(){
        runner.addWord("test");
        assertTrue(runner.contains("test"));
    }

    /**
     * Tests frequency method.
     */
    @Test
    public void testFrequency(){
        assertEquals(1, runner.frequency("score"));
    }

    /**
     * Tests frequency with word not in map.
     */
    @Test
    public void testFrequencyBad(){
        assertEquals(0, runner.frequency("test"));
    }

    /**
     * Tests uniqueWords method.
     */
    @Test
    public void testUniqueWords(){
        runner = new HashDocument("test", "word word word test test test test");
        assertEquals(2, runner.numUniqueWordsInTable());
    }

    /**
     * Test totalWords method.
     */
    @Test
    public void testTotalWords(){
        runner = new HashDocument("test", "word word word test test test test");
        assertEquals(7, runner.totalNumOfWords());
    }

    /**
     * Tests mostCommon method.
     */
    @Test
    public void testMostCommon(){
        assertEquals("that", runner.mostCommonWord());
    }

    /**
     * Tests termFrequency method.
     */
    @Test
    public void testTermFrequency(){
        runner = new HashDocument("test", "word word word test test test test");
        assertEquals(0.42, runner.termFrequency("word"), 0.01);
    }

    /**
     * Tests termFrequency method with word not in map.
     */
    @Test
    public void testTermFrequencyBad(){
        assertEquals(0, runner.termFrequency("test"), 0.1);
    }
}
