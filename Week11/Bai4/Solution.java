import java.io.*;
import java.util.*;
public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] firstLine = br.readLine().trim().split("\\s+");
        int n = Integer.parseInt(firstLine[0]);
        int k = Integer.parseInt(firstLine[1]);
        String[] arrStr = br.readLine().trim().split("\\s+");
        HashSet<Integer> set = new HashSet<>(n * 2);
        for (int i = 0; i < n; i++) {
            set.add(Integer.parseInt(arrStr[i]));
        }
        int count = 0;
        for (int x : set) {
            if (set.contains(x - k)) {
                count++;
            }
        }
        System.out.println(count);
    }
}