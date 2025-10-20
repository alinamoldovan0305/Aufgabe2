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

    //Es gibt ein Array mit n positiven Zahlen. Finden Sie die maximale Summe von n- 1 Zahlen.
    public static int maximalesumme(int [] zahlen){
        int min=minimum(zahlen);
        boolean ignore=false;
        int sum=0;

        for(int i=0; i<zahlen.length; i++){
            if(zahlen[i]==min && !ignore){
                ignore=true;
            }
            else {
                sum+=zahlen[i];
            }

        }
        return sum;
    }
    //Es gibt ein Array mit n positiven Zahlen. Finden Sie die minimale Summe von n- 1 Zahlen.
    public static int minimalesumme(int [] zahlen){
        int max=maximum(zahlen);
        boolean ignore=false;
        int sum=0;

        for(int i=0; i<zahlen.length; i++){
            if(zahlen[i]==max && !ignore){
                ignore=true;
            }
            else {
                sum+=zahlen[i];
            }

        }
        return sum;
    }

}
