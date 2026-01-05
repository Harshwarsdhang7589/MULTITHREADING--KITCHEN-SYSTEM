/*  1.create a kitchen class it should have and integer variable pendingOrder=4;
  synchronized method preparedorder:  inside prepare order
                      1.print current thread name
                      2.if pending orders greater than zero print "preparing order...",decerease pendingOrders and print remaining orders
                      3. else : print"No orders to prepare"
                      4.use thread.sleep(1000) tp simulate cooking time

2. create chef thread class 
          1.extend thread
          2.constructor accepts kitchen order
          3.int run(): print chef started work 
          4.call preparedOrder()
          5. chef finished order

3.main class: 1.create 1 kitchen object
              2.create 3 chef names
              3.cheaf-a,chef-b,chef-c 3 threads
              4. start() threads:

              5.use join() so main thread waits
              6.after completion:print"kitchen closed"
             7.check isAive for each chef threead*/