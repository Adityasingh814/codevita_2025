 import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class solution {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        String[] shuffled = sc.nextLine().split(" ");
        Map<String, Integer> counts = new HashMap<>();
        counts.put("A", 0);
        counts.put("B", 0);
        counts.put("C", 0);
        for (String item : shuffled) {
            counts.put(item, counts.get(item) + 1);
        }

      
        String[] fixedPosStr = sc.nextLine().split(" ");
        Map<Integer, String> fixedOwners = new HashMap<>();
        for (String s : fixedPosStr) {
            if (s.isEmpty()) continue; 
            int fixedIdx = Integer.parseInt(s); 
            fixedOwners.put(fixedIdx, shuffled[fixedIdx - 1]);
        }

    
        String[][] perms = {
            {"A", "B", "C"},
            {"A", "C", "B"},
            {"B", "A", "C"},
            {"B", "C", "A"},
            {"C", "A", "B"},
            {"C", "B", "A"}
        };

        int maxItemsToKeep = 0;
        boolean isPossible = false;


        for (String[] perm : perms) {
            String p1 = perm[0];
            String p2 = perm[1];
            String p3 = perm[2];

           
            String[] target = new String[n];
            int currentIdx = 0;
            for (int i = 0; i < counts.get(p1); i++) target[currentIdx++] = p1;
            for (int i = 0; i < counts.get(p2); i++) target[currentIdx++] = p2;
            for (int i = 0; i < counts.get(p3); i++) target[currentIdx++] = p3;

        
            boolean permIsValid = true;
            for (int fixedIdx : fixedOwners.keySet()) {
                String requiredOwner = fixedOwners.get(fixedIdx);
                String targetOwner = target[fixedIdx - 1]; // 0-based
                
                if (!requiredOwner.equals(targetOwner)) {
                    permIsValid = false;
                    break;
                }
            }

          
            if (permIsValid) {
                isPossible = true;
                

                int[] dp = new int[3]; 

                for (String item : shuffled) {
                    if (item.equals(p1)) {
                        dp[0]++;
                    } else if (item.equals(p2)) {
                       
                        dp[1] = Math.max(dp[1] + 1, dp[0] + 1);
                    } else if (item.equals(p3)) {
                       
                        dp[2] = Math.max(dp[2] + 1, Math.max(dp[1] + 1, dp[0] + 1));
                    }
                }
                
               
                int currentMax = Math.max(dp[0], Math.max(dp[1], dp[2]));
                maxItemsToKeep = Math.max(maxItemsToKeep, currentMax);
            }
        }

   
        if (!isPossible) {
            System.out.println("Impossible");
        } else {
           
            System.out.println(n - maxItemsToKeep);
        }

        sc.close();
    }
}
    

