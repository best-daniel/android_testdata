package defpackage;

import android.net.ConnectivityManager;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bd8 implements Closeable {
    public final ConnectivityManager.NetworkCallback a;
    public final z86 b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final AtomicBoolean d = new AtomicBoolean(false);

    public bd8(ConnectivityManager.NetworkCallback networkCallback, z86 z86Var) {
        this.a = networkCallback;
        this.b = z86Var;
    }

    public final synchronized void a() {
        if (!this.d.get() && this.c.compareAndSet(true, false)) {
            try {
                z86 z86Var = this.b;
                ((ConnectivityManager) z86Var.a).unregisterNetworkCallback(this.a);
            } catch (IllegalArgumentException unused) {
                fi7 fi7Var = fi7.d;
                if (fi7Var.compareTo(g7f.a) >= 0) {
                    ou6.d(fi7Var, null, "NetworkCallback was unregistered multiple times?");
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.d.get()) {
                return;
            }
            if (this.c.get()) {
                a();
            }
            this.d.set(true);
        } catch (Throwable th) {
            throw th;
        }
    }
}
