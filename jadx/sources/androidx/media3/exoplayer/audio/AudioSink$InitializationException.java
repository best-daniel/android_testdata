package androidx.media3.exoplayer.audio;

import androidx.media3.common.b;
import defpackage.ch0;
import defpackage.px3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSink$InitializationException extends Exception {
    public final boolean a;

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioSink$InitializationException(int i, int i2, int i3, int i4, b bVar, boolean z, AudioOutputProvider$InitializationException audioOutputProvider$InitializationException) {
        StringBuilder sbN = ch0.n("AudioTrack init failed 0 Config(", i, ", ", i2, ", ");
        px3.t(sbN, i3, ", ", i4, ") ");
        sbN.append(bVar);
        sbN.append(z ? " (recoverable)" : "");
        super(sbN.toString(), audioOutputProvider$InitializationException);
        this.a = z;
    }
}
