class KthLargest {
    private PriorityQueue<Integer> minHeap;
    private int size;
    //maintain k个元素的minHeap，peek的就是第k大的
    public KthLargest(int k, int[] nums) {
        minHeap = new PriorityQueue<>();
        size = k;
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
    }
    
    public int add(int val) {
        minHeap.add(val);
        if (minHeap.size() > size) minHeap.poll();
        return minHeap.peek();
    }
}
