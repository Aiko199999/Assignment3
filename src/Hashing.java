import java.util.Arrays;

public class Hashing {
    private int[] table;
    private int size;

    public Hashing(int m) {
        this.size = m;
        table = new int[m];
        Arrays.fill(table, -1);
    }

    public void insert(int key) {
        int hash = key % size;

        for (int i = 0; i < size; i++) {
            int index = (hash + i) % size;

            if (table[index] == -1) {
                table[index] = key;
                System.out.println("Inserted " + key + " at index " + index);
                return;
            }
            System.out.println("Collision at index " + index + " for key " + key);
        }
        System.out.println("Table is full!");
    }

    public void display() {
        System.out.println("Final Table: " + Arrays.toString(table));
    }
}