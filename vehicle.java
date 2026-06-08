class Vehicle{
    String name;
    Vehicle(){
        name = "vehicle";
    }
    void display()
    {
        System.out.println("Name: " + name);
    }
}
class VehicleTest{
public static void main(String args[]){
    Vehicle v = new Vehicle();
    v.display();
}
}
