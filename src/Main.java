import algorithms.RabinKarp;

void main() {
    String text = "ABABABA";
    String pattern = "ABA";

    RabinKarp hashing = new RabinKarp(text, pattern);

    hashing.search();

}
