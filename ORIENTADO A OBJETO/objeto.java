public class objeto {    

    public static void main(String[] args) { 

    var male = new Person(); 
    male.age = 20; 
    male.name = "Pedro";
    var female = new Person(); 
    female.age = 18; 
    female.name = "Maria";
    System.out.println("Name: " + male.name + ", Age: " + male.age);
    System.out.println("Name: " + female.name + ", Age: " + female.age);
    }

}