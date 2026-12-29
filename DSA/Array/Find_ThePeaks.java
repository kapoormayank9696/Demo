// Find the Peaks Algorithm Implementation In Java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class Find_ThePeaks {

    // Find Peaks From An Array
    public static List<Integer> findPeaks(int[] mountain) {
        List<Integer> result = new ArrayList<>();
        for(int i = 1; i < mountain.length-1; i++) {
            if(mountain[i] > mountain[i-1] && 
            mountain[i] > mountain[i+1]) {
                result.add(i);
            }
        }
        return result;
    }

    // Main function
    public static void main(String[] args) {
         int[] mountain = {1,4,3,8,5};
         System.out.println("Display Mountain Array: "+Arrays.toString(mountain));
         List<Integer> result = findPeaks(mountain);
         System.out.println("Peak element from an array: "+result);
    }
}
