public class PerformanceTest {

    public static void main(String[] args) {

        long start,end;
        start = System.currentTimeMillis();
        StringBuilder sb1 = new StringBuilder();
        for(int i=0;i<10000;i++){
            sb1.append("x");
        }
        end = System.currentTimeMillis();
        long zeit1 = end-start;

        start = System.currentTimeMillis();
        StringBuffer sb2 = new StringBuffer();
        for(int i=0;i<10000;i++){
            sb2.append("x");
        }
        end = System.currentTimeMillis();
        long zeit2 = end-start;

        if(zeit1<zeit2)
            System.out.println("1");
        else
            System.out.println("2");
    }
}
