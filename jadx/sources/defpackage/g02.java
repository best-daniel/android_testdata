package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g02 {
    public final ykb a;
    public final yr b;
    public final p24 c;
    public final ykb d;
    public Double e;
    public ma5 f;

    public g02(y68 y68Var, yr yrVar, p24 p24Var, gu guVar) {
        y68Var.getClass();
        yrVar.getClass();
        guVar.getClass();
        this.a = y68Var;
        this.b = yrVar;
        this.c = p24Var;
        this.d = guVar;
        this.f = new bm1(15);
    }

    public final double a() {
        Double d;
        double dDoubleValue = ((Number) this.a.getValue()).doubleValue() + 11.0d;
        double dFloatValue = ((Number) this.b.e()).floatValue();
        float fFloatValue = ((Number) this.d.getValue()).floatValue();
        if (fFloatValue > 0.0f && (d = (Double) this.f.invoke()) != null) {
            dFloatValue += (d.doubleValue() - dFloatValue) * ((double) fFloatValue);
        }
        return Math.max(dDoubleValue, dFloatValue);
    }

    public final double b() {
        Double d = this.e;
        return d != null ? d.doubleValue() : a();
    }

    public final void c(ma5 ma5Var) {
        ma5Var.getClass();
        this.f = ma5Var;
    }
}
