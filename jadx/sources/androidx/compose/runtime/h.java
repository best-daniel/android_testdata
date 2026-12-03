package androidx.compose.runtime;

import defpackage.a43;
import defpackage.a53;
import defpackage.bb5;
import defpackage.bn1;
import defpackage.d78;
import defpackage.g1;
import defpackage.g68;
import defpackage.gfc;
import defpackage.n58;
import defpackage.q30;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements q30 {
    public final n58 a = new n58();
    public final g68 b = new g68();
    public final Object c;

    public h(Object obj) {
        this.c = obj;
    }

    public final void a(g1 g1Var, bn1 bn1Var) {
        Exception exc;
        int i;
        n58 n58Var = this.a;
        int i2 = n58Var.b;
        g68 g68Var = new g68();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            g68 g68Var2 = this.b;
            if (i3 >= i2) {
                if (i4 != g68Var2.b) {
                    a53.a("Applier operation size mismatch");
                }
                g68Var2.d();
                n58Var.b = 0;
                g1Var.n();
                return;
            }
            int i5 = i3 + 1;
            try {
                try {
                    switch (n58Var.c(i3)) {
                        case 0:
                            g1Var.j();
                            i3 = i5;
                            break;
                        case 1:
                            int i6 = i4 + 1;
                            g1Var.d(g68Var2.f(i4));
                            i4 = i6;
                            i3 = i5;
                            break;
                        case 2:
                            int i7 = i3 + 2;
                            i3 += 3;
                            g1Var.g(n58Var.c(i5), n58Var.c(i7));
                            break;
                        case 3:
                            int i8 = i3 + 2;
                            try {
                                int i9 = i3 + 3;
                                try {
                                    i3 += 4;
                                    g1Var.f(n58Var.c(i5), n58Var.c(i8), n58Var.c(i9));
                                } catch (Exception e) {
                                    exc = e;
                                    i3 = i9;
                                }
                            } catch (Exception e2) {
                                exc = e2;
                                i3 = i8;
                            }
                            break;
                        case 4:
                            g1Var.a();
                            i3 = i5;
                            break;
                        case 5:
                            i3 += 2;
                            i = i4 + 1;
                            g1Var.c(n58Var.c(i5), g68Var2.f(i4));
                            i4 = i;
                            break;
                        case 6:
                            i3 += 2;
                            try {
                                i = i4 + 1;
                                g1Var.l(n58Var.c(i5), g68Var2.f(i4));
                                i4 = i;
                            } catch (Exception e3) {
                                exc = e3;
                            }
                            break;
                        case 7:
                            int i10 = i4 + 1;
                            Object objF = g68Var2.f(i4);
                            objF.getClass();
                            gfc.d(2, objF);
                            i4 += 2;
                            g1Var.t(g68Var2.f(i10), (bb5) objF);
                            i3 = i5;
                            break;
                        case 8:
                            Object obj = g1Var.b;
                            if (obj instanceof a43) {
                                a43 a43Var = (a43) obj;
                                if (((d78) bn1Var.f).k(a43Var)) {
                                    a43Var.b();
                                }
                            }
                            g68Var.a(obj);
                            g1Var.e();
                            i3 = i5;
                            break;
                        default:
                            i3 = i5;
                            break;
                    }
                } catch (Exception e4) {
                    exc = e4;
                    i3 = i5;
                }
            } catch (Throwable th) {
                g1Var.n();
                throw th;
            }
            exc = e3;
            throw new ComposePausableCompositionException(g68Var2, g68Var, n58Var, i3 - 1, exc);
        }
    }

    @Override // defpackage.q30
    public final void c(int i, Object obj) {
        n58 n58Var = this.a;
        n58Var.a(5);
        n58Var.a(i);
        this.b.a(obj);
    }

    @Override // defpackage.q30
    public final void d(Object obj) {
        this.a.a(1);
        this.b.a(obj);
    }

    @Override // defpackage.q30
    public final void e() {
        this.a.a(8);
    }

    @Override // defpackage.q30
    public final void f(int i, int i2, int i3) {
        n58 n58Var = this.a;
        n58Var.a(3);
        n58Var.a(i);
        n58Var.a(i2);
        n58Var.a(i3);
    }

    @Override // defpackage.q30
    public final void g(int i, int i2) {
        n58 n58Var = this.a;
        n58Var.a(2);
        n58Var.a(i);
        n58Var.a(i2);
    }

    @Override // defpackage.q30
    public final void j() {
        this.a.a(0);
    }

    @Override // defpackage.q30
    public final void l(int i, Object obj) {
        n58 n58Var = this.a;
        n58Var.a(6);
        n58Var.a(i);
        this.b.a(obj);
    }

    @Override // defpackage.q30
    public final Object p() {
        return this.c;
    }

    @Override // defpackage.q30
    public final void t(Object obj, bb5 bb5Var) {
        this.a.a(7);
        g68 g68Var = this.b;
        g68Var.a(bb5Var);
        g68Var.a(obj);
    }
}
