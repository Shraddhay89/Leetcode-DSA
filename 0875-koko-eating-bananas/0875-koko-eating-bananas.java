
class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        // Step 1: Find search space
        int low = 1;
        int high = 0;

        for(int p : piles) {
            high = Math.max(high, p);
        }

        // Step 2: Apply binary search
        while(low < high) {

            int mid = low + (high - low) / 2;

            // Step 3: Check required hours
            long hours = 0;

            for(int p : piles) {
                hours += (p + (long)mid - 1) / mid;
            }

            // Step 4: Update search space
            if(hours <= h) {
                high = mid;
            }
            else {
                low = mid + 1;
            }
        }

        // Step 5: Return minimum speed
        return low;
    }
}
