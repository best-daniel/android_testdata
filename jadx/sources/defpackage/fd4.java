package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fd4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zd4 b;

    public /* synthetic */ fd4(zd4 zd4Var, int i) {
        this.a = i;
        this.b = zd4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fA;
        int i = this.a;
        iic iicVar = iic.a;
        zd4 zd4Var = this.b;
        switch (i) {
            case 0:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                float f = xd4.b;
                fw9Var.b(xd4.a(zd4Var.e.k()) * 0.5f);
                return iicVar;
            case 1:
                ((b94) obj).getClass();
                zd4Var.m = true;
                lha lhaVar = zd4Var.a;
                lhaVar.w = zd4Var;
                zd4Var.c(lhaVar.o());
                return new fc(zd4Var, 16);
            case 2:
                ekb ekbVar = zd4Var.l;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                zd4Var.l = null;
                zd4Var.e.m(zd4Var.d);
                return iicVar;
            default:
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                if (zd4Var.b()) {
                    float f2 = xd4.b;
                    fA = xd4.a((zd4Var.e.k() - 0.05f) / 0.59999996f);
                } else {
                    fA = 0.0f;
                }
                fw9Var2.b(fA);
                return iicVar;
        }
    }
}
