import java.util.Arrays;

class HashTableDouble {
    private String[] table;

    public HashTableDouble() {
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

    // stepside
    public void insert(String word) {
        int index = hash(word);
        int originalIndex = index;
        int stepSize = 200 - (hash(word) % 200); // Second hash function
    
        // Use double hashing to find an empty slot
        while (table[index] != null) {
            index = (index + stepSize) % 10;
            if (index == originalIndex) {
                throw new IllegalStateException("Hash table is full");
            }
        }
        table[index] = word;
    }

    // Print the hash table for demonstration
    public void printTable() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Index " + i + ": " + table[i]);
        }
    }

    public static void main(String[] args) {
        HashTableDouble hashTable = new HashTableDouble();
        String[] words = {"cat", "cat", "cat", "cat", "cat", "dog"};

        for (String word : words) {
            hashTable.insert(word);
        }

        // Print the hash table contents
        hashTable.printTable();
    }
}
