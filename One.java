package Git;
public class One {
    
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        int count=0;
        for(int fruit:fruits){
            for(int i=0;i<baskets.length;i++){
                if(baskets[i]>=fruit){
                    count++;
                    baskets[i]=-1;
                    break;
                }
            }
        }
        return fruits.length-count;
    }
}

