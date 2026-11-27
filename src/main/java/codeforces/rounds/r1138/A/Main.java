package codeforces.rounds.r1138.A;

import java.io.*;
import java.util.StringTokenizer;

public class Main {

    public record Pair<F, S>(F first, S second) {}

    public static final class FastReader {
        private final BufferedReader inputStream;

        private StringTokenizer stringTokenizer = null;

        public FastReader(final InputStream inputStream) {
            this.inputStream = new BufferedReader(new InputStreamReader(inputStream));
        }

        public FastReader(final Reader reader) {
            this.inputStream = new BufferedReader(reader);
        }


        public String next() {
            if (stringTokenizer == null || !stringTokenizer.hasMoreTokens()) {
                try {
                    stringTokenizer = new StringTokenizer(inputStream.readLine());
                } catch (IOException e) {
                    throw new RuntimeException(e); // just rethrow it with unchecked exception
                }
            }

            return stringTokenizer.nextToken();
        }

        public int nextInt() {
            return Integer.parseInt(next());
        }

        public long nextLong() {
            return Long.parseLong(next());
        }

        public double nextDouble() {
            return Double.parseDouble(next());
        }

    }

    public static final FastReader fr = new FastReader(System.in);

    public static void solution() throws IOException {
        int l = fr.nextInt(), a = fr.nextInt(), b = fr.nextInt();
        int[] pa = new int[l];
        int[] pb = new int[l];

        int m = 0;
        while (pa[(a * m) % l] != 1) {
            pa[(a * m) % l] = 1;
            m++;
        }

        m = 0;
        while (pb[(b * m) % l] != 1) {
            pb[(b * m) % l] = 1;
            m++;
        }

        int count = 0;
        for (int i = 0; i < l; i++) {
            if (pa[i] == 1 && pb[i] == 1) {
                count++;
            }
        }

        System.out.println(count);

    }

    public static void main(String[] args) throws IOException {
        int t = fr.nextInt();
        for (int i = 0; i < t; i++) {
            solution();
        }
    }
}