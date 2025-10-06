package VideoStreaming;

public abstract class video {
    protected String title;
    protected int duration;

    public video(String title, int duration) {
        this.title = title;
        this.duration = duration;
    }

    public abstract String getInfo();
}