class Solution {
    public boolean isUgly(int n) {

// Solution 2 :

    if(n <= 0){
        return false;
    }

    

    int[] arr = {2,3,5};

    for(int no : arr){
        while(n % no == 0){
            n /= no;
        }
    }

    return n == 1;


// Solution 1 : 

        // if(n <= 0) return false;

        // if(n == 1) return true;


        // ArrayList<Integer> list = new ArrayList<>();
        // while(n % 2 == 0){
        //     list.add(2);

        //     n /= 2;
        // }

        // for(int i=3; i<=Math.sqrt(n); i += 2){
        //     while(n % i == 0){
        //         list.add(i);
        //         n /= i;
        //     }
            
        // }

        // if(n > 1){
        //     list.add(n);
        // }

        // for(int i=0; i<list.size(); i++){
        //     if(!(list.get(i) == 2 || list.get(i) == 3 || list.get(i) == 5)){
        //         return false;
        //     }
        // }

        // return true;
    }
}