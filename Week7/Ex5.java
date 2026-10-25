import java.util.*;

class Solution {
    public static List<Double> runningMedian(List<Integer> a) {
        List<Double> medians = new ArrayList<>();
        int N = a.size();

        // Khai báo 2 hàng đợi ưu tiên
        Queue<Integer> maxPQ = new PriorityQueue<>(N / 2 + 1, Collections.reverseOrder());
        Queue<Integer> minPQ = new PriorityQueue<>(N / 2 + 1);

        for (int x : a) {
            // B1: thêm x vào maxPQ
            if (maxPQ.isEmpty() || x <= maxPQ.peek()) {
                maxPQ.add(x);
            } else {
                minPQ.add(x);
            }
            // B2: phân đều ra 2 hàng đợi
            if (maxPQ.size() > minPQ.size()+1) {
                minPQ.add(maxPQ.poll());
            } else if (maxPQ.size() < minPQ.size()) {
                maxPQ.add(minPQ.poll());
            }
            //B3: tính median
            if (maxPQ.size() > minPQ.size()) {
                medians.add((double) maxPQ.peek());
            } else if (maxPQ.size() == minPQ.size()) {
                medians.add((double) ((maxPQ.peek()+minPQ.peek())/2.0));
            }
        }
        return medians;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        List<Integer> a = new ArrayList<>(N);
        for (int i = 0; i < N; i++) {
            a.add(sc.nextInt());
        }
        List<Double> result = runningMedian(a);
        for (double median : result) {
            System.out.printf(Locale.US, "%.1f\n", median);
        }
        sc.close();
    }
}