class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int rev=0;
        int org=x;
        while(x!=0){
        rev=(rev*10)+(x%10);
        x=x/10;
        }
        return org==rev;
    }
}


// ---- submission 2026-09-29 15:32:25 ----

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int rev=0;
        int num=x;
        while(num!=0){
        rev=(rev*10)+(num%10);
        num=num/10;
        }
        if(rev==x){
            return true;
        }
        return false;
    }
}


// ---- submission 2026-09-29 15:31:46 ----

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int rev=0;
        int num=x;
        while(num!=0){
        rev=(rev*10)+(num%10);
        num=num/10;
        }
        if(x==rev){
            return true;
        }
        return false;
    }
}


// ---- submission 2026-09-29 15:30:35 ----

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int rev=0;
        int org=x;
        while(x!=0){
        rev=(rev*10)+(x%10);
        x=x/10;
        }
        if(org==rev){
            return true;
        }
        return false;
    }
}


// ---- submission 2026-09-29 15:28:48 ----

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int rev=0;
        int org=x;
        while(x>0){
        rev=(rev*10)+(x%10);
        x=x/10;
        }
        if(org==rev){
            return true;
        }
        return false;
    }
}
