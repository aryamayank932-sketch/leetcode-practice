class Solution {
    public int numDecodings(String s) {
         int n = s.length();

        if(s.charAt(0) == '0')
            return 0;

        int a = 1;
        int b = 1;

        for(int i = 1; i < n; i++) {
            int c = 0;

            if(s.charAt(i) != '0')
                c = b;

            int num = Integer.parseInt(s.substring(i - 1, i + 1));

            if(num >= 10 && num <= 26)
                c += a;

            a = b;
            b = c;

            if(b == 0)
                return 0;
        }

        return b;
    }
}