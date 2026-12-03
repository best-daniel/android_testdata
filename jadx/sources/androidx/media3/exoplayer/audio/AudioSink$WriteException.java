package androidx.media3.exoplayer.audio;

import androidx.media3.common.b;
import defpackage.oe9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSink$WriteException extends Exception {
    public final int a;
    public final boolean b;
    public final b c;

    public AudioSink$WriteException(int i, b bVar, boolean z) {
        super(oe9.j(i, "AudioTrack write failed: "));
        this.b = z;
        this.a = i;
        this.c = bVar;
    }
}
