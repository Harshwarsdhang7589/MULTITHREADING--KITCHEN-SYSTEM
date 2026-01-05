package Kitchen;

public class Kitchen {
    private int pendingorders = 4; // total orders to prepare

    // Snchronised methois: only one chef works at a time
    synchronized  void prepareOrder()
    {

        // Print current thread name
        System.out.println(Thread.currentThread().getName());

        // check if order are available
        if(pendingorders>0)
        {
            System.out.println("Preparing order..");
            pendingorders--;// decrease order count

            System.out.println("Remaining orders:" + pendingorders);

            // Stp 04:Siomulate the cooking time;
            try
            {
                Thread.sleep(1000);

            }catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }
        else
        {
            // stp6 No order left
            System.out.println("No orders to prepare:");

        }
    }
    
}
