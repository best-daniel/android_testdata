package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ax3 implements hf5 {
    public final r26 a;
    public final d58 b;
    public final n08 c;
    public final zr2 d;
    public final dqc e;
    public boolean g;
    public tv2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final j h = new j(false, 1);
    public final nk0 i = new nk0(1);
    public final nk0 j = new nk0(1);
    public gj4 k = gj4.G1;

    public ax3(Context context, n08 n08Var, ScheduledExecutorService scheduledExecutorService, r26 r26Var, d58 d58Var) {
        this.a = r26Var;
        this.b = d58Var;
        this.c = n08Var;
        this.d = new zr2(context);
        dqc dqcVar = new dqc(scheduledExecutorService, false, new gh3(r26Var, 15));
        this.e = dqcVar;
        dqcVar.f(new ww3(this, 2), true);
    }

    public final synchronized up9 a() {
        if (this.h.g() == 0) {
            f45 f45Var = b66.b;
            return up9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((zw3) this.f.valueAt(i)).a.isEmpty()) {
                f45 f45Var2 = b66.b;
                return up9.e;
            }
        }
        x56 x56Var = new x56(4);
        yw3 yw3Var = (yw3) ((zw3) this.f.get(this.o)).a.element();
        x56Var.b(yw3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                zw3 zw3Var = (zw3) this.f.valueAt(i2);
                if (zw3Var.a.size() == 1 && !zw3Var.b) {
                    f45 f45Var3 = b66.b;
                    return up9.e;
                }
                Iterator it = zw3Var.a.iterator();
                long j = Long.MAX_VALUE;
                yw3 yw3Var2 = null;
                while (it.hasNext()) {
                    yw3 yw3Var3 = (yw3) it.next();
                    long j2 = yw3Var3.b.b;
                    long jAbs = Math.abs(j2 - yw3Var.b.b);
                    if (jAbs < j) {
                        yw3Var2 = yw3Var3;
                        j = jAbs;
                    }
                    if (j2 > yw3Var.b.b || (!it.hasNext() && zw3Var.b)) {
                        yw3Var2.getClass();
                        x56Var.b(yw3Var2);
                        break;
                    }
                }
            }
        }
        up9 up9VarG = x56Var.g();
        if (up9VarG.d == this.f.size()) {
            return up9VarG;
        }
        f45 f45Var4 = b66.b;
        return up9.e;
    }

    public final synchronized void b() {
        try {
            up9 up9VarA = a();
            if (up9VarA.isEmpty()) {
                return;
            }
            yw3 yw3Var = (yw3) up9VarA.get(this.o);
            kcf.a(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i2 < up9VarA.d) {
                ff5 ff5Var = ((yw3) up9VarA.get(i2)).b.a;
                a8b a8bVar = new a8b(ff5Var.c, ff5Var.d);
                int i4 = i3 + 1;
                int iF = t56.f(objArrCopyOf.length, i4);
                if (iF > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iF);
                }
                objArrCopyOf[i3] = a8bVar;
                i2++;
                i3 = i4;
            }
            gj4 gj4Var = this.k;
            up9 up9VarN = b66.n(i3, objArrCopyOf);
            gj4Var.getClass();
            a8b a8bVar2 = (a8b) up9VarN.get(0);
            this.h.f(this.c, a8bVar2.a, a8bVar2.b);
            ff5 ff5VarL = this.h.l();
            long j = yw3Var.b.b;
            this.i.a(j);
            kcf.a(4, "initialCapacity");
            Object[] objArrCopyOf2 = new Object[4];
            int i5 = 0;
            while (i < up9VarA.d) {
                se5 se5Var = new se5(((yw3) up9VarA.get(i)).b.a, ((yw3) up9VarA.get(i)).c);
                int i6 = i5 + 1;
                int iF2 = t56.f(objArrCopyOf2.length, i6);
                if (iF2 > objArrCopyOf2.length) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iF2);
                }
                objArrCopyOf2[i5] = se5Var;
                i++;
                i5 = i6;
            }
            this.d.x(b66.n(i5, objArrCopyOf2), ff5VarL);
            this.j.a(u2f.n());
            this.b.b(this, ff5VarL, j);
            zw3 zw3Var = (zw3) this.f.get(this.o);
            f(zw3Var, 1);
            c();
            if (this.g && zw3Var.a.isEmpty()) {
                this.a.s();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                d((zw3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void d(zw3 zw3Var) {
        int iM;
        zw3 zw3Var2 = (zw3) this.f.get(this.o);
        if (zw3Var2.a.isEmpty() && zw3Var2.b) {
            f(zw3Var, zw3Var.a.size());
            return;
        }
        yw3 yw3Var = (yw3) zw3Var2.a.peek();
        final long j = yw3Var != null ? yw3Var.b.b : -9223372036854775807L;
        Iterable sh6Var = new sh6(zw3Var.a, new l69() { // from class: xw3
            @Override // defpackage.l69
            public final boolean apply(Object obj) {
                return ((yw3) obj).b.b <= j;
            }
        });
        if (sh6Var instanceof Collection) {
            iM = ((Collection) sh6Var).size();
        } else {
            Iterator it = sh6Var.iterator();
            long j2 = 0;
            while (true) {
                uh6 uh6Var = (uh6) it;
                if (!uh6Var.hasNext()) {
                    break;
                }
                uh6Var.next();
                j2++;
            }
            iM = oxe.m(j2);
        }
        f(zw3Var, Math.max(iM - 1, 0));
    }

    @Override // defpackage.hf5
    public final void e(long j) {
        this.e.f(new vw3(this, j, 0), true);
    }

    public final synchronized void f(zw3 zw3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            yw3 yw3Var = (yw3) zw3Var.a.remove();
            yw3Var.a.e(yw3Var.b.b);
        }
    }
}
