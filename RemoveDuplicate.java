import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class RemoveDuplicate {
  public static void main(String[] args) {
      
    //Creating duplicate value in Array
    ArrayList<String> list= new ArrayList<>();
    list.add("Charvi");
    list.add("Rahul");
    list.add("Piyush");
    list.add("Pranjal");
    list.add("Rahul");
    
    System.out.println("Original List: " + list);

    //HashSet(duplicate remove, order lost)

    HashSet<String> hashSet= new HashSet<>(list);
System.out.println("HashSet: " + hashSet);

//LinkedHashSet (Duplicate remove, insertion order kept)
LinkedHashSet<String> linkedHashSet= new LinkedHashSet<>(list);
System.out.println("LiinkedHashSet: " + linkedHashSet);

//TreeSet (Duplicate Removed, Sorted)
TreeSet<String> treeSet= new TreeSet<>(list);
System.out.println("TreeSet: " + treeSet);

//Bonus (Convert LinkedHashSet back to ArrayList)
ArrayList<String> cleanList= new ArrayList<>(linkedHashSet);
System.out.println("Back to Arraylist: " + cleanList);
  }
}