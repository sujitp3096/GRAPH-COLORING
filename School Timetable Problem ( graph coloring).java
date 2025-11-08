/*problem:Assigning time slots for classes so no two overlapping classes get the
same time (like subjects sharing teachers or rooms).*/

import java.util.*;
public class School Timetable Problem ( graph coloring) {
    public static void main(String[] args) {
        int[][] graph = {
            {0,1,1,1},
            {1,0,1,0},
            {1,1,0,1},
            {1,0,1,0}
        };
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);
        color[0] = 0;
        for (int i = 1; i < n; i++) {
            boolean[] used = new boolean[n];
            for (int j = 0; j < n; j++)
                if (graph[i][j] == 1 && color[j] != -1)
                    used[color[j]] = true;
            for (int c = 0; c < n; c++)
                if (!used[c]) { color[i] = c; break; }
        }
        for (int i = 0; i < n; i++)
            System.out.println("Node " + i + " ---> Color " + color[i]);
    }
}
