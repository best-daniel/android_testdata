package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g7d implements ah5, bh5 {
    public final a b;
    public final rv c;
    public final u5c d;
    public final int i;
    public final r7d j;
    public boolean k;
    public final /* synthetic */ ch5 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public ConnectionResult m = null;
    public int n = 0;

    public g7d(ch5 ch5Var, xg5 xg5Var) {
        this.o = ch5Var;
        Looper looper = ch5Var.B1.getLooper();
        zr2 zr2VarA = xg5Var.a();
        x23 x23Var = new x23((String) zr2VarA.c, (String) zr2VarA.d, (t40) zr2VarA.b);
        a aVarB = ((b7d) xg5Var.d.b).b(xg5Var.a, looper, x23Var, xg5Var.e, this, this);
        yn7 yn7Var = xg5Var.c;
        if (yn7Var == null || !(aVarB instanceof a)) {
            String str = xg5Var.b;
            if (str != null && (aVarB instanceof a)) {
                aVarB.r = str;
            }
        } else {
            aVarB.s = yn7Var;
        }
        this.b = aVarB;
        this.c = xg5Var.f;
        this.d = new u5c(19);
        this.i = xg5Var.h;
        if (!aVarB.o()) {
            this.j = null;
            return;
        }
        Context context = ch5Var.e;
        q08 q08Var = ch5Var.B1;
        zr2 zr2VarA2 = xg5Var.a();
        this.j = new r7d(context, q08Var, new x23((String) zr2VarA2.c, (String) zr2VarA2.d, (t40) zr2VarA2.b));
    }

    public final void a() {
        a aVar = this.b;
        ch5 ch5Var = this.o;
        brf.d(ch5Var.B1);
        this.m = null;
        l(ConnectionResult.f);
        if (this.k) {
            q08 q08Var = ch5Var.B1;
            rv rvVar = this.c;
            q08Var.removeMessages(11, rvVar);
            ch5Var.B1.removeMessages(9, rvVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            j jVar = ((q7d) it.next()).a;
            try {
                ((u5c) ((yd8) jVar.e).c).accept(aVar, new TaskCompletionSource());
            } catch (DeadObjectException unused) {
                b(3);
                aVar.c("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException | RuntimeException e) {
                Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                it.remove();
            }
        }
        g();
        k();
    }

    @Override // defpackage.ah5
    public final void b(int i) {
        ch5 ch5Var = this.o;
        if (Looper.myLooper() == ch5Var.B1.getLooper()) {
            e(i);
        } else {
            ch5Var.B1.post(new r91(this, i, 2));
        }
    }

    @Override // defpackage.ah5
    public final void c() {
        ch5 ch5Var = this.o;
        if (Looper.myLooper() == ch5Var.B1.getLooper()) {
            a();
        } else {
            ch5Var.B1.post(new i6(this, 27));
        }
    }

    @Override // defpackage.bh5
    public final void d(ConnectionResult connectionResult) {
        n(connectionResult, null);
    }

    public final void e(int i) {
        brf.d(this.o.B1);
        this.m = null;
        this.k = true;
        String str = this.b.a;
        u5c u5cVar = this.d;
        u5cVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        u5cVar.v(true, new Status(20, sb.toString(), null, null));
        rv rvVar = this.c;
        ch5 ch5Var = this.o;
        q08 q08Var = ch5Var.B1;
        q08Var.sendMessageDelayed(Message.obtain(q08Var, 9, rvVar), 5000L);
        q08 q08Var2 = ch5Var.B1;
        q08Var2.sendMessageDelayed(Message.obtain(q08Var2, 11, rvVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) ch5Var.g.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((q7d) it.next()).getClass();
        }
    }

    public final boolean f(ConnectionResult connectionResult) {
        synchronized (ch5.F1) {
            try {
                ch5 ch5Var = this.o;
                if (ch5Var.y1 == null || !ch5Var.z1.contains(this.c)) {
                    return false;
                }
                c7d c7dVar = ch5Var.y1;
                int i = this.i;
                c7dVar.getClass();
                k8d k8dVar = new k8d(connectionResult, i);
                AtomicReference atomicReference = c7dVar.b;
                do {
                    if (atomicReference.compareAndSet(null, k8dVar)) {
                        c7dVar.c.post(new ub5(c7dVar, k8dVar));
                        break;
                    }
                } while (atomicReference.get() == null);
                ch5Var.f.h(ch5Var.e, connectionResult, true);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e8d e8dVar = (e8d) arrayList.get(i);
            if (!this.b.l()) {
                return;
            }
            if (h(e8dVar)) {
                linkedList.remove(e8dVar);
            }
        }
    }

    public final boolean h(e8d e8dVar) {
        if (!(e8dVar instanceof l7d)) {
            u5c u5cVar = this.d;
            a aVar = this.b;
            e8dVar.c(u5cVar, aVar.o());
            try {
                e8dVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                b(1);
                aVar.c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        l7d l7dVar = (l7d) e8dVar;
        Feature[] featureArrF = l7dVar.f(this);
        Feature feature = null;
        if (featureArrF != null && featureArrF.length != 0) {
            zzj zzjVar = this.b.v;
            Feature[] featureArr = zzjVar == null ? null : zzjVar.b;
            if (featureArr == null) {
                featureArr = new Feature[0];
            }
            q40 q40Var = new q40(featureArr.length);
            for (Feature feature2 : featureArr) {
                q40Var.put(feature2.a, Long.valueOf(feature2.a()));
            }
            for (Feature feature3 : featureArrF) {
                Long l = (Long) q40Var.get(feature3.a);
                if (l == null || l.longValue() < feature3.a()) {
                    feature = feature3;
                    break;
                }
            }
        }
        if (feature == null) {
            u5c u5cVar2 = this.d;
            a aVar2 = this.b;
            e8dVar.c(u5cVar2, aVar2.o());
            try {
                e8dVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                b(1);
                aVar2.c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = feature.a;
        long jA = feature.a();
        StringBuilder sb = new StringBuilder(name.length() + 53 + String.valueOf(str).length() + 2 + String.valueOf(jA).length() + 2);
        qq6.o(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(jA);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        ch5 ch5Var = this.o;
        if (!ch5Var.C1 || !l7dVar.g(this)) {
            l7dVar.b(new UnsupportedApiCallException(feature));
            return true;
        }
        int iH = l7dVar.h(this);
        h7d h7dVar = new h7d(this.c, feature);
        ArrayList arrayList = this.l;
        int iIndexOf = arrayList.indexOf(h7dVar);
        if (iIndexOf >= 0) {
            h7d h7dVar2 = (h7d) arrayList.get(iIndexOf);
            ch5Var.B1.removeMessages(15, h7dVar2);
            ch5Var.B1.sendMessageDelayed(Message.obtain(ch5Var.B1, 15, h7dVar2), 5000L);
        } else {
            arrayList.add(h7dVar);
            ch5Var.B1.sendMessageDelayed(Message.obtain(ch5Var.B1, 15, h7dVar), 5000L);
            ch5Var.B1.sendMessageDelayed(Message.obtain(ch5Var.B1, 16, h7dVar), 120000L);
            ConnectionResult connectionResult = new ConnectionResult(1, 2, null, null, Integer.valueOf(iH));
            if (f(connectionResult)) {
                String str2 = feature.a;
                long jA2 = feature.a();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jA2).length());
                hh3.A(sb2, "A dialog should be displayed for missing feature: ", str2, ", version: ");
                sb2.append(jA2);
                Log.w("GoogleApiManager", sb2.toString());
            } else if (ch5Var.h(connectionResult, this.i)) {
                String str3 = feature.a;
                long jA3 = feature.a();
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jA3).length());
                hh3.A(sb3, "Notification displayed for missing feature: ", str3, ", version: ");
                sb3.append(jA3);
                Log.w("GoogleApiManager", sb3.toString());
            }
        }
        return false;
    }

    public final void i(Status status, Exception exc, boolean z) {
        brf.d(this.o.B1);
        if ((status == null) == (exc == null)) {
            oq3.n("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            e8d e8dVar = (e8d) it.next();
            if (!z || e8dVar.a == 2) {
                if (status != null) {
                    e8dVar.a(status);
                } else {
                    e8dVar.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void j(Status status) {
        brf.d(this.o.B1);
        i(status, null, false);
    }

    public final void k() {
        ch5 ch5Var = this.o;
        q08 q08Var = ch5Var.B1;
        rv rvVar = this.c;
        q08Var.removeMessages(12, rvVar);
        q08 q08Var2 = ch5Var.B1;
        q08Var2.sendMessageDelayed(q08Var2.obtainMessage(12, rvVar), ch5Var.a);
    }

    public final void l(ConnectionResult connectionResult) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            lb8.a();
            return;
        }
        if (lmf.a(connectionResult, ConnectionResult.f)) {
            a aVar = this.b;
            if (!aVar.l() || aVar.b == null) {
                ms4.h("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    public final void m(ConnectionResult connectionResult) {
        brf.d(this.o.B1);
        a aVar = this.b;
        String name = aVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        aVar.c(qq6.j(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        n(connectionResult, null);
    }

    public final void n(ConnectionResult connectionResult, RuntimeException runtimeException) {
        e6b e6bVar;
        ch5 ch5Var = this.o;
        brf.d(ch5Var.B1);
        r7d r7dVar = this.j;
        if (r7dVar != null && (e6bVar = r7dVar.i) != null) {
            e6bVar.b();
        }
        brf.d(this.o.B1);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) ch5Var.g.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        l(connectionResult);
        if ((this.b instanceof n8d) && connectionResult.b != 24) {
            ch5Var.b = true;
            q08 q08Var = ch5Var.B1;
            q08Var.sendMessageDelayed(q08Var.obtainMessage(19), 300000L);
        }
        int i = connectionResult.b;
        if (i == 4) {
            j(ch5.E1);
            return;
        }
        if (i == 25) {
            j(ch5.d(this.c, connectionResult));
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty()) {
            this.m = connectionResult;
            return;
        }
        if (runtimeException != null) {
            brf.d(ch5Var.B1);
            i(null, runtimeException, false);
            return;
        }
        boolean z = ch5Var.C1;
        rv rvVar = this.c;
        if (!z) {
            j(ch5.d(rvVar, connectionResult));
            return;
        }
        i(ch5.d(rvVar, connectionResult), null, true);
        if (linkedList.isEmpty() || f(connectionResult) || ch5Var.h(connectionResult, this.i)) {
            return;
        }
        if (connectionResult.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            j(ch5.d(rvVar, connectionResult));
        } else {
            q08 q08Var2 = ch5Var.B1;
            q08Var2.sendMessageDelayed(Message.obtain(q08Var2, 9, rvVar), 5000L);
        }
    }

    public final void o(e8d e8dVar) {
        brf.d(this.o.B1);
        boolean zL = this.b.l();
        LinkedList linkedList = this.a;
        if (zL) {
            if (h(e8dVar)) {
                k();
                return;
            } else {
                linkedList.add(e8dVar);
                return;
            }
        }
        linkedList.add(e8dVar);
        ConnectionResult connectionResult = this.m;
        if (connectionResult == null || connectionResult.b == 0 || connectionResult.c == null) {
            q();
        } else {
            n(connectionResult, null);
        }
    }

    public final void p() {
        ch5 ch5Var = this.o;
        brf.d(ch5Var.B1);
        Status status = ch5.D1;
        j(status);
        this.d.v(false, status);
        for (p67 p67Var : (p67[]) this.f.keySet().toArray(new p67[0])) {
            o(new a8d(p67Var, new TaskCompletionSource()));
        }
        l(new ConnectionResult(4, null, null));
        if (this.b.l()) {
            ch5Var.B1.post(new i6(new lpc(this, 5), 28));
        }
    }

    public final void q() {
        ch5 ch5Var = this.o;
        brf.d(ch5Var.B1);
        a aVar = this.b;
        if (aVar.l() || aVar.m()) {
            return;
        }
        try {
            int iH = ch5Var.g.h(ch5Var.e, aVar);
            if (iH != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iH, null, null);
                String name = aVar.getClass().getName();
                String string = connectionResult.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                n(connectionResult, null);
                return;
            }
            z71 z71Var = new z71(ch5Var, aVar, this.c);
            if (aVar.o()) {
                r7d r7dVar = this.j;
                brf.h(r7dVar);
                e6b e6bVar = r7dVar.i;
                if (e6bVar != null) {
                    e6bVar.b();
                }
                x23 x23Var = r7dVar.f;
                x23Var.g = Integer.valueOf(System.identityHashCode(r7dVar));
                b7d b7dVar = r7dVar.d;
                Context context = r7dVar.b;
                Handler handler = r7dVar.c;
                r7dVar.i = (e6b) b7dVar.b(context, handler.getLooper(), x23Var, (f6b) x23Var.f, r7dVar, r7dVar);
                r7dVar.j = z71Var;
                Set set = r7dVar.e;
                if (set == null || set.isEmpty()) {
                    handler.post(new i6(r7dVar));
                } else {
                    e6b e6bVar2 = r7dVar.i;
                    e6bVar2.getClass();
                    e6bVar2.i = new vz9(e6bVar2);
                    e6bVar2.r(2, null);
                }
            }
            try {
                aVar.i = z71Var;
                aVar.r(2, null);
            } catch (SecurityException e) {
                n(new ConnectionResult(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            n(new ConnectionResult(10, null, null), e2);
        }
    }
}
