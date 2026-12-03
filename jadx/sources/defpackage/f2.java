package defpackage;

import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f2 extends qm6 implements jf3, xh3 {
    public final lh3 d;

    public f2(lh3 lh3Var, boolean z) {
        super(z);
        O((dm6) lh3Var.get(pt2.f));
        this.d = lh3Var.plus(this);
    }

    @Override // defpackage.qm6
    public final String A() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.qm6
    public final void N(CompletionHandlerException completionHandlerException) {
        okf.b(this.d, completionHandlerException);
    }

    @Override // defpackage.qm6
    public final void X(Object obj) {
        if (!(obj instanceof o13)) {
            h0(obj);
        } else {
            o13 o13Var = (o13) obj;
            g0(o13Var.a, b50.a.getIntVolatile(o13Var, o13.b) == 1);
        }
    }

    @Override // defpackage.jf3
    public final lh3 getContext() {
        return this.d;
    }

    public final void i0(bi3 bi3Var, f2 f2Var, bb5 bb5Var) throws Throwable {
        Object objInvoke;
        int iOrdinal = bi3Var.ordinal();
        iic iicVar = iic.a;
        if (iOrdinal == 0) {
            try {
                bye.d(kxe.j(kxe.b(f2Var, this, bb5Var)), iicVar);
                return;
            } catch (Throwable th) {
                th = th;
                if (th instanceof DispatchException) {
                    th = ((DispatchException) th).a;
                }
                resumeWith(new ev9(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                bb5Var.getClass();
                kxe.j(kxe.b(f2Var, this, bb5Var)).resumeWith(iicVar);
                return;
            }
            if (iOrdinal != 3) {
                x21.d();
                return;
            }
            try {
                lh3 lh3Var = this.d;
                Object objE = gof.e(lh3Var, null);
                try {
                    if (bb5Var instanceof rp0) {
                        gfc.d(2, bb5Var);
                        objInvoke = bb5Var.invoke(f2Var, this);
                    } else {
                        objInvoke = kxe.m(bb5Var, f2Var, this);
                    }
                    gof.c(lh3Var, objE);
                    if (objInvoke != zh3.a) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th2) {
                    gof.c(lh3Var, objE);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                if (th instanceof DispatchException) {
                    th = ((DispatchException) th).a;
                }
                resumeWith(new ev9(th));
            }
        }
    }

    @Override // defpackage.jf3
    public final void resumeWith(Object obj) {
        Throwable thA = gv9.a(obj);
        if (thA != null) {
            obj = new o13(thA, false);
        }
        Object objT = T(obj);
        if (objT == c6f.b) {
            return;
        }
        v(objT);
    }

    @Override // defpackage.xh3
    public final lh3 t() {
        return this.d;
    }

    public void h0(Object obj) {
    }

    public void g0(Throwable th, boolean z) {
    }
}
