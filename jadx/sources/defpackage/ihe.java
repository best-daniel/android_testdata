package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.io.EOFException;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ihe implements Runnable {
    public final /* synthetic */ int a = 1;
    public boolean b;
    public final Object c;
    public final Object d;
    public final /* synthetic */ Object e;

    public ihe(khe kheVar, yie yieVar) {
        this.e = kheVar;
        Level level = Level.FINE;
        this.c = new jcc(13);
        this.b = true;
        this.d = yieVar;
    }

    public void a(boolean z, int i, cm9 cm9Var, int i2, int i3) throws EOFException {
        fhe fheVar;
        ((jcc) this.c).d(1, i, cm9Var.b, i2, z);
        khe kheVar = (khe) this.e;
        synchronized (kheVar.k) {
            fheVar = (fhe) kheVar.n.get(Integer.valueOf(i));
        }
        if (fheVar != null) {
            long j = i2;
            cm9Var.q0(j);
            z11 z11Var = new z11();
            z11Var.i0(cm9Var.b, j);
            ike ikeVar = fheVar.l.I;
            int i4 = hke.a;
            synchronized (((khe) this.e).k) {
                fheVar.l.e(i3 - i2, z11Var, z);
            }
        } else {
            if (!kheVar.n(i)) {
                khe kheVar2 = (khe) this.e;
                mie mieVar = mie.PROTOCOL_ERROR;
                kheVar2.g(0, mieVar, khe.o(mieVar).f(px3.g(i, "Received data for unknown stream: ", new StringBuilder(String.valueOf(i).length() + 34))));
                return;
            }
            synchronized (kheVar.k) {
                kheVar.i.c(i, mie.STREAM_CLOSED);
            }
            cm9Var.skip(i2);
        }
        khe kheVar3 = (khe) this.e;
        int i5 = kheVar3.r + i3;
        kheVar3.r = i5;
        if (i5 >= kheVar3.f * 0.5f) {
            synchronized (kheVar3.k) {
                kheVar3.i.p(0, kheVar3.r);
            }
            ((khe) this.e).r = 0;
        }
    }

    public void b(int i, mie mieVar) {
        boolean z = true;
        ((jcc) this.c).f(1, i, mieVar);
        f7e f7eVarF = khe.o(mieVar).f("Rst Stream");
        c7e c7eVar = f7eVarF.a;
        if (c7eVar != c7e.CANCELLED && c7eVar != c7e.DEADLINE_EXCEEDED) {
            z = false;
        }
        boolean z2 = z;
        khe kheVar = (khe) this.e;
        synchronized (kheVar.k) {
            try {
                fhe fheVar = (fhe) kheVar.n.get(Integer.valueOf(i));
                if (fheVar != null) {
                    ike ikeVar = fheVar.l.I;
                    int i2 = hke.a;
                    kheVar.m(i, f7eVarF, mieVar == mie.REFUSED_STREAM ? p8e.b : p8e.a, z2, null, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(dje djeVar) {
        boolean zG;
        boolean z = true;
        ((jcc) this.c).g(1, djeVar);
        khe kheVar = (khe) this.e;
        synchronized (kheVar.k) {
            try {
                int i = djeVar.a;
                int i2 = 0;
                if ((i & 16) != 0) {
                    kheVar.C = djeVar.b[4];
                }
                if ((i & 128) == 0) {
                    z = false;
                }
                if (z) {
                    zG = kheVar.j.g(djeVar.b[7]);
                } else {
                    zG = false;
                }
                if (this.b) {
                    s7b s7bVar = kheVar.h;
                    r1e r1eVar = kheVar.t;
                    Iterator it = ((sbe) s7bVar.d).l.iterator();
                    if (it.hasNext()) {
                        throw null;
                    }
                    kheVar.t = r1eVar;
                    s7b s7bVar2 = kheVar.h;
                    sbe sbeVar = (sbe) s7bVar2.d;
                    sbeVar.j.a(2, "READY");
                    qbe qbeVar = new qbe(s7bVar2, i2);
                    n7e n7eVar = sbeVar.m;
                    n7eVar.b(qbeVar);
                    n7eVar.a();
                    this.b = false;
                }
                kheVar.i.a(djeVar);
                if (zG) {
                    kheVar.j.k();
                }
                kheVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z, int i, ArrayList arrayList) {
        jcc jccVar = (jcc) this.c;
        if (jccVar.m()) {
            Logger logger = (Logger) jccVar.b;
            Level level = Level.FINE;
            String string = arrayList.toString();
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35 + string.length() + 11 + String.valueOf(z).length());
            sb.append("INBOUND HEADERS: streamId=");
            sb.append(i);
            sb.append(" headers=");
            sb.append(string);
            sb.append(" endStream=");
            sb.append(z);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logHeaders", sb.toString());
        }
        khe kheVar = (khe) this.e;
        f7e f7eVarE = null;
        boolean z2 = true;
        if (kheVar.G != Integer.MAX_VALUE) {
            long jD = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tie tieVar = (tie) arrayList.get(i2);
                jD += (long) (tieVar.b.d() + tieVar.a.d() + 32);
            }
            int iMin = (int) Math.min(jD, 2147483647L);
            int i3 = kheVar.G;
            if (iMin > i3) {
                f7e f7eVar = f7e.j;
                Locale locale = Locale.US;
                StringBuilder sbM = ch0.m(i3, "Response ", true != z ? "header" : "trailer", " metadata larger than ", ": ");
                sbM.append(iMin);
                f7eVarE = f7eVar.e(sbM.toString());
            }
        }
        synchronized (kheVar.k) {
            try {
                fhe fheVar = (fhe) kheVar.n.get(Integer.valueOf(i));
                if (fheVar == null) {
                    if (kheVar.n(i)) {
                        kheVar.i.c(i, mie.STREAM_CLOSED);
                    }
                } else if (f7eVarE == null) {
                    ehe eheVar = fheVar.l;
                    ike ikeVar = eheVar.I;
                    int i4 = hke.a;
                    eheVar.c(arrayList, z);
                } else {
                    if (!z) {
                        kheVar.i.c(i, mie.CANCEL);
                    }
                    fheVar.l.l(f7eVarE, p8e.a, false, new y5e());
                }
                z2 = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            khe kheVar2 = (khe) this.e;
            mie mieVar = mie.PROTOCOL_ERROR;
            kheVar2.g(0, mieVar, khe.o(mieVar).f(px3.g(i, "Received header for unknown stream: ", new StringBuilder(String.valueOf(i).length() + 36))));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        khe kheVar;
        f7e f7eVarE;
        Executor executor;
        int iA;
        switch (this.a) {
            case 0:
                String name = Thread.currentThread().getName();
                Thread.currentThread().setName("OkHttpClientTransport");
                do {
                    try {
                        zA = ((yie) this.d).a(this);
                        kheVar = (khe) this.e;
                    } catch (Throwable th) {
                        try {
                            ((khe) this.e).g(0, mie.PROTOCOL_ERROR, f7e.l.e("error in frame handler").d(th));
                        } catch (Throwable th2) {
                            try {
                                ((yie) this.d).close();
                                break;
                            } catch (IOException e) {
                                khe.N.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e);
                            } catch (RuntimeException e2) {
                                if (!"bio == null".equals(e2.getMessage())) {
                                    throw e2;
                                }
                            }
                            ((khe) this.e).h.zze();
                            Thread.currentThread().setName(name);
                            throw th2;
                        }
                    }
                    break;
                } while (zA);
                synchronized (kheVar.k) {
                    f7eVarE = kheVar.u;
                    break;
                }
                if (f7eVarE == null) {
                    f7eVarE = f7e.m.e("End of stream or IOException");
                }
                ((khe) this.e).g(0, mie.INTERNAL_ERROR, f7eVarE);
                try {
                    ((yie) this.d).close();
                    break;
                } catch (IOException e3) {
                    khe.N.logp(Level.INFO, "io.grpc.okhttp.OkHttpClientTransport$ClientFrameHandler", "run", "Exception closing frame reader", (Throwable) e3);
                } catch (RuntimeException e4) {
                    if (!"bio == null".equals(e4.getMessage())) {
                        throw e4;
                    }
                }
                ((khe) this.e).h.zze();
                Thread.currentThread().setName(name);
                return;
            default:
                Intent intent = (Intent) this.c;
                Context context = (Context) this.d;
                boolean z = this.b;
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.e;
                try {
                    Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
                    Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                    if (intent2 == null) {
                        int iIntValue = 500;
                        if (intent.getExtras() != null) {
                            CloudMessage cloudMessage = new CloudMessage(intent);
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            synchronized (FirebaseInstanceIdReceiver.class) {
                                try {
                                    SoftReference softReference = FirebaseInstanceIdReceiver.b;
                                    Executor executorUnconfigurableExecutorService = softReference != null ? (Executor) softReference.get() : null;
                                    if (executorUnconfigurableExecutorService == null) {
                                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new c98("pscm-ack-executor"));
                                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                                        executorUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                                        FirebaseInstanceIdReceiver.b = new SoftReference(executorUnconfigurableExecutorService);
                                    }
                                    executor = executorUnconfigurableExecutorService;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                                break;
                            }
                            executor.execute(new fm5(context, cloudMessage, countDownLatch, false, 15));
                            try {
                                iIntValue = ((Integer) Tasks.await(new c96(context, 4).E(intent))).intValue();
                            } catch (InterruptedException | ExecutionException e5) {
                                Log.e("FirebaseMessaging", "Failed to send message to service.", e5);
                            }
                            try {
                                if (!countDownLatch.await(1000L, TimeUnit.MILLISECONDS)) {
                                    Log.w("CloudMessagingReceiver", "Message ack timed out");
                                }
                            } catch (InterruptedException e6) {
                                Log.w("CloudMessagingReceiver", "Message ack failed: ".concat(e6.toString()));
                            }
                        }
                        iA = iIntValue;
                        break;
                    } else {
                        iA = FirebaseInstanceIdReceiver.a(intent2);
                    }
                    if (z && pendingResult != null) {
                        pendingResult.setResultCode(iA);
                    }
                    if (pendingResult != null) {
                        pendingResult.finish();
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    throw th4;
                }
        }
    }

    public /* synthetic */ ihe(FirebaseInstanceIdReceiver firebaseInstanceIdReceiver, Intent intent, Context context, boolean z, BroadcastReceiver.PendingResult pendingResult) {
        this.c = intent;
        this.d = context;
        this.b = z;
        this.e = pendingResult;
    }
}
