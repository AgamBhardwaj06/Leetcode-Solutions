class KthLargest {
    PriorityQueue<Integer> qu;
    int kth;

    public KthLargest(int k, int[] nums) {
        qu = new PriorityQueue<>(); 
        kth = k;
        for (int num : nums) {
            add(num);
        }
    }

    public int add(int val) {
        qu.offer(val);
        if (qu.size() > kth) {
            qu.poll();
        }
        return qu.peek();
    }
}