/**
 * Checks if two strings are made up of the same set of characters.
 *
 * @param str1 First input string
 * @param str2 Second input string
 * @return true if both strings contain exactly the same set of characters
 */

import java.util.HashSet;
import java.util.Set;

public class SameCharacterSet {

    public static Set<Character> toCharSet(String str){

        // Converts a string to a set of unique characters
        Set<Character> set = new HashSet<>();
        for(char c : str.toCharArray()) {
            set.add(c);
        }
    
        return set;
    }

    public static boolean isSameCharacterSet(String str1, String str2){

        // Validation Check
        if (str1 == null || str2 == null) {
            throw new IllegalArgumentException("Input strings must not be null");
        }

        return toCharSet(str1.toLowerCase()).equals(toCharSet(str2.toLowerCase()));
    }

    public static void main(String[] args) {

        try {
            String s1 = "apple";
            String s2 = "Pleap";

            //Invoke the function to check if they are anagrams and print the result
            System.out.println(s1 + " & " + s2 + " same characters? " + isSameCharacterSet(s1, s2));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}

 
/*
Example: str1="apple", str2="pleap"

Iteration for str1:
'a' -> add to set1 => {'a'}
'p' -> add to set1 => {'a','p'}
'p' -> already in set1, ignore
'l' -> add => {'a','p','l'}
'e' -> add => {'a','p','l','e'}

Iteration for str2:
'p' -> add => {'p'}
'l' -> add => {'p','l'}
'e' -> add => {'p','l','e'}
'a' -> add => {'p','l','e','a'}
'p' -> already in set2, ignore => {'p','l','e','a'}

Compare sets: {'a','p','l','e'} == {'a','p','l','e'} => true
*/