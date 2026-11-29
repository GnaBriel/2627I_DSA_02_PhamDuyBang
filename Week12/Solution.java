import java.io.*;
import java.util.*;
public class Solution {
    private static final int INF = Integer.MAX_VALUE;
    private static BufferedReader br;
    private static int nextInt() throws IOException {
        int c = br.read();
        while (c <= 32) { 
            if (c == -1) return -1;
            c = br.read();
        }
        int res = 0;
        while (c > 32) {
            res = res * 10 + (c - '0');
            c = br.read();
        }
        return res;
    }
    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = nextInt();
        while (t-- > 0) {
            int n = nextInt();
            int m = nextInt();
            int[][] adj = new int[n + 1][n + 1];
            for (int i = 1; i <= n; i++) {
                Arrays.fill(adj[i], INF);
            }
            for (int i = 0; i < m; i++) {
                int u = nextInt();
                int v = nextInt();
                int w = nextInt();
                if (w < adj[u][v]) {
                    adj[u][v] = w;
                    adj[v][u] = w;
                }
            }

            int start = nextInt();
            int[] dist = new int[n + 1];
            boolean[] visited = new boolean[n + 1];
            Arrays.fill(dist, INF);
            dist[start] = 0;

            for (int i = 1; i <= n; i++) {
                int u = -1;
                int minDist = INF;
                for (int j = 1; j <= n; j++) {
                    if (!visited[j] && dist[j] < minDist) {
                        minDist = dist[j];
                        u = j;
                    }
                }
                if (u == -1) break;
                visited[u] = true;
                for (int v = 1; v <= n; v++) {
                    if (!visited[v] && adj[u][v] != INF) {
                        int newDist = dist[u] + adj[u][v];
                        if (newDist < dist[v]) {
                            dist[v] = newDist;
                        }
                    }
                }
            }
            for (int i = 1; i <= n; i++) {
                if (i == start) continue;
                sb.append(dist[i] == INF ? -1 : dist[i]).append(' ');
            }
            sb.append('\n');
        }
        System.out.print(sb.toString());
    }
}