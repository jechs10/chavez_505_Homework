import java.util.*;
import java.io.*;

public class Main {

    static long[] representatives;

    static long countRings(long T, long X) {
        long total = 0;
        for (long t : representatives) {
            if (t <= T) {
                total += (T - t) / X + 1;
            }
        }
        return total;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long N = Long.parseLong(st.nextToken());
        long X = Long.parseLong(st.nextToken());
        long K = Long.parseLong(st.nextToken());

        st = new StringTokenizer(br.readLine());
        Map<Long, Long> groups = new HashMap<>();
        for (int i = 0; i < N; i++) {
            long t = Long.parseLong(st.nextToken());
            long r = t % X;
            if (!groups.containsKey(r) || t < groups.get(r)) {
                groups.put(r, t);
            }
        }

        representatives = new long[groups.size()];
        int idx = 0;
        for (long v : groups.values()) {
            representatives[idx++] = v;
        }

        long lo = 1;
        long hi = (long) 2e18;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countRings(mid, X) >= K) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        System.out.println(lo);
    }
}
