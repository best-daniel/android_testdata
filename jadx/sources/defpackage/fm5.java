package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.internal.c;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fm5 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ fm5(tef tefVar, m7e m7eVar, String str) {
        this.a = 16;
        this.b = tefVar;
        this.c = m7eVar;
        this.d = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    @Override // java.lang.Runnable
    public final void run() {
        OverScroller overScroller;
        y5e y5eVar;
        f7e f7eVar;
        int i;
        Task taskJ;
        String str;
        hpf hpfVar;
        int i2 = 10;
        Object objCall = null;
        int i3 = 0;
        boolean z = true;
        switch (this.a) {
            case 0:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.b;
                gm5 gm5Var = (gm5) this.d;
                View view = (View) this.c;
                if (view == null || (overScroller = gm5Var.d) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    gm5Var.A(coordinatorLayout, view, gm5Var.d.getCurrY());
                    WeakHashMap weakHashMap = rsc.a;
                    view.postOnAnimation(this);
                    return;
                } else {
                    AppBarLayout appBarLayout = (AppBarLayout) view;
                    ((AppBarLayout.BaseBehavior) gm5Var).F(coordinatorLayout, appBarLayout);
                    if (appBarLayout.B1) {
                        appBarLayout.e(appBarLayout.f(AppBarLayout.BaseBehavior.C(coordinatorLayout)));
                        return;
                    }
                    return;
                }
            case 1:
                try {
                    objCall = ((i65) this.b).call();
                    break;
                } catch (Exception unused) {
                }
                ((Handler) this.d).post(new ub5(i2, (wi4) this.c, objCall));
                return;
            case 2:
                if (((oo9) this.b).a != null) {
                    lb8.a();
                    return;
                }
                c cVar = (c) this.c;
                Runnable runnable = (Runnable) this.d;
                had hadVarC = y9d.c();
                c cVarB = y9d.b(hadVarC, cVar);
                try {
                    runnable.run();
                    y9d.b(hadVarC, cVarB);
                    return;
                } catch (Throwable th) {
                    try {
                        mtf.a(th);
                        throw th;
                    } catch (Throwable th2) {
                        y9d.b(hadVarC, cVarB);
                        throw th2;
                    }
                }
            case 3:
                l27 l27Var = (l27) this.b;
                jn jnVar = (jn) this.d;
                if (jnVar.b > 0) {
                    Bundle bundle = (Bundle) jnVar.d;
                    l27Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (jnVar.b >= 2) {
                    l27Var.onStart();
                }
                if (jnVar.b >= 3) {
                    l27Var.onResume();
                }
                if (jnVar.b >= 4) {
                    l27Var.onStop();
                }
                if (jnVar.b >= 5) {
                    l27Var.onDestroy();
                    return;
                }
                return;
            case 4:
                ks0 ks0Var = (ks0) this.b;
                vx1 vx1Var = (vx1) this.c;
                fo1 fo1Var = (fo1) this.d;
                ns0 ns0Var = kme.k;
                ks0Var.t(24, 4, ns0Var);
                vx1Var.b(ns0Var, fo1Var.b);
                return;
            case 5:
                iqd iqdVar = (iqd) this.b;
                String str2 = (String) this.c;
                Throwable th3 = (Throwable) this.d;
                Iterator it = iqdVar.e.iterator();
                while (it.hasNext()) {
                    ((n67) it.next()).cancel(true);
                }
                y1e y1eVar = iqdVar.t;
                if (y1eVar != null) {
                    y1eVar.e(str2, th3);
                    return;
                }
                return;
            case 6:
                fqd fqdVar = (fqd) this.b;
                f7e f7eVar2 = (f7e) this.c;
                y5e y5eVar2 = (y5e) this.d;
                n74 n74Var = n74.a;
                if (fqdVar.b) {
                    return;
                }
                try {
                    ((oqd) fqdVar.c).c(f7eVar2, y5eVar2);
                    return;
                } finally {
                    fqdVar.b = true;
                    ((iqd) fqdVar.d).r.a = n74Var;
                }
            case 7:
                ((oqd) this.b).a.c((f7e) this.c, (y5e) this.d);
                return;
            case 8:
                n7e n7eVar = (n7e) this.d;
                n7eVar.b((l7e) this.b);
                n7eVar.a();
                return;
            case 9:
                m9e m9eVar = (m9e) this.d;
                if (m9eVar.d != null) {
                    f7eVar = m9eVar.d;
                    y5eVar = new y5e();
                } else {
                    y5eVar = (y5e) this.c;
                    f7eVar = (f7e) this.b;
                }
                try {
                    m9eVar.b.c(f7eVar, y5eVar);
                    return;
                } catch (RuntimeException e) {
                    nce.q.logp(Level.WARNING, "io.grpc.internal.DelayedClientCall$DelayedListener$3", "run", "Exception thrown by onClose() in ClientCall", (Throwable) e);
                    return;
                }
            case 10:
                nf nfVar = a3e.e;
                s7b s7bVar = (s7b) this.d;
                sbe sbeVar = (sbe) s7bVar.d;
                if (sbeVar.x.a == l2e.e) {
                    return;
                }
                lbe lbeVar = (lbe) s7bVar.c;
                if (sbeVar.w == lbeVar) {
                    sbeVar.w = null;
                    sbeVar.n.z();
                    sbeVar.g(l2e.d);
                    String strO = s7b.O(sbeVar.n.A());
                    String str3 = (String) sbeVar.n.A().a.get(nfVar);
                    String str4 = str3 != null ? str3 : "";
                    y9e y9eVar = (y9e) this.b;
                    wh8 wh8Var = sbeVar.n;
                    String strZza = y9eVar.zza();
                    String strN = s7b.N((a7e) wh8Var.A().a.get(zpf.a));
                    String str5 = sbeVar.A;
                    c6e c6eVar = sbeVar.z.a;
                    c6eVar.a(kge.b, b66.u(str5), b66.w(strO, str4, strZza));
                    c6eVar.c(kge.e, -1L, b66.u(str5), b66.w(strN, strO, str4));
                    return;
                }
                if (sbeVar.v == lbeVar) {
                    String strO2 = s7b.O(sbeVar.n.A());
                    String str6 = (String) sbeVar.n.A().a.get(nfVar);
                    sbeVar.z.a.a(kge.d, b66.u(sbeVar.A), b66.v(strO2, str6 != null ? str6 : ""));
                    crf.s(sbeVar.x.a == l2e.a, "Expected state is CONNECTING, actual state is %s", sbeVar.x.a);
                    wh8 wh8Var2 = sbeVar.n;
                    a3e a3eVar = (a3e) ((List) wh8Var2.d).get(wh8Var2.b);
                    int i4 = wh8Var2.c + 1;
                    wh8Var2.c = i4;
                    if (i4 >= a3eVar.a.size()) {
                        wh8Var2.b++;
                        wh8Var2.c = 0;
                    }
                    wh8 wh8Var3 = sbeVar.n;
                    if (wh8Var3.b < ((List) wh8Var3.d).size()) {
                        sbeVar.f();
                        return;
                    }
                    sbeVar.v = null;
                    sbeVar.n.z();
                    f7e f7eVar3 = (f7e) this.c;
                    n7e n7eVar2 = sbeVar.m;
                    n7eVar2.c();
                    crf.c("The error status must not be OK", !f7eVar3.g());
                    sbeVar.d(new m2e(l2e.c, f7eVar3));
                    if (sbeVar.k) {
                        return;
                    }
                    gae gaeVar = sbeVar.B;
                    if (gaeVar == null) {
                        gaeVar = new gae();
                        sbeVar.B = gaeVar;
                    }
                    long jA = gaeVar.a();
                    qmb qmbVar = sbeVar.p;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long jNanoTime = jA - (qmbVar.a ? System.nanoTime() - qmbVar.b : 0L);
                    sbeVar.j.b(2, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", sbe.e(f7eVar3), Long.valueOf(jNanoTime));
                    crf.o("previous reconnectTask is not done", sbeVar.q == null);
                    sbeVar.q = n7eVar2.d(new hbe(sbeVar, i3), jNanoTime, timeUnit, sbeVar.f);
                    return;
                }
                return;
            case 11:
                s7b s7bVar2 = (s7b) this.b;
                synchronized (s7bVar2.c) {
                    if (s7bVar2.b) {
                        return;
                    }
                    s7bVar2.b = true;
                    ((cce) ((m7e) this.d).c).b.execute(new w9e(7, this, (kfe) this.c));
                    return;
                }
            case 12:
                super/*ks0*/.d((nn6) this.c, (kj) this.d);
                return;
            case 13:
                super/*ks0*/.b((fo1) this.c, (vx1) this.d);
                return;
            case 14:
                super/*ks0*/.a((ee) this.c, (k6) this.d);
                return;
            case 15:
                CloudMessage cloudMessage = (CloudMessage) this.c;
                Intent intent = cloudMessage.a;
                String stringExtra = intent.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    taskJ = Tasks.forResult(null);
                } else {
                    Bundle bundle2 = new Bundle();
                    Intent intent2 = cloudMessage.a;
                    String stringExtra2 = intent2.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra("message_id");
                    }
                    bundle2.putString("google.message_id", stringExtra2);
                    Intent intent3 = cloudMessage.a;
                    Integer numValueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
                    if (numValueOf != null) {
                        bundle2.putInt("google.product_id", numValueOf.intValue());
                    }
                    Context context = (Context) this.b;
                    bundle2.putBoolean("supports_message_handled", true);
                    tqf tqfVarE = tqf.e(context);
                    synchronized (tqfVarE) {
                        i = tqfVarE.b;
                        tqfVarE.b = i + 1;
                    }
                    taskJ = tqfVarE.j(new glf(i, 2, bundle2, 0));
                }
                taskJ.addOnCompleteListener(o74.f, new wtc((CountDownLatch) this.d, 13));
                return;
            default:
                tef tefVar = (tef) this.b;
                m7e m7eVar = (m7e) this.c;
                h4f h4fVar = h4f.INPUT_IMAGE_CONSTRUCTION;
                String str7 = (String) this.d;
                s4e s4eVar = (s4e) m7eVar.b;
                s4eVar.c = h4fVar;
                pbf pbfVar = (pbf) s4eVar.b;
                if (pbfVar != null) {
                    str = pbfVar.d;
                    int i5 = foe.a;
                    if (str == null || str.isEmpty()) {
                        str = "NA";
                    }
                } else {
                    str = "NA";
                }
                bn1 bn1Var = new bn1();
                bn1Var.g = tefVar.a;
                bn1Var.h = tefVar.b;
                synchronized (tef.class) {
                    try {
                        hpfVar = tef.j;
                        if (hpfVar == null) {
                            rg7 rg7Var = new rg7(new sg7(Resources.getSystem().getConfiguration().getLocales()));
                            Object[] objArrCopyOf = new Object[4];
                            int i6 = 0;
                            while (i3 < rg7Var.c()) {
                                Locale localeB = rg7Var.b(i3);
                                ug5 ug5Var = fx2.a;
                                String languageTag = localeB.toLanguageTag();
                                languageTag.getClass();
                                int i7 = i6 + 1;
                                int length = objArrCopyOf.length;
                                if (length < i7) {
                                    int i8 = length + (length >> 1) + 1;
                                    if (i8 < i7) {
                                        int iHighestOneBit = Integer.highestOneBit(i6);
                                        i8 = iHighestOneBit + iHighestOneBit;
                                    }
                                    if (i8 < 0) {
                                        i8 = Integer.MAX_VALUE;
                                    }
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i8);
                                }
                                objArrCopyOf[i6] = languageTag;
                                i3++;
                                i6 = i7;
                            }
                            cgf cgfVar = xif.b;
                            hpfVar = i6 == 0 ? hpf.e : new hpf(i6, objArrCopyOf);
                            tef.j = hpfVar;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                bn1Var.d = hpfVar;
                bn1Var.b = Boolean.TRUE;
                bn1Var.c = str;
                bn1Var.i = str7;
                bn1Var.e = tefVar.f.isSuccessful() ? (String) tefVar.f.getResult() : tefVar.d.a();
                bn1Var.j = 10;
                bn1Var.k = Integer.valueOf(tefVar.h);
                m7eVar.c = bn1Var;
                tefVar.c.a(m7eVar);
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                Runnable runnable = (Runnable) this.d;
                StringBuilder sb = new StringBuilder(runnable.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(runnable);
                sb.append(']');
                return sb.toString();
            case 8:
                return String.valueOf(((Runnable) this.c).toString()).concat("(scheduled in SynchronizationContext)");
            default:
                return super.toString();
        }
    }

    public /* synthetic */ fm5(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ fm5(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ fm5() {
        this.a = 1;
    }
}
