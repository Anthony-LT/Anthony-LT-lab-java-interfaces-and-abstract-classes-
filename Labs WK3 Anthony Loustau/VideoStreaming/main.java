package VideoStreaming;

public class main {
    public static void main(String[] args) {
        tvSeries series = new tvSeries("Stranger Things", 45, 34);
        movie movie = new movie("Inception", 148, 8.5);

        System.out.println(series.getInfo());
        System.out.println(movie.getInfo());
    }
}
