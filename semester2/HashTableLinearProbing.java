import java.util.Arrays;

class HashTableLinearProbing {
    private String[] table;

    public HashTableLinearProbing() {
        table = new String[10];
        Arrays.fill(table, null);
    }

    // Calculate the hash code using the given formula
    private int hash(String word) {
        int hash = 0;
        int length = word.length();
        int wordle = word.length() - 1; // Initialize wordle to the highest exponent
    
        for (int i = 0; i < length; i++) {
            int charIndex = word.charAt(i) - 'a'; // Get the character index starting from 0
            hash += charIndex * Math.pow(27, wordle);
            wordle -= 1; // Decrease wordle for the next character position
        }
        return hash % 10; // Return the index in the table
    }

    // Insert a word into the hash table using linear probing
    public void insert(String word) {
        int index = hash(word);
        int originalIndex = index;

        while (table[index] != null) {
            index = (index + 1) % 10;
            if (index == originalIndex) {
                throw new IllegalStateException("Hash table is full");
            }
        }
        table[index] = word;
    }

    // Retrieve a word from the hash table using linear probing
    public boolean contains(String word) {
        int index = hash(word);
        int originalIndex = index;

        while (table[index] != null) {
            if (table[index].equals(word)) {
                return true;
            }
            index = (index + 1) % 10;
            if (index == originalIndex) {
                break; // Avoid infinite loop
            }
        }
        return false;
    }

    // Print the hash table for demonstration
    public void printTable() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Index " + i + ": " + table[i]);
        }
    }

    public static void main(String[] args) {
        HashTableLinearProbing hashTable = new HashTableLinearProbing();
        String[] words = {"cat", "dog", "bird", "fish", "lion", "cat"};

        for (String word : words) {
            hashTable.insert(word);
        }

        for (String word : words) {
            System.out.println("Contains '" + word + "': " + hashTable.contains(word));
        }

        // Print the hash table contents
        hashTable.printTable();
    }
}
