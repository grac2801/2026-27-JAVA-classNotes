package unit006_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class U6_L3_TraversingStrings
{

	public static void main(String[] args)
	{
		String[] words = new String[3];
		words[0] = "Hello";
		words[1] = "my";
		words[2] = "friend";
		
		for (int i = 0; i < words.length; i++)
		{
			System.out.println(words[i]);
		}
		
		/*
		 * User input for strings
		 */
		Scanner scan = new Scanner(System.in);
		System.out.println("How many superheroes do you want to input? ");
		
		int total = scan.nextInt();
		scan.nextLine();
		
		String[] superhero = new String[total];
		
		for (int i = 0; i < superhero.length; i++)
		{
			System.out.println("Enter a superhero: ");
			superhero[i] = scan.nextLine();
		}
		
		for (int i = 0; i < superhero.length; i++)
		{
			System.out.println(superhero[i].toUpperCase());
		}
		
		//print the superhero array with all letters capitalized
		
		
		//Print only the first and last letters of each superhero as well as 
		//the length of each superhero name string 
		
		for (int i = 0; i < superhero.length; i++) {
            int x = superhero[i].length();
            String y = superhero[i].substring(0, 1);
            String z = superhero[i].substring(x - 1, x);
            System.out.println(y + z + ", " + x + " chars");
        }
		
		
		
		
		
		scan.close();
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
