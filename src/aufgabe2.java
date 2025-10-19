public class aufgabe2 {

    //Es gibt ein Array mit n positiven Zahlen. Finden Sie die maximale Zahl.
    public static int maximum(int [] zahlen){
        int max=zahlen[0];
        for(int i=0; i<zahlen.length; i++){
            if(zahlen[i]>max){
                max = zahlen[i];
            }
        }
        return max;
    }

    //Es gibt ein Array mit n positiven Zahlen. Finden Sie die minimale Zahl.
    public static int minimum(int [] zahlen){
        int min=zahlen[0];
        for(int i=0; i<zahlen.length; i++){
            if(zahlen[i]<min){
                min = zahlen[i];
            }
        }
        return min;
    }
}
