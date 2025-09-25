class genarr {
    
    public static long[] ww() {
        long w[] = new long[14];
        for (int i=0; i<=13; i++) {
            w[i] = i+6;
        }
        return w;
    }

    public static double[] xx() {
        double x[] = new double[20];
        for (int i=0; i<=19; i++) {
            x[i] = Math.random()*24-11;
        }
        return x;
    }   

    public static boolean nal(long y) {
        long l[] = {9,11,12,13,17,18,19};
        for (int i=0; i<=l.length-1; i++) {
            if (y==l[i]) {
                return true;
            }
        }
        return false;
    }
}


class arrout {
    
    public static void arr_out(double[][] s) {
        for (int i=0;i<=13;i++) {
            for (int j=0;j<=19;j++) {
                System.out.printf("%10.4f", s[i][j]);
            }
            System.out.println();
        };

    }
}


class calc {

    public static double oot1(double x) {
        double g = Math.pow( ((2.0/3+Math.atan(Math.sqrt((x+1)/24))) / (Math.pow(Math.tan(x),Math.tan(x)))), Math.sqrt( (1.0/4-Math.cos(x)) / (Math.pow(x, x/(1-x))) ));
        return g;
    }
    
    public static double oot2(double x) {
        double g = Math.log( (Math.PI) / (Math.pow((2*Math.PI+Math.abs(x)),x)+1) );
        return g;
    }

    public static double oot3(double x) {
        double g = Math.pow( (Math.pow(Math.sqrt( (Math.atan((x+1)/24)/3) ) ,1.0/3)) , (0.25/(Math.tan(Math.asin((x+1)/24)))));
        return g;
    }
}


class Main {
    public static void main(String[] args) {

        long[] w = genarr.ww();
        double[] x = genarr.xx();
        double[][] s = new double[14][20];

        for (int i=0; i<=13; i++) {
             if (w[i]==7) {
                for (int j=0; j<=19; j++) {
                    s[i][j] = calc.oot1(x[j]);
                }
             }
             else if (genarr.nal(w[i])) {
                for (int j=0; j<=19; j++) {
                  s[i][j] = calc.oot2(x[j]);
                }
        }
             else {
                for (int j=0; j<=19; j++) {
                  s[i][j] = calc.oot3(x[j]);
                }
             }
    }

        arrout.arr_out(s);
    }
}