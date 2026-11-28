
class Solution {

    public int characterReplacement(String s, int k) {

        int left = 0;
        int right = 0;
        int max_length = 0;

        HashMap<Character, Integer> arrmap = new HashMap<>();

        while (right < s.length()) {


            char current = s.charAt(right);

            arrmap.put(current, arrmap.getOrDefault(current, 0) + 1);


            int max_freq = Collections.max(arrmap.values());

            int windowLength = right - left + 1;

            int replacements = windowLength - max_freq;


            if (replacements > k) {

                char leftChar = s.charAt(left);

                arrmap.put(leftChar, arrmap.get(leftChar) - 1);

                if (arrmap.get(leftChar) == 0) {
                    arrmap.remove(leftChar);
                }

                left++;
            }


            max_length = Math.max(max_length, right - left + 1);

            right++;
        }

        return max_length;
    }
}
