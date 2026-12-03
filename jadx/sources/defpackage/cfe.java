package defpackage;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cfe implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cfe(gsf gsfVar, lpc lpcVar) {
        this.a = 6;
        jlf jlfVar = jlf.UNKNOWN_EVENT;
        this.b = gsfVar;
        this.c = lpcVar;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0230 A[Catch: all -> 0x022d, TryCatch #4 {all -> 0x022d, blocks: (B:67:0x01f3, B:88:0x0251, B:70:0x01fc, B:72:0x0210, B:74:0x0214, B:79:0x0222, B:83:0x0230, B:87:0x024c, B:86:0x0237), top: B:105:0x01f3 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0236  */
    /* JADX WARN: Code duplicated, block: B:86:0x0237 A[Catch: all -> 0x022d, TryCatch #4 {all -> 0x022d, blocks: (B:67:0x01f3, B:88:0x0251, B:70:0x01fc, B:72:0x0210, B:74:0x0214, B:79:0x0222, B:83:0x0230, B:87:0x024c, B:86:0x0237), top: B:105:0x01f3 }] */
    @Override // java.lang.Runnable
    public final void run() {
        efe efeVar;
        s7b s7bVar = null;
        boolean z = false;
        int i = 1;
        switch (this.a) {
            case 0:
                w9e w9eVar = (w9e) this.c;
                cce cceVar = (cce) w9eVar.c;
                synchronized (cceVar.i) {
                    try {
                        if (!((s7b) w9eVar.b).b) {
                            cceVar.o = cceVar.o.b((kfe) this.b);
                            if (cceVar.p(cceVar.o)) {
                                lfe lfeVar = cceVar.m;
                                if (lfeVar != null) {
                                    if (lfeVar.d.get() <= lfeVar.b) {
                                        i = 0;
                                    }
                                    if (i == 0) {
                                        efeVar = cceVar.o;
                                        if (efeVar.h) {
                                            efeVar = new efe(efeVar.b, efeVar.c, efeVar.d, efeVar.f, efeVar.g, efeVar.a, true, efeVar.e);
                                        }
                                        cceVar.o = efeVar;
                                        cceVar.w = null;
                                    }
                                }
                                s7bVar = new s7b(cceVar.i);
                                cceVar.w = s7bVar;
                            } else {
                                efeVar = cceVar.o;
                                if (efeVar.h) {
                                    efeVar = new efe(efeVar.b, efeVar.c, efeVar.d, efeVar.f, efeVar.g, efeVar.a, true, efeVar.e);
                                }
                                cceVar.o = efeVar;
                                cceVar.w = null;
                            }
                            i = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (i != 0) {
                    kfe kfeVar = (kfe) this.b;
                    kfeVar.a.d(new m7e((cce) ((w9e) this.c).c, kfeVar, z, 4));
                    kfeVar.a.e(f7e.f.e("Unneeded hedging"));
                    return;
                } else {
                    if (s7bVar != null) {
                        cce cceVar2 = (cce) ((w9e) this.c).c;
                        s7bVar.K(cceVar2.d.schedule(new w9e(6, cceVar2, s7bVar), cceVar2.g.b, TimeUnit.NANOSECONDS));
                    }
                    ((cce) ((w9e) this.c).c).n((kfe) this.b);
                    return;
                }
            case 1:
                ((cce) ((m7e) this.c).c).u.e((y5e) this.b);
                return;
            case 2:
                ((cce) ((m7e) this.c).c).n((kfe) this.b);
                return;
            case 3:
                try {
                    ((CyclicBarrier) this.b).await(1000L, TimeUnit.MILLISECONDS);
                    ((CountDownLatch) this.c).await();
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (BrokenBarrierException | TimeoutException unused2) {
                    return;
                }
            case 4:
                IBinder iBinder = (IBinder) this.c;
                rif rifVar = (rif) this.b;
                synchronized (rifVar) {
                    if (iBinder == null) {
                        rifVar.b("Null service connection");
                    } else {
                        try {
                            rifVar.c = new m7e(iBinder);
                            rifVar.a = 2;
                            ((ScheduledExecutorService) rifVar.f.d).execute(new e5f(rifVar, i));
                        } catch (RemoteException e) {
                            rifVar.b(e.getMessage());
                        }
                    }
                }
                return;
            case 5:
                glf glfVar = (glf) this.c;
                rif rifVar2 = (rif) this.b;
                int i2 = glfVar.a;
                synchronized (rifVar2) {
                    SparseArray sparseArray = rifVar2.e;
                    glf glfVar2 = (glf) sparseArray.get(i2);
                    if (glfVar2 != null) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 20);
                        sb.append("Timing out request: ");
                        sb.append(i2);
                        Log.w("MessengerIpcClient", sb.toString());
                        sparseArray.remove(i2);
                        glfVar2.c(new zzt("Timed out waiting for response", null));
                        rifVar2.d();
                    }
                    break;
                }
                return;
            default:
                gsf gsfVar = (gsf) this.b;
                jlf jlfVar = jlf.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
                lpc lpcVar = (lpc) this.c;
                HashMap map = gsfVar.j;
                r0e r0eVar = (r0e) map.get(jlfVar);
                if (r0eVar != null) {
                    for (Object obj : (qqd) r0eVar.b()) {
                        Object arrayList = (Collection) r0eVar.c.get(obj);
                        if (arrayList == null) {
                            arrayList = new ArrayList(3);
                        }
                        List list = (List) arrayList;
                        ArrayList arrayList2 = new ArrayList(list instanceof RandomAccess ? new gud(r0eVar, obj, list, null) : new o3(r0eVar, obj, list, (o3) null));
                        Collections.sort(arrayList2);
                        x7a x7aVar = new x7a();
                        int size = arrayList2.size();
                        long jLongValue = 0;
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            jLongValue = ((Long) obj2).longValue() + jLongValue;
                        }
                        x7aVar.c = Long.valueOf((jLongValue / ((long) arrayList2.size())) & Long.MAX_VALUE);
                        x7aVar.a = Long.valueOf(gsf.a(100.0d, arrayList2) & Long.MAX_VALUE);
                        x7aVar.f = Long.valueOf(gsf.a(75.0d, arrayList2) & Long.MAX_VALUE);
                        x7aVar.e = Long.valueOf(gsf.a(50.0d, arrayList2) & Long.MAX_VALUE);
                        x7aVar.d = Long.valueOf(gsf.a(25.0d, arrayList2) & Long.MAX_VALUE);
                        x7aVar.b = Long.valueOf(Long.MAX_VALUE & gsf.a(0.0d, arrayList2));
                        gkf gkfVar = new gkf(x7aVar);
                        int size2 = arrayList2.size();
                        lbf lbfVar = (lbf) lpcVar.b;
                        pte pteVar = (pte) obj;
                        x7a x7aVar2 = new x7a();
                        x7aVar2.c = lbfVar.i ? hlf.TYPE_THICK : hlf.TYPE_THIN;
                        s4e s4eVar = new s4e(5);
                        s4eVar.c = Integer.valueOf(size2 & Integer.MAX_VALUE);
                        s4eVar.b = pteVar;
                        s4eVar.d = gkfVar;
                        x7aVar2.f = new aue(s4eVar);
                        dwd.a(1, new cn1(gsfVar, new jn(x7aVar2, 0), jlfVar, gsfVar.c(), false, 7));
                    }
                    map.remove(jlfVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ cfe(rif rifVar, Object obj, int i) {
        this.a = i;
        this.b = rifVar;
        this.c = obj;
    }

    public /* synthetic */ cfe(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj2;
        this.c = obj;
    }

    public cfe(khe kheVar, CyclicBarrier cyclicBarrier, CountDownLatch countDownLatch) {
        this.a = 3;
        this.b = cyclicBarrier;
        this.c = countDownLatch;
    }
}
