package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fr1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fr1(ko koVar, apb apbVar, ArrayList arrayList, float f, hr1 hr1Var) {
        this.a = 0;
        this.c = koVar;
        this.d = apbVar;
        this.e = arrayList;
        this.b = f;
        this.f = hr1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        float f = this.b;
        iic iicVar = iic.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (i) {
            case 0:
                ArrayList arrayList = (ArrayList) obj3;
                hr1 hr1Var = (hr1) obj2;
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                pc4.N0(pc4Var, (ko) obj5, yv0.z(), 0.0f, (apb) obj4, 52);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    k47 k47Var = (k47) obj6;
                    pc4 pc4Var2 = pc4Var;
                    pc4.a0(pc4Var2, yv0.z(), f * 3.0f, k47Var.a, 0.0f, null, 120);
                    pc4Var = pc4Var2;
                    t30 t30Var = k47Var.b;
                    hr1 hr1Var2 = hr1Var;
                    hr1Var2.a(pc4Var, (f5c) t30Var.c, t30Var.a, t30Var.b);
                    t30 t30Var2 = k47Var.c;
                    if (t30Var2 != null) {
                        hr1Var2.a(pc4Var, (f5c) t30Var2.c, t30Var2.a, t30Var2.b);
                    }
                    hr1Var = hr1Var2;
                }
                break;
            case 1:
                kd2 kd2Var = (kd2) obj4;
                kd2 kd2Var2 = (kd2) obj3;
                y68 y68Var = (y68) obj2;
                yr yrVar = (yr) obj;
                ((sd2) obj5).b((1.0f - ((Number) yrVar.e()).floatValue()) * f);
                if (kd2Var != null && kd2Var2 != null) {
                    y68Var.setValue(kd2Var.b(kd2Var2, ((Number) yrVar.e()).floatValue()));
                }
                break;
            default:
                long jLongValue = ((Long) obj).longValue();
                Object obj7 = ((oo9) obj5).a;
                obj7.getClass();
                m6f.g((eu) obj7, jLongValue, this.b, (au) obj4, (gu) obj3, (Function1) obj2);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ fr1(Object obj, float f, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.c = obj;
        this.b = f;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
