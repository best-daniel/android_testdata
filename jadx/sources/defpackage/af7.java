package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class af7 {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof af7);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ksb.i(ksb.i(ksb.i(Boolean.hashCode(true) * 31, 31, true), 31, true), 31, true);
    }

    public final String toString() {
        return "LocalAudioTrackOptions(noiseSuppression=true, echoCancellation=true, autoGainControl=true, highPassFilter=true, typingNoiseDetection=true)";
    }
}
