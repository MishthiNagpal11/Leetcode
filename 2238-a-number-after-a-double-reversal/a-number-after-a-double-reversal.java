class Solution {
    public boolean isSameAfterReversals(int num) {
        int reversed1=reverse(num);
        int reversed2=reverse(reversed1);
        if(reversed2==num){
            return true;
        }
        return false;
    }
    public int reverse(int x){
        int rev=0;
        while(x>0){
            int digit=x%10;
            rev=rev*10+digit;
            x=x/10;
        }
        return rev;
    }
}