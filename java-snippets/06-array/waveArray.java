//this is the g4g problem on leetcode style so it is in shortcut (abhishek special method)



class solution {
  public void sortInwave(int arr[]){
   for(int i=0; i< arr.length; i+=2){
   
   if(i+1< arr.length){
     int temp = arr[i];
     arr[i]= arr[i+1];
     arr[i+1] = temp;
   
   }
   else break;
   
   }
  
  
  
  }



}
