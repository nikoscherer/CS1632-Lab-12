import java.util.Random;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        int[] sizes = {1000, 10000, 100000};
        int k = 10000;

        Random rand = new Random();
        for (int N : sizes) {
            int total_time_bst = 0;
            int total_time_map = 0;

            for (int count = 0; count < 10; count++) {
                TreeMap<Integer, Integer> map = new TreeMap<Integer, Integer>();
                BinarySearchTree bst = new BinarySearchTree();

                for (int i = 0; i < N; i++) {
                    int val = rand.nextInt(k) - 1;

                    bst.insert(new Node(val));
                    map.put(val, val);
                }

                int find_val = rand.nextInt(k) - 1;

                long startTimeBST = System.nanoTime();
                bst.search(find_val);
                long endTimeBST = System.nanoTime();

                total_time_bst += (endTimeBST - startTimeBST);

                long startTimeMap = System.nanoTime();
                bst.search(find_val);
                long endTimeMap = System.nanoTime();

                total_time_map += (endTimeMap - startTimeMap);
            }

            System.out.println("N = " + N);
            System.out.println("Average time (BST): " + total_time_bst / 10.0 + "ns");
            System.out.println("Average time (Map): " + total_time_map / 10.0 + "ns");
            System.out.println();
        }
    }
}
