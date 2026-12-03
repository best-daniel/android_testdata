package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dz implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dz(he3 he3Var, njc njcVar, dm6 dm6Var, xja xjaVar) {
        this.a = 23;
        this.b = he3Var;
        this.c = dm6Var;
        this.d = xjaVar;
    }

    private final Object a(Object obj) {
        q1c q1cVar = (q1c) this.b;
        Context context = (Context) this.c;
        c2c c2cVar = (c2c) this.d;
        ze3 ze3Var = (ze3) obj;
        List list = q1cVar.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            p1c p1cVar = (p1c) list.get(i2);
            if (p1cVar instanceof x1c) {
                x1c x1cVar = (x1c) p1cVar;
                ze3.b(ze3Var, new eo(x1cVar, 22), x1cVar.c != 0 ? new z23(new bw3(x1cVar, i), true, -1930700965) : null, new y53(8, x1cVar, c2cVar), 6);
            } else if (p1cVar instanceof d2c) {
                d2c d2cVar = (d2c) p1cVar;
                if (context != null) {
                    int i3 = d2cVar.c;
                    TextClassification textClassification = d2cVar.b;
                    int i4 = 19;
                    if (i3 < 0) {
                        cs5 cs5Var = new cs5(textClassification, 25);
                        Drawable icon = textClassification.getIcon();
                        ze3.b(ze3Var, cs5Var, icon != null ? new z23(new bw3(icon, 4), true, -1123224187) : null, new wr9(i4, context, textClassification), 6);
                    } else {
                        RemoteAction remoteAction = textClassification.getActions().get(i3);
                        ze3.b(ze3Var, new cs5(remoteAction, 26), ((i3 == 0) || remoteAction.shouldShowIcon()) ? new z23(new bw3(remoteAction, 5), true, -1261173016) : null, new eda(remoteAction, i4), 6);
                    }
                }
            } else if (p1cVar instanceof b2c) {
                ze3Var.a.add(yue.b);
            }
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:255:0x06de  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object ev9Var;
        String strO;
        String str;
        qi1 qi1Var;
        boolean z;
        int i = this.a;
        int i2 = 2;
        int i3 = 3;
        iic iicVar = iic.a;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                yc0 yc0Var = (yc0) obj4;
                ea0 ea0Var = (ea0) obj3;
                w10 w10Var = (w10) obj2;
                List<String> list = (List) obj;
                list.getClass();
                for (String str2 : list) {
                    yc0Var.e.remove(str2);
                    yc0Var.f.remove(str2);
                    yc0Var.h.e(str2);
                    yc0Var.d(str2);
                }
                xh3 xh3Var = yc0Var.d;
                fv3 fv3Var = q84.a;
                CancellationException cancellationException = null;
                wye.e(xh3Var, ut3.c, null, new m6(list, yc0Var, false ? 1 : 0, 15), 2);
                for (String str3 : list) {
                    wx3 wx3Var = (wx3) ea0Var.f.remove(str3);
                    if (wx3Var != null) {
                        wx3Var.cancel(cancellationException);
                    }
                    ea0Var.d.remove(str3);
                    ea0Var.e.remove(str3);
                    cancellationException = null;
                }
                ea0Var.a();
                xh3 xh3Var2 = ea0Var.c;
                fv3 fv3Var2 = q84.a;
                wye.e(xh3Var2, ut3.c, null, new m6(list, ea0Var, null, 14), 2);
                for (String str4 : list) {
                    dc2 dc2Var = w10Var.D0;
                    dc2Var.getClass();
                    str4.getClass();
                    dc2Var.e.remove(str4);
                }
                return iicVar;
            case 1:
                String str5 = (String) obj3;
                v1b v1bVar = (v1b) obj;
                v1bVar.getClass();
                o90 o90Var = (o90) ((Function1) obj4).invoke(v1bVar);
                boolean zD = rg6.d((String) obj2, "issue_attachments");
                Iterable<ab0> iterable = (Iterable) o90Var.d.a.getValue();
                ArrayList arrayList = new ArrayList(kv2.d(iterable, 10));
                for (ab0 ab0Var : iterable) {
                    go7 go7Var = new go7();
                    go7Var.put("id", tn6.c(ab0Var.a.toString()));
                    go7Var.put("preview_path", tn6.c(ab0Var.d != null ? str5 + ab0Var.a : ""));
                    String strName = ab0Var.e.name();
                    Locale locale = Locale.ROOT;
                    String lowerCase = strName.toLowerCase(locale);
                    lowerCase.getClass();
                    go7Var.put("status", tn6.c(lowerCase));
                    if (zD) {
                        String lowerCase2 = ab0Var.b.name().toLowerCase(locale);
                        lowerCase2.getClass();
                        go7Var.put("kind", tn6.c(lowerCase2));
                    }
                    arrayList.add(new c(go7Var.b()));
                }
                return new a(arrayList);
            case 2:
                obj.getClass();
                gh3 gh3Var = new gh3((q66) obj4, 5);
                ny7 ny7Var = new ny7();
                ny7Var.a = a4f.a(0, null, null, 7);
                ny7Var.b = gh3Var;
                ny7Var.c = (ms2) obj3;
                ny7Var.d = (Function3) obj2;
                return ny7Var;
            case 3:
                Function1 function1 = (Function1) obj4;
                y68 y68Var = (y68) obj2;
                t3c t3cVar = (t3c) obj;
                ((y68) obj3).setValue(t3cVar);
                boolean zD2 = rg6.d((String) y68Var.getValue(), t3cVar.a.b);
                su suVar = t3cVar.a;
                y68Var.setValue(suVar.b);
                if (!zD2) {
                    function1.invoke(suVar.b);
                }
                return iicVar;
            case 4:
                m8 m8Var = new m8(12, (xh3) obj3, (x9c) obj2);
                fq6[] fq6VarArr = cua.a;
                ((eua) obj).a(pta.c, new v4((String) obj4, m8Var));
                return iicVar;
            case 5:
                a37 a37Var = (a37) obj4;
                ((b94) obj).getClass();
                jo9 jo9Var = new jo9();
                yz0 yz0Var = new yz0((e11) obj3, jo9Var, (m01) obj2, 0);
                a37Var.getLifecycle().a(yz0Var);
                jo9Var.a = true;
                return new ip(i3, a37Var, yz0Var);
            case 6:
                yk1 yk1Var = (yk1) obj3;
                String str6 = (String) obj2;
                fha fhaVar = (fha) obj;
                fhaVar.getClass();
                String str7 = fhaVar.a;
                return Boolean.valueOf((((ArrayList) obj4).contains(str7) || yk1Var.b.contains(str7)) && !rg6.d(str7, str6));
            case 7:
                jo9 jo9Var2 = (jo9) obj4;
                qm1 qm1Var = (qm1) obj3;
                Function1 function2 = (Function1) obj2;
                Float f = (Float) obj;
                float fFloatValue = f.floatValue();
                if (!jo9Var2.a && fFloatValue != 0.0f) {
                    jo9Var2.a = true;
                    nm1 nm1Var = qm1Var.b;
                    float fH = nm1Var.h();
                    if (fH > 0.0f) {
                        nm1Var.a(qr7.o((nm1Var.e() + fFloatValue) / fH));
                    }
                }
                function2.invoke(f);
                return iicVar;
            case 8:
                br1 br1Var = (br1) obj2;
                a61 a61Var = (a61) obj;
                a61Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (a61Var.a.f() >> 32)) / 306.0f;
                final hr1 hr1Var = new hr1((l5c) obj4, (p24) obj3, fIntBitsToFloat);
                Iterable iterable2 = br1Var.h;
                if (iterable2 == null) {
                    iterable2 = bn4.a;
                }
                ArrayList arrayList2 = new ArrayList(kv2.d(iterable2, 10));
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Double.valueOf(((saa) it.next()).b));
                }
                ArrayList arrayList3 = new ArrayList(kv2.d(iterable2, 10));
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(Double.valueOf(((saa) it2.next()).c));
                }
                Double dB0 = jv2.b0(arrayList2);
                double dDoubleValue = dB0 != null ? dB0.doubleValue() : 0.0d;
                Double dZ = jv2.Z(arrayList2);
                double dDoubleValue2 = dZ != null ? dZ.doubleValue() : 0.0d;
                Double dB1 = jv2.b0(arrayList3);
                double dDoubleValue3 = dB1 != null ? dB1.doubleValue() : 0.0d;
                Double dZ2 = jv2.Z(arrayList3);
                double dDoubleValue4 = dZ2 != null ? dZ2.doubleValue() : 0.0d;
                double d = dDoubleValue2 - dDoubleValue;
                double d2 = d == 0.0d ? 1.0d : d;
                double d3 = dDoubleValue4 - dDoubleValue3;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                ko koVarA = oo.a();
                double d4 = fIntBitsToFloat;
                float f2 = (float) (34.0d * d4);
                koVarA.j(f2, (float) (16.0d * d4));
                float f3 = (float) (272.0d * d4);
                koVarA.i(f2, f3);
                Iterable<saa> iterable3 = iterable2;
                koVarA.i((float) (294.0d * d4), f3);
                double d5 = d3;
                float f4 = (float) (22.0d * d4);
                koVarA.j((float) (30.0d * d4), f4);
                koVarA.i(f2, (float) (14.0d * d4));
                koVarA.i((float) (38.0d * d4), f4);
                float f5 = (float) (288.0d * d4);
                koVarA.j(f5, (float) (268.0d * d4));
                koVarA.i((float) (296.0d * d4), f3);
                koVarA.i(f5, (float) (276.0d * d4));
                y68 y68Var2 = azc.a;
                long jB = azc.b(qv2.c(0.25f, qv2.b), qv2.c(0.38f, qv2.e));
                final apb apbVar = new apb(fIntBitsToFloat * 1.5f, 0.0f, 0, 0, null, 30);
                final ArrayList arrayList4 = new ArrayList(kv2.d(iterable3, 10));
                for (saa saaVar : iterable3) {
                    double d6 = (((saaVar.b - dDoubleValue) / d2) * 232.0d) + 46.0d;
                    float f6 = fIntBitsToFloat;
                    long j = jB;
                    double d7 = 260.0d - (((saaVar.c - dDoubleValue3) / d5) * 226.0d);
                    String str8 = saaVar.a;
                    kp9 kp9Var = yv0.a;
                    y68 y68Var3 = azc.a;
                    double d8 = dDoubleValue;
                    double d9 = d4;
                    ko koVar = koVarA;
                    f5c f5cVarB = hr1Var.b(str8, 10.0d, 500.0d, azc.b(tcf.d(4280427042L), tcf.d(4294243831L)));
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((float) (d7 * d9))) & 4294967295L) | (((long) Float.floatToRawIntBits((float) (d6 * d9))) << 32);
                    double d10 = hr1Var.d(f5cVarB) / 2.0d;
                    arrayList4.add(new paa(jFloatToRawIntBits, new t30(f5cVarB, Math.min(Math.max(d6, d10 + 1.0d), (306.0d - d10) - 1.0d), d7 + 15.0d)));
                    koVarA = koVar;
                    fIntBitsToFloat = f6;
                    jB = j;
                    d4 = d9;
                    dDoubleValue = d8;
                }
                final float f7 = fIntBitsToFloat;
                final long j2 = jB;
                final ko koVar2 = koVarA;
                double d11 = d4;
                y68 y68Var4 = azc.a;
                long jB2 = azc.b(tcf.d(4286019447L), tcf.d(4290165444L));
                String str9 = br1Var.i;
                final t30 t30Var = str9 != null ? new t30(hr1.c(hr1Var, str9, 9.0d, jB2, 4), 170.0d, 295.0d) : null;
                String str10 = br1Var.j;
                t30 t30Var2 = str10 != null ? new t30(hr1.c(hr1Var, str10, 9.0d, jB2, 4), 12.0d, 136.0d) : null;
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((float) (136.0d * d11))) & 4294967295L) | (((long) Float.floatToRawIntBits((float) (12.0d * d11))) << 32);
                final t30 t30Var3 = t30Var2;
                return a61Var.b(new Function1() { // from class: cr1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        hr1 hr1Var2;
                        long j3 = jFloatToRawIntBits2;
                        pc4 pc4Var = (pc4) obj5;
                        pc4Var.getClass();
                        pc4 pc4Var2 = pc4Var;
                        pc4.N0(pc4Var2, koVar2, j2, 0.0f, apbVar, 52);
                        ArrayList arrayList5 = arrayList4;
                        int size = arrayList5.size();
                        int i4 = 0;
                        while (true) {
                            hr1Var2 = hr1Var;
                            if (i4 >= size) {
                                break;
                            }
                            int i5 = i4 + 1;
                            paa paaVar = (paa) arrayList5.get(i4);
                            pc4.a0(pc4Var2, yv0.z(), f7 * 5.5f, paaVar.a, 0.0f, null, 120);
                            t30 t30Var4 = paaVar.b;
                            f5c f5cVar = (f5c) t30Var4.c;
                            double d12 = t30Var4.a;
                            double d13 = t30Var4.b;
                            pc4 pc4Var3 = pc4Var2;
                            hr1Var2.a(pc4Var3, f5cVar, d12, d13);
                            arrayList5 = arrayList5;
                            pc4Var2 = pc4Var3;
                            i4 = i5;
                        }
                        hr1 hr1Var3 = hr1Var2;
                        t30 t30Var5 = t30Var;
                        if (t30Var5 != null) {
                            pc4 pc4Var4 = pc4Var2;
                            hr1Var3.a(pc4Var4, (f5c) t30Var5.c, t30Var5.a, t30Var5.b);
                            hr1Var3 = hr1Var3;
                            pc4Var2 = pc4Var4;
                        }
                        t30 t30Var6 = t30Var3;
                        if (t30Var6 != null) {
                            b20 b20VarP0 = pc4Var2.p0();
                            long jL = b20VarP0.L();
                            b20VarP0.B().i();
                            try {
                                ((h9d) b20VarP0.a).w(-90.0f, j3);
                                hr1Var3.a(pc4Var2, (f5c) t30Var6.c, t30Var6.a, t30Var6.b);
                            } finally {
                                ch0.u(b20VarP0, jL);
                            }
                        }
                        return iic.a;
                    }
                });
            case 9:
                id0 id0Var = (id0) obj3;
                ma5 ma5Var = (ma5) obj2;
                o52 o52Var = (o52) obj;
                o52Var.getClass();
                if (((Boolean) ((ma5) obj4).invoke()).booleanValue()) {
                    return null;
                }
                wx3 wx3Var2 = (wx3) ((Function1) id0Var.e).invoke(o52Var);
                if (wx3Var2 == null && o52Var.e == null) {
                    return wx3Var2;
                }
                ma5Var.invoke();
                return wx3Var2;
            case 10:
                h53 h53Var = (h53) obj4;
                Function1 function3 = (Function1) obj3;
                String str11 = (String) obj2;
                String str12 = (String) obj;
                str12.getClass();
                h53Var.getClass();
                Function1 function4 = h53Var.a;
                if (function4 == null) {
                    function3.invoke(str11 + str12);
                } else {
                    function4.invoke(str12);
                }
                return iicVar;
            case 11:
                ma5 ma5Var2 = (ma5) obj4;
                Function1 function5 = (Function1) obj3;
                vq vqVar = (vq) obj2;
                String str13 = (String) obj;
                str13.getClass();
                kp9 kp9Var2 = ks1.f;
                ks1 ks1VarE = l5f.e(str13);
                if (ks1VarE != null) {
                    ma5Var2.invoke();
                    function5.invoke(ks1VarE);
                } else {
                    vqVar.a(str13);
                }
                return iicVar;
            case 12:
                Integer num = (Integer) obj4;
                wx3 wx3Var3 = (wx3) obj3;
                y68 y68Var5 = (y68) obj2;
                if (((Throwable) obj) == null) {
                    try {
                        Boolean bool = (Boolean) wx3Var3.getCompleted();
                        bool.getClass();
                        ev9Var = bool;
                    } catch (Throwable th) {
                        ev9Var = new ev9(th);
                    }
                    Boolean bool2 = Boolean.FALSE;
                    boolean z2 = ev9Var instanceof ev9;
                    Object obj5 = ev9Var;
                    if (z2) {
                        obj5 = bool2;
                    }
                    if (!((Boolean) obj5).booleanValue()) {
                        y68Var5.setValue(q2b.d((Set) y68Var5.getValue(), num));
                    }
                    break;
                } else {
                    y68Var5.setValue(q2b.d((Set) y68Var5.getValue(), num));
                }
                return iicVar;
            case 13:
                tb2 tb2Var = (tb2) obj4;
                String str14 = (String) obj3;
                i22 i22Var = (i22) obj2;
                ybc ybcVar = (ybc) obj;
                ybcVar.getClass();
                tb2Var.getClass();
                tb2.n(ybcVar, str14);
                List list2 = i22Var.b;
                int i4 = i22Var.e;
                tb2.b(ybcVar, str14, new kp2(list2, i22Var.c, i22Var.d), fq2.b);
                Integer num2 = i22Var.j;
                int iIntValue = num2 != null ? num2.intValue() : 0;
                ybcVar.a("rooms", str14, "UPDATE rooms SET cursor_seq = max(cursor_seq, ?),\n    backfill_seq = coalesce(backfill_seq, cursor_seq + 1),\n    read_seq = max(read_seq, ?),\n    read_acked_seq = max(read_acked_seq, ?),\n    log_epoch = coalesce(log_epoch, ?)\nWHERE room_id = ?\n    AND (cursor_seq < ? OR read_seq < ? OR read_acked_seq < ?\n        OR (log_epoch IS NULL AND ? IS NOT NULL)\n        OR backfill_seq IS NULL)", Integer.valueOf(i4), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), i22Var.h, str14, Integer.valueOf(i4), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue), i22Var.h);
                tb2Var.y(ybcVar, str14);
                return iicVar;
            case 14:
                ((y68) obj2).setValue(((kd2) obj4).b((kd2) obj3, ((Number) ((yr) obj).e()).floatValue()));
                return iicVar;
            case 15:
                p00 p00Var = (p00) obj3;
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                o09Var.j(0.0f, qr7.n(p00Var.a * ((double) o09Var.c())), qr7.n(((((Number) ((ma5) obj2).invoke()).doubleValue() * p00Var.e) + p00Var.b) * ((double) o09Var.c())), (p09) obj4);
                return iicVar;
            case 16:
                nc6 nc6Var = (nc6) obj4;
                h02 h02Var = (h02) obj3;
                y68 y68Var6 = (y68) obj2;
                String str15 = (String) obj;
                str15.getClass();
                if (!((Boolean) y68Var6.getValue()).booleanValue()) {
                    y68Var6.setValue(Boolean.TRUE);
                    String str16 = h02Var.a;
                    int i5 = h02Var.b;
                    String str17 = h02Var.c;
                    str16.getClass();
                    nc6Var.r.invoke(str16, Integer.valueOf(i5), rg6.d(str17, str15) ? "" : str15);
                }
                return iicVar;
            case 17:
                nc6 nc6Var2 = (nc6) obj4;
                cl2 cl2Var = (cl2) obj3;
                y68 y68Var7 = (y68) obj2;
                ((b94) obj).getClass();
                zk2.x(nc6Var2, cl2Var, y68Var7);
                return new qs(1, nc6Var2, cl2Var, y68Var7);
            case 18:
                p24 p24Var = (p24) obj4;
                y68 y68Var8 = (y68) obj3;
                y68 y68Var9 = (y68) obj2;
                uv6 uv6Var = (uv6) obj;
                uv6Var.getClass();
                fn9 fn9VarB = j3f.b(uv6Var, true);
                float f8 = fn9VarB.b;
                double dC = f8 / p24Var.c();
                double dC2 = (fn9VarB.d - f8) / p24Var.c();
                if (((Number) y68Var8.getValue()).doubleValue() != dC) {
                    y68Var8.setValue(Double.valueOf(dC));
                }
                if (((Number) y68Var9.getValue()).doubleValue() != dC2) {
                    y68Var9.setValue(Double.valueOf(dC2));
                }
                return iicVar;
            case 19:
                dm2 dm2Var = (dm2) obj4;
                hn2 hn2Var = (hn2) obj3;
                mh2 mh2Var = (mh2) obj2;
                List list3 = (List) obj;
                list3.getClass();
                if (dm2Var.a.c.I() == hn2Var && (strO = s9f.o(mh2Var, list3)) != null) {
                    cl2 cl2Var2 = dm2Var.b;
                    o32 o32VarF = cl2Var2.f();
                    cl2Var2.r(new o32(strO, (o32VarF != null ? o32VarF.b : 0) + 1));
                }
                return iicVar;
            case 20:
                dm2 dm2Var2 = (dm2) obj4;
                tm2 tm2Var = (tm2) obj3;
                y28 y28Var = (y28) obj2;
                fn9 fn9Var = (fn9) obj;
                fn9Var.getClass();
                cl2 cl2Var3 = dm2Var2.b;
                x23 x23Var = cl2Var3.e;
                if (x23Var.u() == null) {
                    cl2Var3.k();
                    cl2Var3.w(null);
                    r28 r28Var = (r28) y28Var.a.get("chat-bubble-lift");
                    if (r28Var != null && (str = r28Var.d) != null) {
                        dm2Var2.f.b(str);
                    }
                    String str18 = tm2Var.a;
                    str18.getClass();
                    ekb ekbVar = (ekb) x23Var.g;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    x23Var.g = null;
                    ((tbb) ((y68) x23Var.d)).setValue(fn9Var);
                    ((tbb) ((y68) x23Var.e)).setValue(rg2.a);
                    wye.e((xh3) x23Var.a, null, null, new sg2(x23Var, null, i2), 3);
                    ((tbb) ((y68) x23Var.c)).setValue(str18);
                }
                return iicVar;
            case 21:
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.g(euaVar, 0);
                cua.c((String) obj4, euaVar);
                euaVar.a(pta.b, new v4((String) obj3, new ts1(18, (ma5) obj2)));
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                cw9 cw9Var = (cw9) obj4;
                Function1 function6 = (Function1) obj3;
                y68 y68Var10 = (y68) obj2;
                h55 h55Var = (h55) obj;
                h55Var.getClass();
                if (!h55Var.b()) {
                    cw9Var.getClass();
                    cw9Var.a = bw9.a;
                }
                if (((Boolean) y68Var10.getValue()).booleanValue() != h55Var.b()) {
                    y68Var10.setValue(Boolean.valueOf(h55Var.b()));
                    function6.invoke(Boolean.valueOf(h55Var.b()));
                }
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                he3 he3Var = (he3) obj4;
                dm6 dm6Var = (dm6) obj3;
                xja xjaVar = (xja) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                float f9 = he3Var.E1 ? 1.0f : -1.0f;
                yja yjaVar = he3Var.D1;
                long jE = yjaVar.e(yjaVar.h(f9 * fFloatValue2));
                yja yjaVar2 = xjaVar.a;
                float fG = yjaVar.g(yjaVar.e(yjaVar2.c(yjaVar2.k, jE, 1))) * f9;
                if (Math.abs(fG) < Math.abs(fFloatValue2)) {
                    dm6Var.cancel(mqf.a("Scroll animation cancelled because scroll was not consumed (" + fG + " < " + fFloatValue2 + ')', null));
                }
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                t17 t17Var = (t17) obj4;
                t3c t3cVar2 = (t3c) obj3;
                qh8 qh8Var = (qh8) obj2;
                pc4 pc4Var = (pc4) obj;
                g5c g5cVarD = t17Var.d();
                if (g5cVarD != null) {
                    qi1 qi1VarB = pc4Var.p0().B();
                    long j3 = ((p5c) ((tbb) t17Var.A).getValue()).a;
                    long j4 = ((p5c) ((tbb) t17Var.B).getValue()).a;
                    f5c f5cVar = g5cVarD.a;
                    m48 m48Var = f5cVar.b;
                    e5c e5cVar = f5cVar.a;
                    rbc rbcVar = t17Var.y;
                    long j5 = t17Var.z;
                    if (!p5c.c(j3)) {
                        rbcVar.J(j5);
                        int iOriginalToTransformed = qh8Var.originalToTransformed(p5c.f(j3));
                        int iOriginalToTransformed2 = qh8Var.originalToTransformed(p5c.e(j3));
                        if (iOriginalToTransformed != iOriginalToTransformed2) {
                            qi1VarB.a(f5cVar.j(iOriginalToTransformed, iOriginalToTransformed2), rbcVar);
                        }
                    } else if (!p5c.c(j4)) {
                        long jB3 = e5cVar.b.b();
                        qv2 qv2Var = new qv2(jB3);
                        if (jB3 == 16) {
                            qv2Var = null;
                        }
                        long j6 = qv2Var != null ? qv2Var.a : qv2.b;
                        rbcVar.J(qv2.c(qv2.d(j6) * 0.2f, j6));
                        int iOriginalToTransformed3 = qh8Var.originalToTransformed(p5c.f(j4));
                        int iOriginalToTransformed4 = qh8Var.originalToTransformed(p5c.e(j4));
                        if (iOriginalToTransformed3 != iOriginalToTransformed4) {
                            qi1VarB.a(f5cVar.j(iOriginalToTransformed3, iOriginalToTransformed4), rbcVar);
                        }
                    } else if (!p5c.c(t3cVar2.b)) {
                        rbcVar.J(j5);
                        long j7 = t3cVar2.b;
                        int iOriginalToTransformed5 = qh8Var.originalToTransformed(p5c.f(j7));
                        int iOriginalToTransformed6 = qh8Var.originalToTransformed(p5c.e(j7));
                        if (iOriginalToTransformed5 != iOriginalToTransformed6) {
                            qi1VarB.a(f5cVar.j(iOriginalToTransformed5, iOriginalToTransformed6), rbcVar);
                        }
                    }
                    boolean z3 = f5cVar.e() && e5cVar.f != 3;
                    if (z3) {
                        long j8 = f5cVar.c;
                        fn9 fn9VarH = lq3.h(0L, (((long) Float.floatToRawIntBits((int) (j8 & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (j8 >> 32))) << 32));
                        qi1VarB.i();
                        qi1.p(qi1VarB, fn9VarH);
                    }
                    jhb jhbVar = e5cVar.b.a;
                    g2c g2cVar = jhbVar.m;
                    v3c v3cVar = jhbVar.a;
                    if (g2cVar == null) {
                        g2cVar = g2c.b;
                    }
                    g2c g2cVar2 = g2cVar;
                    b3b b3bVar = jhbVar.n;
                    if (b3bVar == null) {
                        b3bVar = b3b.d;
                    }
                    b3b b3bVar2 = b3bVar;
                    qc4 qc4Var = jhbVar.p;
                    if (qc4Var == null) {
                        qc4Var = tz4.a;
                    }
                    qc4 qc4Var2 = qc4Var;
                    try {
                        f11 f11VarB = v3cVar.b();
                        u3c u3cVar = u3c.a;
                        try {
                            if (f11VarB != null) {
                                qi1Var = qi1VarB;
                                he9.a(m48Var, qi1Var, f11VarB, v3cVar != u3cVar ? v3cVar.c() : 1.0f, b3bVar2, g2cVar2, qc4Var2);
                            } else {
                                qi1Var = qi1VarB;
                                m48Var.i(qi1Var, v3cVar != u3cVar ? v3cVar.a() : qv2.b, b3bVar2, g2cVar2, qc4Var2);
                            }
                            if (z3) {
                                qi1Var.o();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (z3) {
                                qi1VarB.o();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                wx3 wx3Var4 = (wx3) obj4;
                i13 i13Var = (i13) obj3;
                bxb bxbVar = (bxb) obj2;
                Throwable th4 = (Throwable) obj;
                if (th4 == null) {
                    bxbVar.invoke(wx3Var4.getCompleted());
                    i13Var.S(iicVar);
                } else if (th4 instanceof CancellationException) {
                    i13Var.y((CancellationException) th4);
                } else {
                    i13Var.g0(th4);
                }
                return iicVar;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                lo9 lo9Var = (lo9) obj4;
                eu euVar = (eu) obj;
                float fFloatValue3 = ((Number) ((tbb) euVar.e).getValue()).floatValue() - lo9Var.a;
                float fA = ((fja) obj3).a(fFloatValue3);
                lo9Var.a = ((Number) ((tbb) euVar.e).getValue()).floatValue();
                ((lo9) obj2).a = ((Number) euVar.a.b.invoke(euVar.f)).floatValue();
                if (Math.abs(fFloatValue3 - fA) > 0.5f) {
                    euVar.a();
                }
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                lo9 lo9Var2 = (lo9) obj4;
                eu euVar2 = (eu) obj;
                float fFloatValue4 = ((Number) ((tbb) euVar2.e).getValue()).floatValue() - lo9Var2.a;
                float fA2 = ((yia) obj3).a(fFloatValue4);
                lo9Var2.a = ((Number) ((tbb) euVar2.e).getValue()).floatValue();
                ((lo9) obj2).a = ((Number) euVar2.a.b.invoke(euVar2.f)).floatValue();
                if (Math.abs(fFloatValue4 - fA2) > 0.5f) {
                    euVar2.a();
                }
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return a(obj);
            default:
                g64 g64Var = (g64) obj4;
                r64 r64Var = (r64) obj3;
                h64 h64Var = (h64) obj2;
                String str19 = (String) obj;
                str19.getClass();
                if (g64Var == r64Var.n) {
                    List<b64> list4 = h64Var.parse(str19);
                    ixa ixaVar = r64Var.h;
                    f64 f64Var = r64Var.k;
                    if (f64Var != null) {
                        if (((pnb) g64Var).e) {
                            r64Var.b(g64Var);
                        }
                        d54 d54Var = null;
                        for (b64 b64Var : list4) {
                            if (b64Var instanceof w54) {
                                w54 w54Var = (w54) b64Var;
                                String str20 = w54Var.a;
                                Integer num3 = w54Var.b;
                                Integer num4 = w54Var.c;
                                int iB = ixaVar.b();
                                Integer numValueOf = num3 != null ? Integer.valueOf(f64Var.a(num3.intValue(), iB)) : null;
                                Integer numValueOf2 = num4 != null ? Integer.valueOf(f64Var.a(num4.intValue(), iB)) : null;
                                int iOrdinal = f64Var.b.ordinal();
                                if (iOrdinal != 0) {
                                    if (iOrdinal != 1) {
                                        x21.d();
                                        return null;
                                    }
                                    f64Var.c = onf.a(str20, f64Var.c, true);
                                    if (numValueOf2 != null) {
                                        c64 c64Var = new c64(f64Var.c, Math.max(f64Var.h.b, numValueOf2.intValue()), true);
                                        f64Var.h = c64Var;
                                        f64Var.i = c64Var;
                                    }
                                } else if (str20.length() != 0) {
                                    int iCodePointAt = str20.codePointAt(0);
                                    if (f64Var.j || onf.c(iCodePointAt) || f64Var.c.length() == 0) {
                                        z = true;
                                    } else {
                                        String str21 = f64Var.c;
                                        if (onf.c(str21.codePointBefore(str21.length()))) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (numValueOf != null) {
                                        c64 c64Var2 = new c64(f64Var.c, Math.max(f64Var.h.b, numValueOf.intValue()), z);
                                        f64Var.h = c64Var2;
                                        if (z) {
                                            f64Var.i = c64Var2;
                                        }
                                    }
                                    f64Var.c = onf.a(str20, f64Var.c, f64Var.j);
                                    f64Var.j = false;
                                }
                                if (numValueOf2 != null) {
                                    numValueOf = numValueOf2;
                                }
                                if (numValueOf != null) {
                                    f64Var.f = Math.max(f64Var.f, numValueOf.intValue());
                                }
                                if (str20.length() > 0) {
                                    f64Var.k = true;
                                }
                                f64Var.d();
                            } else if (b64Var instanceof z54) {
                                String str22 = ((z54) b64Var).a;
                                f64Var.d = str22;
                                if (str22.length() > 0) {
                                    f64Var.k = true;
                                }
                                f64Var.d();
                            } else if (b64Var instanceof a64) {
                                f64Var.g = Math.max(f64Var.g, f64Var.a(((a64) b64Var).a, ixaVar.b()));
                                f64Var.d();
                            } else if (b64Var instanceof x54) {
                                f64Var.f = Math.max(f64Var.f, f64Var.a(((x54) b64Var).a, ixaVar.b()));
                                f64Var.d();
                            } else if (!rg6.d(b64Var, y54.a)) {
                                if (!(b64Var instanceof v54)) {
                                    x21.d();
                                    return null;
                                }
                                v54 v54Var = (v54) b64Var;
                                d54Var = new d54(v54Var.a, v54Var.b, false);
                            } else if (((pnb) g64Var).e) {
                                f64Var.l = null;
                                d54Var = new d54("finished", true, true);
                            }
                        }
                        r64Var.g();
                        if (d54Var != null) {
                            r64Var.f(g64Var, d54Var);
                        }
                    }
                }
                return iicVar;
        }
    }

    public /* synthetic */ dz(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ dz(q66 q66Var, ms2 ms2Var, Function3 function3) {
        this.a = 2;
        this.b = q66Var;
        this.c = ms2Var;
        this.d = function3;
    }

    public /* synthetic */ dz(lo9 lo9Var, yia yiaVar, lo9 lo9Var2, ht3 ht3Var) {
        this.a = 27;
        this.b = lo9Var;
        this.c = yiaVar;
        this.d = lo9Var2;
    }
}
