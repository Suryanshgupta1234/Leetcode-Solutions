import java.util.*;

public class MissingAndRepeted {
    public static int[] PrintmissandRepeted(int arr[][]){
        int n = arr.length;
        int size = n * n;
        int freq[] = new int[size + 1];
        int repeted = 0, missing = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                freq[arr[i][j]]++;
            }
        }

        for(int i = 1; i <= size; i++){
            if(freq[i] > 1) repeted = i;
            if(freq[i] == 0) missing = i;
        }

        return new int[]{repeted, missing};
    }

    public static void main(String args[]){
        int arr[][] = {{1, 2}, {2, 2}};
        int[] result = PrintmissandRepeted(arr);
        System.out.println("Repeated: " + result[0]);
        System.out.println("Missing: " + result[1]);
    }
}