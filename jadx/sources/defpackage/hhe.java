package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.libraries.places.internal.zzccw;
import com.google.mlkit.common.MlKitException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hhe implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hhe(lbf lbfVar, CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        this.b = lbfVar;
        this.c = cancellationToken;
        this.d = cancellationTokenSource;
        this.e = callable;
        this.f = taskCompletionSource;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        khe kheVar;
        ihe iheVar;
        Socket socket;
        switch (this.a) {
            case 0:
                cm9 cm9Var = new cm9(new ghe());
                try {
                    try {
                        try {
                            ((CountDownLatch) this.b).await();
                            ((CyclicBarrier) this.d).await(1000L, TimeUnit.MILLISECONDS);
                        } catch (Throwable th) {
                            th = th;
                            khe kheVar2 = (khe) this.f;
                            kheVar2.g.getClass();
                            kheVar2.s = new ihe(kheVar2, new yie(cm9Var));
                            ((CountDownLatch) this.c).countDown();
                            throw th;
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    } catch (BrokenBarrierException | TimeoutException unused2) {
                        kheVar = (khe) this.f;
                        kheVar.g(0, mie.INTERNAL_ERROR, f7e.m.e("Timed out waiting for second handshake thread. The transport executor pool may have run out of threads"));
                        kheVar.g.getClass();
                        iheVar = new ihe(kheVar, new yie(cm9Var));
                        kheVar.s = iheVar;
                        ((CountDownLatch) this.c).countDown();
                        return;
                    }
                    khe kheVar3 = (khe) this.f;
                    g3e g3eVar = kheVar3.K;
                    if (g3eVar == null) {
                        Socket socketCreateSocket = kheVar3.y.createSocket(kheVar3.c.getAddress(), kheVar3.c.getPort());
                        kheVar3.a = socketCreateSocket;
                        socket = socketCreateSocket;
                    } else {
                        SocketAddress socketAddress = g3eVar.a;
                        if (!(socketAddress instanceof InetSocketAddress)) {
                            f7e f7eVar = f7e.l;
                            String strValueOf = String.valueOf(socketAddress.getClass());
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 41);
                            sb.append("Unsupported SocketAddress implementation ");
                            sb.append(strValueOf);
                            throw new zzccw(f7eVar.e(sb.toString()));
                        }
                        Socket socketP = kheVar3.p(g3eVar.b, (InetSocketAddress) socketAddress, g3eVar.d, g3eVar.e);
                        kheVar3.a = socketP;
                        socket = socketP;
                    }
                    SSLSocketFactory sSLSocketFactory = kheVar3.z;
                    Socket socket2 = socket;
                    if (sSLSocketFactory != null) {
                        die dieVar = kheVar3.A;
                        String host = kheVar3.d;
                        URI uriB = abe.b(host);
                        if (uriB.getHost() != null) {
                            host = uriB.getHost();
                        }
                        int iK = kheVar3.k();
                        bie bieVar = kheVar3.E;
                        List list = uhe.a;
                        crf.l(socket, "socket");
                        crf.l(bieVar, "spec");
                        SSLSocket sSLSocket = (SSLSocket) sSLSocketFactory.createSocket(socket, host, iK, true);
                        bieVar.a(sSLSocket);
                        String strA = nhe.d.a(sSLSocket, host, bieVar.c ? uhe.a : null);
                        List list2 = uhe.a;
                        boolean zContains = list2.contains(jie.a(strA));
                        String strValueOf2 = String.valueOf(list2);
                        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 50);
                        sb2.append("Only ");
                        sb2.append(strValueOf2);
                        sb2.append(" are supported, but negotiated protocol is %s");
                        crf.s(zContains, sb2.toString(), strA);
                        if (!dieVar.verify((host.startsWith("[") && host.endsWith("]")) ? host.substring(1, host.length() - 1) : host, sSLSocket.getSession())) {
                            throw new SSLPeerUnverifiedException("Cannot verify hostname: ".concat(host));
                        }
                        kheVar3.b = sSLSocket.getSession();
                        kheVar3.a = sSLSocket;
                        socket2 = sSLSocket;
                    }
                    socket2.setTcpNoDelay(true);
                    Socket socket3 = kheVar3.a;
                    socket3.getClass();
                    jgb jgbVar = new jgb(socket3);
                    InputStream inputStream = socket3.getInputStream();
                    inputStream.getClass();
                    cm9 cm9Var2 = new cm9(new k80(jgbVar, new k80(inputStream, jgbVar)));
                    try {
                        tge tgeVar = (tge) this.e;
                        Socket socket4 = kheVar3.a;
                        socket4.getClass();
                        jgb jgbVar2 = new jgb(socket4);
                        OutputStream outputStream = socket4.getOutputStream();
                        outputStream.getClass();
                        tgeVar.a(new j80(0, jgbVar2, new j80(1, outputStream, jgbVar2)), kheVar3.a);
                        r1e r1eVar = kheVar3.t;
                        r1eVar.getClass();
                        u5c u5cVar = new u5c(r1eVar, 28);
                        u5cVar.w(ypf.a, kheVar3.a.getRemoteSocketAddress());
                        u5cVar.w(ypf.b, kheVar3.a.getLocalSocketAddress());
                        u5cVar.w(ypf.c, kheVar3.b);
                        u5cVar.w(zpf.a, kheVar3.b == null ? a7e.a : a7e.b);
                        kheVar3.t = u5cVar.x();
                        kheVar3.g.getClass();
                        kheVar3.s = new ihe(kheVar3, new yie(cm9Var2));
                        ((CountDownLatch) this.c).countDown();
                        synchronized (kheVar3.k) {
                            try {
                                Socket socket5 = kheVar3.a;
                                crf.l(socket5, "socket");
                                kheVar3.B = socket5;
                                SSLSession sSLSession = kheVar3.b;
                                if (sSLSession != null) {
                                    new yk6(sSLSession);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            break;
                        }
                        return;
                    } catch (zzccw e) {
                        e = e;
                        cm9Var = cm9Var2;
                        ((khe) this.f).g(0, mie.INTERNAL_ERROR, e.a);
                        kheVar = (khe) this.f;
                        kheVar.g.getClass();
                        iheVar = new ihe(kheVar, new yie(cm9Var));
                        kheVar.s = iheVar;
                        ((CountDownLatch) this.c).countDown();
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        cm9Var = cm9Var2;
                        khe kheVar4 = (khe) this.f;
                        kheVar4.j(e);
                        kheVar = kheVar4;
                        kheVar.g.getClass();
                        iheVar = new ihe(kheVar, new yie(cm9Var));
                        kheVar.s = iheVar;
                        ((CountDownLatch) this.c).countDown();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        cm9Var = cm9Var2;
                        khe kheVar5 = (khe) this.f;
                        kheVar5.g.getClass();
                        kheVar5.s = new ihe(kheVar5, new yie(cm9Var));
                        ((CountDownLatch) this.c).countDown();
                        throw th;
                    }
                } catch (zzccw e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
                break;
            default:
                lbf lbfVar = (lbf) this.b;
                CancellationToken cancellationToken = (CancellationToken) this.c;
                CancellationTokenSource cancellationTokenSource = (CancellationTokenSource) this.d;
                Callable callable = (Callable) this.e;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f;
                try {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                        return;
                    }
                    try {
                        if (!lbfVar.c.get()) {
                            synchronized (lbfVar) {
                                lbfVar.i = lbfVar.e.zzc();
                            }
                            lbfVar.c.set(true);
                        }
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationTokenSource.cancel();
                            return;
                        }
                        Object objCall = callable.call();
                        if (cancellationToken.isCancellationRequested()) {
                            cancellationTokenSource.cancel();
                            return;
                        } else {
                            taskCompletionSource.setResult(objCall);
                            return;
                        }
                    } catch (RuntimeException e5) {
                        throw new MlKitException("Internal error has occurred when executing ML Kit tasks", e5);
                    }
                } catch (Exception e6) {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                        return;
                    } else {
                        taskCompletionSource.setException(e6);
                        return;
                    }
                }
        }
    }

    public hhe(khe kheVar, CountDownLatch countDownLatch, CyclicBarrier cyclicBarrier, tge tgeVar, CountDownLatch countDownLatch2) {
        this.b = countDownLatch;
        this.d = cyclicBarrier;
        this.e = tgeVar;
        this.c = countDownLatch2;
        this.f = kheVar;
    }
}
