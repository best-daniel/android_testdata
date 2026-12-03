package androidx.media3.common.audio;

import defpackage.qe0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioProcessor$UnhandledAudioFormatException extends Exception {
    public final qe0 a;

    public AudioProcessor$UnhandledAudioFormatException(String str, qe0 qe0Var) {
        super(str + " " + qe0Var);
        this.a = qe0Var;
    }

    public AudioProcessor$UnhandledAudioFormatException(qe0 qe0Var) {
        this("Unhandled input format:", qe0Var);
    }
}
