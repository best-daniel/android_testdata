package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class bz4 implements qt2 {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public bz4(File file) {
        this.a = file;
    }

    @Override // defpackage.qt2
    public final void close() {
        this.b.set(true);
    }
}
