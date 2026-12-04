public class StandardAudioPlayer implements AudioPlayer {
    private final MediaFormatAdapter formatAdapter;

    public StandardAudioPlayer() {
        this.formatAdapter = new MediaFormatAdapter(new AdvancedCodecLibrary());
    }

    @Override
    public void play(String fileName) {
        String lower = fileName.toLowerCase();
        if (lower.endsWith(".mp3")) {
            System.out.println("[StandardAudioPlayer] Playing native MP3 file: " + fileName);
        } else if (lower.endsWith(".flac") || lower.endsWith(".ogg")) {
            formatAdapter.play(fileName);
        } else {
            System.out.println("[Error] Unsupported audio format: " + fileName);
        }
    }
}