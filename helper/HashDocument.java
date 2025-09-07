import java.util.*;

/**
 * Class of a hashmap of words in a document,
 * with words as keys and WordFrequencys as values,
 * contains way to manipulate data in hashmap.
 * 
 * @author  Tyler Acheson
 * @version Feb 10, 2025
 */
public class HashDocument {
    //Variables for title of document, hashmap and word count
    private String title;
    private HashMap<String, WordFrequency> map;
    private int wordCount;
    private int uniqueWordCount;

    /**
     * Constructor for HashDocument.
     * @param title - title of document.
     * @param content - content for hashmap.
     */
    public HashDocument(String title, String content)
    {
        this.wordCount = 0;
        this.uniqueWordCount = 0;
        this.title = title;
        this.map = new HashMap<>();
        processWords(content);
    }

    /**
     * Getter method for title.
     * @return String - title of document.
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * Breaks up content into words, skipping punctuations
     * and keeping only words that have more than 3 characters.
     * @param content - all the text from a file to be processed.
     */
    private void processWords(String content) {
        // Use regular expression to pick up words only
        String[] words = content.split("\\W+");
        for (String word : words) {
            // and process only words longer than 3 characters
            if (word.length() > 3) {
                addWord(word.toLowerCase());
            }
        }
    }

    /**
     * Checks if a word exists in the hashmap,
     * if it does then count is incremented,
     * if not then it adds word to hashmap.
     * @param w - word to be added.
     */
    public void addWord(String w) {
        //If word exists increment count
        if(contains(w)){
            map.get(w).increment();
            //Increment wordCount every time a word frequency count is incremeneted
            wordCount++;
        } else{ //Otherwise create wordFrequency object and add to map
            WordFrequency temp = new WordFrequency(w);
            map.put(w, temp);
            //Increment uniqueWordCount and wordCount every time a word is added
            wordCount++;
            uniqueWordCount++;
        }
    }

    /**
     * Method to check if doc contains word.
     * @param w - word to check.
     * @return boolean - true if word is in doc.
     */
    public boolean contains(String w) {
        return map.containsKey(w);
    }

    /**
     * Method that returns the count of word.
     * @param w - word to get frequency of.
     * @return int - frequeny of word.
     */
    public int frequency(String w) {
        //If w is in map, return count
        if(contains(w)){
            return map.get(w).getCount();
        } else{ // return 0 if w is not in map
            return 0;
        }
    }

    /**
     * Returns unique word count.
     * @return int - num of unique words.
     */
    public int numUniqueWordsInTable() {
        return uniqueWordCount;
    }

    /**
     * Returns word count.
     * @return int - num of words.
     */
    public int totalNumOfWords() {
        return wordCount;
    }

    /**
     * Finds the word with the highest count and returns it.
     * @return String - highest count word.
     */
    public String mostCommonWord() {
        //Creating temp WordFrequency to test values against and string to return
        WordFrequency temp = new WordFrequency("temp");
        String mostCommon = "temp";

        //Loops through map and finds largest count word
        for (WordFrequency wf : map.values()){
            //If count higher than 1 is found replace temp with new WF and keep testing
            if(wf.getCount() > temp.getCount()){
                mostCommon = wf.getWord();
                temp = wf;
            }
        }

        //Return most common word
        return mostCommon;
    }

    /**
     * Compute the term frequency of a given word.
     * @param w - word to compute.
     * @return double - value of term frequency.
     */
    public double termFrequency(String w) {
        //If word is in map return ratio of word vs total words
        if(contains(w)){
            return (double) frequency(w)/totalNumOfWords();
        } else { //If word isnt in map return 0
            return 0;
        }
    }

}
