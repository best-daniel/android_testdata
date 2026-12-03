package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hc8 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kc8 b;

    public /* synthetic */ hc8(kc8 kc8Var, int i) {
        this.a = i;
        this.b = kc8Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        kc8 kc8Var = this.b;
        switch (i) {
            case 0:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                yr yrVar = kc8Var.j;
                if (((String) ((tbb) kc8Var.b).getValue()) != null || kc8Var.b() != null) {
                    if (((String) ((tbb) kc8Var.h).getValue()) != null) {
                        fw9Var.b(0.0f);
                    } else if (kc8Var.b() != null && ((Boolean) ((tbb) kc8Var.g).getValue()).booleanValue()) {
                        s2f.h(fw9Var, ((Number) yrVar.e()).floatValue());
                    } else if (kc8Var.b() == null) {
                        s2f.i(fw9Var, ((Number) kc8Var.i.e()).floatValue());
                    } else {
                        s2f.j(fw9Var, ((Number) yrVar.e()).floatValue());
                    }
                }
                break;
            default:
                if (!((Boolean) ((tbb) kc8Var.e).getValue()).booleanValue()) {
                    ((tbb) kc8Var.c).setValue(null);
                    ((tbb) kc8Var.d).setValue(null);
                }
                ((tbb) kc8Var.f).setValue(Boolean.FALSE);
                break;
        }
        return iicVar;
    }
}
