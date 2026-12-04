public class MediaFormatAdapter implements AudioPlayer {
    private final AdvancedCodecLibrary codecLibrary;

    public MediaFormatAdapter(AdvancedCodecLibrary codecLibrary) {
        this.codecLibrary = codecLibrary;
    }

    @Override
    public void play(String fileName) {
        String lower = fileName.toLowerCase();
        if (lower.endsWith(".flac")) {
            codecLibrary.decodeFlac(fileName);
        } else if (lower.endsWith(".ogg")) {
            codecLibrary.decodeOgg(fileName);
        } else {
            throw new IllegalArgumentException("Adapter does not support format: " + fileName);
        }
    }
}