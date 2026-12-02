package CollectionExample;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class ArrayListPrograme {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Write a Java program to create a new array list, add some colors (string) and print out the collection
		
		List<String> color = new ArrayList<String>();
		color.add("Red");
		color.add("green");
		color.add("Blue");
		color.add("While");
		color.add("Orange");
		color.add("Black");

		color.add(3, "Voilet");

		//color.addAll(color);
		//color.addAll(0, color);
		color.remove(3);

		if(color.contains("mango"))	{
			System.out.println("True");
		}
		else	{
			System.out.println(false);
		}
		
		System.out.println("ArrayList " +color);

		//Write a Java program to iterate through all elements in a array list
		
		ArrayList<String> colors = new ArrayList<String>();
		colors.add("Red");
		colors.add("green");
		colors.add("Blue");
		colors.add("White");
		colors.add("Orange");
		colors.add("Black");
		colors.add("Red");
		
		//print the list
		for(String element:colors) {
			System.out.println("String "+ element);
		}
		
		//
		Set<String> color1 = new HashSet<String>();
		color1.add("Red");
		color1.add("green");
		color1.add("Blue");
		color1.add("White");
		color1.add("Orange");
		color1.add("Black");
		color1.add("Red");
		
		System.out.println("Hash Set ="+color1);

		List<String> color5 = new LinkedList<String>();
		color5.add("Red");
		color5.add("green");
		color5.add("Blue");
		color5.add("White");
		color5.add("Orange");
		color5.add("Black");
		colors.add("Voilet");
		
		System.out.println("LinkedList "+ color5);

	}

}
