package defpackage;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class etc {
    private final ftc impl = new ftc();

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        str.getClass();
        autoCloseable.getClass();
        ftc ftcVar = this.impl;
        if (ftcVar != null) {
            if (ftcVar.d) {
                ftc.a(autoCloseable);
                return;
            }
            synchronized (ftcVar.a) {
                autoCloseable2 = (AutoCloseable) ftcVar.b.put(str, autoCloseable);
            }
            ftc.a(autoCloseable2);
        }
    }

    public final void clear$lifecycle_viewmodel() {
        ftc ftcVar = this.impl;
        if (ftcVar != null && !ftcVar.d) {
            ftcVar.d = true;
            synchronized (ftcVar.a) {
                try {
                    Iterator it = ftcVar.b.values().iterator();
                    while (it.hasNext()) {
                        ftc.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = ftcVar.c.iterator();
                    while (it2.hasNext()) {
                        ftc.a((AutoCloseable) it2.next());
                    }
                    ftcVar.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        T t;
        str.getClass();
        ftc ftcVar = this.impl;
        if (ftcVar == null) {
            return null;
        }
        synchronized (ftcVar.a) {
            t = (T) ftcVar.b.get(str);
        }
        return t;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        autoCloseable.getClass();
        ftc ftcVar = this.impl;
        if (ftcVar != null) {
            if (ftcVar.d) {
                ftc.a(autoCloseable);
                return;
            }
            synchronized (ftcVar.a) {
                ftcVar.c.add(autoCloseable);
            }
        }
    }

    @x24
    public void addCloseable(Closeable closeable) {
        closeable.getClass();
        ftc ftcVar = this.impl;
        if (ftcVar != null) {
            if (ftcVar.d) {
                ftc.a(closeable);
                return;
            }
            synchronized (ftcVar.a) {
                ftcVar.c.add(closeable);
            }
        }
    }
}
