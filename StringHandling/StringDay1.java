package StringHandling;

public class StringDay1 {
    public static void main(String[] args) {
        String name1 = "Pallab";
        String name2 = "Pallab";
        String s3 = new String("Pallab");
        String s4 = new String("Pallab");
        System.out.println(name1 == name2);     //using same string pool
        System.out.println(s3 == s4);   //using different object data
        System.out.println();
        System.out.println(name1.equals(s3));
        System.out.println(s3.equals(s4));      //checking if the objects have same data

        //concatenation of two string
        name1.concat(" Hi!");   //wont mutate the string unless using the next method
        name1 = name1.concat(" Hi!");
        System.out.println(name1);
    }
}
