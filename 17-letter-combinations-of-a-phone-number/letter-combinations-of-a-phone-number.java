
class Solution {
    List<String> ans = new ArrayList<>();

    String[] mp = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public void solve(String digits, int idx, String curr) {
        if (idx == digits.length()) {
            ans.add(curr);
            return;
        }

        String s = mp[digits.charAt(idx) - '0'];

        for (char c : s.toCharArray()) {
            solve(digits, idx + 1, curr + c);
        }
    }

    public List<String> letterCombinations(String digits) {
        solve(digits, 0, "");
        return ans;
    }
}
