class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st=new Stack<>();
        for(int i:asteroids){
            if(st.isEmpty()||i>=0||st.peek()<0){
                st.add(i);
            }
            else{
                while(!st.isEmpty()&&st.peek()>=0&&st.peek()<-i){
                    st.pop();
                }
                if(st.isEmpty()||st.peek()<0){
                    st.add(i);
                }
                else if(st.peek()<=-i) st.pop();
            }
        }
        return st.stream().mapToInt(Integer::intValue).toArray();
    }
}