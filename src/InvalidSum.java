import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;

public class InvalidSum {
    private static String str = "3335355312-3335478020,62597156-62638027,94888325-95016472,4653-6357,54-79,1-19,314-423,472-650,217886-298699,58843645-58909745,2799-3721,150748-178674,9084373-9176707,1744-2691,17039821-17193560,2140045-2264792,743-1030,6666577818-6666739950,22946-32222,58933-81008,714665437-714803123,9972438-10023331,120068-142180,101-120,726684-913526,7575737649-7575766026,8200-11903,81-96,540949-687222,35704-54213,991404-1009392,335082-425865,196-268,3278941-3383621,915593-991111,32-47,431725-452205";

        public boolean isValid(String string,String substr){
            for(int i = 0;i<string.length();i+=substr.length()){
//                System.out.println(i);
//                System.out.println(string.length());
                if(!string.startsWith(substr, i))
                    return false;
            }
            return true;
        }
    public BigInteger findSumOfTwo(String a,String b){
        BigInteger bi = new BigInteger("0");
        long left = Long.parseLong(a);
        long right = Long.parseLong(b);
        for(left = left;left<=right;left++){
            String temp = String.valueOf(left);

            for(int i = 1;i<=temp.length()/2;i++){
                if(isValid(temp,temp.substring(0,i))){
                    bi = bi.add(new BigInteger(temp));
                    break;
                }
            }

        }
        return bi;
    }
    public BigInteger findSum(){
        String[] res = str.split(",");
        BigInteger bi = new BigInteger("0");

//        System.out.println(bi);
        for(String str: res){
            String left = str.split("-")[0];
            String right = str.split("-")[1];
//            System.out.println(findSumOfTwo(left,right));
            bi = bi.add(findSumOfTwo(left,right));

        }
        System.out.println(bi);
        return bi;
    }

}
