class Solution {
    public int minimumBuckets(String hamsters) {

        int n = hamsters.length();

        int count = 0;

        if(n == 1){
            if(hamsters.charAt(0) == 'H'){
                return -1;
            }else{
                return 0;
            }
        }

        int i = 0;

        boolean[] arr = new boolean[n];

        while(i < n){

            if(hamsters.charAt(i) == 'H'){

                if(i > 0 && arr[i-1]){
                    i++;
                    continue;
                }
                
                if(i == 0){
                    if(hamsters.charAt(i+1) == '.'){
                        arr[i+1] = true;
                        count++;
                    }else{
                        return -1;
                    }
                }else if(i == n-1){
                    if(hamsters.charAt(i-1) == '.'){
                        arr[i-1] = true;
                        count++;
                    }else{
                        return -1;
                    }
                }else{
                    boolean leftempty = hamsters.charAt(i-1) == '.';
                    boolean rightempty = hamsters.charAt(i+1) == '.';

                    if(!leftempty && !rightempty){
                        return -1;
                    }

                    if(rightempty && i+2 < n && hamsters.charAt(i+2) == 'H'){
                        arr[i+1] = true;
                        count++;
                    }else if(leftempty){
                        arr[i-1] = true;
                        count++;
                    }else{
                        arr[i+1] = true;
                        count++;
                    }
                }
            }
            
            
            
            i++;
        }

        return count;

        // int n = hamsters.length();
        // if(n == 1){
        //     if(hamsters.charAt(0) == 'H'){
        //         return -1;
        //     }else{
        //         return 0;
        //     }
        // }

        // int i = 0;

        // int count = 0;

        // boolean[] arr = new boolean[n];

        // while(i<n){
        //     if(hamsters.charAt(i) == 'H'){
        //         if(i != 0 && i !=n-1){
        //             if(hamsters.charAt(i-1) != '.' && hamsters.charAt(i+1) != '.'){
        //                 return -1;
        //             }
        //         }else if(i == 0){
        //             if(hamsters.charAt(i+1) != '.'){
        //                 return -1;
        //             }
        //         }else if(i == n-1){
        //             if(hamsters.charAt(i-i) != '.'){
        //                 return -1;
        //             }
        //         }else{
        //             continue;
        //         }

        //         if(i == 0){
        //             if(arr[i+1] == false){
        //                 count++;
        //                 arr[i+1] = true;
        //             }
        //         }else if(i == n-1){
        //             if(arr[i-1] == false){
        //                 count++;
        //                 arr[i-1] = true;
        //             } 
        //         }else{
        //             if(arr[i-1] == false && arr[i+1] == false){
        //                 count++;
        //                 if(i+2 < n && hamsters.charAt(i+2) == 'H'){
        //                     arr[i+1] = true;
        //                 }
        //             }
        //         }


        //     }
        //     i++;

            
        // }
        // return count;
    }
}