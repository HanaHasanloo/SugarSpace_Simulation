package com.sugarspace.util;

import com.sugarspace.core.BaseEntity;
import com.sugarspace.rules.Directions;

public class CommonTools extends BaseEntity {

   public static char[] setBitString(int n){
      short d;
      char[] str = new char[n];

      for (short i = 0; i < n; i++) {

         d = (short) random.nextInt(0, 2);
         str[i] = (d == 0) ? '0' : '1';
      }

      return str;
   }

   public static boolean isSubString(char[] longStr, char[] shortStr){

      char[] subStr = new char[shortStr.length];
      short n = (short) (longStr.length - shortStr.length);

      for (short j = 0; j < n; j++){

         for (short i = 0; i < shortStr.length; i++)
            subStr[i] = longStr[j + i];

         if (hamming(shortStr, subStr) == 0)
            return true;
      }

      return false;
   }

   public static short hamming(char[] str1, char[] str2) {
      short distance = 0;

      for(int i = 0; i < str1.length; i++)
         if(str1[i] != str2[i])
            distance++;

      return distance;
   }

   public static Directions[] shuffle() {

      int index;
      Directions temp;
      Directions[] arr = {Directions.left, Directions.right,
                          Directions.up, Directions.down};

      for (short i = 0; i < 4; i++) {

         index = random.nextInt(0, 4);

         temp = arr[i];
         arr[i] = arr[index];
         arr[index] = temp;
      }

      return arr;
   }

   public static short firstBitDifference(char[] str1, char[] str2) {

      short difference = 0;

      for(short i = 0; i < 10; i++)
         if (str1[i] == str2[i]){
            difference = i;
            break;
         }

      return difference;
   }
}

