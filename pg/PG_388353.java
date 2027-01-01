import java.util.*;

public class PG_388353 {

    public static void main(String[] args) {

        Solution sol = new PG_388353().new Solution();
        // System.out.println(sol.solution());
    }

    class Solution {
        int n, m;
        char[][] board;
        boolean[][] visited;
        
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        
        boolean isIn(int r, int c) {
            return r >= 0 && r < n + 2 && c >= 0 && c < m + 2;
        }
        
        record Point(int x, int y) {}
        
        public boolean bfs(int startR, int startC, int targetR, int targetC, char targetChar) {
            for (int i = 0; i < n + 2; i++) {
                Arrays.fill(visited[i], false);
            }
            
            Queue<Point> q = new ArrayDeque<>();
            q.offer(new Point(startR, startC));
            visited[startR][startC] = true;
            
            while (!q.isEmpty()) {
                Point p = q.poll();
                int r = p.x();
                int c = p.y();
                
                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];
                    
                    if (nr == targetR && nc == targetC)
                        return true;
                    
                    if (!isIn(nr, nc)) continue;
                    if (visited[nr][nc]) continue;
                    if (board[nr][nc] != 0) continue;
                    
                    q.offer(new Point(nr, nc));
                    visited[nr][nc] = true;
                }
            }
            
            return false;
        }
        
        public int solution(String[] storage, String[] requests) {
            n = storage.length;
            m = storage[0].length();
            board = new char[n+2][m+2];
            visited = new boolean[n+2][m+2];
            
            Map<Point, Character> container = new HashMap<>();
            
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    board[i+1][j+1] = storage[i].charAt(j);
                    container.put(new Point(i,j), board[i+1][j+1]);
                }
            }
            
            Map<Point, Character> bucket = new HashMap<>();
            for (String str : requests) {
                
                char ch = str.charAt(0);
                
                if (str.length() == 2) {
                    Iterator<Map.Entry<Point, Character>> it = container.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<Point, Character> entry = it.next();
                        if (entry.getValue() == ch) {
                            int r = entry.getKey().x();
                            int c = entry.getKey().y();
                            board[r + 1][c + 1] = 0;
                            it.remove();
                        }
                    }
                    
                    continue;
                }
                
                Iterator<Map.Entry<Point, Character>> it = container.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Point, Character> entry = it.next();
                    if (!entry.getValue().equals(ch)) {
                        continue;
                    }
                    
                    int targetR = entry.getKey().x();
                    int targetC = entry.getKey().y();
                    
                    if (bfs(0, 0, targetR + 1, targetC + 1, ch)) {
                        bucket.put(new Point(targetR, targetC), entry.getValue());
                    }
                }
                
                it = bucket.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Point, Character> entry = it.next();
                    Point p = entry.getKey();
                    container.remove(p);
                    board[p.x() + 1][p.y() + 1] = 0;
                }
            }
            
            return container.size();
        }
    }
}