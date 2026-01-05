package Kitchen;

public class Chef extends Thread {
    Kitchen Kitchen;// int a=10;
    Chef(Kitchen kitchen,String name)
    {
        this.Kitchen= kitchen;
        setName(name);
    }
    

    // thread execution logic
    public void run()
    {
        System.out.println(getName() + "STARTED WORK");

        Kitchen.prepareOrder();
        System.out.println(getName()+"FINISHED ORDER0");

    }

    
}
