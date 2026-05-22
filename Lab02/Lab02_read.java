package Lab02;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

class SharedContext {
    List<Integer> list;
    int maxCapacity;

    int read_count = 0;
    Semaphore mutex = new Semaphore(1);
    Semaphore rw_mutex = new Semaphore(1);

    SharedContext(int maxCapacity) {
        this.maxCapacity = maxCapacity;
        this.list = new ArrayList<>(maxCapacity);
    }
}

class WriteThread implements Runnable {
    int id;
    SharedContext sharedContext;

    WriteThread(int id, SharedContext sharedContext) {
        this.id = id;
        this.sharedContext = sharedContext;
    }

    int randomNumber() {
        return new Random().nextInt(100);
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
                int num = randomNumber();

                sharedContext.rw_mutex.acquire();

                if (sharedContext.list.size() < sharedContext.maxCapacity) {
                    sharedContext.list.add(num);
                } else {
                    // int randomIndex =
                    // ThreadLocalRandom.current().nextInt(sharedContext.list.size());
                    // sharedContext.list.set(randomIndex, num);
                    throw new Exception("List is full");
                    // break;
                }

                String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
                System.out.println("P_" + id + ": " + num + " - " + time);

                sharedContext.rw_mutex.release();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}

class ReadThread implements Runnable {
    int id;
    SharedContext sharedContext;

    ReadThread(int id, SharedContext sharedContext) {
        this.id = id;
        this.sharedContext = sharedContext;
    }

    @Override
    public void run() {
        while (true) {
            try {
                
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
                sharedContext.mutex.acquire();
                sharedContext.read_count++;
                if (sharedContext.read_count == 1) {
                    sharedContext.rw_mutex.acquire();
                }
                sharedContext.mutex.release();

                if (!sharedContext.list.isEmpty()) {
                    int randomIndex = ThreadLocalRandom.current().nextInt(sharedContext.list.size());
                    int value = sharedContext.list.get(randomIndex);

                    String result = isPrime(value) ? "la so nguyen to" : "khong la so nguyen to";
                    String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

                    System.out.println("C_" + id + ": " + value + " - " + result + " - " + time);
                }
                sharedContext.mutex.acquire();
                sharedContext.read_count--;
                if (sharedContext.read_count == 0) {
                    sharedContext.rw_mutex.release();
                }
                sharedContext.mutex.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    boolean isPrime(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }
}

public class Lab02_read {
    public static void main(String args[]) {
        int maxCapacity;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap maxCapacity: ");
        maxCapacity = scanner.nextInt();

        System.out.print("Nhap so luong luong sinh (Writers): ");
        int writeThreadsCount = scanner.nextInt();

        System.out.print("Nhap so luong luong xu ly (Readers): ");
        int readThreadsCount = scanner.nextInt();

        SharedContext sharedContext = new SharedContext(maxCapacity);

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < writeThreadsCount; i++) {
            Thread t = new Thread(new WriteThread(i, sharedContext));
            threads.add(t);
            t.start();
        }

        for (int i = 0; i < readThreadsCount; i++) {
            Thread t = new Thread(new ReadThread(i, sharedContext));
            threads.add(t);
            t.start();
        }

        scanner.close();
    }
}