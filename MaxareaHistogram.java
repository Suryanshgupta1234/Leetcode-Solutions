import java.util.*;

public class MaxareaHistogram {

    public static int  Maxarea(int height[]){
        int maxArea = 0;
        int nsr[] = new int[height.length];
        int nsl[] = new int[height.length];
        //next smaller right
        Stack<Integer> s = new Stack<>();

        for(int i=height.length-1; i>=0 ; i--){
            while(!s.isEmpty() && height[s.peek()] >= height[i]){
                s.pop();
            }if(s.isEmpty()){
                //-1
                nsr[i] = height.length;
            }else{
                //top
                nsr[i] =s.peek();
            }
            s.push(i);
        }

        //next smaller left
         s = new Stack<>();

        for(int i=0; i<height.length ; i++){
            while(!s.isEmpty() && height[s.peek()] >= height[i]){
                s.pop();
            }if(s.isEmpty()){
                //-1
                nsl[i] = -1;
            }else{
                //top
                nsl[i] =s.peek();
            }
            s.push(i);
        }

        //area
        for(int i=0; i<height.length; i++){
            int length = height[i];
            int width = nsr[i] - nsl[i] - 1;
            int area = length * width;
            maxArea = Math.max(area , maxArea);
        }
        return maxArea;

    }

    public static void main(String args[]){
        int height[] = {2,1,5,6,2,3};
        
        System.out.println(Maxarea( height));
    }
}
