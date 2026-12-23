package HashMap;

import java.util.HashMap;
import java.util.Map;

public class maxFrequencyElements {
    public static  void frequency(int [] arr){
        int max=0;
        int answer=arr[0];

        for(int i=0;i< arr.length;i++){
            int count=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }

            if(count>max){
                max=count;
                answer=arr[i];
            }



        }
        System.out.println("max count :"+answer+":"+max);

    }

    public static  void frequency1(int [] arr){

        int max=0;
        int answer=arr[0];
        for (int i = 0; i < arr.length; i++) {

            int count = 1;

            // Check whether this element appeared before
            boolean visited = false;

            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    visited = true;
                    break;
                }
            }

            if (visited) {
                continue;
            }

            // Count frequency
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }


            System.out.println(arr[i] + " -> " + count);
            if(count>max){
                max=count;
                answer=arr[i];
            }

        }

        System.out.println("max count :"+answer+":"+max);

    }


    public static  void MaxFrequency(int arr[]){
        int max=0;
        int ans=arr[0];
        Map<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(!(mp.containsKey(arr[i]))){
                mp.put(arr[i],1);
            }else{
                mp.put(arr[i],mp.get(arr[i]) + 1);
            }
        }

        for(Map.Entry<Integer,Integer> e:mp.entrySet()){
            System.out.println("Key: " + e.getKey() + ", Value: " + e.getValue());
            if(e.getValue()>max){
                max=e.getValue();
                ans=e.getKey();
            }
        }


        System.out.println("max frequency elements is:"+ans);







    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 2,2,2,3, 1, 2, 1, 4};


//        maxFrequencyElements.frequency1(arr);
        maxFrequencyElements.MaxFrequency(arr);





    }
}
