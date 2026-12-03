package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bja extends t08 implements dw6, tta {
    public gja C1;
    public boolean D1;

    @Override // defpackage.dw6
    public final int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        if (this.D1) {
            i = Integer.MAX_VALUE;
        }
        return fs7Var.n(i);
    }

    @Override // defpackage.tta
    public final void J0(eua euaVar) {
        cua.k(euaVar);
        final int i = 0;
        final int i2 = 1;
        gia giaVar = new gia(false, new ma5(this) { // from class: aja
            public final /* synthetic */ bja b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int iG;
                int i3 = i;
                bja bjaVar = this.b;
                switch (i3) {
                    case 0:
                        iG = bjaVar.C1.g();
                        break;
                    default:
                        iG = bjaVar.C1.f();
                        break;
                }
                return Float.valueOf(iG);
            }
        }, new ma5(this) { // from class: aja
            public final /* synthetic */ bja b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int iG;
                int i3 = i2;
                bja bjaVar = this.b;
                switch (i3) {
                    case 0:
                        iG = bjaVar.C1.g();
                        break;
                    default:
                        iG = bjaVar.C1.f();
                        break;
                }
                return Float.valueOf(iG);
            }
        });
        if (this.D1) {
            dua duaVar = aua.w;
            fq6 fq6Var = cua.a[13];
            euaVar.a(duaVar, giaVar);
        } else {
            dua duaVar2 = aua.v;
            fq6 fq6Var2 = cua.a[12];
            euaVar.a(duaVar2, giaVar);
        }
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        paf.c(j, this.D1 ? an8.a : an8.b);
        p09 p09VarZ = fs7Var.z(bd3.a(j, 0, this.D1 ? bd3.h(j) : Integer.MAX_VALUE, 0, this.D1 ? Integer.MAX_VALUE : bd3.g(j), 5));
        int i = p09VarZ.a;
        int iH = bd3.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = p09VarZ.b;
        int iG = bd3.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = p09VarZ.b - i2;
        int i4 = p09VarZ.a - i;
        if (!this.D1) {
            i3 = i4;
        }
        gja gjaVar = this.C1;
        ((obb) gjaVar.e).m(i3);
        abb abbVarP = xze.p();
        Function1 function1E = abbVarP != null ? abbVarP.e() : null;
        abb abbVarT = xze.t(abbVarP);
        try {
            if (gjaVar.g() > i3) {
                ((obb) gjaVar.a).m(i3);
            }
            xze.v(abbVarP, abbVarT, function1E);
            ((obb) this.C1.b).m(this.D1 ? i2 : i);
            ((obb) this.C1.c).m(this.D1 ? p09VarZ.b : p09VarZ.a);
            return ls7Var.w(i, i2, cn4.a, new lv1(this, i3, p09VarZ));
        } catch (Throwable th) {
            xze.v(abbVarP, abbVarT, function1E);
            throw th;
        }
    }

    @Override // defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        if (!this.D1) {
            i = Integer.MAX_VALUE;
        }
        return fs7Var.b(i);
    }

    @Override // defpackage.dw6
    public final int g(nl7 nl7Var, fs7 fs7Var, int i) {
        if (this.D1) {
            i = Integer.MAX_VALUE;
        }
        return fs7Var.u(i);
    }

    @Override // defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        if (!this.D1) {
            i = Integer.MAX_VALUE;
        }
        return fs7Var.R(i);
    }
}
