package codeforces.rounds.educational.r197.B;

import java.io.*;
import java.util.Arrays;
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
        // a1 + a2 + ... + am = 2^n => 000..010...00 64 битное число
        // m 5

        // 9 27 270 540

        // 00001111111111111111111111111111

        // Конечный результат - число с одним единственным единичным битом в бинарном представлении
        // НОД последовательности это a1
        // ai - 64 битное
        // Максимальноее выходное числоа -> 2^60

        // 0000000000000000000000
        // 0000000000000000000001

        /*

        n = 1 k = 1 -> 2^n An : k = 1 => 2^n

        n , k != 1

        n = 1 k = 2

        00000010
        00000001
        00000011

        n = 7 k = 2
        10000000
        00000001
        10000001

        n = 7 k = 3
        10000000
        00000010
        00000110
        10000100

        10000000
        00000001
        00000011
        10000010


        n = 2 k = 4
        00000100


         */

        int n = fr.nextInt(), k = fr.nextInt();

        if (k == 1) {
            System.out.println("YES\n" + (1 << n));
        }

        if (k == 2) {
            System.out.println("YES\n1 " + ((1 << n) + 1));
        }


    }

    public static void main(String[] args) throws IOException {
        int t = fr.nextInt();
        for (int i = 0; i < t; i++) {
            solution();
        }
    }
}