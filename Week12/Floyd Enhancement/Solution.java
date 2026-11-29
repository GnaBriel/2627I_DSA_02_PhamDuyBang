import java.io.*;
import java.util.*;
public class FloydImproved {
    private static final int INF = 1_000_000_000;
    private static BufferedReader br;
    private static int nextInt() throws IOException {
        int c = br.read();
        while (c <= 32) {
            if (c == -1) return -1;
            c = br.read();
        }
        int sign = 1;
        if (c == '-') {
            sign = -1;
            c = br.read();
        }
        int res = 0;
        while (c > 32) {
            res = res * 10 + (c - '0');
            c = br.read();
        }
        return res * sign;
    }
    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        int n = nextInt();
        int m = nextInt();
        int[][] dist = new int[n + 1][n + 1];
        int[][] next = new int[n + 1][n + 1];
        // Khởi tạo ma trận khoảng cách và ma trận truy vết
        for (int i = 1; i <= n; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(next[i], -1);
            dist[i][i] = 0;
            next[i][i] = i;
        }
        // Đọc danh sách cạnh (giả sử đồ thị có hướng; nếu vô hướng thì thêm chiều ngược lại)
        for (int i = 0; i < m; i++) {
            int u = nextInt();
            int v = nextInt();
            int w = nextInt();
            // Lọc cạnh song song: chỉ giữ lại cạnh có trọng số nhỏ nhất
            if (w < dist[u][v]) {
                dist[u][v] = w;
                next[u][v] = v; // Đi trực tiếp từ u sang v
            }
        }
        // Thuật toán Floyd-Warshall cải tiến
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                // Nếu không có đường từ i -> k hoặc i == k thì bỏ qua cả vòng lặp j
                if (i == k || dist[i][k] == INF) continue;
                for (int j = 1; j <= n; j++) {
                    if (j == k || dist[k][j] == INF) continue;
                    int newDist = dist[i][k] + dist[k][j];
                    if (newDist < dist[i][j]) {
                        dist[i][j] = newDist;
                        // Muốn từ i -> j thì đi theo hướng từ i -> k
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
        // Kiểm tra chu trình âm (tùy chọn nếu đồ thị có trọng số âm)
        for (int i = 1; i <= n; i++) {
            if (dist[i][i] < 0) {
                System.out.println("Đồ thị tồn tại chu trình âm!");
                return;
            }
        }
        // Truy vấn đường đi ngắn nhất
        int q = nextInt(); // Số lượng truy vấn
        StringBuilder sb = new StringBuilder();
        while (q-- > 0) {
            int u = nextInt();
            int v = nextInt();
            if (next[u][v] == -1) {
                sb.append("Không có đường đi từ ").append(u).append(" đến ").append(v).append('\n');
            } else {
                sb.append("Độ dài ngắn nhất (").append(u).append(" -> ").append(v).append("): ").append(dist[u][v]).append(" | Đường đi: ");
                // Truy vết cực gọn bằng vòng lặp while
                int curr = u;
                sb.append(curr);
                while (curr != v) {
                    curr = next[curr][v];
                    sb.append(" -> ").append(curr);
                }
                sb.append('\n');
            }
        }
        System.out.print(sb.toString());
    }
}