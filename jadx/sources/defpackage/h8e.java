package defpackage;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h8e extends w1e {
    public final i8e a;

    public h8e(i8e i8eVar, lge lgeVar) {
        this.a = i8eVar;
        crf.l(lgeVar, "time");
    }

    public static Level c(int i) {
        int i2 = i - 1;
        if (i2 != 1) {
            return (i2 == 2 || i2 == 3) ? Level.FINE : Level.FINEST;
        }
        return Level.FINER;
    }

    @Override // defpackage.w1e
    public final void a(int i, String str) {
        n3e n3eVar = this.a.b;
        Level levelC = c(i);
        if (i8e.c.isLoggable(levelC)) {
            i8e.b(n3eVar, levelC, str);
        }
        if (i != 1) {
            synchronized (this.a.a) {
            }
        }
    }

    @Override // defpackage.w1e
    public final void b(int i, String str, Object... objArr) {
        Level levelC = c(i);
        if (i != 1) {
            synchronized (this.a.a) {
            }
        }
        a(i, i8e.c.isLoggable(levelC) ? MessageFormat.format(str, objArr) : null);
    }
}
