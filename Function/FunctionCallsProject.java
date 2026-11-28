public class FunctionCallsProject{
public static void main(String[] args) {
    System.out.println("I am in main");
    italy();
    System.out.println("I am finally back in main");
}
static void italy(){
    System.out.println("I am in italy");
    brazil();
}
static void brazil(){
    System.out.println("I am in brazil.");
    argentina();
}
static void argentina(){
    System.out.println("I am in argentina");
}
    
}