package binarysearchdsa;

public class guessgame {
    public int guessNumber(int n) {
        int low = 1;
        int high = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int result =(mid);

            if (result == 0) {
                return mid;
            } else if (result < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return -1;
    }

    // Example stub for the guessing API.
    // Replace this implementation with the actual API call.

public static void main( String[] args) {
    guessgame obj=new guessgame();
    int n=10;
    int answer=obj.guessNumber(n);
    System.out.println("guessed number:+6");
}
}

