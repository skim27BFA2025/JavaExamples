public class NestingLoops {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.println("*");
        }

    }
        public static void printStars(int row,int c)
        {
            for (int ro=0;ro<3;ro++)
            {
                for (int co=0;co<7;co++) {
                    System.out.println("*");
                }
            }
            System.out.println();

        }
    }



