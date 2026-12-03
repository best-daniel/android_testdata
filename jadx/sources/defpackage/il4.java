package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class il4 implements Runnable {
    public static final /* synthetic */ il4 b = new il4(2);
    public final /* synthetic */ int a;

    public /* synthetic */ il4(int i) {
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (fl4.d()) {
                        fl4.a().f();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 1:
            case 2:
            default:
                return;
        }
    }

    private final void a() {
    }

    private final /* synthetic */ void b() {
    }

    private final void c() {
    }
}
