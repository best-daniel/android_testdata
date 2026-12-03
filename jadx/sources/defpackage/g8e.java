package defpackage;

import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g8e implements t8e {
    public final jee a;

    public g8e(jee jeeVar, a18 a18Var) {
        this.a = jeeVar;
    }

    @Override // defpackage.t8e
    public final f9e U(SocketAddress socketAddress, s8e s8eVar, rbe rbeVar) {
        return new f8e(this, this.a.a.U(socketAddress, s8eVar, rbeVar), s8eVar.a);
    }

    public final ScheduledExecutorService a() {
        return this.a.a.d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
