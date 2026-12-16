/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] matrix = new int[m][n];
        for (int i = 0; i < matrix.length; i++) {
            Arrays.fill(matrix[i], -1);
        }
        int top = 0, right = n - 1, bot = m - 1, left = 0;
        ListNode temp = head;
        while (top <= bot && left <= right) {
            for (int i = left; i <= right; i++) {
                if (temp != null) {
                    matrix[top][i] = temp.val;
                    temp = temp.next;
                }
            }
            top++;
            for (int i = top; i <= bot; i++) {
                if (temp != null) {
                    matrix[i][right] = temp.val;
                    temp = temp.next;
                }
            }
            right--;
            if (top <= bot) {
                for (int i = right; i >= left; i--) {
                    if (temp != null) {
                        matrix[bot][i] = temp.val;
                        temp = temp.next;
                    }
                }
                bot--;
            }

            if (left <= right) {
                for (int i = bot; i >= top; i--) {
                    if (temp != null) {
                        matrix[i][left] = temp.val;
                        temp = temp.next;
                    }
                }
                left++;
            }
        }
        return matrix;

    }
}