package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ft1 implements ma5 {
    public final /* synthetic */ y68 X;
    public final /* synthetic */ y68 Y;
    public final /* synthetic */ y68 Z;
    public final /* synthetic */ int a;
    public final /* synthetic */ y68 b;
    public final /* synthetic */ y68 c;
    public final /* synthetic */ ks1 d;
    public final /* synthetic */ xh3 e;
    public final /* synthetic */ q7 f;
    public final /* synthetic */ ss1 g;

    public /* synthetic */ ft1(int i, q7 q7Var, ks1 ks1Var, ss1 ss1Var, xh3 xh3Var, y68 y68Var, y68 y68Var2, y68 y68Var3, y68 y68Var4, y68 y68Var5) {
        this.a = i;
        this.b = y68Var;
        this.c = y68Var2;
        this.d = ks1Var;
        this.e = xh3Var;
        this.f = q7Var;
        this.g = ss1Var;
        this.X = y68Var3;
        this.Y = y68Var4;
        this.Z = y68Var5;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        ks1 ks1Var;
        String str;
        ks1 ks1Var2;
        String str2;
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = this.e;
        switch (i) {
            case 0:
                y68 y68Var = this.b;
                pa4 pa4Var = (pa4) y68Var.getValue();
                if (pa4Var != null) {
                    y68 y68Var2 = this.c;
                    if (!((Boolean) y68Var2.getValue()).booleanValue() && (str = (ks1Var = this.d).c) != null) {
                        y68Var.setValue(pa4Var);
                        wt1.g(y68Var2, true);
                        wye.e(xh3Var, null, null, new tt1(this.f, str, pa4Var, ks1Var, this.g, this.X, y68Var, this.Y, y68Var2, this.Z, null), 3);
                    }
                }
                break;
            default:
                y68 y68Var3 = this.b;
                pa4 pa4Var2 = (pa4) y68Var3.getValue();
                if (pa4Var2 != null) {
                    y68 y68Var4 = this.c;
                    if (!((Boolean) y68Var4.getValue()).booleanValue() && (str2 = (ks1Var2 = this.d).c) != null) {
                        y68Var3.setValue(pa4Var2);
                        wt1.g(y68Var4, true);
                        wye.e(xh3Var, null, null, new tt1(this.f, str2, pa4Var2, ks1Var2, this.g, this.X, y68Var3, this.Y, y68Var4, this.Z, null), 3);
                    }
                }
                break;
        }
        return iicVar;
    }
}
