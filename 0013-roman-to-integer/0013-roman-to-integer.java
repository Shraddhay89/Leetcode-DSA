
class Solution {
    public int romanToInt(String s) {

        int sum = 0;

        for(int i = 0; i < s.length(); i++) {

            int current = 0;

            // Get current Roman value
            if(s.charAt(i) == 'I')
                current = 1;
            else if(s.charAt(i) == 'V')
                current = 5;
            else if(s.charAt(i) == 'X')
                current = 10;
            else if(s.charAt(i) == 'L')
                current = 50;
            else if(s.charAt(i) == 'C')
                current = 100;
            else if(s.charAt(i) == 'D')
                current = 500;
            else if(s.charAt(i) == 'M')
                current = 1000;

            // Check next character
            if(i + 1 < s.length()) {

                int next = 0;

                if(s.charAt(i + 1) == 'I')
                    next = 1;
                else if(s.charAt(i + 1) == 'V')
                    next = 5;
                else if(s.charAt(i + 1) == 'X')
                    next = 10;
                else if(s.charAt(i + 1) == 'L')
                    next = 50;
                else if(s.charAt(i + 1) == 'C')
                    next = 100;
                else if(s.charAt(i + 1) == 'D')
                    next = 500;
                else if(s.charAt(i + 1) == 'M')
                    next = 1000;

                if(current < next)
                    sum = sum - current;
                else
                    sum = sum + current;
            }
            else {
                sum = sum + current;
            }
        }

        return sum;
    }
}
