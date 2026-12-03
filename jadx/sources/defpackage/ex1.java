package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ex1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yr b;

    public /* synthetic */ ex1(yr yrVar, int i) {
        this.a = i;
        this.b = yrVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        yr yrVar = this.b;
        fw9 fw9Var = (fw9) obj;
        switch (i) {
            case 0:
                fw9Var.getClass();
                fw9Var.x(fw9Var.E1.c() * (-((Number) yrVar.e()).floatValue()));
                break;
            case 1:
                fw9Var.getClass();
                float fC = pj1.c(((Number) yrVar.e()).floatValue() / 48.0f, 0.0f, 1.0f);
                fw9Var.b(fC);
                float f = (fC * 0.5f) + 0.5f;
                fw9Var.m(f);
                fw9Var.n(f);
                break;
            case 2:
                fw9Var.getClass();
                float fFloatValue = yrVar != null ? ((Number) yrVar.e()).floatValue() : 1.0f;
                fw9Var.m(fFloatValue);
                fw9Var.n(fFloatValue);
                break;
            case 3:
                fw9Var.getClass();
                fw9Var.b(((Number) yrVar.e()).floatValue());
                break;
            case 4:
                fw9Var.getClass();
                fw9Var.z(((Number) yrVar.e()).floatValue() * ((float) (((double) fw9Var.E1.c()) * 41.0d)));
                break;
            case 5:
                fw9Var.getClass();
                float fFloatValue2 = ((Number) yrVar.e()).floatValue();
                fw9Var.b(fFloatValue2);
                fw9Var.j(2);
                fw9Var.z((1.0f - fFloatValue2) * Float.intBitsToFloat((int) (fw9Var.D1 & 4294967295L)));
                break;
            case 6:
                fw9Var.getClass();
                fw9Var.m(((Number) yrVar.e()).floatValue());
                fw9Var.n(((Number) yrVar.e()).floatValue());
                break;
            case 7:
                fw9Var.getClass();
                fw9Var.b(((Number) yrVar.e()).floatValue());
                break;
            case 8:
                fw9Var.getClass();
                fw9Var.m(((Number) yrVar.e()).floatValue());
                fw9Var.n(((Number) yrVar.e()).floatValue());
                break;
            case 9:
                fw9Var.getClass();
                fw9Var.b(((Number) yrVar.e()).floatValue());
                fw9Var.j(1);
                break;
            case 10:
                fw9Var.getClass();
                fw9Var.b(((Number) yrVar.e()).floatValue());
                fw9Var.j(2);
                break;
            case 11:
                float fFloatValue3 = ((Number) yrVar.e()).floatValue();
                float fD = a08.d(fw9Var, fFloatValue3);
                float fE = a08.e(fw9Var, fFloatValue3);
                fw9Var.n(fE != 0.0f ? fD / fE : 1.0f);
                fw9Var.v(a08.a);
                break;
            case 12:
                fw9Var.getClass();
                fw9Var.m(((Number) yrVar.e()).floatValue());
                fw9Var.n(((Number) yrVar.e()).floatValue());
                break;
            case 13:
                fw9Var.getClass();
                fw9Var.b(((Number) yrVar.e()).floatValue());
                break;
            default:
                fw9Var.getClass();
                fw9Var.b(((Number) yrVar.e()).floatValue());
                break;
        }
        return iicVar;
    }
}
