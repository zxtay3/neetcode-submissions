class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] cars = new int[n][2];

        for (int i = 0; i < n; i++){
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> Integer.compare(b[0], a[0]));

        ArrayDeque<Double> stack = new ArrayDeque<>();
        for (int[] car : cars){
            double currTime = (double)(target - car[0]) / car[1];
            if (stack.isEmpty() || currTime > stack.peek()){
                stack.push(currTime);
            }
        }
        return stack.size();

    }
}
