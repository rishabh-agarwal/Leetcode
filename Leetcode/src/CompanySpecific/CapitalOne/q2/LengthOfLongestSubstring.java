package CompanySpecific.CapitalOne.q2;

import java.util.HashSet;
import java.util.Set;

public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, longest =0;
        Set<Character> set = new HashSet<>();

        for(int right =0; right<s.length(); right++){
            char c = s.charAt(right);
            while(set.contains(c)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(c);
            longest = Math.max(longest, right-left+1);
        }
        return longest;
    }

    public static void main(String[] args) {
        LengthOfLongestSubstring substring = new LengthOfLongestSubstring();
        System.out.println(substring.lengthOfLongestSubstring("abcabcbb"));
    }
}
