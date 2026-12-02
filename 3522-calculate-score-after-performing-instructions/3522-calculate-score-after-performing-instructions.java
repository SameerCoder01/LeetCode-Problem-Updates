class Solution {
    public long calculateScore(String[] instructions, int[] values) {

        int n = instructions.length;

        long score = 0;

        int i = 0;

        boolean[] visited = new boolean[n];


        while(i >= 0 && i < n && visited[i] == false){
            if(instructions[i].equals("add")){

                visited[i] = true;
                score += values[i];
                i++;
            }else{
                visited[i] = true;
                i = i + values[i];
            }
        }

        return score;
    }
}