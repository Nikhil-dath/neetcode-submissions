class Solution {

    public String minWindow(String s, String t) {
        
        HashMap<Character, Integer> required = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();
   
        
        for(int i = 0; i < t.length(); i++){
            char ch = t.charAt(i);            
            required.put(ch, required.getOrDefault(ch,0)+1);
        }

        int requiredCount = required.size();
        int left = 0;
        int right = 0;
        int formed = 0;
        int minStart = 0;
        int min_length = Integer.MAX_VALUE;

        while(right < s.length()) {

            char current = s.charAt(right);
            window.put(current, window.getOrDefault(current,0)+1);

            if(required.containsKey(current) && required.get(current).equals(window.get(current))){
                formed++; }

            while(formed == requiredCount){
                int length = right - left + 1;

                if( length < min_length ){
                    min_length = length;
                    minStart = left; }

            char leftChar = s.charAt(left);
            window.put(leftChar, window.get(leftChar) - 1);

            if(required.containsKey(leftChar) && 
             window.get(leftChar) < required.get(leftChar)){
                formed--;}
       
            left++;
            }
            
            right++;
        }
        
        if(min_length == Integer.MAX_VALUE){
            return "";
        }

        return s.substring(minStart, minStart+min_length);
    }

}


