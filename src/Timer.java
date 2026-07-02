public class Timer {
    private String name;
    private long startTime;
    private long elapsedTime;
    private boolean paused;

    public Timer(String name) {
        this.name = name;
    }

    public void start() {
        startTime = System.currentTimeMillis();
        elapsedTime = 0;
        paused = false;
    }

    public void pause() {
        if (!paused) {
            elapsedTime = System.currentTimeMillis() - startTime;
            paused = true;
        }
    }

    public void resume() {
        if (paused) {
            startTime = System.currentTimeMillis() - elapsedTime;
            paused = false;
        }
    }

    public long getDuration() {
        return paused
                ? elapsedTime
                : System.currentTimeMillis() - startTime;
    }

    public String getName() {
        return name;
    }

    public void rename(String newName) {
        this.name = newName;
    }

    @Override
    public String toString() {
        long duration = getDuration();

        long hours = duration / 3_600_000;
        long minutes = (duration % 3_600_000) / 60_000;
        float seconds = (duration % 60_000) / 1000f;

        String pau = paused ? " (paused)" : "";

        if (hours > 0) {
            return String.format("%s: %d hr %d min %.2f sec%s",
                    name, hours, minutes, seconds, pau);
        }

        if (minutes > 0) {
            return String.format("%s: %d min %.2f sec%s",
                    name, minutes, seconds, pau);
        }

        return String.format("%s: %.2f sec%s", name, seconds, pau);
    }
}



