
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int n : nums)
            map.put(n, map.getOrDefault(n, 0) + 1);

        PriorityQueue<int[]> pq =
            new PriorityQueue<>((a, b) -> a[1] - b[1]);

        for (int key : map.keySet()) {
            pq.offer(new int[]{key, map.get(key)});
            if (pq.size() > k)
                pq.poll();
        }

        int[] ans = new int[k];
        for (int i = 0; i < k; i++)
            ans[i] = pq.poll()[0];

        return ans;
    }
}
