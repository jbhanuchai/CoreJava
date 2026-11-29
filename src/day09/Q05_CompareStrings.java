package day09;

public class Q05_CompareStrings {
    public static void main(String[] args) {
        String str1 = "This is Exercise 1";
        String str2 = "This is Exercise 2";
        System.out.println("String 1: "+str1);
        System.out.println("String 2: "+str2);
        int res = str1.compareTo(str2);
        if(res<0){
            System.out.println("\""+str1+"\" is less than \""+str2+"\"");
        }
        else if(res>0){
            System.out.println("\""+str1+"\" is greater than \""+str2+"\"");
        }
        else{
            System.out.println("\""+str1+"\" is equal to \""+str2+"\"");
        }
    }
}