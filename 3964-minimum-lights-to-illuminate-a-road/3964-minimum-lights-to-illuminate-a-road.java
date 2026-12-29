class Solution {
    public int minLights(int[] lights) {
        if(lights.length == 1) {
            if(lights[0] > 0) {
                return 0;
            }else{
                return 1;
            }
        }
        int n = lights.length;
        int[] diffArray = new int[lights.length];
        for(int i=0 ; i<lights.length ; i++){
            if(lights[i] > 0) {
                int mark1 = Math.max(0 , i - lights[i]);
                int mark2 = Math.min(n-1 , i + lights[i]);
                diffArray[mark1] += 1;
                if(mark2 + 1 < n) {
                    diffArray[mark2+1] -= 1;
                }
            }
        }

        //prefix sum array
        int[] prefix = new int[lights.length];
        prefix[0] = diffArray[0];
        for(int i=1; i<diffArray.length ; i++){
            prefix[i] = prefix[i-1] + diffArray[i];
        }

        //now lets check the bulbs....
        int bulbs = 0;
        for(int i=0 ; i<prefix.length ; i++) {
           if (prefix[i] == 0) {
                bulbs++;

            // Place bulb at i+1 to cover i, i+1, i+2
                // If i is the last index, place it at i instead.
                i += 2;
            }
        }
        return bulbs;
    }

}