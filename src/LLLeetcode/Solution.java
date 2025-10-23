package LLLeetcode;

import java.util.*;

class Solution {
    private Set<String> map = new HashSet<>();
    String target = "123450";
    public int slidingPuzzle(int[][] board) {
        ArrayDeque<int[][]> q = new ArrayDeque<>();
        q.add(board);
        int res = 0;
        while(!q.isEmpty()){
            int size = q.size();
            while(size-->0) {
                int[][] poll = q.poll();
                String s = parseArr2String(poll);
                if(target.equals(s)) {
                    return res;
                }
                if(map.contains(s)) continue;
                map.add(s);
                int ii = 0;
                int jj = 0;
                for (int i = 0; i < poll.length; i++) {
                    for (int j = 0; j < poll[0].length; j++) {
                        if(poll[i][j]==0) {
                            ii=i;
                            jj=j;
                        }
                    }
                }
                if(ii+1< board.length) {
                    int[][] clone = new int[poll.length][poll[0].length];
                    for (int k = 0; k < poll.length; k++) {
                        clone[k] = poll[k].clone();
                    }
                    swap(clone, ii, jj, ii+1, jj);
                    q.offer(clone);
                }
                if(jj+1< board[0].length) {
                    int[][] clone = new int[poll.length][poll[0].length];
                    for (int k = 0; k < poll.length; k++) {
                        clone[k] = poll[k].clone();
                    }
                    swap(clone, ii, jj, ii, jj+1);
                    q.offer(clone);
                }
                if(jj-1>=0) {
                    int[][] clone = new int[poll.length][poll[0].length];
                    for (int k = 0; k < poll.length; k++) {
                        clone[k] = poll[k].clone();
                    }
                    swap(clone, ii, jj, ii, jj-1);
                    q.offer(clone);
                }
                if(ii-1>=0) {
                    int[][] clone = new int[poll.length][poll[0].length];
                    for (int k = 0; k < poll.length; k++) {
                        clone[k] = poll[k].clone();
                    }
                    swap(clone, ii, jj, ii-1, jj);
                    q.offer(clone);
                }
            }
            res++;
        }
        return -1;
    }
    private String parseArr2String(int[][] board) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                sb.append(board[i][j]);
            }
        }
        return new String(sb);
    }
    private void swap(int[][] board, int i1, int j1, int i2, int j2) {
        int t = board[i1][j1];
        board[i1][j1] = board[i2][j2];
        board[i2][j2] = t;
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
