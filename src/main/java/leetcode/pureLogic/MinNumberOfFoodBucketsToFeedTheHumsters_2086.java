package leetcode.pureLogic;

/**
 * User : Shein G.A.{@reeeray}
 * Date : 07.12.2026
 **/
public class MinNumberOfFoodBucketsToFeedTheHumsters_2086 {

    public static void main(String[] args) {

    }

    public static int minimumBuckets(final String hamsters) {
        if(hamsters.contains("HHH")) return -1;
        int res = 0;
        for(int i = 0; i < hamsters.length(); i++) {
            if(hamsters.charAt(i) == 'H') {
                if(i + 1 < hamsters.length() && hamsters.charAt(i + 1) == '.') {
                    res++;
                    i+=2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    res++;
                } else {
                    return -1;
                }
            }
        }
        return res;
    }
}
