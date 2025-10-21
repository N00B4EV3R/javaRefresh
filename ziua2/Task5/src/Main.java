public class Main {
    public static void main(String[] args) {
        MusicPlayer musicPlayer = new MusicPlayer();
        VideoPlayer videoPlayer = new VideoPlayer();
        videoPlayer.play();
        videoPlayer.pause();
        musicPlayer.play();
        musicPlayer.stop();
        videoPlayer.play();
        videoPlayer.stop();
    }
}