package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eg9 {
    public final /* synthetic */ int a;

    public /* synthetic */ eg9(int i) {
        this.a = i;
    }

    public static h74 a(f74 f74Var, x xVar) {
        try {
            q0 q0VarS = q0.s(xVar.y());
            if (!(q0VarS instanceof t0)) {
                return new h74(f74Var, n0.v(q0VarS).a);
            }
            t0 t0VarX = t0.x(q0VarS);
            return new h74(f74Var, n0.v(t0VarX.y(0)).a, n0.v(t0VarX.y(1)).a);
        } catch (Exception unused) {
            return new h74(f74Var, xVar.y());
        }
    }
}
