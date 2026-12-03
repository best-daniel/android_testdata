package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fr5 {
    public final lr5 a;
    public final dy5 b;
    public final pr5 c;
    public final cf3 d;
    public final yx5 e;
    public final au5 f;
    public final fx5 g;
    public long h;
    public boolean i;
    public Boolean j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public final qc o;
    public final jv5 p;
    public final aq5 q;
    public final vs5 r;
    public final /* synthetic */ tr5 s;

    public fr5(tr5 tr5Var, lr5 lr5Var, wu5 wu5Var, dy5 dy5Var, pr5 pr5Var) {
        fr5 fr5Var;
        boolean z;
        q1 q1Var;
        q1 q1Var2;
        aq5 aq5Var;
        vs5 vs5Var;
        ji0 ji0Var;
        this.s = tr5Var;
        this.a = lr5Var;
        this.b = dy5Var;
        this.c = pr5Var;
        xrb xrbVarB = f6f.b();
        fv3 fv3Var = q84.a;
        this.d = qkf.a(jkf.u(xrbVarB, in7.a.f));
        yx5 yx5Var = lr5Var.a;
        this.e = yx5Var;
        au5 au5Var = lr5Var.c;
        this.f = au5Var;
        fx5 fx5Var = lr5Var.d;
        this.g = fx5Var;
        this.h = Long.MIN_VALUE;
        this.o = new qc(new l83(27, this, tr5Var), new ar5(tr5Var, this), new ze2(this, 26), new ar5(0, this, tr5Var));
        Context context = tr5Var.getContext();
        context.getClass();
        byte[] bArr = au5Var.a;
        String str = lr5Var.e;
        List list = au5Var.f;
        Class<fr5> cls = fr5.class;
        q1 q1Var3 = new q1(1, this, cls, "fileBytes", "fileBytes(Lcom/pickle/client/platform/web/HtmlArtifactFile;)Ljava/util/concurrent/CompletableFuture;", 0, 20);
        boolean z2 = fx5Var.g;
        if (z2) {
            z = z2;
            q1Var = q1Var3;
            fr5Var = this;
            q1Var2 = new q1(1, fr5Var, cls, "backendGet", "backendGet(Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;", 0, 21);
        } else {
            fr5Var = this;
            z = z2;
            q1Var = q1Var3;
            q1Var2 = null;
        }
        int i = 0;
        jv5 jv5Var = new jv5(context, wu5Var, fx5Var, bArr, str, new zr2(list, q1Var, q1Var2), tr5Var.D1, true, new br5(i, fr5Var, tr5Var), new q1(1, fr5Var, cls, "handle", "handle(Lcom/pickle/client/platform/web/HtmlArtifactRun$Event;)V", 0, 22));
        fr5Var.p = jv5Var;
        if (z) {
            aq5Var = new aq5(yx5Var, au5Var.u.b, new q1(1, jv5Var, jv5.class, "deliver", "deliver(Lcom/pickle/client/platform/web/HtmlArtifactDelivery;)V", 0, 18));
        } else {
            aq5Var = null;
        }
        fr5Var.q = aq5Var;
        if (fx5Var.i) {
            jr5 jr5Var = tr5Var.E1;
            if (jr5Var != null) {
                cha chaVar = jr5Var.b;
                Context context2 = tr5Var.getContext();
                context2.getClass();
                ji0 ji0Var2 = new ji0();
                ji0Var2.a = chaVar;
                ji0Var2.b = new wr4(5);
                ji0Var2.c = new gh5(7);
                ji0Var2.d = new gh5(8);
                Context applicationContext = context2.getApplicationContext();
                ji0Var2.e = applicationContext;
                ji0Var2.f = qh7.a(applicationContext);
                xrb xrbVarB2 = f6f.b();
                fv3 fv3Var2 = q84.a;
                ji0Var2.g = qkf.a(jkf.u(xrbVarB2, in7.a.f));
                ji0Var2.k = new ws5(ji0Var2, i);
                ji0Var2.l = new dx(ji0Var2, 2);
                ji0Var = ji0Var2;
            } else {
                ji0Var = null;
            }
            vs5Var = new vs5(ji0Var, new pk(0, fr5Var, cls, "askLocation", "askLocation()V", 0, 10), new q1(1, jv5Var, jv5.class, "deliver", "deliver(Lcom/pickle/client/platform/web/HtmlArtifactDelivery;)V", 0, 19));
        } else {
            vs5Var = null;
        }
        fr5Var.r = vs5Var;
    }

    public final void a() {
        qkf.c(this.d, null);
        aq5 aq5Var = this.q;
        if (aq5Var != null) {
            aq5Var.o = true;
            qkf.c(aq5Var.d, null);
            f40 f40Var = aq5Var.e;
            ArrayList arrayList = aq5Var.g;
            ArrayList arrayListE0 = jv2.e0(f40Var, arrayList);
            int size = arrayListE0.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListE0.get(i);
                i++;
                ArrayList arrayList2 = ((vp5) obj).d;
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    yp5 yp5Var = (yp5) obj2;
                    if (yp5Var instanceof xp5) {
                        ((xp5) yp5Var).a.complete(bq5.a);
                    }
                }
            }
            f40Var.clear();
            aq5Var.f = 0L;
            arrayList.clear();
            aq5Var.h.clear();
        }
        vs5 vs5Var = this.r;
        if (vs5Var != null) {
            vs5Var.h = true;
            vs5Var.d.clear();
            ji0 ji0Var = vs5Var.a;
            if (ji0Var != null) {
                ji0Var.g();
                qkf.c((cf3) ji0Var.g, null);
            }
        }
    }

    public final boolean b() {
        return this.s.e == this && !this.m;
    }

    public final void c() {
        boolean zB = b();
        tr5 tr5Var = this.s;
        if (!zB || !tr5Var.getVisible() || tr5Var.A1 || tr5Var.z1) {
            this.o.y();
        }
        boolean z = tr5Var.getVisible() && !tr5Var.A1;
        if (Boolean.valueOf(z).equals(this.j)) {
            return;
        }
        this.j = Boolean.valueOf(z);
        this.p.g(z);
    }

    public final void d(boolean z) {
        c();
        aq5 aq5Var = this.q;
        if (aq5Var != null) {
            aq5Var.k = z;
            aq5Var.b();
        }
        vs5 vs5Var = this.r;
        if (vs5Var != null) {
            vs5Var.f = z;
            vs5Var.b();
        }
    }
}
