class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s=new Stack<>();
        for(String op: operations)
        {
            if(op.equals("+")){
              int x=s.pop();
              int sum=x+s.peek();
             s.push(x);
             s.push(sum);
            }
            else if(op.equals("C")){
                s.pop();
            }
            else if(op.equals("D")){
                s.push(s.peek()*2);
            }
            else{
                s.push(Integer.parseInt(op));
            }


        }
       int ans=0;
        while(!s.isEmpty())
        {
           int w=s.pop();
            ans=ans+w;
        }
        return ans;
        
    }
}