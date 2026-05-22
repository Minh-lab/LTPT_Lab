// package Lab02;

// import java.time.LocalTime;
// import java.time.format.DateTimeFormatter;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Random;
// import java.util.Scanner;
// import java.util.concurrent.Semaphore;

// class ReadAndWrite {
//     List<Integer> list = new ArrayList<>();
//     int writeThread, readThread;
//     int maxCapacity;

//     ReadAndWrite(List<Integer> list, int writeThread, int readThread, int maxCapacity) {
//         this.list = list;
//         this.writeThread = writeThread;
//         this.readThread = readThread;
//         this.maxCapacity = maxCapacity;
//     }

//     void test() {
//         List<Thread> writeThreads = new ArrayList<>();
//         List<Thread> readThreads = new ArrayList<>();
//         Semaphore mutex = new Semaphore(1);
//         Semaphore fill_count = new Semaphore(0);
//         Semaphore empty_count = new Semaphore(maxCapacity);
//         for (int i = 0; i < writeThread; i++) {
//             writeThreads.add(new Thread(
//                     new WriteThread(i, list, mutex, fill_count, empty_count)));
//         }
//         for (int i = 0; i < readThread; i++) {
//             readThreads.add(new Thread(
//                     new ReadThread(i, list, mutex, fill_count, empty_count)));
//         }

//         for (Thread thread : writeThreads) {
//             thread.start();

//         }
//         for (Thread thread : readThreads) {
//             thread.start();

//         }

//     }

// }

// abstract class Mytask implements Runnable {
//     int id;
//     List<Integer> list;
//     Semaphore mutex;
//     Semaphore fill_count;
//     Semaphore empty_count;

//     public Mytask(int id2, List<Integer> list2, Semaphore mutex, Semaphore fill_count, Semaphore empty_count) {
//         this.id = id2;
//         this.list = list2;
//         this.mutex = mutex;
//         this.fill_count = fill_count;
//         this.empty_count = empty_count;

//     }

//     abstract @Override public void run();

// }

// class WriteThread extends Mytask {
//     WriteThread(int id, List<Integer> list, Semaphore mutex, Semaphore fill_count, Semaphore empty_count) {
//         super(id, list, mutex, fill_count, empty_count);
//     }

//     @Override
//     public void run() {
//         // TODO Auto-generated method stub
//         while (true) {
//             try {
//                 Thread.sleep(2000);
//                 int num = randomNumber();
//                 empty_count.acquire();
//                 System.err.println(empty_count.availablePermits());
//                 mutex.acquire();
//                 list.add(num);
//                 String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
//                 System.out.println("W_" + id + " them phan tu " + num + " " + time);

//                 mutex.release();
//                 fill_count.release();
//             } catch (InterruptedException e) {
//                 // TODO Auto-generated catch block
//                 e.printStackTrace();
//             }
//         }
//     }

//     int randomNumber() {
//         return new Random().nextInt(100);
//     }
// }

// class ReadThread extends Mytask {
//     ReadThread(int id, List<Integer> list, Semaphore mutex, Semaphore fill_count, Semaphore empty_count) {
//         super(id, list, mutex, fill_count, empty_count);
//     }

//     @Override
//     public void run() {
//         while (true) {
//             try {
//                 Thread.sleep(1000);
//                 fill_count.acquire();
//                 fill_count.release();
//                 mutex.acquire();
//                 String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
//                 boolean check = isPrime(list.get(list.size() - 1));
//                 if (check)
//                     System.out
//                             .println("R_" + id + " - " + list.get(list.size() - 1) + " - " + "la so nguyen to " + time);
//                 else {
//                     System.out.println(
//                             "R_" + id + " - " + list.get(list.size() - 1) + " - " + "khong la so nguyen to " + time);
//                 }
//                 // list.remove(list.size() - 1);

//                 mutex.release();
//                 // empty_count.release();
//             } catch (InterruptedException e) {
//                 // TODO Auto-generated catch block
//                 e.printStackTrace();
//             }
//         }

//     }

//     boolean isPrime(int n) {
//         if (n <= 1)
//             return false;
//         for (int i = 2; i <= Math.sqrt(n); i++) {
//             if (n % i == 0)
//                 return false;
//         }
//         return true;
//     }

// }

// public class Lab02 {
//     public static void main(String args[]) {
//         int maxCapacity;
//         System.out.println("Input maxCapacity: ");
//         maxCapacity = new java.util.Scanner(System.in).nextInt();
//         // while (n < 100) {
//         // System.out.println("Input n: ");
//         // n = new java.util.Scanner(System.in).nextInt();

//         // }
//         // Random random = new Random();
//         List<Integer> list = new ArrayList<>(maxCapacity);
//         // for (int i = 0; i < n; i++) {
//         // int num = random.nextInt(n);
//         // list.add(num);
//         // }
//         int writeThread;
//         System.out.println("Nhap so luong write: ");
//         writeThread = new Scanner(System.in).nextInt();
//         int readThread;

//         System.out.println("Nhap so luong read: ");
//         readThread = new Scanner(System.in).nextInt();

//         ReadAndWrite ReadAndWrite = new ReadAndWrite(list, writeThread, readThread,
//                 maxCapacity);
//         ReadAndWrite.test();

//     }
// }
