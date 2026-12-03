package defpackage;

import androidx.sqlite.driver.bundled.BundledSQLiteConnectionKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c31 implements j5a {
    public final long a;
    public volatile boolean b;

    public c31(long j) {
        this.a = j;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        this.b = true;
        BundledSQLiteConnectionKt.nativeClose(this.a);
    }

    @Override // defpackage.j5a
    public final p5a t0(String str) {
        str.getClass();
        if (!this.b) {
            return new f31(BundledSQLiteConnectionKt.nativePrepare(this.a, str));
        }
        qkd.k("connection is closed");
        throw null;
    }
}
