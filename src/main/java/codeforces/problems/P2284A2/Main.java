package codeforces.problems.P2284A2;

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
        // (a1 + a2 + ... + an-1) * an = a1an + a2an + ...
        // (a1 + a2 + ... + an/2) * (an/2+1 + ... + an) = a1an/2+1 + a2an/2+11 + ... +
        int n = fr.nextInt();
        int[] a = new int[25];
        for (int i = 0; i < n; i++) {
            a[fr.nextInt()]++;
        }

        long A = 0;
        long B = 0;
        for (int i = 24; i >= 0; i--) {
            for (int j = 0; j < a[i]; j++) {
                if (A >= B) {
                    B += (long) Math.pow(2, i);
                } else {
                    A += (long) Math.pow(2, i);
                }
            }
        }

        System.out.println(A * B);

    }

    public static void main(String[] args) throws IOException {
        int t = fr.nextInt();
        for (int i = 0; i < t; i++) {
            solution();
        }
    }
}