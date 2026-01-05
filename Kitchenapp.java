package Kitchen;

public class Kitchenapp {
    public static void main(String[] args) throws InterruptedException {
        Kitchen kitchen = new Kitchen();

        Chef chefA =  new Chef(kitchen,"Chef A");
        Chef chefB = new Chef(kitchen, "chef B");
        Chef chefC = new Chef(kitchen,"chef C");

        chefA.start();
        chefB.start();
        chefC.start();

        chefA.join();
        chefB.join();
        chefC.join();

        System.out.println("Kicthen closed");

        System.out.println("chefA"+chefA.isAlive());
        System.out.println("ChefB"+chefB.isAlive());
        System.out.println("ChefC" +chefC.isAlive());

    }
    
}
