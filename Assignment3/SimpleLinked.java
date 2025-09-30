package Assignment3;



import java.util.Iterator;
import java.util.*;
import java.util.ListIterator;

public class SimpleLinked {
    public static void main(String[] args) {
      
       LinkedList <String> colors = new LinkedList<>();
        colors.add("red");
        colors.add("blue");
        colors.add("yellow");
        colors.add("orange");

        System.out.println("Colors using Iterator:");
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next() + " ");
        }

       
        System.out.println("\n\nColors in reverse using ListIterator:");
        ListIterator<String> listIterator = colors.listIterator(colors.size());
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous() + " ");
        }

       
        LinkedList <String> newColors = new LinkedList<>();
        newColors.add("pink");
        newColors.add("green");

     
        int index = colors.indexOf("yellow");
        colors.addAll(index, newColors);

        
        System.out.println("\n\nFinal list after inserting pink and green:");
        for (String color : colors) {
            System.out.println(color + " ");
        }
    }
}
