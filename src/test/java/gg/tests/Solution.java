package gg.tests;

import org.testng.annotations.Test;

import java.util.*;
import java.util.Collections.*;
class Solution {
    String solution(String S) {
        int[] occurrences = new int[26];
        for (char ch : S.toCharArray()) {
            occurrences[ch - 'a']++;
        }

        char best_char = 'a';
        int  best_res  = 0;
        int x=1;
        ArrayList<String> holder=new ArrayList<>();
//        java.util.Collections.sort(holder);
        /*
        cant be defined or imported just called as such
         */

        for (int i = 1; i < 26; i++) {
            if (occurrences[i] >= best_res) {

              if(best_char> (char)((int)'a' + i)&&x<=i) {
                    best_char = (char) ((int) 'a' + i);
                    best_res = occurrences[i];
                    x=i;
                }
            }
            System.out.println("-----IIIII-----"+i);
            System.out.println("-----"+best_char);
            System.out.println("-----"+best_res);
        }

        return Character.toString(best_char);
    }

    @Test
    public void testName() {

       System.out.println(solution("testiing"));
    }
}
