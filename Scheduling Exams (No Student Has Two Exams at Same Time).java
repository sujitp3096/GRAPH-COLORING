/* problem: Assigning exam slots so that no two subjects with common 
students are scheduled at the same time.*/

public class Scheduling Exams (No Student Has Two Exams at Same Time) {
    public static void main(String[] args) {
        int[][] conflict = {
            {0,1,1,0},
            {1,0,0,1},
            {1,0,0,1},
            {0,1,1,0}
        };
        int n = conflict.length;
        int[] slot = new int[n];
        for (int i = 0; i < n; i++) {
            boolean[] used = new boolean[n];
            for (int j = 0; j < n; j++)
                if (conflict[i][j] == 1 && slot[j] != 0)
                    used[slot[j]-1] = true;
            for (int s = 1; s <= n; s++)
                if (!used[s-1]) { slot[i] = s; break; }
        }
        for (int i = 0; i < n; i++)
            System.out.println("Subject " + i + " ---> Time Slot " + slot[i]);
    }
}
