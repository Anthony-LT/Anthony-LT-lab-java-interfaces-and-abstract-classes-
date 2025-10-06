package VideoStreaming;

public class movie extends video {
    private double rating;

    public movie(String title, int duration, double rating) {
        super(title, duration);
        this.rating = rating;
    }

    @Override
    public String getInfo() {
        return "Movie: " + title + ", Duration: " + duration + " minutes, Rating: " + rating;
    }
}
