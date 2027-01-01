import java.util.*;

public class PG_181187 {

    public static void main(String[] args) {

        Solution sol = new PG_181187().new Solution();
        // System.out.println(sol.solution());
    }

    class Solution {
        public long solution(int r1, int r2) {
            long r2Points = 4 * (r2 + quarter(r2)) + 1;
            
            long line = 0;
            for (int i = 1; i <= r1; i++) {
                if ((long) Math.sqrt((long)(r1 + i) * (r1 - i))
                == Math.sqrt((long)(r1 + i) * (r1 - i))) {
                    line++;
                }
            }
                    
            long r1Points = 4 * (r1 + quarter(r1)) + 1 - 4 * line;
            
            return r2Points - r1Points;
        }
        
        public long quarter(int r) {
            long sum = 0;
            for (int i = 1; i < r; i++) {
                sum += (long) Math.sqrt((long)(r + i) * (r - i)); 
            }
            return sum;
        }
    }
}