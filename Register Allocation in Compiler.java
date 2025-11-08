/* Problem :Assigning CPU registers to variables 
so that variables used at the same time don’t 
share the same register.*/

public class Register Allocation in Compiler {
    public static void main(String[] args) {
        int[][] interference = {
            {0,1,1,0},
            {1,0,1,1},
            {1,1,0,1},
            {0,1,1,0}
        };
        int n = interference.length;
        int[] reg = new int[n];
        for (int i = 0; i < n; i++) {
            boolean[] used = new boolean[n];
            for (int j = 0; j < n; j++)
                if (interference[i][j] == 1 && reg[j] != 0)
                    used[reg[j]-1] = true;
            for (int r = 1; r <= n; r++)
                if (!used[r-1]) { reg[i] = r; break; }
        }
        for (int i = 0; i < n; i++)
            System.out.println("Variable " + i + " ---> Register " + reg[i]);
    }
}
