/*class Main {
    public static void main(String[] args) {
        System.out.println(factorial(170));
        System.out.println(arithmetic(100));
    }
        //n! = n*(n-1)*(n-2)*...**2*1
        //precondition n>0
        public static double factorial(int n)
        {
            double fact = 1;
            for (int i= n ; i>=1 ;i--)
            {
                fact *=i;
            }
            return fact;
        }
    //sum = 1/i^2  n=100.
        public static double arithmetic(int n)
        {
            int a=1;
            for(int a;n<=100;n++)
            {
                a=1/Math.sqrt(2);
            }
            return a;
        }
    }
// code for the sumdigits hwer eall the digits for the input add up*/