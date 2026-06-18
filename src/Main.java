import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void solve(Scanner in) {
        int n = in.nextInt();
        int q = in.nextInt();
        in.nextLine(); // Consume the newline
        String s = in.nextLine();

        int[] a = new int[q];
        for (int i = 0; i < q; i++) {
            a[i] = in.nextInt();
        }

        int A = 0, B = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'A') A++;
            else B++;
        }

        char last = s.charAt(0);
        int cur = 1;
        List<char[]> seq = new ArrayList<>();

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == last) {
                cur++;
            } else {
                seq.add(new char[]{last, (char) cur});
                cur = 1;
                last = s.charAt(i);
            }
        }
        if (cur != 0) {
            seq.add(new char[]{last, (char) cur});
        }

        if (B == 0) {
            for (int i = 0; i < q; i++) {
                System.out.println(a[i]);
            }
        } else {
            for (int i = 0; i < q; i++) {
                long ans = 0;
                int remaining = a[i];

                while (remaining > 0) {
                    for (char[] j : seq) {
                        if (remaining == 0) break;

                        if (j[0] == 'A') {
                            int mn = Math.min(j[1], remaining);
                            ans += mn;
                            remaining -= mn;
                        } else { // 'B'
                            if (remaining == 0) break;

                            // Calculate how many times we can divide by 2
                            int x = remaining;
                            int p = 0;
                            while (x > 0) {
                                x /= 2;
                                p++;
                            }

                            int mn = Math.min(p, j[1]);
                            ans += mn;

                            // Divide remaining by 2^mn
                            for (int power = 0; power < mn; power++) {
                                remaining /= 2;
                            }
                        }
                    }
                }
                System.out.println(ans);
            }
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        for (int i = 0; i < t; i++) {
            solve(in);
        }
        in.close();
    }
}