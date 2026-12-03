package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ec8 extends w68 {
    public final w68 o;
    public boolean p;

    public ec8(long j, ebb ebbVar, Function1 function1, Function1 function2, w68 w68Var) {
        super(j, ebbVar, function1, function2);
        this.o = w68Var;
        w68Var.k();
    }

    @Override // defpackage.w68, defpackage.abb
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // defpackage.w68
    public final b0f w() {
        ec8 ec8Var;
        w68 w68Var = this.o;
        if (w68Var.m || w68Var.c) {
            return new bbb(this);
        }
        r68 r68Var = this.h;
        long j = this.b;
        HashMap mapM = r68Var != null ? hbb.m(w68Var.g(), this, this.o.d()) : null;
        Object obj = hbb.c;
        synchronized (obj) {
            try {
                hbb.v(this);
                if (r68Var == null || r68Var.d == 0) {
                    ec8Var = this;
                    ec8Var.a();
                } else {
                    ec8Var = this;
                    b0f b0fVarZ = ec8Var.z(this.o.g(), r68Var, mapM, this.o.d());
                    if (!b0fVarZ.equals(cbb.b)) {
                        return b0fVarZ;
                    }
                    r68 r68VarX = ec8Var.o.x();
                    if (r68VarX != null) {
                        r68VarX.j(r68Var);
                    } else {
                        ec8Var.o.B(r68Var);
                        ec8Var.h = null;
                    }
                }
                if (rg6.f(ec8Var.o.g(), j) < 0) {
                    ec8Var.o.v();
                }
                w68 w68Var2 = ec8Var.o;
                w68Var2.r(w68Var2.d().c(j).a(ec8Var.j));
                ec8Var.o.A(j);
                w68 w68Var3 = ec8Var.o;
                int i = ec8Var.d;
                ec8Var.d = -1;
                if (i >= 0) {
                    int[] iArr = w68Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    w68Var3.k = iArrCopyOf;
                } else {
                    w68Var3.getClass();
                }
                w68 w68Var4 = ec8Var.o;
                ebb ebbVar = ec8Var.j;
                w68Var4.getClass();
                synchronized (obj) {
                    w68Var4.j = w68Var4.j.h(ebbVar);
                    w68 w68Var5 = ec8Var.o;
                    int[] iArr2 = ec8Var.k;
                    w68Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = w68Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        w68Var5.k = iArr2;
                    }
                }
                ec8Var.m = true;
                if (!ec8Var.p) {
                    ec8Var.p = true;
                    ec8Var.o.l();
                }
                return cbb.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
