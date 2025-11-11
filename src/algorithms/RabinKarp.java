package algorithms;

public class RabinKarp{
    private String text;
    private String pattern;

    public RabinKarp(String text, String pattern){
        this.text = text;
        this.pattern = pattern;
    }

    static final int P = 31;
    static final int MOD = 1_000_000_009;

    public static long computeHash(String str) {
        long hash = 0;
        long pPow = 1;
        for(int i = 0; i < str.length(); i++ ) {
            int val = str.charAt(i) - 'A' + 1;
            hash = (hash + val * pPow) % MOD;
            pPow = (pPow * P) % MOD;
        }

        return hash;
    }

    public void search() {
        int n = text.length();
        int m = pattern.length();

        long patternHash = computeHash(pattern);
        long[] hash = new long[n+1];
        long[] power = new long[n+1];
        power[0] = 1;
        for (int i = 1; i <= n; i++) {
            power[i] = (power[i - 1] * P) % MOD;
        }

        for(int i = 0; i < n; i++) {
            int val = text.charAt(i) - 'A' + 1;
            hash[i + 1] = (hash[i] + val * power[i])%MOD;
        }

        for (int i = 0; i + m <= n; i++) {
            long currentHash = (hash[i+m] - hash[i] + MOD) %MOD;
            long normalHash = (patternHash * power[i]) % MOD;

            if(currentHash == normalHash) {
                System.out.println("Pattern on index: " + i);
            }
        }
    }
}
