//package se233.pipeline;
//
//import javafx.application.Platform;
//import javafx.scene.control.ProgressBar;
//import net.bramp.ffmpeg.FFmpeg;
//import net.bramp.ffmpeg.FFprobe;
//import net.bramp.ffmpeg.FFmpegExecutor;
//import net.bramp.ffmpeg.builder.FFmpegBuilder;
//import net.bramp.ffmpeg.builder.FFmpegOutputBuilder;
//import net.bramp.ffmpeg.probe.FFmpegProbeResult;
//import net.bramp.ffmpeg.progress.Progress;
//import net.bramp.ffmpeg.progress.ProgressListener;
//import se233.model.*;
//
//import java.io.File;
//import java.io.IOException;
//import java.util.concurrent.TimeUnit;
//
//public class ConversionTask implements Runnable {
//    private final AudioFile inputFile;
//    private final ConversionConfig config;
//    private final File outputDir;
//    private final ProgressBar progressBar;
//
//    public ConversionTask(AudioFile inputFile, ConversionConfig config, File outputDir, ProgressBar progressBar) {
//        this.inputFile = inputFile;
//        this.config = config;
//        this.outputDir = outputDir;
//        this.progressBar = progressBar;
//    }
//
//    @Override
//    public void run() {
//        try {
//            // ⚠️ ต้องแก้ path ให้ตรงกับเครื่องคุณ
//            FFmpeg ffmpeg = new FFmpeg("/usr/bin/ffmpeg");
//            FFprobe ffprobe = new FFprobe("/usr/bin/ffprobe");
//
//            // Builder หลัก
//            FFmpegBuilder builder = new FFmpegBuilder()
//                    .setInput(inputFile.getPath())
//                    .overrideOutputFiles(true);
//
//            // OutputBuilder แยก
//            FFmpegOutputBuilder output = builder.addOutput(
//                    new File(outputDir, inputFile.getBaseName() + "." + config.getFormat()).getPath()
//            );
//
//            output.setFormat(config.getFormat());
//
//            if (config.getBitrate() > 0) {
//                output.setAudioBitRate(config.getBitrate());
//            }
//
//            output.setAudioSampleRate(config.getSampleRate())
//                    .setAudioChannels(config.getChannels());
//
//            output.done(); // ปิด output
//
//            // Executor
//            FFmpegExecutor executor = new FFmpegExecutor(ffmpeg, ffprobe);
//
//            // ใช้ ffprobe หา duration
//            FFmpegProbeResult in = ffprobe.probe(inputFile.getPath());
//            double durationNs = in.getFormat().duration * TimeUnit.SECONDS.toNanos(1);
//
//            // Run job พร้อม progress
//            executor.createJob(builder, new ProgressListener() {
//                @Override
//                public void progress(Progress progress) {
//                    double percent = Math.min(1.0, progress.out_time_ns / durationNs);
//                    Platform.runLater(() -> progressBar.setProgress(percent));
//                }
//            }).run();
//
//        } catch (IOException e) {
//            Platform.runLater(() -> progressBar.setStyle("-fx-accent: red;"));
//            throw new ConversionException("Error during conversion: " + e.getMessage(), e);
//        }
//    }
//}

package se233.pipeline;

import javafx.application.Platform;
import javafx.scene.control.ProgressBar;
import net.bramp.ffmpeg.FFmpeg;
import net.bramp.ffmpeg.FFprobe;
import net.bramp.ffmpeg.FFmpegExecutor;
import net.bramp.ffmpeg.builder.FFmpegBuilder;
import net.bramp.ffmpeg.builder.FFmpegOutputBuilder;
import net.bramp.ffmpeg.probe.FFmpegProbeResult;
import net.bramp.ffmpeg.progress.Progress;
import net.bramp.ffmpeg.progress.ProgressListener;
import se233.model.*;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class ConversionTask implements Runnable {
    private final AudioFile inputFile;
    private final ConversionConfig config;
    private final File outputDir;
    private final ProgressBar progressBar;

    public ConversionTask(AudioFile inputFile, ConversionConfig config, File outputDir, ProgressBar progressBar) {
        this.inputFile = inputFile;
        this.config = config;
        this.outputDir = outputDir;
        this.progressBar = progressBar;
    }

    @Override
    public void run() {
        try {
            //แก้ path ffmpeg/ffprobe ให้ตรงกับเครื่อง ปหคือ mac กับ window ใช้คนละแบบ
            FFmpeg ffmpeg = new FFmpeg("/usr/bin/ffmpeg");
            FFprobe ffprobe = new FFprobe("/usr/bin/ffprobe");

            FFmpegBuilder builder = new FFmpegBuilder()
                    .setInput(inputFile.getPath())
                    .overrideOutputFiles(true);

            FFmpegOutputBuilder output = builder.addOutput(
                    new File(outputDir, inputFile.getBaseName() + "." + config.getFormat()).getPath()
            );

            output.setFormat(config.getFormat());

            if (config.getBitrate() > 0) {
                output.setAudioBitRate(config.getBitrate());
            }

            output.setAudioSampleRate(config.getSampleRate())
                    .setAudioChannels(config.getChannels());

            output.done();

            FFmpegExecutor executor = new FFmpegExecutor(ffmpeg, ffprobe);

            FFmpegProbeResult in = ffprobe.probe(inputFile.getPath());
            double durationNs = in.getFormat().duration * TimeUnit.SECONDS.toNanos(1);

            executor.createJob(builder, new ProgressListener() {
                @Override
                public void progress(Progress progress) {
                    double percent = Math.min(1.0, progress.out_time_ns / durationNs);
                    Platform.runLater(() -> progressBar.setProgress(percent));
                }
            }).run();

        } catch (IOException e) {
            Platform.runLater(() -> progressBar.setStyle("-fx-accent: red;"));
            throw new ConversionException("Error during conversion: " + e.getMessage(), e);
        }
    }
}

