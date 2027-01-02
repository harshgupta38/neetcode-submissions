class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        int c = 1;
        for (int i = 1; i <= nums.length; i++) {
            if (i == nums.length || nums[i - 1] != nums[i]) {
                minHeap.offer(new int[] {nums[i - 1], c});
                if (minHeap.size() > k)
                    minHeap.poll();
                c = 1;
            } else
                ++c;
        }

        int[] ans = new int[k];
        c = 0;
        for (int[] d : minHeap) ans[c++] = d[0];
        return ans;
    }
}
