package defpackage;

import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bvc implements x25 {
    public final /* synthetic */ y68 X;
    public final /* synthetic */ kbb a;
    public final /* synthetic */ y68 b;
    public final /* synthetic */ ma5 c;
    public final /* synthetic */ tnc d;
    public final /* synthetic */ f05 e;
    public final /* synthetic */ y68 f;
    public final /* synthetic */ y68 g;

    public bvc(kbb kbbVar, y68 y68Var, ma5 ma5Var, tnc tncVar, f05 f05Var, y68 y68Var2, y68 y68Var3, y68 y68Var4) {
        this.a = kbbVar;
        this.b = y68Var;
        this.c = ma5Var;
        this.d = tncVar;
        this.e = f05Var;
        this.f = y68Var2;
        this.g = y68Var3;
        this.X = y68Var4;
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        double dDoubleValue = ((Number) ((ma5) this.f.getValue()).invoke()).doubleValue();
        kbb kbbVar = this.a;
        double dK = kbbVar.k();
        Boolean bool = (Boolean) ((ma5) this.g.getValue()).invoke();
        boolean zBooleanValue = bool.booleanValue();
        y68 y68Var = this.b;
        boolean z = zBooleanValue != ((Boolean) y68Var.getValue()).booleanValue();
        y68Var.setValue(bool);
        iic iicVar = iic.a;
        if (dDoubleValue == dK) {
            return iicVar;
        }
        tnc tncVar = this.d;
        if (z) {
            double dDoubleValue2 = ((Number) this.c.invoke()).doubleValue();
            double d = dDoubleValue2 + (dDoubleValue2 == 0.0d ? 10.0d : 0.0d);
            d dVarB = tn6.b(new Double(dK + d));
            d dVarB2 = tn6.b(new Double(d + dDoubleValue));
            tncVar.getClass();
            dVarB.getClass();
            dVarB2.getClass();
            f05 f05Var = this.e;
            f05Var.getClass();
            snc sncVar = (snc) ((tbb) tncVar.c).getValue();
            if (sncVar == null) {
                tncVar.a(dVarB, dVarB2, 0.0d, f05Var);
            } else {
                tncVar.a(sncVar.a(dVarB), dVarB2, tncVar.b(sncVar, dVarB), f05Var);
            }
        } else {
            ekb ekbVar = tncVar.d;
            if (ekbVar != null) {
                ekbVar.cancel(null);
            }
        }
        kbbVar.m(dDoubleValue);
        ((ma5) this.X.getValue()).invoke();
        return iicVar;
    }
}
