package DSA.Saransh_590024524.Day52;
import java.util.HashMap;

public class Question1_Leetcode 
{
    public boolean areOccurrencesEqual(String s) 
    {
        HashMap<Character , Integer> mapi = new HashMap<>();
        for (int i=0 ; i<s.length() ; i++)
        {
            char c = s.charAt(i);
            mapi.put(c,mapi.getOrDefault(c,0)+1);
        }
        int count = 0;
        boolean first = true;

        for (char x : mapi.keySet()) {

            if (first) {
                count = mapi.get(x);
                first = false;
            }

            if (mapi.get(x) != count) {
                return false;
            }
        }

        return true;
    }
}
