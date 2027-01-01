package boj;
import java.io.*;
import java.util.*;

public class BOJ_13335 {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int w = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());

        int[] trucks = new int[n];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            trucks[i] = Integer.parseInt(st.nextToken());
        }

        int windowRight = 0;
        int weightSum = trucks[0];
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < w - 1; i++) {
            q.offer(0);
        }
        q.offer(trucks[windowRight]);
        
        int shortestTime = w + n;
        
        while (windowRight < n - 1) {
            weightSum -= q.poll();
            int nextTruck = trucks[windowRight + 1];

            if (weightSum + nextTruck > L) {
                q.offer(0);
                shortestTime++;
            }

            if (weightSum + nextTruck <= L) {
                q.offer(trucks[++windowRight]);
                weightSum += trucks[windowRight];
            }
        }

        System.out.print(shortestTime);
    }
}