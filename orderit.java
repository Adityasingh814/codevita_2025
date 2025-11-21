import java.util.*;

public class orderit{
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      int n = Integer.parseInt(sc.nextLine());
      List<String>list = new ArrayList<>();
      for(int i = 0;i<n;i++){
list.add(sc.nextLine());
}
   List<String> originalList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            originalList.add(sc.nextLine());
        }
        int max =0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
            List<String> target = originalList.subList(i, j + 1);
            int targetPtr = 0;
                int shuffledPtr = 0;
                while (shuffledPtr < n && targetPtr < target.size()) {
                    if (list.get(shuffledPtr).equals(target.get(targetPtr))) {
                    targetPtr++;
            }
            shuffledPtr++;
            }
            if (targetPtr == target.size()) {
                    max = Math.max(max, target.size());
                }
            }
        }
        System.out.println(n - max);
    }
}
