package androidx.media3.common;

import defpackage.px3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class VideoFrameProcessingException extends Exception {
    public VideoFrameProcessingException(Throwable th, long j) {
        super(j == -9223372036854775807L ? " @UNSET" : px3.h(j, " @"), th);
    }

    public static VideoFrameProcessingException a(long j, Exception exc) {
        return exc instanceof VideoFrameProcessingException ? (VideoFrameProcessingException) exc : new VideoFrameProcessingException(exc, j);
    }

    public VideoFrameProcessingException(String str) {
        super(str.concat(" @UNSET"));
    }

    public VideoFrameProcessingException(Throwable th) {
        this(th, -9223372036854775807L);
    }
}
