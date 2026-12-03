package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class che implements t8e {
    public final y7e X = new y7e();
    public boolean Y;
    public final lde a;
    public final Executor b;
    public final lde c;
    public final ScheduledExecutorService d;
    public final ybe e;
    public final SSLSocketFactory f;
    public final bie g;

    public /* synthetic */ che(lde ldeVar, jcc jccVar, SSLSocketFactory sSLSocketFactory, bie bieVar, ybe ybeVar) {
        this.a = ldeVar;
        this.b = (Executor) ldeVar.zza();
        this.c = jccVar;
        this.d = (ScheduledExecutorService) jccVar.zza();
        this.f = sSLSocketFactory;
        this.g = bieVar;
        crf.l(ybeVar, "transportTracerFactory");
        this.e = ybeVar;
    }

    @Override // defpackage.t8e
    public final f9e U(SocketAddress socketAddress, s8e s8eVar, rbe rbeVar) {
        if (this.Y) {
            oq3.j("The transport factory is closed.");
            return null;
        }
        y7e y7eVar = this.X;
        return new khe(this, (InetSocketAddress) socketAddress, s8eVar.a, s8eVar.c, s8eVar.b, s8eVar.d, new o9d(this, new zq(y7eVar, y7eVar.a.get(), 13)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Y) {
            return;
        }
        this.Y = true;
        this.a.zzb(this.b);
        this.c.zzb(this.d);
    }
}
