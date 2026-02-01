import java.util.ArrayList;

public class Water {

    public static int storeWater(ArrayList<Integer>height){

        int maxWater = 0;

        //Broute force approach

        // for(int i=0; i<height.size(); i++){
        //     for(int j=i+1 ; j<height.size(); j++){
        //         int h = Math.min(height.get(i) , height.get(j));
        //         int width = j-i;
        //         int currWater = h * width;
        //         maxWater = Math.max(maxWater , currWater);
        //     }
        // }
        // return maxWater;




        //optimized

        int lp=0 , rp = height.size()-1;

        while(lp <rp){
            int h = Math.min(height.get(lp) , height.get(rp));
            int width = rp - lp;
            int currWater = h * width;

            maxWater = Math.max(maxWater , currWater);

            
            //update pointer
            if(height.get(lp) < height.get(rp)){
            lp++;
            }else{
            rp--;
            }
        }
        return maxWater;

    }

    public static void main(String arg[]){
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);

        System.out.println(storeWater(height));
    }
}
