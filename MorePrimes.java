class MorePrimes {

    public static void main(String[] args) {
        long primes[] = new long[20];
        primes[0] = 2;
        primes[1] = 3;
        long number = 5;
        int count;
        outer: for (count = 2; count < primes.length; number += 2) {
            long limit = (long) Math.ceil(Math.sqrt((double) number));
            for (int i = 1; i < count && primes[i] <= limit; i++) {
                if (number % primes[i] == 0) {
                    continue outer;
                }
                primes[count++] = number;
            }

        }

        for (int i = 0; i < primes.length; i++) {
            System.out.print(primes[i] + " ");
        }

    }
}