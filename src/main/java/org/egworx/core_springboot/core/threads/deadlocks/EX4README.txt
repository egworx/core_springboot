Here, two threads, DeadlockEx4SpectatorThread and DeadlockEx4PaymentThread, need to access these resources in a 
specific order: first, the DeadlockEx4SpectatorThread needs to acquire a ticket from the TicketCounter, and then 
it needs to make a payment using the PaymentGateway. The DeadlockEx4PaymentThread, on the other hand, needs to 
make a payment using the PaymentGateway first before acquiring a ticket from the TicketCounter.

In this code, DeadlockEx4SpectatorThread and DeadlockEx4PaymentThread are trying to access the TicketCounter in 
a different order. If these threads run concurrently, there's a possibility of a deadlock. For example, if 
DeadlockEx4SpectatorThread acquires the lock on TicketCounter and then waits for the DeadlockEx4PaymentThread to 
release the lock on PaymentGateway, while DeadlockEx4PaymentThread is waiting for the DeadlockEx4SpectatorThread 
to release the lock on TicketCounter, a deadlock will occur.

TO RESOLVE POTENTIAL DEADLOCK, SEE CHANGES IN DeadlockEx4SpectatorThread AND DeadlockEx4PaymentThread:

In the modified code, both DeadlockEx4SpectatorThread and DeadlockEx4PaymentThread acquire locks in the same order: 
first on TicketCounter and then on PaymentGateway. This ensures that deadlock cannot occur because both threads will 
never be waiting for each other to release a lock.