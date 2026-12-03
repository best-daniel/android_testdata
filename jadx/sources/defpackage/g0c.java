package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g0c {
    public final xh3 a;
    public final xh3 b;
    public final ol5 c;
    public final r28 d;
    public final h0c e;
    public boolean f;
    public int g;
    public ekb h;
    public final String i;
    public final f05 j;

    public g0c(xh3 xh3Var, xh3 xh3Var2, ol5 ol5Var, r28 r28Var, h0c h0cVar) {
        w28 w28Var;
        xh3Var.getClass();
        ol5Var.getClass();
        this.a = xh3Var;
        this.b = xh3Var2;
        this.c = ol5Var;
        this.d = r28Var;
        this.e = h0cVar;
        f05 f05VarB = null;
        this.i = r28Var != null ? r28Var.d : null;
        if (r28Var != null && (w28Var = (w28) r28Var.b.get("snapback")) != null) {
            uk3 uk3Var = t18.a;
            f05VarB = t18.b(w28Var, null, 3);
        }
        this.j = f05VarB;
    }

    public final double a(double d, String str) {
        Double d2;
        r28 r28Var = this.d;
        return (r28Var == null || (d2 = (Double) r28Var.c.get(str)) == null) ? d : d2.doubleValue();
    }
}
