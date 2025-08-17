import java.util.Arrays;

class HashTableQuadratic {
    private String[] table;

    public HashTableQuadratic() {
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


    // quadratic
    public void insert(String word) {
        int index = hash(word);
        int originalIndex = index;
        int i = 1;  // Start with i = 1 for the first probe
    
        // Use quadratic probing to find an empty slot
        while (table[index] != null) {
            index = (originalIndex + i * i) % 10;
            if (index == originalIndex) {
                throw new IllegalStateException("Hash table is full");
            }
            i++;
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
        HashTableQuadratic hashTable = new HashTableQuadratic();
        String[] words = {"cat", "dog", "bird", "fish", "lion", "cat"};

        for (String word : words) {
            hashTable.insert(word);
        }

        // Print the hash table contents
        hashTable.printTable();
    }
}
