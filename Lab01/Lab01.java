package Lab01;

import java.sql.Date;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class Helper implements Action {

    @Override
    public void findMinInList(List<Integer> list, int numThreads) {
        // TODO Auto-generated method stub
        List<Thread> threads = new ArrayList<>();
        List<Mytask> tasks = new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        int chunkSize = list.size() / numThreads;
        for (int i = 0; i < numThreads; i++) {
            int startIndex = i * chunkSize;
            int endIndex = (i == numThreads - 1) ? list.size() - 1 : startIndex + chunkSize - 1;
            Mytask task = new Mytask(i, list, startIndex, endIndex);
            Thread thread = new Thread(task);
            threads.add(thread);
            tasks.add(task);
        }
        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        for (Mytask task : tasks) {
            result.add(task.min);
        }

        System.out.println("Main tong hop ket qua: " + MethodHelper.findMinInList(result));
    }

}

interface Action {
    void findMinInList(List<Integer> list, int numThreads);

}

class MethodHelper {
    static int findMinInList(List<Integer> list) {
        int min = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) <= min) {
                min = list.get(i);

            }
        }
        return min;
    }

}

class Mytask implements Runnable {
    int id;
    List<Integer> list;
    int startIndex;
    int endIndex;
    int min;
    // int max;

    Mytask(int id, List<Integer> list, int startIndex, int endIndex) {
        this.list = list;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
        this.id = id;
    }

    @Override
    public void run() {
        String array = "";
        for (int i = startIndex; i <= endIndex; i++) {

            array += list.get(i) + " ";
        }
        System.out.println("Array Of thread " + id + ": " + array);
        int minValue = MethodHelper.findMinInList(list.subList(startIndex, endIndex + 1));
        min = minValue;
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println(
                "T " + id + " Tim duoc : " + minValue + " at " + time);

    }

}

public class Lab01 {
    public static void main(String args[]) {
        int n;
        System.out.println("Input n: ");
        n = new java.util.Scanner(System.in).nextInt();
        // while (n < 100) {
        // System.out.println("Input n: ");
        // n = new java.util.Scanner(System.in).nextInt();

        // }
        Random random = new Random();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int num = random.nextInt(n);
            list.add(num);
        }
        int k;
        System.out.println("Input k: ");
        k = new java.util.Scanner(System.in).nextInt();
        if (k > n) {
            k = n;
        }

        System.err.println("Random Array:");
        list.forEach((e) -> System.out.print(e + ", "));
        System.out.println();
        Helper helper = new Helper();
        helper.findMinInList(list, k);

    }
}
