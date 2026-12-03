package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gk2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ p24 b;
    public final /* synthetic */ y68 c;

    public /* synthetic */ gk2(p24 p24Var, y68 y68Var, int i) {
        this.a = i;
        this.b = p24Var;
        this.c = y68Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        y68 y68Var = this.c;
        p24 p24Var = this.b;
        switch (i) {
            case 0:
                double dC = ((int) (((xa6) obj).a >> 32)) / p24Var.c();
                if (!rg6.b(dC, (Double) y68Var.getValue())) {
                    y68Var.setValue(Double.valueOf(dC));
                }
                return iicVar;
            case 1:
                return cn7.a(new qv0(18, (ma5) obj), new gk2(p24Var, y68Var, 2));
            case 2:
                na4 na4Var = (na4) obj;
                y68Var.setValue(new xa6((((long) p24Var.z0(na4.a(na4Var.a))) & 4294967295L) | (((long) p24Var.z0(na4.b(na4Var.a))) << 32)));
                return iicVar;
            case 3:
                return cn7.a(new qv0(26, (ma5) obj), new gk2(p24Var, y68Var, 4));
            default:
                na4 na4Var2 = (na4) obj;
                y68Var.setValue(new xa6((((long) p24Var.z0(na4.a(na4Var2.a))) & 4294967295L) | (((long) p24Var.z0(na4.b(na4Var2.a))) << 32)));
                return iicVar;
        }
    }
}
