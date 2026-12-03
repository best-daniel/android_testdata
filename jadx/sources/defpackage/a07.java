package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a07 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c07 b;

    public /* synthetic */ a07(c07 c07Var, int i) {
        this.a = i;
        this.b = c07Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        c07 c07Var = this.b;
        switch (i) {
            case 0:
                iz6 iz6Var = (iz6) c07Var.C1.invoke();
                int iA = iz6Var.a();
                int i2 = 0;
                while (i2 < iA) {
                    if (rg6.d(iz6Var.b(i2), obj)) {
                        return Integer.valueOf(i2);
                    }
                    i2++;
                }
                i2 = -1;
                return Integer.valueOf(i2);
            default:
                int iIntValue = ((Integer) obj).intValue();
                iz6 iz6Var2 = (iz6) c07Var.C1.invoke();
                if (iIntValue < 0 || iIntValue >= iz6Var2.a()) {
                    StringBuilder sbM = px3.m(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    sbM.append(iz6Var2.a());
                    sbM.append(')');
                    r86.a(sbM.toString());
                }
                wye.e(c07Var.O0(), null, null, new v11(c07Var, iIntValue, null, 11), 3);
                return Boolean.TRUE;
        }
    }
}
