package boj;

import java.io.*;
import java.util.*;

public class BOJ_1325 {

    static List<List<Integer>> tree;
    static boolean[] visited;
    
    public static int bfs(int root) {

        Arrays.fill(visited, false);
        int count = 0;

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(root);
        visited[root] = true;

        while (!q.isEmpty()) {
            int curr = q.poll();
            for (Integer child : tree.get(curr)) {
                if (visited[child]){
                    continue;
                }

                q.offer(child);
                visited[child] = true;
                count++;
            }
        }

        return count;
    }


    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] count = new int[n];
        tree = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }
        visited = new boolean[n];

        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            tree.get(b - 1)
                .add(a - 1);
        }

        for (int i = 0; i < n; i++) {
            count[i] = bfs(i);
        }

        int max = -1;
        for (int i = 0; i < n; i++) {
            if (count[i] > max) {
                max = count[i];
            }
        }

        for (int i = 0; i < n; i++) {
            if (count[i] == max) {
                sb.append(i + 1).append(" ");
            }
        }

        System.out.print(sb);
    }
}