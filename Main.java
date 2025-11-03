public class Main {
   public static boolean dateIsBefore(int month1, int day1, int month2, int day2) {
      if(month1 < month2) {
         return true;
      } else if (month1 > month2) {
          return false;
      } else {
          return day1 < day2;
      }
   }
  
   public static void main(String[] args) {
       System.out.println(dateIsBefore(6, 3, 9, 20));
       System.out.println(dateIsBefore(10, 1, 2, 25));
       System.out.println(dateIsBefore(8, 15, 8, 15));
       System.out.println(dateIsBefore(8, 15, 8, 16));
       
   }
}   