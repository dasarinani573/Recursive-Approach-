public class RecursiveApproach {
    public static int knapsack(int index,int capacity,in[]weight,int[]value){
        if(index==0){
            if(weight[0]<=capacity)
                return value[0];
            return 0;
        }
        int notTake=knapsack(index-1,capacity,weight,value);
        int take=Ingteger.MIN_VALUE;
        if(weight[index]<=capacity){
            take =value[index]+knapsack(index-1,capacity_weight[index],weight,value);
            return Math.max(take,nottake);
        }
    }
    
}
