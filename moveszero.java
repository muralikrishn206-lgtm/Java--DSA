 class moveszero {
    public static void main(String[] args) {
      int[] zeroarray={10,0,20,3,0,21,0} ;
      int index=0;
      for (int i= 0; i < zeroarray.length; i++) {
        if(zeroarray[i]!=0){
            zeroarray[index]=zeroarray[i];
            index++;

        }
        
      }
      while (index<zeroarray.length) {
        zeroarray[index]=0;
        index++;
        
      }
      System.out.println("\nMove Zeros:");
    for (int i= 0; i< zeroarray.length; i++) {
        System.out.print(zeroarray[i] + " ");
        
    }
        
    }
    
}
