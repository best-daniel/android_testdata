package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.google.android.gms.maps.model.LatLng;
import com.stytch.sdk.common.ConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fc4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fc4(ps7 ps7Var, p09 p09Var, ls7 ls7Var) {
        this.a = 8;
        this.c = ps7Var;
        this.d = p09Var;
        this.b = ls7Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final Object a(Object obj) {
        Integer numE;
        Integer numD;
        Integer numD2;
        Integer numE2;
        f5c f5cVar;
        f5c f5cVar2;
        g5c g5cVar;
        g5c g5cVar2;
        f5c f5cVar3;
        f5c f5cVar4;
        g5c g5cVar3;
        g5c g5cVar4;
        Integer numD3;
        Integer numE3;
        Integer numE4;
        Integer numD4;
        u5c u5cVar;
        tq6 tq6Var = (tq6) this.b;
        w2c w2cVar = (w2c) this.c;
        jo9 jo9Var = (jo9) this.d;
        z2c z2cVar = (z2c) obj;
        int iOrdinal = tq6Var.ordinal();
        int i = 5;
        iic iicVar = iic.a;
        t3c t3cVar = null;
        switch (iOrdinal) {
            case 0:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    if (p5c.c(z2cVar.f)) {
                        z2cVar.i();
                        return iicVar;
                    }
                    boolean zF = z2cVar.f();
                    long j = z2cVar.f;
                    if (zF) {
                        int iF = p5c.f(j);
                        z2cVar.q(iF, iF);
                        return iicVar;
                    }
                    int iE = p5c.e(j);
                    z2cVar.q(iE, iE);
                }
                return iicVar;
            case 1:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    if (p5c.c(z2cVar.f)) {
                        z2cVar.m();
                        return iicVar;
                    }
                    boolean zF2 = z2cVar.f();
                    long j2 = z2cVar.f;
                    if (zF2) {
                        int iE2 = p5c.e(j2);
                        z2cVar.q(iE2, iE2);
                        return iicVar;
                    }
                    int iF2 = p5c.f(j2);
                    z2cVar.q(iF2, iF2);
                    return iicVar;
                }
                return iicVar;
            case 2:
                o5c o5cVar = z2cVar.e;
                o5cVar.a = null;
                su suVar = z2cVar.g;
                String str = suVar.b;
                String str2 = suVar.b;
                if (str.length() > 0) {
                    if (z2cVar.f()) {
                        o5cVar.a = null;
                        if (str2.length() > 0 && (numD = z2cVar.d()) != null) {
                            int iIntValue = numD.intValue();
                            z2cVar.q(iIntValue, iIntValue);
                            return iicVar;
                        }
                    } else {
                        o5cVar.a = null;
                        if (str2.length() > 0 && (numE = z2cVar.e()) != null) {
                            int iIntValue2 = numE.intValue();
                            z2cVar.q(iIntValue2, iIntValue2);
                            return iicVar;
                        }
                    }
                }
                return iicVar;
            case 3:
                o5c o5cVar2 = z2cVar.e;
                o5cVar2.a = null;
                su suVar2 = z2cVar.g;
                String str3 = suVar2.b;
                String str4 = suVar2.b;
                if (str3.length() > 0) {
                    if (z2cVar.f()) {
                        o5cVar2.a = null;
                        if (str4.length() > 0 && (numE2 = z2cVar.e()) != null) {
                            int iIntValue3 = numE2.intValue();
                            z2cVar.q(iIntValue3, iIntValue3);
                            return iicVar;
                        }
                    } else {
                        o5cVar2.a = null;
                        if (str4.length() > 0 && (numD2 = z2cVar.d()) != null) {
                            int iIntValue4 = numD2.intValue();
                            z2cVar.q(iIntValue4, iIntValue4);
                            return iicVar;
                        }
                    }
                }
                return iicVar;
            case 4:
                z2cVar.j();
                return iicVar;
            case 5:
                z2cVar.l();
                return iicVar;
            case 6:
                z2cVar.o();
                return iicVar;
            case 7:
                z2cVar.n();
                return iicVar;
            case 8:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    if (z2cVar.f()) {
                        z2cVar.o();
                        return iicVar;
                    }
                    z2cVar.n();
                    return iicVar;
                }
                return iicVar;
            case 9:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    if (z2cVar.f()) {
                        z2cVar.n();
                        return iicVar;
                    }
                    z2cVar.o();
                    return iicVar;
                }
                return iicVar;
            case 10:
                if (z2cVar.g.b.length() > 0 && (f5cVar = z2cVar.c) != null) {
                    int iG = z2cVar.g(f5cVar, -1);
                    z2cVar.q(iG, iG);
                    return iicVar;
                }
                return iicVar;
            case 11:
                if (z2cVar.g.b.length() > 0 && (f5cVar2 = z2cVar.c) != null) {
                    int iG2 = z2cVar.g(f5cVar2, 1);
                    z2cVar.q(iG2, iG2);
                    return iicVar;
                }
                return iicVar;
            case 12:
            case 48:
                return iicVar;
            case 13:
                if (z2cVar.g.b.length() > 0 && (g5cVar = z2cVar.i) != null) {
                    int iH = z2cVar.h(g5cVar, -1);
                    z2cVar.q(iH, iH);
                    return iicVar;
                }
                return iicVar;
            case 14:
                if (z2cVar.g.b.length() > 0 && (g5cVar2 = z2cVar.i) != null) {
                    int iH2 = z2cVar.h(g5cVar2, 1);
                    z2cVar.q(iH2, iH2);
                    return iicVar;
                }
                return iicVar;
            case 15:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    z2cVar.q(0, 0);
                    return iicVar;
                }
                return iicVar;
            case 16:
                z2cVar.e.a = null;
                su suVar3 = z2cVar.g;
                if (suVar3.b.length() > 0) {
                    int length = suVar3.b.length();
                    z2cVar.q(length, length);
                    return iicVar;
                }
                return iicVar;
            case 17:
                w2cVar.b.a(false);
                return iicVar;
            case 18:
                w2cVar.b.o();
                return iicVar;
            case 19:
                w2cVar.b.c();
                return iicVar;
            case 20:
                List listA = z2cVar.a(new bxb(9));
                if (listA != null) {
                    w2cVar.a(listA);
                    return iicVar;
                }
                return iicVar;
            case 21:
                List listA2 = z2cVar.a(new bxb(10));
                if (listA2 != null) {
                    w2cVar.a(listA2);
                    return iicVar;
                }
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                List listA3 = z2cVar.a(new bxb(11));
                if (listA3 != null) {
                    w2cVar.a(listA3);
                    return iicVar;
                }
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                List listA4 = z2cVar.a(new bxb(12));
                if (listA4 != null) {
                    w2cVar.a(listA4);
                    return iicVar;
                }
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                List listA5 = z2cVar.a(new bxb(13));
                if (listA5 != null) {
                    w2cVar.a(listA5);
                    return iicVar;
                }
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                List listA6 = z2cVar.a(new bxb(14));
                if (listA6 != null) {
                    w2cVar.a(listA6);
                    return iicVar;
                }
                return iicVar;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                z2cVar.e.a = null;
                su suVar4 = z2cVar.g;
                if (suVar4.b.length() > 0) {
                    z2cVar.q(0, suVar4.b.length());
                    return iicVar;
                }
                return iicVar;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                z2cVar.i();
                z2cVar.p();
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                z2cVar.m();
                z2cVar.p();
                return iicVar;
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                if (z2cVar.g.b.length() > 0 && (f5cVar3 = z2cVar.c) != null) {
                    int iG3 = z2cVar.g(f5cVar3, -1);
                    z2cVar.q(iG3, iG3);
                }
                z2cVar.p();
                return iicVar;
            case 30:
                if (z2cVar.g.b.length() > 0 && (f5cVar4 = z2cVar.c) != null) {
                    int iG4 = z2cVar.g(f5cVar4, 1);
                    z2cVar.q(iG4, iG4);
                }
                z2cVar.p();
                return iicVar;
            case 31:
                if (z2cVar.g.b.length() > 0 && (g5cVar3 = z2cVar.i) != null) {
                    int iH3 = z2cVar.h(g5cVar3, -1);
                    z2cVar.q(iH3, iH3);
                }
                z2cVar.p();
                return iicVar;
            case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                if (z2cVar.g.b.length() > 0 && (g5cVar4 = z2cVar.i) != null) {
                    int iH4 = z2cVar.h(g5cVar4, 1);
                    z2cVar.q(iH4, iH4);
                }
                z2cVar.p();
                return iicVar;
            case 33:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    z2cVar.q(0, 0);
                }
                z2cVar.p();
                return iicVar;
            case 34:
                z2cVar.e.a = null;
                su suVar5 = z2cVar.g;
                if (suVar5.b.length() > 0) {
                    int length2 = suVar5.b.length();
                    z2cVar.q(length2, length2);
                }
                z2cVar.p();
                return iicVar;
            case 35:
                o5c o5cVar3 = z2cVar.e;
                o5cVar3.a = null;
                su suVar6 = z2cVar.g;
                String str5 = suVar6.b;
                String str6 = suVar6.b;
                if (str5.length() > 0) {
                    if (z2cVar.f()) {
                        o5cVar3.a = null;
                        if (str6.length() > 0 && (numE3 = z2cVar.e()) != null) {
                            int iIntValue5 = numE3.intValue();
                            z2cVar.q(iIntValue5, iIntValue5);
                        }
                    } else {
                        o5cVar3.a = null;
                        if (str6.length() > 0 && (numD3 = z2cVar.d()) != null) {
                            int iIntValue6 = numD3.intValue();
                            z2cVar.q(iIntValue6, iIntValue6);
                        }
                    }
                }
                z2cVar.p();
                return iicVar;
            case 36:
                o5c o5cVar4 = z2cVar.e;
                o5cVar4.a = null;
                su suVar7 = z2cVar.g;
                String str7 = suVar7.b;
                String str8 = suVar7.b;
                if (str7.length() > 0) {
                    if (z2cVar.f()) {
                        o5cVar4.a = null;
                        if (str8.length() > 0 && (numD4 = z2cVar.d()) != null) {
                            int iIntValue7 = numD4.intValue();
                            z2cVar.q(iIntValue7, iIntValue7);
                        }
                    } else {
                        o5cVar4.a = null;
                        if (str8.length() > 0 && (numE4 = z2cVar.e()) != null) {
                            int iIntValue8 = numE4.intValue();
                            z2cVar.q(iIntValue8, iIntValue8);
                        }
                    }
                }
                z2cVar.p();
                return iicVar;
            case 37:
                z2cVar.j();
                z2cVar.p();
                return iicVar;
            case 38:
                z2cVar.l();
                z2cVar.p();
                return iicVar;
            case 39:
                z2cVar.o();
                z2cVar.p();
                return iicVar;
            case 40:
                z2cVar.n();
                z2cVar.p();
                return iicVar;
            case 41:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    if (z2cVar.f()) {
                        z2cVar.o();
                    } else {
                        z2cVar.n();
                    }
                }
                z2cVar.p();
                return iicVar;
            case 42:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    if (z2cVar.f()) {
                        z2cVar.n();
                    } else {
                        z2cVar.o();
                    }
                }
                z2cVar.p();
                return iicVar;
            case 43:
                z2cVar.e.a = null;
                if (z2cVar.g.b.length() > 0) {
                    long j3 = z2cVar.f;
                    int i2 = p5c.c;
                    int i3 = (int) (j3 & 4294967295L);
                    z2cVar.q(i3, i3);
                    return iicVar;
                }
                return iicVar;
            case 44:
                if (!w2cVar.e) {
                    w2cVar.a(kv2.m(new bx2("\n", 1)));
                    return iicVar;
                }
                jo9Var.a = w2cVar.a.x.b.r.b(w2cVar.k);
                return iicVar;
            case 45:
                if (w2cVar.e) {
                    jo9Var.a = false;
                    return iicVar;
                }
                w2cVar.a(kv2.m(new bx2("\t", 1)));
                return iicVar;
            case 46:
                w2cVar.h.a(t3c.a(z2cVar.h, z2cVar.g, z2cVar.f, 4));
                cic cicVar = w2cVar.h;
                u5c u5cVar2 = cicVar.a;
                if (u5cVar2 != null && (u5cVar = (u5c) u5cVar2.b) != null) {
                    cicVar.a = u5cVar;
                    cicVar.c -= ((t3c) u5cVar2.c).a.b.length();
                    cicVar.b = new u5c(i, cicVar.b, (t3c) u5cVar2.c);
                    t3cVar = (t3c) u5cVar.c;
                }
                if (t3cVar != null) {
                    w2cVar.j.invoke(t3cVar);
                    return iicVar;
                }
                return iicVar;
            case 47:
                cic cicVar2 = w2cVar.h;
                u5c u5cVar3 = cicVar2.b;
                if (u5cVar3 != null) {
                    cicVar2.b = (u5c) u5cVar3.b;
                    t3c t3cVar2 = (t3c) u5cVar3.c;
                    cicVar2.a = new u5c(i, cicVar2.a, t3cVar2);
                    cicVar2.c = t3cVar2.a.b.length() + cicVar2.c;
                    t3cVar = (t3c) u5cVar3.c;
                }
                if (t3cVar != null) {
                    w2cVar.j.invoke(t3cVar);
                    return iicVar;
                }
                return iicVar;
            default:
                x21.d();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:251:0x080c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0239  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [l68] */
    /* JADX WARN: Type inference failed for: r27v5, types: [snc] */
    /* JADX WARN: Type inference failed for: r27v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v29, types: [uj3] */
    /* JADX WARN: Type inference failed for: r6v39, types: [ru] */
    /* JADX WARN: Type inference failed for: r8v19, types: [dt0] */
    /* JADX WARN: Type inference failed for: r8v27, types: [ze2] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        long jI;
        Function1 function1;
        int i;
        ru ruVar;
        int i2 = this.a;
        int i3 = 4;
        int i4 = 5;
        int i5 = 3;
        final int i6 = 2;
        jf3 jf3Var = null;
        iic iicVar = iic.a;
        final int i7 = 1;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                gc4 gc4Var = (gc4) obj3;
                p09 p09Var = (p09) obj2;
                o09 o09Var = (o09) obj;
                boolean zF0 = ((ls7) obj4).f0();
                ej ejVar = gc4Var.C1;
                float fD = zF0 ? ejVar.e().d(((c34) gc4Var.C1.j).getValue()) : ejVar.h();
                an8 an8Var = gc4Var.E1;
                float f = an8Var == an8.b ? fD : 0.0f;
                float f2 = an8Var == an8.a ? fD : 0.0f;
                o09Var.a = true;
                o09Var.j(0.0f, qr7.o(f), qr7.o(f2), p09Var);
                o09Var.a = false;
                return iicVar;
            case 1:
                iz2 iz2Var = (iz2) obj3;
                nz2 nz2Var = (nz2) obj2;
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return pc6.a(pc6Var, ((wf5) obj4).b, null, null, false, false, false, null, iz2Var, null, false, null, null, null, false, false, pc6Var.q || nz2Var.e, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -131330);
            case 2:
                String str = (String) obj4;
                String str2 = (String) obj3;
                u69 u69Var = (u69) obj2;
                ?? r0 = (l68) obj;
                u69 u69Var2 = pm5.c;
                u69 u69Var3 = pm5.d;
                if (((String) tze.g(r0, u69Var3, "")).equals(str)) {
                    u69 u69VarC = pm5.c(r0, str);
                    if (u69VarC == null || u69VarC.a.equals(str2)) {
                        return null;
                    }
                    pm5.d(r0, str);
                    HashSet hashSet = new HashSet((Collection) tze.g(r0, u69Var, new HashSet()));
                    hashSet.add(str);
                    r0.e(u69Var, hashSet);
                    return null;
                }
                long jLongValue = ((Long) tze.g(r0, u69Var2, 0L)).longValue();
                long j2 = 1;
                if (jLongValue + 1 == 30) {
                    long jLongValue2 = ((Long) tze.g(r0, u69Var2, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str3 = "";
                    String str4 = null;
                    for (Map.Entry entry : r0.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str5 : set) {
                                long j3 = j2;
                                if (str4 == null || str4.compareTo(str5) > 0) {
                                    str3 = ((u69) entry.getKey()).a;
                                    str4 = str5;
                                    hashSet2 = set;
                                }
                                j2 = j3;
                            }
                        }
                        j2 = j2;
                    }
                    j = j2;
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str4);
                    str3.getClass();
                    r0.e(new u69(str3), hashSet3);
                    jLongValue = jLongValue2 - j;
                    r0.e(u69Var2, Long.valueOf(jLongValue));
                } else {
                    j = 1;
                }
                HashSet hashSet4 = new HashSet((Collection) tze.g(r0, u69Var, new HashSet()));
                hashSet4.add(str);
                r0.e(u69Var, hashSet4);
                r0.e(u69Var2, Long.valueOf(jLongValue + j));
                r0.e(u69Var3, str);
                return null;
            case 3:
                Function1 function2 = (Function1) obj3;
                dt0 dt0Var = (dt0) obj2;
                String str6 = (String) obj;
                str6.getClass();
                String str7 = ((pu5) obj4).h;
                if (str7 != null) {
                    dt0Var.h(str7, tn6.c(str6), null);
                }
                function2.invoke("notice");
                return iicVar;
            case 4:
                vf6 vf6Var = (vf6) obj4;
                zf6 zf6Var = (zf6) obj3;
                uf6 uf6Var = (uf6) obj2;
                ((Long) obj).getClass();
                vf6Var.j();
                if (zf6Var.d() == uf6Var) {
                    ((tbb) zf6Var.h).setValue(null);
                    vf6Var.g();
                }
                return iicVar;
            case 5:
                nh8 nh8Var = (nh8) obj4;
                p09 p09Var2 = (p09) obj2;
                uv6 uv6Var = (uv6) obj3;
                o09 o09Var2 = (o09) obj;
                o09Var2.getClass();
                uv6 uv6VarB = o09Var2.b();
                if (uv6VarB == null) {
                    jI = nh8Var.a;
                } else {
                    uv6 uv6Var2 = uv6Var.r() ? uv6VarB : null;
                    if (uv6Var2 != null) {
                        jI = uv6Var.I(uv6Var2, 0L);
                    } else {
                        jI = nh8Var.a;
                    }
                }
                o09.l(o09Var2, p09Var2, pa6.e(c28.m(0, 0, p09Var2), gwe.f(nh8.f(nh8Var.a, jI))));
                return iicVar;
            case 6:
                Void r1 = (Void) obj;
                ((bh1) obj4).f((bi1) obj3, ef3.a((Context) obj2));
                return r1;
            case 7:
                a37 a37Var = (a37) obj4;
                oo9 oo9Var = new oo9();
                yz0 yz0Var = new yz0((i37) obj3, oo9Var, (Function1) obj2, 1);
                a37Var.getLifecycle().a(yz0Var);
                return new qs(i3, a37Var, yz0Var, oo9Var);
            case 8:
                ps7 ps7Var = (ps7) obj3;
                p09 p09Var3 = (p09) obj2;
                ls7 ls7Var = (ls7) obj4;
                o09 o09Var3 = (o09) obj;
                o09Var3.getClass();
                rpb rpbVar = ps7Var.C1;
                l77 l77Var = rpbVar.b;
                int iN = qr7.n((l77Var != null ? l77Var.read() : rpbVar.a) * ((double) o09Var3.c()));
                rpb rpbVar2 = ps7Var.D1;
                l77 l77Var2 = rpbVar2.b;
                int iN2 = qr7.n((l77Var2 != null ? l77Var2.read() : rpbVar2.a) * ((double) o09Var3.c()));
                if (ls7Var.getLayoutDirection() == vv6.b) {
                    iN = -iN;
                }
                o09.v(o09Var3, p09Var3, c28.m(iN, iN2, p09Var3), null, 6);
                return iicVar;
            case 9:
                ykb ykbVar = (ykb) obj3;
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.m(((Number) ykbVar.getValue()).floatValue());
                fw9Var.n(((Number) ykbVar.getValue()).floatValue());
                fw9Var.b(((Number) ((ykb) obj2).getValue()).floatValue());
                fw9Var.v(((icc) ((y68) obj4).getValue()).a);
                fw9Var.j(2);
                return iicVar;
            case 10:
                w4b w4bVar = (w4b) obj3;
                int i8 = 1;
                wye.e((xh3) obj4, null, null, new hp2(w4bVar, ((Float) obj).floatValue(), null, i8), 3).invokeOnCompletion(new pz7(w4bVar, (ma5) obj2, i8));
                return iicVar;
            case 11:
                ek8 ek8Var = (ek8) obj4;
                ((b94) obj).getClass();
                ek8Var.t = new ik8((v45) obj3, (mgb) obj2, 0);
                return new qz6(ek8Var, i3);
            case 12:
                eq8 eq8Var = (eq8) obj3;
                ds0 ds0Var = (ds0) obj2;
                nw6 nw6Var = (nw6) obj;
                long j4 = ((d8b) ((po3) obj4).get()).a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
                if (fIntBitsToFloat > 0.0f) {
                    float fK0 = nw6Var.k0(4.0f);
                    si1 si1Var = nw6Var.a;
                    float fK1 = nw6Var.k0(eq8Var.b(nw6Var.getLayoutDirection()));
                    float fA = ds0Var.a(qr7.o(fIntBitsToFloat), qr7.o((Float.intBitsToFloat((int) (si1Var.f() >> 32)) - fK1) - nw6Var.k0(eq8Var.c(nw6Var.getLayoutDirection()))), nw6Var.getLayoutDirection()) + fK1;
                    float f3 = fIntBitsToFloat / 2.0f;
                    float f4 = fA + f3;
                    float f5 = (f4 - f3) - fK0;
                    float f6 = f5 < 0.0f ? 0.0f : f5;
                    float f7 = f4 + f3 + fK0;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (si1Var.f() >> 32));
                    float f8 = f7 > fIntBitsToFloat2 ? fIntBitsToFloat2 : f7;
                    float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j4 & 4294967295L));
                    float f9 = (-fIntBitsToFloat3) / 2.0f;
                    float f10 = fIntBitsToFloat3 / 2.0f;
                    b20 b20Var = si1Var.b;
                    long jL = b20Var.L();
                    b20Var.B().i();
                    try {
                        ((h9d) b20Var.a).q(f6, f9, f8, f10, 0);
                        nw6Var.a();
                    } finally {
                        ch0.u(b20Var, jL);
                    }
                } else {
                    nw6Var.a();
                }
                return iicVar;
            case 13:
                ?? r8 = (dt0) obj4;
                j09 j09Var = (j09) obj3;
                nr4 nr4Var = (nr4) obj2;
                List list = (List) obj;
                String str8 = j09Var.l;
                ArrayList arrayList = new ArrayList(kv2.d(list, 10));
                Iterator it = list.iterator();
                int i9 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        ?? r27 = jf3Var;
                        kv2.s();
                        throw r27;
                    }
                    m09 m09Var = (m09) next;
                    String str9 = m09Var.a;
                    String str10 = m09Var.b;
                    jf3 jf3Var2 = jf3Var;
                    List list2 = list;
                    Iterator it2 = it;
                    arrayList.add(new c(jq7.g(new lr8("id", tn6.c(str9)), new lr8("name", tn6.c(str10)), new lr8("title", tn6.c(str10)), new lr8("subtitle", tn6.c(m09Var.c)), new lr8("kind", tn6.c(m09Var.d)), new lr8("first", tn6.a(Boolean.valueOf(i9 == 0))))));
                    list = list2;
                    it = it2;
                    i9 = i10;
                    jf3Var = jf3Var2;
                }
                List list3 = list;
                r8.h(str8, new a(arrayList), jf3Var);
                String str11 = j09Var.e;
                if (str11 != null) {
                    r8.h(str11, tn6.a(Boolean.valueOf(sob.k0(j09Var.j.a(nr4Var)).toString().length() > 0 && list3.isEmpty())), null);
                }
                return iicVar;
            case 14:
                ec9 ec9Var = (ec9) obj4;
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                float fK = ec9Var.g.k();
                long jB = ec9Var.b();
                qi1 qi1VarB = pc4Var.p0().B();
                qi1VarB.i();
                qi1VarB.n(Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)));
                qi1VarB.b(fK, fK);
                Canvas canvas = dk.a;
                ((ck) qi1VarB).a.drawBitmap((Bitmap) obj3, 0.0f, 0.0f, (Paint) obj2);
                qi1VarB.o();
                return iicVar;
            case 15:
                ((bg1) obj2).a(p2f.e(bjf.e((LatLng) ((y68) obj4).getValue(), ((Number) ((yr) obj).e()).floatValue(), ((Number) ((y68) obj3).getValue()).doubleValue())));
                return iicVar;
            case 16:
                w10 w10Var = (w10) obj4;
                z68 z68Var = (z68) obj2;
                ((b94) obj).getClass();
                lha lhaVar = w10Var.r0;
                oo9 oo9Var2 = new oo9();
                oo9Var2.a = lhaVar.i();
                oo9 oo9Var3 = new oo9();
                kha khaVar = (kha) lhaVar.d.a.getValue();
                oo9Var3.a = new jec(khaVar.d, Boolean.valueOf(khaVar.e), khaVar.f);
                ag6 ag6Var = (ag6) ((Map) obj3).get("device.tab_bar_clearance");
                oo9 oo9Var4 = new oo9();
                oo9Var4.a = ag6Var != null ? (b) ag6Var.a.invoke() : null;
                lhaVar.g = new g31(lhaVar, oo9Var2, oo9Var3, ag6Var, oo9Var4, w10Var, z68Var, 3);
                return new qz6(lhaVar, 8);
            case 17:
                qc6 qc6Var = (qc6) obj3;
                w10 w10Var2 = (w10) obj2;
                String str12 = (String) obj;
                str12.getClass();
                String strC = i1a.C(((v1b) obj4).d, str12);
                if (strC != null) {
                    er9 er9Var = w10Var2.i;
                    List list4 = er9.n;
                    String strB = ju7.b(strC);
                    er9Var.getClass();
                    sq9 sq9Var = new sq9(strB, 0);
                    Bitmap bitmapB = er9Var.g.b(sq9Var);
                    if (bitmapB == null) {
                        byte[] bArrH = er9Var.a.H(strB);
                        if (bArrH == null) {
                            bArrH = null;
                        }
                        bitmapB = bArrH != null ? ju7.c(bArrH, 0) : null;
                        if (bitmapB != null) {
                            er9Var.l(sq9Var, bitmapB);
                        } else {
                            er9Var.i(sq9Var, strC);
                            bitmapB = null;
                        }
                    }
                    fn fnVar = bitmapB != null ? new fn(bitmapB) : null;
                    if (fnVar != null) {
                        return fnVar;
                    }
                }
                if (qc6Var == null || (function1 = qc6Var.b) == null) {
                    return null;
                }
                return (fn) function1.invoke(str12);
            case 18:
                c9a c9aVar = (c9a) obj4;
                h9a h9aVar = (h9a) obj2;
                q68 q68Var = c9aVar.b;
                if (q68Var.b(obj3)) {
                    g8a.k("Key ", obj3, " was used multiple times ");
                    return null;
                }
                c9aVar.a.remove(obj3);
                q68Var.m(obj3, h9aVar);
                return new qs(i4, c9aVar, obj3, h9aVar);
            case 19:
                jo9 jo9Var = (jo9) obj2;
                b59 b59Var = (b59) obj;
                if (((c38) obj4).u(b59Var.c, (ksa) obj3)) {
                    b59Var.a();
                    jo9Var.a = true;
                }
                return iicVar;
            case 20:
                ?? r5 = (uj3) obj2;
                Throwable th = (Throwable) obj;
                ((ze2) obj4).invoke(th);
                l21 l21Var = (l21) ((ny7) obj3).c;
                l21Var.e(th, false);
                while (true) {
                    Object objA = np1.a(l21Var.a());
                    if (objA == null) {
                        return iicVar;
                    }
                    r5.invoke(objA, th);
                }
                break;
            case 21:
                a61 a61Var = (a61) obj;
                a61Var.getClass();
                return a61Var.d(new fc4(22, ((rn5) obj4).f(a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection()), (qv2) obj2, new apb((float) (((Double) obj3).doubleValue() * ((double) a61Var.c())), 0.0f, 0, 0, null, 30)));
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                nw6 nw6Var2 = (nw6) obj;
                nw6Var2.getClass();
                nw6Var2.a();
                pc4.N0(nw6Var2, (ko) obj4, ((qv2) obj3).a, 0.0f, (apb) obj2, 52);
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                rpb rpbVar3 = (rpb) obj4;
                lpb lpbVar = (lpb) obj3;
                ma5 ma5Var = (ma5) obj2;
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                l77 l77Var3 = rpbVar3.b;
                double d = l77Var3 != null ? l77Var3.read() : rpbVar3.a;
                int iOrdinal = lpbVar.ordinal();
                if (iOrdinal == 0) {
                    float fC = fw9Var2.E1.c() * ((float) d);
                    fw9Var2.k(fC > 0.0f ? new qw0(fC, fC, 3) : null);
                    fw9Var2.e(false);
                } else if (iOrdinal == 1) {
                    fw9Var2.l((float) d);
                } else if (iOrdinal == 2) {
                    float f11 = (float) d;
                    fw9Var2.m(f11);
                    fw9Var2.n(f11);
                } else {
                    if (iOrdinal != 3) {
                        x21.d();
                        return null;
                    }
                    fw9Var2.b(pj1.c((float) d, 0.0f, 1.0f));
                    fw9Var2.j((fw9Var2.d < 1.0f || !((Boolean) ma5Var.invoke()).booleanValue()) ? 0 : 1);
                }
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                f59 f59Var = (f59) obj4;
                y68 y68Var = (y68) obj3;
                y68 y68Var2 = (y68) obj2;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (((nh8) obj).a >> 32));
                float f12 = (int) (((aub) f59Var).M1 >> 32);
                gq8 gq8Var = hyb.a;
                int size = ((List) y68Var.getValue()).size();
                if (size == 0) {
                    i = -1;
                } else {
                    Iterator it3 = pj1.m(0, size).iterator();
                    ra6 ra6Var = (ra6) it3;
                    if (!ra6Var.d) {
                        g8a.t();
                        return null;
                    }
                    xp1 xp1Var = (xp1) it3;
                    int iNextInt = xp1Var.nextInt();
                    if (ra6Var.d) {
                        float fAbs = Math.abs(hyb.e(f59Var, iNextInt, f12, size) - fIntBitsToFloat4);
                        do {
                            int iNextInt2 = xp1Var.nextInt();
                            float fAbs2 = Math.abs(hyb.e(f59Var, iNextInt2, f12, size) - fIntBitsToFloat4);
                            if (Float.compare(fAbs, fAbs2) > 0) {
                                iNextInt = iNextInt2;
                                fAbs = fAbs2;
                            }
                        } while (ra6Var.d);
                    }
                    i = iNextInt;
                }
                c5b c5bVar = (c5b) jv2.Q(i, (List) y68Var.getValue());
                if (c5bVar != null) {
                    ((Function1) y68Var2.getValue()).invoke(c5bVar.a);
                }
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                jo9 jo9Var2 = (jo9) obj4;
                ?? r6 = (ru) obj3;
                jhb jhbVar = (jhb) obj2;
                ru ruVar2 = (ru) obj;
                if (jo9Var2.a) {
                    Object obj5 = ruVar2.a;
                    int i11 = ruVar2.c;
                    int i12 = ruVar2.b;
                    if ((obj5 instanceof jhb) && i12 == r6.b && i11 == r6.c) {
                        if (jhbVar == null) {
                            jhbVar = new jhb(0L, 0L, (w65) null, (s65) null, (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65535);
                        }
                        ruVar = new ru(jhbVar, i12, i11);
                    } else {
                        ruVar = ruVar2;
                    }
                } else {
                    ruVar = ruVar2;
                }
                jo9Var2.a = r6.equals(ruVar2);
                return ruVar;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                f05 f05Var = (f05) obj4;
                f05 f05Var2 = (f05) obj3;
                ((dt) obj).getClass();
                te3 te3VarG = to3.g(cq4.b(f05Var, 2).a(cq4.g(f05Var2, new bxb(i4))), cq4.c(f05Var, 2).a(cq4.h(f05Var2, new bxb(7))));
                te3VarG.d = new p8b(false, new cs5((f05) obj2, 24));
                return te3VarG;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                Function1 function3 = (Function1) obj3;
                y4c y4cVar = (y4c) ((oo9) obj2).a;
                t3c t3cVarA = ((hs3) obj4).a((List) obj);
                if (y4cVar != null) {
                    y4cVar.a(null, t3cVarA);
                }
                function3.invoke(t3cVarA);
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return a(obj);
            default:
                final l3c l3cVar = (l3c) obj4;
                xh3 xh3Var = (xh3) obj3;
                Context context = (Context) obj2;
                o1c o1cVar = (o1c) obj;
                o1cVar.a();
                g68 g68Var = o1cVar.a;
                y1c[] y1cVarArr = y1c.b;
                boolean z = (p5c.c(l3cVar.l().b) || !l3cVar.h() || (l3cVar.f instanceof cu8) || l3cVar.h == null) ? false : true;
                int i13 = 20;
                wr9 wr9Var = new wr9(i13, xh3Var, new h3c(l3cVar, jf3Var, i7));
                Resources resources = context.getResources();
                kta ktaVar = new kta(wr9Var, null, 1);
                if (z) {
                    g68Var.a(new x1c(pnf.a, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, ktaVar));
                }
                y1c[] y1cVarArr2 = y1c.b;
                boolean z2 = (p5c.c(l3cVar.l().b) || (l3cVar.f instanceof cu8) || l3cVar.h == null) ? false : true;
                wr9 wr9Var2 = new wr9(i13, xh3Var, new h3c(l3cVar, jf3Var, i6));
                Resources resources2 = context.getResources();
                kta ktaVar2 = new kta(wr9Var2, null, 1);
                if (z2) {
                    g68Var.a(new x1c(pnf.b, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, ktaVar2));
                }
                y1c[] y1cVarArr3 = y1c.b;
                boolean z3 = l3cVar.h() && ((Boolean) ((tbb) l3cVar.x).getValue()).booleanValue() && l3cVar.h != null;
                wr9 wr9Var3 = new wr9(i13, xh3Var, new h3c(l3cVar, jf3Var, i5));
                Resources resources3 = context.getResources();
                kta ktaVar3 = new kta(wr9Var3, null, 1);
                if (z3) {
                    g68Var.a(new x1c(pnf.c, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, ktaVar3));
                }
                y1c[] y1cVarArr4 = y1c.b;
                boolean z4 = p5c.d(l3cVar.l().b) != l3cVar.l().a.b.length();
                final int i14 = 0;
                ma5 ma5Var2 = new ma5() { // from class: o3c
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i15 = i14;
                        iic iicVar2 = iic.a;
                        l3c l3cVar2 = l3cVar;
                        switch (i15) {
                            case 0:
                                return Boolean.valueOf(!l3cVar2.B);
                            case 1:
                                t3c t3cVarB = l3c.b(l3cVar2.l().a, faf.d(0, l3cVar2.l().a.b.length()));
                                l3cVar2.c.invoke(t3cVarB);
                                long j5 = t3cVarB.b;
                                l3cVar2.w = new p5c(j5);
                                l3cVar2.u = t3c.a(l3cVar2.u, null, j5, 5);
                                l3cVar2.e(true);
                                return iicVar2;
                            default:
                                ma5 ma5Var3 = l3cVar2.g;
                                if (ma5Var3 != null) {
                                    ma5Var3.invoke();
                                }
                                return iicVar2;
                        }
                    }
                };
                ma5 ma5Var3 = new ma5() { // from class: o3c
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i15 = i7;
                        iic iicVar2 = iic.a;
                        l3c l3cVar2 = l3cVar;
                        switch (i15) {
                            case 0:
                                return Boolean.valueOf(!l3cVar2.B);
                            case 1:
                                t3c t3cVarB = l3c.b(l3cVar2.l().a, faf.d(0, l3cVar2.l().a.b.length()));
                                l3cVar2.c.invoke(t3cVarB);
                                long j5 = t3cVarB.b;
                                l3cVar2.w = new p5c(j5);
                                l3cVar2.u = t3c.a(l3cVar2.u, null, j5, 5);
                                l3cVar2.e(true);
                                return iicVar2;
                            default:
                                ma5 ma5Var4 = l3cVar2.g;
                                if (ma5Var4 != null) {
                                    ma5Var4.invoke();
                                }
                                return iicVar2;
                        }
                    }
                };
                Resources resources4 = context.getResources();
                kta ktaVar4 = new kta(ma5Var3, ma5Var2, 1);
                if (z4) {
                    g68Var.a(new x1c(pnf.d, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, ktaVar4));
                }
                y1c[] y1cVarArr5 = y1c.b;
                boolean z5 = l3cVar.h() && p5c.c(l3cVar.l().b);
                ma5 ma5Var4 = new ma5() { // from class: o3c
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        int i15 = i6;
                        iic iicVar2 = iic.a;
                        l3c l3cVar2 = l3cVar;
                        switch (i15) {
                            case 0:
                                return Boolean.valueOf(!l3cVar2.B);
                            case 1:
                                t3c t3cVarB = l3c.b(l3cVar2.l().a, faf.d(0, l3cVar2.l().a.b.length()));
                                l3cVar2.c.invoke(t3cVarB);
                                long j5 = t3cVarB.b;
                                l3cVar2.w = new p5c(j5);
                                l3cVar2.u = t3c.a(l3cVar2.u, null, j5, 5);
                                l3cVar2.e(true);
                                return iicVar2;
                            default:
                                ma5 ma5Var5 = l3cVar2.g;
                                if (ma5Var5 != null) {
                                    ma5Var5.invoke();
                                }
                                return iicVar2;
                        }
                    }
                };
                Resources resources5 = context.getResources();
                kta ktaVar5 = new kta(ma5Var4, null, 1);
                if (z5) {
                    g68Var.a(new x1c(pnf.e, resources5.getString(R.string.autofill), 0, ktaVar5));
                }
                o1cVar.a();
                return iicVar;
        }
    }

    public /* synthetic */ fc4(pm5 pm5Var, String str, String str2, u69 u69Var) {
        this.a = 2;
        this.b = str;
        this.c = str2;
        this.d = u69Var;
    }

    public /* synthetic */ fc4(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ fc4(nh8 nh8Var, p09 p09Var, uv6 uv6Var) {
        this.a = 5;
        this.b = nh8Var;
        this.d = p09Var;
        this.c = uv6Var;
    }
}
