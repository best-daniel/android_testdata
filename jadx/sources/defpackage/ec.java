package defpackage;

import android.graphics.Paint;
import android.net.Uri;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ec implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ec(lha lhaVar, y68 y68Var, y68 y68Var2, y68 y68Var3, y68 y68Var4) {
        this.a = 11;
        this.b = lhaVar;
        this.f = y68Var;
        this.c = y68Var2;
        this.d = y68Var3;
        this.e = y68Var4;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0562  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v96, types: [androidx.media3.exoplayer.ExoPlayer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7, types: [bb5] */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Throwable] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        g73 g73VarA;
        double d;
        final List list;
        Double d2;
        ArrayList arrayList;
        float fIntBitsToFloat;
        double dDoubleValue;
        int i = this.a;
        int i2 = 2;
        int i3 = 0;
        iic iicVar = iic.a;
        n47 n47VarT = null;
        int i4 = 1;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.f;
        Object obj5 = this.d;
        Object obj6 = this.b;
        switch (i) {
            case 0:
                yb ybVar = (yb) obj6;
                ybVar.a = ((dc) obj3).c((String) obj5, (qb) obj2, new gh3((y68) obj4, 1));
                return new fc(ybVar, 0);
            case 1:
                u17 u17Var = (u17) obj;
                o17 o17Var = ((rn) obj3).a;
                u17Var.h = (t3c) obj6;
                u17Var.i = (l56) obj5;
                u17Var.c = (fc4) obj2;
                u17Var.d = (Function1) obj4;
                u17Var.e = o17Var != null ? o17Var.D1 : null;
                u17Var.f = o17Var != null ? o17Var.E1 : null;
                u17Var.g = o17Var != null ? (usc) ijf.d(o17Var, h63.t) : null;
                return iicVar;
            case 2:
                String str = (String) obj;
                str.getClass();
                ((dt0) obj6).h((String) obj5, tn6.c(str), null);
                ((ma) obj3).j((List) obj2, (nr4) obj4);
                return iicVar;
            case 3:
                rd6 rd6Var = (rd6) obj3;
                nr4 nr4Var = (nr4) obj4;
                int iIntValue = ((Integer) obj).intValue();
                ((ol5) obj6).b("selection");
                rd6Var.a.h((String) ((bh1) obj5).d, tn6.b(Double.valueOf(iIntValue)), null);
                List list2 = (List) ((iz2) obj2).i.get("select");
                if (list2 != null) {
                    rd6Var.b.j(list2, nr4Var);
                }
                return iicVar;
            case 4:
                float f2 = 0.0f;
                ArrayList arrayList2 = (ArrayList) obj6;
                List list3 = (List) obj3;
                ls7 ls7Var = (ls7) obj5;
                z43 z43Var = (z43) obj2;
                ma5 ma5Var = (ma5) obj4;
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                int size = arrayList2.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj7 = arrayList2.get(i6);
                    int i7 = i6 + 1;
                    int i8 = i5 + 1;
                    if (i5 < 0) {
                        ?? r20 = n47VarT;
                        kv2.s();
                        throw r20;
                    }
                    p09 p09Var = (p09) obj7;
                    v9b v9bVar = (v9b) list3.get(i5);
                    if (i5 == i4) {
                        o09.u(o09Var, p09Var, qr7.n(v9bVar.a * ((double) ls7Var.c())), qr7.n(v9bVar.b * ((double) ls7Var.c())), new ey1(i2, z43Var, ma5Var), 4);
                        f = f2;
                    } else {
                        f = f2;
                        o09Var.j(f, qr7.n(v9bVar.a * ((double) ls7Var.c())), qr7.n(v9bVar.b * ((double) ls7Var.c())), p09Var);
                    }
                    f2 = f;
                    i6 = i7;
                    i5 = i8;
                    n47VarT = n47VarT;
                    i4 = 1;
                }
                return iicVar;
            case 5:
                nc6 nc6Var = (nc6) obj6;
                cl2 cl2Var = (cl2) obj3;
                dm2 dm2Var = (dm2) obj5;
                y68 y68Var = (y68) obj4;
                ((b94) obj).getClass();
                bb5 bb5Var = nc6Var.g0;
                nc6Var.u0.invoke(new tk2(cl2Var, nc6Var, dm2Var, (ykb) obj2, y68Var, bb5Var));
                if (bb5Var != null) {
                    bb5Var.invoke(cl2Var, new uk2(cl2Var, nc6Var, dm2Var, y68Var));
                }
                return new qs(i2, nc6Var, bb5Var, cl2Var);
            case 6:
                String str2 = (String) obj5;
                ?? r14 = (bb5) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((ma5) obj6).invoke();
                String str3 = (String) ((aj0) obj2).c;
                Iterable iterable = (Iterable) ((Function1) obj3).invoke(str3);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj8 : iterable) {
                    if (!rg6.d((String) obj8, str2)) {
                        arrayList3.add(obj8);
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList3);
                if (zBooleanValue) {
                    arrayList4.add(str2);
                }
                r14.invoke(str3, arrayList4);
                return iicVar;
            case 7:
                String str4 = (String) obj5;
                String str5 = (String) obj6;
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj4;
                g73 g73Var = (g73) obj;
                g73Var.getClass();
                jq1.Companion.getClass();
                g73 g73VarA2 = g73.a(g73Var, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, iq1.a(str4), null, null, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -32769, -1);
                if (!rg6.d(str4, "jaum") || str5 == null || str5.length() == 0) {
                    g73VarA = g73VarA2;
                } else {
                    if (str6 == null) {
                        str6 = "";
                    }
                    g73VarA = g73.a(g73VarA2, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, str5, null, str6, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -327681, -1);
                    if (str7 != null && str7.length() != 0) {
                        g73VarA2 = g73.a(g73VarA, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, str7, null, null, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -131073, -1);
                        g73VarA = g73VarA2;
                    }
                }
                return (!rg6.d(str4, "solid") || str8 == null || str8.length() == 0) ? g73VarA : g73.a(g73VarA, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str8, null, null, 0, null, null, 0.0d, 0.0d, 0.0d, null, false, null, null, 0, null, null, null, false, false, false, false, false, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -524289, -1);
            case 8:
                g9c g9cVar = (g9c) obj6;
                z8b z8bVar = (z8b) obj3;
                dze dzeVar = (dze) obj5;
                r28 r28Var = (r28) obj2;
                final ykb ykbVar = (ykb) obj4;
                a61 a61Var = (a61) obj;
                a61Var.getClass();
                LinkedHashMap linkedHashMap = g9cVar.a;
                c9c c9cVar = (c9c) linkedHashMap.get("surfaceFillSoft");
                final long jA = c9cVar != null ? lf5.a(c9cVar, qv2.b) : qv2.i;
                c9c c9cVar2 = (c9c) linkedHashMap.get("surfaceScreen");
                long jA2 = c9cVar2 != null ? lf5.a(c9cVar2, qv2.b) : qv2.e;
                float fC = (float) (z8bVar.a * ((double) a61Var.c()));
                float fC2 = (float) (z8bVar.b * ((double) a61Var.c()));
                long j = jA2;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (a61Var.a.f() >> 32)) - fC) - ((float) (z8bVar.c * ((double) a61Var.c()))))) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L)) - fC2) - ((float) (z8bVar.d * ((double) a61Var.c()))))) & 4294967295L);
                int i9 = (int) (jFloatToRawIntBits >> 32);
                if (Float.intBitsToFloat(i9) > 0.0f) {
                    int i10 = (int) (jFloatToRawIntBits & 4294967295L);
                    if (Float.intBitsToFloat(i10) > 0.0f) {
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC2)) & 4294967295L);
                        ArrayList arrayList5 = new ArrayList(1);
                        if (dzeVar.equals(v8b.a) || dzeVar.equals(u8b.a)) {
                            arrayList = arrayList5;
                        } else if (dzeVar instanceof w8b) {
                            Double d3 = ((w8b) dzeVar).a;
                            if (d3 != null) {
                                dDoubleValue = d3.doubleValue();
                            } else {
                                Double d4 = (Double) g9cVar.d.get("radiusTile");
                                dDoubleValue = d4 != null ? d4.doubleValue() : 0.0d;
                            }
                            double d5 = dDoubleValue;
                            arrayList = arrayList5;
                            pd6.t(jFloatToRawIntBits2, arrayList, new qn5(d5, d5, d5, d5).f(jFloatToRawIntBits, a61Var.c(), a61Var.a.getLayoutDirection()), 0.0f, jFloatToRawIntBits);
                        } else {
                            arrayList = arrayList5;
                            if (dzeVar.equals(r8b.a)) {
                                pd6.t(jFloatToRawIntBits2, arrayList, in5.b.f(jFloatToRawIntBits, a61Var.c(), a61Var.a.getLayoutDirection()), 0.0f, jFloatToRawIntBits);
                            } else if (dzeVar.equals(s8b.a)) {
                                float fMin = Math.min(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                                ko koVarA = oo.a();
                                ko.a(koVarA, lq3.h((((long) Float.floatToRawIntBits((Float.intBitsToFloat(i10) - fMin) / 2.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat(i9) - fMin) / 2.0f)) << 32), (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMin)) & 4294967295L)));
                                pd6.t(jFloatToRawIntBits2, arrayList, koVarA, 0.0f, jFloatToRawIntBits);
                            } else if (dzeVar.equals(t8b.a)) {
                                ko koVarA2 = oo.a();
                                ko.a(koVarA2, lq3.h(0L, jFloatToRawIntBits));
                                pd6.t(jFloatToRawIntBits2, arrayList, koVarA2, 0.0f, jFloatToRawIntBits);
                            } else {
                                if (!(dzeVar instanceof x8b)) {
                                    x21.d();
                                    return null;
                                }
                                x8b x8bVar = (x8b) dzeVar;
                                int iMax = Math.max(1, qr7.o(Float.intBitsToFloat(i10) / ((float) (Math.max(x8bVar.b, 1.0d) * ((double) a61Var.c())))));
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / iMax;
                                float fMin2 = Math.min((float) (x8bVar.a * 0.7d * ((double) a61Var.c())), fIntBitsToFloat2);
                                int i11 = 0;
                                while (i11 < iMax) {
                                    if (iMax == 1) {
                                        float fIntBitsToFloat3 = Float.intBitsToFloat(i9);
                                        Double d6 = x8bVar.c;
                                        fIntBitsToFloat = Math.min(fIntBitsToFloat3, d6 != null ? (float) (d6.doubleValue() * ((double) a61Var.c())) : Float.intBitsToFloat(i9));
                                    } else {
                                        fIntBitsToFloat = i11 == iMax + (-1) ? (float) (((double) Float.intBitsToFloat(i9)) * 0.6d) : Float.intBitsToFloat(i9);
                                    }
                                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(Math.max(fIntBitsToFloat, fMin2))) << 32) | (((long) Float.floatToRawIntBits(fMin2)) & 4294967295L);
                                    pd6.t(jFloatToRawIntBits2, arrayList, in5.b.f(jFloatToRawIntBits3, a61Var.c(), a61Var.a.getLayoutDirection()), ((fIntBitsToFloat2 - fMin2) / 2.0f) + (i11 * fIntBitsToFloat2), jFloatToRawIntBits3);
                                    i11++;
                                }
                            }
                        }
                        d = 0.6d;
                        list = arrayList;
                    } else {
                        d = 0.6d;
                        list = bn4.a;
                    }
                } else {
                    d = 0.6d;
                    list = bn4.a;
                }
                final float fDoubleValue = (float) (((r28Var == null || (d2 = (Double) r28Var.c.get("highlight_width")) == null) ? 96.0d : d2.doubleValue()) * ((double) a61Var.c()));
                if (r28Var != null) {
                    Double d7 = (Double) r28Var.c.get("highlight_opacity");
                    double dDoubleValue2 = d7 != null ? d7.doubleValue() : d;
                    long j2 = qv2.i;
                    n47VarT = ike.t(kv2.n(new qv2(j2), new qv2(qv2.c(qv2.d(j) * ((float) dDoubleValue2), j)), new qv2(j2)), fDoubleValue);
                }
                final n47 n47Var = n47VarT;
                return a61Var.d(new Function1() { // from class: ld6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj9) throws Throwable {
                        long j3;
                        b20 b20Var;
                        nw6 nw6Var;
                        si1 si1Var;
                        f11 f11Var;
                        ld6 ld6Var = this;
                        long j4 = jA;
                        float f3 = fDoubleValue;
                        nw6 nw6Var2 = (nw6) obj9;
                        nw6Var2.getClass();
                        si1 si1Var2 = nw6Var2.a;
                        ykb ykbVar2 = ykbVar;
                        double dDoubleValue3 = ykbVar2 != null ? ((Number) ykbVar2.getValue()).doubleValue() : -1.0d;
                        List list4 = list;
                        int size2 = list4.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            y8b y8bVar = (y8b) list4.get(i12);
                            ko koVar = y8bVar.a;
                            b20 b20Var2 = si1Var2.b;
                            long jL = b20Var2.L();
                            b20Var2.B().i();
                            nw6 nw6Var3 = nw6Var2;
                            try {
                                long j5 = j4;
                                ((h9d) b20Var2.a).m(koVar, 1);
                                j4 = j5;
                                try {
                                    pc4.N0(nw6Var3, y8bVar.a, j4, 0.0f, null, 60);
                                    if (dDoubleValue3 < 0.0d || (f11Var = n47Var) == null) {
                                        si1 si1Var3 = si1Var2;
                                        nw6Var = nw6Var3;
                                        si1Var = si1Var3;
                                    } else {
                                        float f4 = ((y8bVar.d + f3) * ((float) dDoubleValue3)) + (y8bVar.b - f3);
                                        ((h9d) si1Var2.b.a).z(f4, 0.0f);
                                        try {
                                            si1 si1Var4 = si1Var2;
                                            nw6Var = nw6Var3;
                                            si1Var = si1Var4;
                                            try {
                                                pc4.F0(nw6Var, f11Var, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(y8bVar.c)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(y8bVar.e)) & 4294967295L), 0.0f, null, 0, 120);
                                                ((h9d) si1Var.b.a).z(-f4, -0.0f);
                                            } catch (Throwable th) {
                                                th = th;
                                                ((h9d) si1Var.b.a).z(-f4, -0.0f);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            si1Var = si1Var2;
                                        }
                                    }
                                    b20Var2.B().o();
                                    b20Var2.a0(jL);
                                    i12++;
                                    nw6 nw6Var4 = nw6Var;
                                    si1Var2 = si1Var;
                                    nw6Var2 = nw6Var4;
                                    size2 = size2;
                                    dDoubleValue3 = dDoubleValue3;
                                    list4 = list4;
                                    ld6Var = this;
                                } catch (Throwable th3) {
                                    th = th3;
                                    b20Var = b20Var2;
                                    j3 = jL;
                                    ch0.u(b20Var, j3);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                j3 = jL;
                                b20Var = b20Var2;
                            }
                        }
                        return iic.a;
                    }
                });
            case 9:
                h38 h38Var = (h38) obj6;
                oo9 oo9Var = (oo9) obj3;
                lo9 lo9Var = (lo9) obj5;
                yja yjaVar = (yja) obj2;
                jo9 jo9Var = (jo9) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                d38 d38VarG = h38.g(h38Var.g);
                if (d38VarG != null) {
                    hs3 hs3Var = h38Var.e;
                    long j3 = d38VarG.b;
                    long j4 = d38VarG.a;
                    ((woc) hs3Var.b).a(Float.intBitsToFloat((int) (j4 >> 32)), j3);
                    ((woc) hs3Var.c).a(Float.intBitsToFloat((int) (j4 & 4294967295L)), j3);
                    d38 d38VarA = ((d38) oo9Var.a).a(d38VarG);
                    oo9Var.a = d38VarA;
                    float fI = yjaVar.i(yjaVar.e(d38VarA.a));
                    lo9Var.a = fI;
                    jo9Var.a = !kjf.c(fI - fFloatValue);
                }
                return Boolean.valueOf(d38VarG != null);
            case 10:
                lha lhaVar = (lha) obj6;
                ((b94) obj).getClass();
                lhaVar.q = new ik8((v45) obj3, (mgb) obj5, 1);
                lhaVar.r = new pl5((ol5) obj2, 2);
                return new ip(21, lhaVar, (w10) obj4);
            case 11:
                lha lhaVar2 = (lha) obj6;
                y68 y68Var2 = (y68) obj3;
                y68 y68Var3 = (y68) obj5;
                y68 y68Var4 = (y68) obj2;
                Set set = i1a.a;
                if (!((Boolean) ((y68) obj4).getValue()).booleanValue()) {
                    y68Var2.setValue(null);
                    y68Var3.setValue(null);
                }
                y68Var4.setValue(Boolean.FALSE);
                lhaVar2.h0();
                return iicVar;
            case 12:
                p09[] p09VarArr = (p09[]) obj6;
                fs0 fs0Var = (fs0) obj3;
                mo9 mo9Var = (mo9) obj5;
                mo9 mo9Var2 = (mo9) obj2;
                ls7 ls7Var2 = (ls7) obj4;
                o09 o09Var2 = (o09) obj;
                o09Var2.getClass();
                int length = p09VarArr.length;
                while (i3 < length) {
                    p09 p09Var2 = p09VarArr[i3];
                    if (p09Var2 != null) {
                        fs0Var = fs0Var;
                        long jA3 = fs0Var.a((((long) p09Var2.U()) & 4294967295L) | (((long) p09Var2.Y()) << 32), (((long) mo9Var2.a) & 4294967295L) | (((long) mo9Var.a) << 32), ls7Var2.getLayoutDirection());
                        ppb.g(o09Var2, p09Var2, (int) (jA3 >> 32), (int) (jA3 & 4294967295L));
                    }
                    i3++;
                    p09VarArr = p09VarArr;
                }
                return iicVar;
            case 13:
                qh8 qh8Var = (qh8) obj3;
                t3c t3cVar = (t3c) obj5;
                t17 t17Var = (t17) obj2;
                f11 f11Var = (f11) obj4;
                nw6 nw6Var = (nw6) obj;
                nw6Var.a();
                si1 si1Var = nw6Var.a;
                float fK = ((dl3) obj6).c.k();
                if (fK != 0.0f) {
                    long j5 = t3cVar.b;
                    int i12 = p5c.c;
                    int iOriginalToTransformed = qh8Var.originalToTransformed((int) (j5 >> 32));
                    g5c g5cVarD = t17Var.d();
                    fn9 fn9VarC = g5cVarD != null ? g5cVarD.a.c(iOriginalToTransformed) : new fn9(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(nw6Var.k0(2.0f));
                    if (fFloor < 1.0f) {
                        fFloor = 1.0f;
                    }
                    float f3 = fFloor / 2.0f;
                    float f4 = fn9VarC.a + f3;
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (si1Var.f() >> 32)) - f3;
                    if (f4 > fIntBitsToFloat4) {
                        f4 = fIntBitsToFloat4;
                    }
                    if (f4 >= f3) {
                        f3 = f4;
                    }
                    float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f3)) + 0.5f : (float) Math.rint(f3);
                    long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(fn9VarC.b)) & 4294967295L);
                    long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(fn9VarC.d)) & 4294967295L);
                    qi1 qi1Var = si1Var.a.c;
                    rbc rbcVarA = si1Var.d;
                    if (rbcVarA == null) {
                        rbcVarA = gfc.a();
                        rbcVarA.R(1);
                        si1Var.d = rbcVarA;
                    }
                    Paint paint = (Paint) rbcVarA.c;
                    if (f11Var != null) {
                        f11Var.a(fK, si1Var.f(), rbcVarA);
                    } else if (paint.getAlpha() / 255.0f != fK) {
                        rbcVarA.H(fK);
                    }
                    if (!rg6.d((wu0) rbcVarA.e, null)) {
                        rbcVarA.K(null);
                    }
                    if (rbcVarA.b != 3) {
                        rbcVarA.I(3);
                    }
                    if (paint.getStrokeWidth() != fFloor) {
                        rbcVarA.Q(fFloor);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        paint.setStrokeMiter(4.0f);
                    }
                    if (rbcVarA.s() != 0) {
                        rbcVarA.O(0);
                    }
                    if (rbcVarA.t() != 0) {
                        rbcVarA.P(0);
                    }
                    if (!rg6.d((lo) rbcVarA.f, null)) {
                        rbcVarA.M(null);
                    }
                    if (!paint.isFilterBitmap()) {
                        rbcVarA.L(1);
                    }
                    qi1Var.r(jFloatToRawIntBits4, jFloatToRawIntBits5, rbcVarA);
                }
                return iicVar;
            default:
                ?? r0 = (ExoPlayer) obj6;
                ((b94) obj).getClass();
                uqc uqcVar = new uqc((y68) obj4, (y68) obj3, (y68) obj2);
                cu4 cu4Var = (cu4) r0;
                cu4Var.A1.a(uqcVar);
                cu4Var.m1(0.0f);
                cu4Var.i1(2);
                int i13 = xt7.g;
                pt7 pt7Var = new pt7();
                f45 f45Var = b66.b;
                up9 up9Var = up9.e;
                List list4 = Collections.EMPTY_LIST;
                f45 f45Var2 = b66.b;
                up9 up9Var2 = up9.e;
                st7 st7Var = new st7();
                vt7 vt7Var = vt7.a;
                Uri uri = Uri.parse((String) obj5);
                ((aq0) r0).Z(b66.u(new xt7("", new rt7(pt7Var), uri != null ? new ut7(uri, null, null, list4, up9Var2, -9223372036854775807L) : null, new tt7(st7Var), au7.C, vt7Var)));
                cu4Var.Z0();
                return new mdc(i4, r0, uqcVar);
        }
    }

    public /* synthetic */ ec(ma5 ma5Var, Function1 function1, aj0 aj0Var, String str, bb5 bb5Var) {
        this.a = 6;
        this.b = ma5Var;
        this.c = function1;
        this.e = aj0Var;
        this.d = str;
        this.f = bb5Var;
    }

    public /* synthetic */ ec(dt0 dt0Var, String str, ma maVar, List list, nr4 nr4Var) {
        this.a = 2;
        this.b = dt0Var;
        this.d = str;
        this.c = maVar;
        this.e = list;
        this.f = nr4Var;
    }

    public /* synthetic */ ec(ExoPlayer exoPlayer, String str, y68 y68Var, y68 y68Var2, y68 y68Var3) {
        this.a = 14;
        this.b = exoPlayer;
        this.d = str;
        this.f = y68Var;
        this.c = y68Var2;
        this.e = y68Var3;
    }

    public /* synthetic */ ec(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ec(String str, String str2, String str3, String str4, String str5) {
        this.a = 7;
        this.d = str;
        this.b = str2;
        this.c = str3;
        this.e = str4;
        this.f = str5;
    }
}
