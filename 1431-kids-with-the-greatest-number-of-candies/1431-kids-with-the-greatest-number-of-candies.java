class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandies = 0;
        for (int n : candies) {
            maxCandies = Math.max(n, maxCandies);
        }

        List<Boolean> result = new ArrayList<>();
        for (int m : candies) {
            result.add(m + extraCandies >= maxCandies);
        }

        return result;
    }
}