package VideoStreaming;

public class tvSeries extends video {
    private int episodes;

    public tvSeries(String title, int duration, int episodes) {
        super(title, duration);
        this.episodes = episodes;
    }

    @Override
    public String getInfo() {
        return "TV Series: " + title + ", Duration: " + duration + " minutes, Episodes: " + episodes;
    }
}
