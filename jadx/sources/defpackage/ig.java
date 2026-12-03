package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.pickle.client.app.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ig implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ig(z23 z23Var, z23 z23Var2, eq8 eq8Var, int i) {
        this.a = 28;
        this.b = z23Var;
        this.c = z23Var2;
        this.d = eq8Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        c cVarJ;
        int i = this.a;
        int i2 = 4;
        int i3 = 21;
        jf3 jf3Var = null;
        j48 j48Var = s43.a;
        final int i4 = 1;
        iic iicVar = iic.a;
        Object obj3 = this.b;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                nf5.b((y28) obj5, (v7) obj4, (z23) obj3, (Composer) obj, bc3.h(449));
                break;
            case 1:
                Modifier modifier = (Modifier) obj5;
                y68 y68Var = (y68) obj4;
                z23 z23Var = (z23) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object objS = qc5Var.S();
                    if (objS == j48Var) {
                        objS = new gq(y68Var, false ? 1 : 0);
                        qc5Var.o0(objS);
                    }
                    Modifier modifierF = paf.f(modifier, (Function1) objS);
                    js7 js7VarC = my0.c(mm5.a, true);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF2 = gjf.f(qc5Var, modifierF);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, js7VarC);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    bjf.i(qc5Var, l43.h);
                    bjf.j(l43.d, qc5Var, modifierF2);
                    hh3.u(0, z23Var, qc5Var, true);
                } else {
                    qc5Var.Y();
                }
                break;
            case 2:
                v80 v80Var = (v80) obj5;
                Function3 function3 = (Function3) obj4;
                z80 z80Var = (z80) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qc5Var2.Y();
                } else if (y80.f.contains(v80Var)) {
                    qc5Var2.e0(-255469883);
                    jjf.a(pd6.a.a(null), xse.k(-901441709, new yl1(7, function3, z80Var), qc5Var2), qc5Var2, 48);
                    qc5Var2.q(false);
                } else if (function3 != null) {
                    qc5Var2.e0(-255235554);
                    function3.invoke(z80Var, qc5Var2, 0);
                    qc5Var2.q(false);
                } else {
                    qc5Var2.e0(-255176158);
                    mrf.a(z80Var, qc5Var2, 0);
                    qc5Var2.q(false);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                yv0.h((String) obj5, (i6c) obj4, (Modifier) obj3, (Composer) obj, bc3.h(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                yv0.p((dv2) obj5, (wg) obj4, (Modifier) obj3, (Composer) obj, bc3.h(65));
                break;
            case 5:
                ((Integer) obj2).getClass();
                yv0.q((eg) obj5, (wg) obj4, (Modifier) obj3, (Composer) obj, bc3.h(73));
                break;
            case 6:
                ((Integer) obj2).getClass();
                wsd.f((File) obj5, (Modifier) obj4, (ma5) obj3, (Composer) obj, bc3.h(1));
                break;
            case 7:
                xh3 xh3Var = (xh3) obj5;
                yr yrVar = (yr) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                if (!((Boolean) ((y68) obj4).getValue()).booleanValue()) {
                    w8f.c = true;
                    wye.e(xh3Var, null, null, new nv1(yrVar, pj1.c((-fFloatValue) / 220.0f, -1.0f, 1.0f), jf3Var, false ? 1 : 0), 3);
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                mtd.g((ArrayList) obj5, (id0) obj4, (g9c) obj3, (Composer) obj, bc3.h(65));
                break;
            case 9:
                rd2 rd2Var = (rd2) obj5;
                ma5 ma5Var = (ma5) obj4;
                Context context = (Context) obj3;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                qc5 qc5Var3 = (qc5) composer3;
                if (!qc5Var3.V(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    qc5Var3.Y();
                } else if (rd2Var == rd2.a) {
                    qc5Var3.e0(-1447216846);
                    boolean zG = qc5Var3.g(ma5Var) | qc5Var3.i(context);
                    Object objS2 = qc5Var3.S();
                    if (zG || objS2 == j48Var) {
                        objS2 = new mw1(5, ma5Var, context);
                        qc5Var3.o0(objS2);
                    }
                    mze.b((ma5) objS2, null, false, null, null, null, fue.a, qc5Var3, 805306368, 510);
                    qc5Var3.q(false);
                } else {
                    qc5Var3.e0(-1446723481);
                    mze.b(ma5Var, null, false, null, null, null, fue.b, qc5Var3, 805306368, 510);
                    qc5Var3.q(false);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                xjf.b((Modifier) obj5, (l3c) obj4, (z23) obj3, (Composer) obj, bc3.h(385));
                break;
            case 11:
                pu5 pu5Var = (pu5) obj5;
                Function1 function1 = (Function1) obj4;
                dt0 dt0Var = (dt0) obj3;
                String str = (String) obj;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                str.getClass();
                String str2 = pu5Var.f;
                if (str2 != null) {
                    dt0Var.h(str2, tn6.c(str), null);
                }
                String str3 = pu5Var.e;
                if (str3 != null) {
                    dt0Var.h(str3, tn6.a(bool), null);
                }
                function1.invoke("link");
                break;
            case 12:
                ((Integer) obj2).getClass();
                pd6.b(obj5, (f05) obj4, (z23) obj3, (Composer) obj, bc3.h(385));
                break;
            case 13:
                ((Integer) obj2).getClass();
                pf6.l((List) obj5, (w03) obj4, (rd6) obj3, (Composer) obj, bc3.h(513));
                break;
            case 14:
                ((Integer) obj2).getClass();
                a7f.c((js6) obj5, (vr6) obj4, (bb5) obj3, (Composer) obj, bc3.h(1));
                break;
            case 15:
                MainActivity mainActivity = (MainActivity) obj5;
                k20 k20Var = (k20) obj4;
                y68 y68Var2 = (y68) obj3;
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qc5 qc5Var4 = (qc5) composer4;
                if (qc5Var4.V(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z23 z23VarK = xse.k(-1963653068, new en7(k20Var, y68Var2, false ? 1 : 0), qc5Var4);
                    int i5 = MainActivity.g;
                    mainActivity.f(z23VarK, qc5Var4, 6);
                } else {
                    qc5Var4.Y();
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                ax7.d((uv7) obj5, (s61) obj4, (ma5) obj3, (Composer) obj, bc3.h(1));
                break;
            case 17:
                bc8 bc8Var = (bc8) obj5;
                ky2 ky2Var = (ky2) obj4;
                z80 z80Var2 = (z80) obj3;
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                qc5 qc5Var5 = (qc5) composer5;
                if (qc5Var5.V(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    rd6 rd6Var = z80Var2.d;
                    qi qiVar = rd6.C;
                    pf6.f(bc8Var, ky2Var, rd6Var, qc5Var5, 520);
                } else {
                    qc5Var5.Y();
                }
                break;
            case 18:
                mo9 mo9Var = (mo9) obj4;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj3;
                String str4 = (String) obj;
                Map map = (Map) obj2;
                str4.getClass();
                map.getClass();
                jhc jhcVar = (jhc) ((qe8) obj5).a.b.get(str4);
                if (jhcVar != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str5 = (String) entry.getKey();
                        b bVar = (b) entry.getValue();
                        qhc qhcVar = (qhc) jhcVar.a.get(str5);
                        if (rg6.d(qhcVar != null ? qhcVar.a : null, "destinations") && (cVarJ = frf.j(bVar)) != null) {
                            mo9Var.a++;
                            linkedHashSet.addAll(cVarJ.a.keySet());
                        }
                    }
                }
                break;
            case 19:
                String str6 = (String) obj5;
                ek8 ek8Var = (ek8) obj4;
                nk8 nk8Var = (nk8) obj3;
                Composer composer6 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                qc5 qc5Var6 = (qc5) composer6;
                if (qc5Var6.V(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    ek8Var.getClass();
                    nk8Var.getClass();
                    Map map2 = (Map) ek8Var.x(nk8Var).c;
                    tc6 tc6Var = (tc6) ek8Var.x(nk8Var).b;
                    Object objS3 = qc5Var6.S();
                    if (objS3 == j48Var) {
                        objS3 = new gd8(4);
                        qc5Var6.o0(objS3);
                    }
                    ma5 ma5Var2 = (ma5) objS3;
                    Object objS4 = qc5Var6.S();
                    if (objS4 == j48Var) {
                        objS4 = new l33(25);
                        qc5Var6.o0(objS4);
                    }
                    pf6.b(str6, str6, null, map2, tc6Var, ma5Var2, (Function3) objS4, null, null, false, true, qc5Var6, 1769472, 48, 1924);
                } else {
                    qc5Var6.Y();
                }
                break;
            case 20:
                List list = (List) obj5;
                wg wgVar = (wg) obj4;
                eq8 eq8Var = (eq8) obj3;
                Composer composer7 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                qc5 qc5Var7 = (qc5) composer7;
                if (qc5Var7.V(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    Modifier modifierG = xbf.g(r08.b, eq8Var);
                    boolean zD = qc5Var7.d(0.71794873f);
                    Object objS5 = qc5Var7.S();
                    if (zD || objS5 == j48Var) {
                        objS5 = new nj8(i3);
                        qc5Var7.o0(objS5);
                    }
                    qg6.a(list, wgVar, w2f.e(modifierG, (Function1) objS5), qc5Var7, 64, 0);
                } else {
                    qc5Var7.Y();
                }
                break;
            case 21:
                ((Integer) obj2).getClass();
                gdf.f((Bitmap) obj5, (yb9) obj4, (Modifier) obj3, (Composer) obj, bc3.h(385));
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((Integer) obj2).getClass();
                i1a.r((mz9) obj5, (w10) obj4, (bb5) obj3, (Composer) obj, bc3.h(73));
                break;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                w10 w10Var = (w10) obj5;
                v1b v1bVar = (v1b) obj4;
                mz9 mz9Var = (mz9) obj3;
                Composer composer8 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                qc5 qc5Var8 = (qc5) composer8;
                if (qc5Var8.V(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    LinkedHashMap linkedHashMap = w10.g2;
                    i1a.n(w10Var, qc5Var8, 8);
                    boolean zI = qc5Var8.i(v1bVar) | qc5Var8.i(w10Var);
                    Object objS6 = qc5Var8.S();
                    if (zI || objS6 == j48Var) {
                        objS6 = new wr9(i2, v1bVar, w10Var);
                        qc5Var8.o0(objS6);
                    }
                    Map mapSingletonMap = Collections.singletonMap("session.character_name", new ag6((ma5) objS6, (Function1) null, 6));
                    mapSingletonMap.getClass();
                    Object objS7 = qc5Var8.S();
                    int i6 = 22;
                    if (objS7 == j48Var) {
                        objS7 = new gd8(22);
                        qc5Var8.o0(objS7);
                    }
                    ma5 ma5Var3 = (ma5) objS7;
                    Object objS8 = qc5Var8.S();
                    if (objS8 == j48Var) {
                        objS8 = new Function3() { // from class: b0a
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                int i7 = i4;
                                iic iicVar2 = iic.a;
                                String str7 = (String) obj6;
                                String str8 = (String) obj7;
                                switch (i7) {
                                    case 0:
                                        str7.getClass();
                                        str8.getClass();
                                        break;
                                    default:
                                        str7.getClass();
                                        str8.getClass();
                                        break;
                                }
                                return iicVar2;
                            }
                        };
                        qc5Var8.o0(objS8);
                    }
                    Function3 function4 = (Function3) objS8;
                    boolean zI2 = qc5Var8.i(mz9Var);
                    Object objS9 = qc5Var8.S();
                    if (zI2 || objS9 == j48Var) {
                        objS9 = new fn7(mz9Var, i6);
                        qc5Var8.o0(objS9);
                    }
                    pf6.b("boot_failure", "boot_failure", null, mapSingletonMap, null, ma5Var3, function4, (ma5) objS9, null, false, false, qc5Var8, 1769526, 0, 3860);
                } else {
                    qc5Var8.Y();
                }
                break;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                w10 w10Var2 = (w10) obj5;
                mz9 mz9Var2 = (mz9) obj4;
                Context context2 = (Context) obj3;
                Composer composer9 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                qc5 qc5Var9 = (qc5) composer9;
                if (qc5Var9.V(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    LinkedHashMap linkedHashMap2 = w10.g2;
                    i1a.n(w10Var2, qc5Var9, 8);
                    boolean zI3 = qc5Var9.i(mz9Var2);
                    Object objS10 = qc5Var9.S();
                    if (zI3 || objS10 == j48Var) {
                        objS10 = new fn7(mz9Var2, 20);
                        qc5Var9.o0(objS10);
                    }
                    Map mapSingletonMap2 = Collections.singletonMap("session.market", new ag6((ma5) objS10, (Function1) null, 6));
                    mapSingletonMap2.getClass();
                    Object objS11 = qc5Var9.S();
                    if (objS11 == j48Var) {
                        objS11 = new gd8(21);
                        qc5Var9.o0(objS11);
                    }
                    ma5 ma5Var4 = (ma5) objS11;
                    Object objS12 = qc5Var9.S();
                    if (objS12 == j48Var) {
                        final int i7 = false ? 1 : 0;
                        objS12 = new Function3() { // from class: b0a
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                int i8 = i7;
                                iic iicVar2 = iic.a;
                                String str7 = (String) obj6;
                                String str8 = (String) obj7;
                                switch (i8) {
                                    case 0:
                                        str7.getClass();
                                        str8.getClass();
                                        break;
                                    default:
                                        str7.getClass();
                                        str8.getClass();
                                        break;
                                }
                                return iicVar2;
                            }
                        };
                        qc5Var9.o0(objS12);
                    }
                    Function3 function5 = (Function3) objS12;
                    boolean zI4 = qc5Var9.i(mz9Var2);
                    Object objS13 = qc5Var9.S();
                    if (zI4 || objS13 == j48Var) {
                        objS13 = new fn7(mz9Var2, i3);
                        qc5Var9.o0(objS13);
                    }
                    ma5 ma5Var5 = (ma5) objS13;
                    boolean zI5 = qc5Var9.i(context2);
                    Object objS14 = qc5Var9.S();
                    if (zI5 || objS14 == j48Var) {
                        objS14 = new zz0(context2, 4);
                        qc5Var9.o0(objS14);
                    }
                    pf6.b("update_required", "update_required", null, mapSingletonMap2, null, ma5Var4, function5, ma5Var5, (ma5) objS14, false, false, qc5Var9, 1769526, 0, 3604);
                } else {
                    qc5Var9.Y();
                }
                break;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                i1a.g((v1b) obj5, (w10) obj4, (cy2) obj3, (Composer) obj, bc3.h(73));
                break;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                i1a.u((lha) obj5, (fha) obj4, (z23) obj3, (Composer) obj, bc3.h(457));
                break;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                lo9 lo9Var = (lo9) obj5;
                yja yjaVar = (yja) obj4;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long jH = yjaVar.h(yjaVar.d(fFloatValue2 - lo9Var.a));
                yja yjaVar2 = ((xja) obj3).a;
                lo9Var.a += yjaVar.d(yjaVar.g(yjaVar2.c(yjaVar2.k, jH, 1)));
                break;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                yue.e((z23) obj3, (z23) obj5, (eq8) obj4, (Composer) obj, bc3.h(1));
                break;
            default:
                nr4 nr4Var = (nr4) obj5;
                z03 z03Var = (z03) obj4;
                i6c i6cVar = (i6c) obj3;
                Composer composer10 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                qc5 qc5Var10 = (qc5) composer10;
                if (qc5Var10.V(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    yue.b(bv4.d(bv4.b(z03Var.b, nr4Var)), null, i6cVar, null, 0, false, 0, 0, null, qc5Var10, 0, 1018);
                } else {
                    qc5Var10.Y();
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ig(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ ig(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }
}
