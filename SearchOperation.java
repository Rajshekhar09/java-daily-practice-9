import java.util.*;

public class SearchOperation{
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);

        //Create ArrayList, HashSet, TreeSet — all with the same 10 elements
        ArrayList<Integer> arrayList= new ArrayList<>(
        Arrays.asList(40,10,70,30,90,20,80,50,60,100)
        );

        HashSet<Integer> hashSet= new HashSet<>(arrayList);
        TreeSet<Integer> treeSet= new TreeSet<>(arrayList);

        System.out.println("ArrayListr: " + arrayList);
        System.out.println("HashSet: " + arrayList);
        System.out.println("TreeSet: " + arrayList);

        //Take a search value from user
        System.out.println("\nEnter a value to search: ");
        int target = sc.nextInt();

        //Search in ArrayList using contains() — print result + index if found
        System.out.println("--ArrayList Search--");
        if(arrayList.contains(target)){
            System.out.println("Found! Index: " + arrayList.indexOf(target));
        }else{
            System.out.println("Not found in ArrayList.");
        }

        //Binary search in sorted ArrayList using Collections.binarySearch() — note: list must be sorted first
        System.out.println("--Binary Search(Sorted ArrayList)--");
        ArrayList<Integer> sortedList = new ArrayList<>(arrayList);
        Collections.sort(sortedList);
        int binaryIndex= Collections.binarySearch(sortedList, target);
        if (binaryIndex>=0){
            System.out.println("Found via BinarySearch! Index in sorted list: " + binaryIndex);
        }else{
            System.out.println("Not found via binarySearch.");
        }

        //Search in HashSet using contains() — print result + also print floor() and ceiling() of the value
        System.out.println("--TreeSet Search--");
        if (treeSet.contains(target)){
            System.out.println("Found in TreeSet");
        }else{
            System.out.println("Not Found in TreeSet");
        }
        System.out.println("Floor(largest value<= " + target + "): " + treeSet.floor(target));
        System.out.println("Ceiling(smallest value>= " + target + "): " + treeSet.ceiling(target));

        sc.close();

    }
}