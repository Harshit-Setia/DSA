/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int s=1;

        while(s<n){
            int mid=(n-s)/2+s;

            switch(guess(mid)){
                case 0:
                    return mid;
                case 1:
                    s=mid+1;
                    break;
                case -1:
                    n=mid;
                    break;
            }
        }
        return s;
    }
}