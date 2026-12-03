package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dr1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l5c b;
    public final /* synthetic */ p24 c;
    public final /* synthetic */ List d;
    public final /* synthetic */ List e;

    public /* synthetic */ dr1(l5c l5cVar, p24 p24Var, List list, List list2, int i) {
        this.a = i;
        this.b = l5cVar;
        this.c = p24Var;
        this.d = list;
        this.e = list2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        double d;
        ko koVarA;
        double d2;
        t30 t30VarG;
        hr1 hr1Var;
        t30 t30VarG2;
        char c;
        int i = this.a;
        char c2 = ' ';
        double d3 = 2.0d;
        double d4 = 1.0d;
        List list = this.e;
        p24 p24Var = this.c;
        l5c l5cVar = this.b;
        switch (i) {
            case 0:
                a61 a61Var = (a61) obj;
                a61Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (a61Var.a.f() >> 32)) / 306.0f;
                hr1 hr1Var2 = new hr1(l5cVar, p24Var, fIntBitsToFloat);
                List list2 = this.d;
                Double dZ = jv2.Z(list2);
                double dMax = Math.max(dZ != null ? dZ.doubleValue() : 0.0d, 1.0d);
                double size = list2.size();
                double d5 = (size - 1.0d) * 10.0d;
                double dMin = Math.min((306.0d - d5) / size, 64.0d);
                double d6 = (306.0d - ((size * dMin) + d5)) / 2.0d;
                double d7 = 10.0d + dMin;
                sa6 sa6VarJ = kv2.j(list2);
                ArrayList arrayList = new ArrayList(kv2.d(sa6VarJ, 10));
                Iterator it = sa6VarJ.iterator();
                while (((ra6) it).d) {
                    arrayList.add(Double.valueOf((dMin / 2.0d) + (((double) ((xp1) it).nextInt()) * d7) + d6));
                }
                boolean zH = gr1.h(list, arrayList, hr1Var2);
                double d8 = 170.0d - (zH ? 30.0d : 18.0d);
                double d9 = (d8 - 18.0d) / dMax;
                ArrayList arrayList2 = new ArrayList(kv2.d(list2, 10));
                Iterator it2 = list2.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kv2.s();
                        throw null;
                    }
                    double dDoubleValue = ((Number) next).doubleValue();
                    hr1 hr1Var3 = hr1Var2;
                    double d10 = dMin;
                    Iterator it3 = it2;
                    double dMax2 = Math.max(dDoubleValue * d9, dDoubleValue > 0.0d ? 3.0d : 0.0d);
                    double d11 = (((double) i2) * d7) + d6;
                    double d12 = d8 - dMax2;
                    if (dMax2 > 0.0d) {
                        d = d11;
                        double dMin2 = Math.min(4.0d, Math.min(d10 / 2.0d, dMax2));
                        koVarA = oo.a();
                        Path path = koVarA.a;
                        double d13 = fIntBitsToFloat;
                        float f = (float) (d * d13);
                        float f2 = (float) ((d + d10) * d13);
                        float f3 = (float) (d12 * d13);
                        float f4 = (float) (d8 * d13);
                        float f5 = (float) (dMin2 * d13);
                        koVarA.j(f, f4);
                        float f6 = f3 + f5;
                        koVarA.i(f, f6);
                        path.quadTo(f, f3, f + f5, f3);
                        koVarA.i(f2 - f5, f3);
                        path.quadTo(f2, f3, f2, f6);
                        koVarA.i(f2, f4);
                        koVarA.f();
                    } else {
                        d = d11;
                        koVarA = null;
                    }
                    long j = list2.size() <= gr1.a.size() ? gr1.j(i2) : yv0.z();
                    double d14 = (d10 / 2.0d) + d;
                    t30 t30Var = new t30(hr1Var3.b(gr1.i(dDoubleValue), 12.0d, 500.0d, yv0.z()), d14, Math.max(d12 - 9.0d, 9.0d));
                    if (i2 < list.size()) {
                        double d15 = d7;
                        d2 = d15;
                        t30VarG = gr1.g(hr1Var3, (String) list.get(i2), i2, d14, zH, d15);
                    } else {
                        d2 = d7;
                        t30VarG = null;
                    }
                    arrayList2.add(new bp0(koVarA, j, t30Var, t30VarG));
                    i2 = i3;
                    hr1Var2 = hr1Var3;
                    d7 = d2;
                    fIntBitsToFloat = fIntBitsToFloat;
                    zH = zH;
                    it2 = it3;
                    d9 = d9;
                    dMin = d10;
                }
                return a61Var.b(new o1(24, arrayList2, hr1Var2));
            default:
                a61 a61Var2 = (a61) obj;
                a61Var2.getClass();
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (a61Var2.a.f() >> 32)) / 306.0f;
                hr1 hr1Var4 = new hr1(l5cVar, p24Var, fIntBitsToFloat2);
                List list3 = this.d;
                Double dZ2 = jv2.Z(list3);
                double dMax3 = Math.max(dZ2 != null ? dZ2.doubleValue() : 0.0d, 1.0d);
                Double dB0 = jv2.b0(list3);
                double dMin3 = Math.min(dB0 != null ? dB0.doubleValue() : 0.0d, 0.0d);
                double d16 = dMax3 - dMin3;
                double d17 = d16 == 0.0d ? 1.0d : d16;
                double size2 = 306.0d / ((double) (list3.size() - 1));
                sa6 sa6VarJ2 = kv2.j(list3);
                ArrayList arrayList3 = new ArrayList(kv2.d(sa6VarJ2, 10));
                Iterator it4 = sa6VarJ2.iterator();
                while (((ra6) it4).d) {
                    int iNextInt = ((xp1) it4).nextInt();
                    arrayList3.add(Double.valueOf(iNextInt == 0 ? 3.0d : iNextInt == list3.size() + (-1) ? 303.0d : ((double) iNextInt) * size2));
                }
                boolean zH2 = gr1.h(list, arrayList3, hr1Var4);
                double d18 = 170.0d - (zH2 ? 30.0d : 22.0d);
                ko koVarA2 = oo.a();
                Iterator it5 = kv2.j(list3).iterator();
                while (((ra6) it5).d) {
                    int iNextInt2 = ((xp1) it5).nextInt();
                    float f7 = fIntBitsToFloat2;
                    long jD = gr1.d(d18, list3, dMin3, d17, f7, size2, iNextInt2);
                    if (iNextInt2 == 0) {
                        c = c2;
                        koVarA2.j(Float.intBitsToFloat((int) (jD >> c)), Float.intBitsToFloat((int) (jD & 4294967295L)));
                    } else {
                        c = c2;
                        koVarA2.i(Float.intBitsToFloat((int) (jD >> c)), Float.intBitsToFloat((int) (jD & 4294967295L)));
                    }
                    c2 = c;
                    fIntBitsToFloat2 = f7;
                }
                float f8 = fIntBitsToFloat2;
                char c3 = c2;
                apb apbVar = new apb(f8 * 2.0f, 0.0f, 1, 1, null, 18);
                ArrayList arrayList4 = new ArrayList(kv2.d(list3, 10));
                int i4 = 0;
                for (Object obj2 : list3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        kv2.s();
                        throw null;
                    }
                    double dDoubleValue2 = ((Number) obj2).doubleValue();
                    char c4 = c3;
                    hr1 hr1Var5 = hr1Var4;
                    int i6 = i4;
                    List list4 = list3;
                    long jD2 = gr1.d(d18, list4, dMin3, d17, f8, size2, i6);
                    double d19 = d3;
                    double d20 = dMin3;
                    double d21 = d17;
                    float f9 = f8;
                    double d22 = d18;
                    f5c f5cVarC = hr1.c(hr1Var5, gr1.i(dDoubleValue2), 10.0d, yv0.B(), 4);
                    double d23 = hr1Var5.d(f5cVarC);
                    double d24 = d4;
                    boolean z = zH2;
                    ko koVar = koVarA2;
                    double dIntBitsToFloat = Float.intBitsToFloat((int) (jD2 >> c4)) / f9;
                    double d25 = d23 / d19;
                    t30 t30Var2 = new t30(f5cVarC, Math.min(Math.max(dIntBitsToFloat, d25 + d24), (306.0d - d25) - d24), ((double) (Float.intBitsToFloat((int) (jD2 & 4294967295L)) / f9)) - 11.0d);
                    if (i6 < list.size()) {
                        hr1Var = hr1Var5;
                        t30VarG2 = gr1.g(hr1Var, (String) list.get(i6), i6, dIntBitsToFloat, z, size2);
                    } else {
                        hr1Var = hr1Var5;
                        t30VarG2 = null;
                    }
                    arrayList4.add(new k47(jD2, t30Var2, t30VarG2));
                    f8 = f9;
                    i4 = i5;
                    koVarA2 = koVar;
                    list3 = list4;
                    dMin3 = d20;
                    c3 = c4;
                    hr1Var4 = hr1Var;
                    zH2 = z;
                    d18 = d22;
                    d3 = d19;
                    d4 = d24;
                    d17 = d21;
                }
                return a61Var2.b(new fr1(koVarA2, apbVar, arrayList4, f8, hr1Var4));
        }
    }
}
