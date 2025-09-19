//package se233.model;
//
//public class ConversionConfig {
//    private final String format;
//    private final int bitrate;
//    private final int sampleRate;
//    private final int channels;
//
//    public ConversionConfig(String format, int bitrate, int sampleRate, int channels) {
//        this.format = format;
//        this.bitrate = bitrate;
//        this.sampleRate = sampleRate;
//        this.channels = channels;
//    }
//
//    public String getFormat() {
//        return format;
//    }
//    public int getBitrate() {
//        return bitrate;
//    }
//    public int getSampleRate() {
//        return sampleRate;
//    }
//    public int getChannels() {
//        return channels;
//    }
//}

package se233.model;

public class ConversionConfig {
    private final String format;
    private final int bitrate;      // เพิ่ม bitrate
    private final int sampleRate;
    private final int channels;

    public ConversionConfig(String format, int bitrate, int sampleRate, int channels) {
        this.format = format;
        this.bitrate = bitrate;
        this.sampleRate = sampleRate;
        this.channels = channels;
    }

    public String getFormat() {
        return format;
    }
    public int getBitrate() {
        return bitrate;
    }
    public int getSampleRate() {
        return sampleRate;
    }
    public int getChannels() {
        return channels;
    }
}

