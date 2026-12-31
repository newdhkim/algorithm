import java.util.*;

public class PG_178870 {
    public static void main(String[] args) {
        Solution sol = new PG_178870().new Solution();

        int[] sequence = {1,2,3,4,5};
        int k = 7;

        System.out.println(sol.solution(sequence, k));
    }

    class Solution {
        public int[] solution(int[] sequence, int k) {
            int[] answer = new int[2];
            int minLength = 1000001;

            int leftIdx = 1;
            int rightIdx = 1;

            int[] prefixSum = new int[sequence.length + 1];
            prefixSum[0] = 0;
            prefixSum[1] = sequence[0];

            for (int i = 2; i < prefixSum.length; i++) {
                prefixSum[i] = prefixSum[i - 1] + sequence[i - 1];
            }

            while (leftIdx <= rightIdx && rightIdx < prefixSum.length) {
                if (prefixSum[rightIdx] - prefixSum[leftIdx - 1] == k
                    && rightIdx - leftIdx + 1 < minLength
                ) {
                    answer[0] = leftIdx - 1;
                    answer[1] = rightIdx - 1;
                    minLength = rightIdx - leftIdx + 1;
                    leftIdx++;
                }
                else if (prefixSum[rightIdx] - prefixSum[leftIdx - 1] < k) {
                    rightIdx++;
                }
                else {
                    leftIdx++;
                }
            }

            return answer;
        }
    }
}