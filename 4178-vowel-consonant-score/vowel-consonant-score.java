class Solution {
    public int vowelConsonantScore(String s) {
       int vowelCount = 0, consonantCount = 0;
       for(int i=0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch >='a' && ch <='z')
            {
                if(ch == 'a' || ch =='e' || ch == 'i' || ch =='o' || ch =='u'){
                    vowelCount++;
                }
                else{
                    consonantCount++;
                }
            }
       }
        if (vowelCount == 0 || consonantCount == 0) {
            return 0;
        }
        return vowelCount / consonantCount;
    }
}