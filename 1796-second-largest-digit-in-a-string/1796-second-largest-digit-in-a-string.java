class Solution {
    public int secondHighest(String s) {
        int a= 0 ;
        int num [] = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                num[a]= s.charAt(i)-'0';
                a++;
            }
        }
    for(int i = 0 ; i < num.length;i++){
        for(int j = i+1;j<num.length;j++){
            if (num[i] < num[j]) {
                int temp = num[i];
                num[i] = num[j];
                num[j] = temp;
            }
        }
    }
    int max = -1;

    for (int i = 0; i < a; i++) {
        if (num[i] != max) {
            if (max == -1) {
                max = num[i];
            }else {
                return num[i];
            }                                                                                         }
    }
    return -1;
    }
}