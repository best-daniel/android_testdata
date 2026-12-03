package androidx.media3.common;

import defpackage.hh3;
import defpackage.mmc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class PlaybackException extends Exception {
    public final int a;
    public final long b;

    static {
        hh3.t(0, 1, 2, 3, 4);
        mmc.C(5);
    }

    public PlaybackException(String str, Throwable th, int i, long j) {
        super(str, th);
        this.a = i;
        this.b = j;
    }
}
