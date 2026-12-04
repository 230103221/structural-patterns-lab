public class Main {
    public static void main(String[] args) {
        AudioPlayer player = new StandardAudioPlayer();

        player.play("rock_anthem.mp3");
        player.play("symphony_no_9.flac");
        player.play("game_soundtrack.ogg");
        player.play("archive_video.avi");
    }
}