package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import livekit.org.webrtc.VideoCodecStatus;
import livekit.org.webrtc.VideoEncoder;
import livekit.org.webrtc.VideoFrame;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c7b implements VideoEncoder {
    public final VideoEncoder a;
    public final ExecutorService b;
    public VideoEncoder.Settings c;

    public c7b(VideoEncoder videoEncoder) {
        this.a = videoEncoder;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.b = executorServiceNewSingleThreadExecutor;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoCodecStatus a(final VideoEncoder.BitrateAllocation bitrateAllocation, final int i) throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new Callable() { // from class: a7b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a.a(bitrateAllocation, i);
            }
        }).get();
        obj.getClass();
        return (VideoCodecStatus) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final long createNative(final long j) throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new Callable() { // from class: b7b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Long.valueOf(this.a.a.createNative(j));
            }
        }).get();
        obj.getClass();
        return ((Number) obj).longValue();
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoCodecStatus encode(VideoFrame videoFrame, VideoEncoder.EncodeInfo encodeInfo) throws ExecutionException, InterruptedException {
        videoFrame.getClass();
        Object obj = this.b.submit(new z14(1, this, videoFrame, encodeInfo)).get();
        obj.getClass();
        return (VideoCodecStatus) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoEncoder.EncoderInfo getEncoderInfo() throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new z6b(this, 3)).get();
        obj.getClass();
        return (VideoEncoder.EncoderInfo) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final String getImplementationName() throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new z6b(this, 1)).get();
        obj.getClass();
        return (String) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoEncoder.ResolutionBitrateLimits[] getResolutionBitrateLimits() throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new z6b(this, 2)).get();
        obj.getClass();
        return (VideoEncoder.ResolutionBitrateLimits[]) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoEncoder.ScalingSettings getScalingSettings() throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new z6b(this, 0)).get();
        obj.getClass();
        return (VideoEncoder.ScalingSettings) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoCodecStatus initEncode(VideoEncoder.Settings settings, VideoEncoder.Callback callback) throws ExecutionException, InterruptedException {
        settings.getClass();
        this.c = settings;
        Object obj = this.b.submit(new z14(2, this, settings, callback)).get();
        obj.getClass();
        return (VideoCodecStatus) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final boolean isHardwareEncoder() throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new z6b(this, 4)).get();
        obj.getClass();
        return ((Boolean) obj).booleanValue();
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoCodecStatus release() throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new z6b(this, 5)).get();
        obj.getClass();
        return (VideoCodecStatus) obj;
    }

    @Override // livekit.org.webrtc.VideoEncoder
    public final VideoCodecStatus setRates(VideoEncoder.RateControlParameters rateControlParameters) throws ExecutionException, InterruptedException {
        Object obj = this.b.submit(new lp3(3, this, rateControlParameters)).get();
        obj.getClass();
        return (VideoCodecStatus) obj;
    }
}
