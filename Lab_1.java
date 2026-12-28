//Lab-1
class Vehicle{
    String name;
    String brand;
    int price;
    Vehicle(){
        name="unknown";
        brand="unknown";
        price=0;
    }
    Vehicle(String n,String b){
        name=n;
        brand=b;
    }
    Vehicle(String n,String b,int p){
        name=n;
        brand=b;
        price=p;
    }
    void display(){
        System.out.println("Vehicle name="+name);
        System.out.println("Vehicle brand="+brand);
        System.out.println("Vehicle price="+price);
        System.out.println("---------------------");
    }
}
class driver{
    public static void main(String[] args) {
        Vehicle v1=new Vehicle();
        Vehicle v2=new Vehicle("car", "Thar");
        Vehicle v3=new Vehicle("car", "Thar", 300000);
        v1.display();
        v2.display();
        v3.display();

    }
}