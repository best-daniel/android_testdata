package androidx.media3.exoplayer.audio;

import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSink$ConfigurationException extends Exception {
    public final b a;

    public AudioSink$ConfigurationException(Exception exc, b bVar) {
        super(exc);
        this.a = bVar;
    }

    public AudioSink$ConfigurationException(b bVar, String str) {
        super(str);
        this.a = bVar;
    }
}
