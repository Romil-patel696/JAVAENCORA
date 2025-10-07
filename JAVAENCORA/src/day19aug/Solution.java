package day19aug;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

public class Solution {
    public static void main(String[] args) {
        CounselingHall hall = new CounselingHall(3); // only 3 chairs
        WaterCooler cooler = new WaterCooler();

        ExecutorService executor = Executors.newFixedThreadPool(10);

        // Simulate 10 people coming in
        for (int i = 1; i <= 10; i++) {
            Person p = new Person("Person-" + i, hall, cooler);
            executor.execute(p);
        }

        executor.shutdown();
    }
}

class Person implements Runnable {
    private final String name;
    private final CounselingHall hall;
    private final WaterCooler cooler;
    private final Random random = new Random();

    public Person(String name, CounselingHall hall, WaterCooler cooler) {
        this.name = name;
        this.hall = hall;
        this.cooler = cooler;
    }

    @Override
    public void run() {
        try {
            // Person arrives and tries to enter the hall
            hall.enterQueue(this);

            // Random chance to go for water while waiting
            if (random.nextBoolean()) {
                cooler.drinkWater(this);
                hall.rejoinQueue(this); // goes to the back of the line
            }

            // Finally take a seat when available
            hall.takeSeat(this);

            // Simulate counseling
            Thread.sleep(2000);

            // Leave seat
            hall.leaveSeat(this);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public String getName() {
        return name;
    }
}
class CounselingHall {
    private final int chairLimit;
    private final Queue<Person> waitingQueue = new LinkedList<>();
    private final Set<Person> seated = new HashSet<>();
    private final Lock lock = new ReentrantLock();
    private final Condition chairAvailable = lock.newCondition();

    public CounselingHall(int chairLimit) {
        this.chairLimit = chairLimit;
    }

    public void enterQueue(Person person) {
        lock.lock();
        try {
            waitingQueue.add(person);
            System.out.println(person.getName() + " entered the queue.");
        } finally {
            lock.unlock();
        }
    }

    public void rejoinQueue(Person person) {
        lock.lock();
        try {
            waitingQueue.remove(person); // remove if still in queue
            waitingQueue.add(person);   // goes to the end
            System.out.println(person.getName() + " went for water and rejoined at end of queue.");
        } finally {
            lock.unlock();
        }
    }

    public void takeSeat(Person person) throws InterruptedException {
        lock.lock();
        try {
            while (!waitingQueue.peek().equals(person) || seated.size() >= chairLimit) {
                chairAvailable.await(); // wait for turn + free chair
            }
            waitingQueue.poll();
            seated.add(person);
            System.out.println(person.getName() + " took a seat.");
        } finally {
            lock.unlock();
        }
    }

    public void leaveSeat(Person person) {
        lock.lock();
        try {
            seated.remove(person);
            System.out.println(person.getName() + " left the seat.");
            chairAvailable.signalAll(); // notify waiting people
        } finally {
            lock.unlock();
        }
    }
}

// Water cooler simulation
class WaterCooler {
    private final Lock lock = new ReentrantLock();

    public void drinkWater(Person person) throws InterruptedException {
        lock.lock();
        try {
            System.out.println(person.getName() + " is drinking water...");
            Thread.sleep(1000);
            System.out.println(person.getName() + " finished drinking water.");
        } finally {
            lock.unlock();
        }
    }
}
