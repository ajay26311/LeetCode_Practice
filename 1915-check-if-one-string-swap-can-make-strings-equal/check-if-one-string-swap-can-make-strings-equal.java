class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        if(s1.equals(s2)){
            return true;
        }
        char a[] = s1.toCharArray();
        char b[] = s2.toCharArray();
        int first = -1;
        int second = -1;
        int count = 0;

        for(int i=0; i<a.length; i++){
            if(a[i] != b[i]){
                count++;

                if(count == 1){
                    first = i;
                }
                else if(count == 2){
                    second = i;
                }
                else{
                    return false;
                }
            }
        }
        if(count!=2){
            return false;
        }

        char temp = a[first];
        a[first] = a[second];
        a[second] = temp;

        return Arrays.equals(a,b);
    }
}