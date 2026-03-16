
   import java.util.*;

public class MaximumProduct {

    public static int maxProduct(ArrayList<String> words) {

        int max = 0;

        for(int i = 0; i < words.size(); i++)
        {
            for(int j = i + 1; j < words.size(); j++)
            {
                if(!hasCommon(words.get(i), words.get(j)))
                {
                    int product = words.get(i).length() * words.get(j).length();
                    max = Math.max(max, product);
                }
            }
        }

        return max;
    }

    public static boolean hasCommon(String a, String b)
    {
        for(char c : a.toCharArray())
        {
            if(b.indexOf(c) != -1)
            {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args)
    {
        ArrayList<String> words = new ArrayList<>();

        words.add("abcw");
        words.add("baz");
        words.add("foo");
        words.add("bar");
        words.add("xtfn");
        words.add("abcdef");

        System.out.println(maxProduct(words));
    }
} 
    

