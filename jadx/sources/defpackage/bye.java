package defpackage;

import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bye {
    public static final ee a;
    public static final ee b;

    static {
        int i = 6;
        a = new ee("UNDEFINED", i);
        b = new ee("REUSABLE_CLAIMED", i);
    }

    public static final void a(int i) {
        new Integer(i);
    }

    public static final boolean b(float f, float f2, ko koVar) {
        fn9 fn9Var = new fn9(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        ko koVarA = oo.a();
        ko.c(koVarA, fn9Var);
        ko koVarA2 = oo.a();
        koVarA2.k(koVar, koVarA, 1);
        boolean zIsEmpty = koVarA2.a.isEmpty();
        koVarA2.l();
        koVarA.l();
        return !zIsEmpty;
    }

    public static final boolean c(float f, float f2, long j, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f5 * f5) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static final void d(jf3 jf3Var, Object obj) throws DispatchException {
        if (!(jf3Var instanceof l84)) {
            jf3Var.resumeWith(obj);
            return;
        }
        l84 l84Var = (l84) jf3Var;
        oh3 oh3Var = l84Var.d;
        kf3 kf3Var = l84Var.e;
        Throwable thA = gv9.a(obj);
        Object o13Var = thA == null ? obj : new o13(thA, false);
        if (f(oh3Var, kf3Var.getContext())) {
            l84Var.f = o13Var;
            l84Var.c = 1;
            e(oh3Var, kf3Var.getContext(), l84Var);
            return;
        }
        pr4 pr4VarA = x6c.a();
        if (pr4VarA.c >= 4294967296L) {
            l84Var.f = o13Var;
            l84Var.c = 1;
            pr4VarA.z(l84Var);
            return;
        }
        pr4VarA.B(true);
        try {
            dm6 dm6Var = (dm6) kf3Var.getContext().get(pt2.f);
            if (dm6Var == null || dm6Var.isActive()) {
                Object obj2 = l84Var.g;
                lh3 context = kf3Var.getContext();
                Object objE = gof.e(context, obj2);
                bic bicVarL = objE != gof.a ? mkf.L(kf3Var, context, objE) : null;
                try {
                    kf3Var.resumeWith(obj);
                    if (bicVarL == null || bicVarL.k0()) {
                        gof.c(context, objE);
                    }
                } catch (Throwable th) {
                    if (bicVarL == null || bicVarL.k0()) {
                        gof.c(context, objE);
                    }
                    throw th;
                }
            } else {
                l84Var.resumeWith(mwc.e(dm6Var.getCancellationException()));
            }
            while (pr4VarA.D()) {
            }
        } catch (Throwable th2) {
            try {
                l84Var.h(th2);
            } finally {
                pr4VarA.u(true);
            }
        }
    }

    public static final void e(oh3 oh3Var, lh3 lh3Var, Runnable runnable) throws DispatchException {
        try {
            oh3Var.f(lh3Var, runnable);
        } catch (Throwable th) {
            throw new DispatchException(th, oh3Var, lh3Var);
        }
    }

    public static final boolean f(oh3 oh3Var, lh3 lh3Var) throws DispatchException {
        try {
            return oh3Var.s(lh3Var);
        } catch (Throwable th) {
            throw new DispatchException(th, oh3Var, lh3Var);
        }
    }
}
