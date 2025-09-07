/**
 * Class stores a single word and its count.
 * 
 * @author  Tyler Acheson
 * @version February 10, 2025
 */
public class WordFrequency implements Comparable<WordFrequency> {
    //Define varibales.
    private String word;
    private int count;

    /**
     * Constructor for the WordFrequency object.
     * @param w - Word to be checked for frequency.
     */
    public WordFrequency(String w){
        word = w;
        count = 1;
    }

    /**
     * Getter method for the word variable.
     * @return string - word that is being counted.
     */
    public String getWord(){
        return this.word;
    }

    /**
     * Getter method for the count variable.
     * @return int - count of word.
     */
    public int getCount(){
        return this.count;
    }

    /**
     * Increments count by 1 when called.
     */
    public void increment(){
        count ++;
    }

    /**
     * CompareTo method for comparing words.
     * @param other - other word to be compared.
     * @return int - result of comparison.
     */
    @Override
    public int compareTo(WordFrequency other){
        //Int for the string comparison
        int wordComparison = this.word.toLowerCase().compareTo(other.word.toLowerCase());

        //Compare words, return string comparison value if not equal
        if(wordComparison == 0){
            return Integer.compare(other.count, this.count);
        } else{
            return wordComparison;
        }
    }
}
