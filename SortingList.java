import java.util.*;

public class SortingList{
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);

        //Creating ArrayList<Integer> with user input
        ArrayList<Integer> intList = new ArrayList<>();
        System.out.println("How many numbers ? ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + "numbers:");
        for (int i =0; i<n; i++){
            intList.add(sc.nextInt());
        }

        //Print Original list
        System.out.println("Original List: " + intList);

        //sort ascending
        Collections.sort(intList);
        System.out.println("Ascending: " + intList);

        //Sort Descending
        Collections.sort(intList, Collections.reverseOrder());
        System.out.println("Descending: " + intList);

        // Minimum and Maximum
        System.out.println("Min: " + Collections.min(intList));
        System.out.println("Max: " + Collections.max(intList));

        //Repeat ArrayList<String> sort alphabetically and reverse
        ArrayList<String> strList = new ArrayList<>();
        System.out.println("\nHow many Words? ");
        int m = sc.nextInt();

        System.out.println("Enter " + m + " words:");
        for (int i =0; i<m; i++){
            strList.add(sc.next());
        }

        //rint each step with a label
        System.out.println("\n---String List");
        System.out.println("Original: " + strList);

        Collections.sort(strList);
        System.out.println("Alphabetical: " + strList);

        Collections.sort(strList, Collections.reverseOrder());
        System.out.println("Reverse Alphabetical:" + strList);

        sc.close();
    }
}