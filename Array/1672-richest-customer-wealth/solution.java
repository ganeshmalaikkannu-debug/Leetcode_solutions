class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        for (int[] customer : accounts) {
            int sum = 0;
            for (int money : customer) {
                sum += money;
            }
            max = Math.max(max, sum);
        }
        return max;
    }
}


// ---- submission 2026-12-02 21:08:07 ----

class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;

        for (int[] customer : accounts) {
            int sum = 0;

            for (int money : customer) {
                sum += money;
            }

            max = Math.max(max, sum);
        }

        return max;
    }
}


// ---- submission 2026-12-02 21:04:28 ----

class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=0;
        for(int i=0;i<accounts.length;i++){
            int customer=0;
            for(int j=0;j<accounts[i].length;j++){
                customer+=accounts[i][j];
            }
            if(max<customer){
                max=customer;
            }
        }
        return max;
    }
}
