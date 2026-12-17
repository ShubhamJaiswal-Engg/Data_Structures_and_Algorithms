
// 46. Permutations

class Permutation46 {
    List<List<Integer>> answer = new ArrayList<>();

    public List<List<Integer>> permute(int[] nums) {
        helper(new ArrayList<>(), nums, new boolean[nums.length]);
        return answer;
    }

    private void helper(List<Integer> list, int[] nums, boolean[] used) {
        if (list.size() == nums.length) {
            answer.add(new ArrayList<>(list));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!used[i]) {
                used[i] = true;
                list.add(nums[i]);
                helper(list, nums, used);
                list.remove(list.size() - 1);
                used[i] = false;
            }
        }
    }
}