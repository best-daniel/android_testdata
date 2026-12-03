package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fia {
    public static final aaa a = new aaa(25);
    public static final u74 b = new u74(1);

    /* JADX WARN: Code duplicated, block: B:219:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:240:0x0633  */
    /* JADX WARN: Code duplicated, block: B:241:0x0644  */
    /* JADX WARN: Code duplicated, block: B:243:0x0648  */
    /* JADX WARN: Code duplicated, block: B:244:0x065b  */
    /* JADX WARN: Code duplicated, block: B:250:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:255:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:261:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:269:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:272:0x072b  */
    /* JADX WARN: Code duplicated, block: B:276:0x0747  */
    /* JADX WARN: Code duplicated, block: B:278:0x075a  */
    /* JADX WARN: Code duplicated, block: B:281:0x0768  */
    /* JADX WARN: Code duplicated, block: B:282:0x0775 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:283:0x0777  */
    /* JADX WARN: Code duplicated, block: B:286:0x0789  */
    /* JADX WARN: Code duplicated, block: B:288:0x079a  */
    /* JADX WARN: Code duplicated, block: B:290:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:291:0x07b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:292:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:295:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:297:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:299:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:300:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:302:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:303:0x080c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0881  */
    /* JADX WARN: Code duplicated, block: B:327:0x08a0  */
    /* JADX WARN: Code duplicated, block: B:328:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:334:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:337:0x08e5  */
    /* JADX WARN: Code duplicated, block: B:339:0x08eb  */
    /* JADX WARN: Code duplicated, block: B:343:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:346:0x0910  */
    /* JADX WARN: Code duplicated, block: B:350:0x0925  */
    /* JADX WARN: Code duplicated, block: B:354:0x0936  */
    /* JADX WARN: Code duplicated, block: B:357:0x0949  */
    /* JADX WARN: Code duplicated, block: B:358:0x094c  */
    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        int i3;
        eja ejaVar;
        zm1 zm1Var;
        tm1 tm1Var;
        gja gjaVar;
        boolean z;
        Function1 function1;
        boolean z2;
        Function1 function2;
        boolean z3;
        zm1 zm1Var2;
        boolean z4;
        final zia ziaVar;
        gja gjaVar2;
        Object tf6Var;
        dja djaVar;
        final int i4;
        tm1 tm1Var2;
        rca rcaVar;
        Object wf6Var;
        wf6 wf6Var2;
        final wf6 wf6Var3;
        zf6 zf6Var;
        float f;
        du9 du9Var;
        boolean z5;
        r08 r08Var;
        final int i5;
        boolean z6;
        Modifier modifierA;
        boolean z7;
        gja gjaVar3;
        r08 r08Var2;
        Modifier modifierJ;
        r08 r08Var3;
        boolean z8;
        zf6 zf6Var2;
        rca rcaVar2;
        zm1 zm1Var3;
        Object obj;
        Object obj2;
        rba rbaVar;
        rca rcaVar3;
        boolean z9;
        Function1 function3;
        boolean z10;
        Function1 function4;
        boolean zI;
        Object objS;
        boolean zI2;
        Object objS2;
        Modifier modifierC;
        Modifier modifierC2;
        Object obj3;
        Modifier modifierC3;
        Modifier modifierE;
        Modifier viaVar;
        zf6 zf6Var3;
        boolean zI3;
        Object objS3;
        Modifier modifierE2;
        boolean zI4;
        Object objS4;
        bb5 bb5Var;
        Object objK;
        Object obj4;
        q96 q96VarB;
        boolean zI5;
        Object objS5;
        boolean zI6;
        Object objS6;
        Modifier modifierD;
        an8 an8Var;
        String strJ;
        Object next;
        z80 z80Var2 = z80Var;
        du9 du9Var2 = z80Var2.b;
        rd6 rd6Var = z80Var2.d;
        g9c g9cVar = rd6Var.c;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2121227669);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? qc5Var.g(z80Var2) : qc5Var.i(z80Var2) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            iz2 iz2Var = z80Var2.a;
            LinkedHashMap linkedHashMap = iz2Var.b;
            r03 r03Var = (r03) linkedHashMap.get("axis");
            if (r03Var == null || (strJ = r03Var.j()) == null) {
                ejaVar = null;
            } else {
                eja.b.getClass();
                Iterator it = eja.e.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((eja) next).a.equals(strJ));
                ejaVar = (eja) next;
            }
            r03 r03Var2 = (r03) linkedHashMap.get("bottom_fade");
            Double dH = r03Var2 != null ? r03Var2.h() : null;
            r03 r03Var3 = (r03) linkedHashMap.get("bounce");
            Boolean boolB = r03Var3 != null ? r03Var3.b() : null;
            r03 r03Var4 = (r03) linkedHashMap.get("hide_local");
            String strJ2 = r03Var4 != null ? r03Var4.j() : null;
            r03 r03Var5 = (r03) linkedHashMap.get("offset_local");
            String strJ3 = r03Var5 != null ? r03Var5.j() : null;
            r03 r03Var6 = (r03) linkedHashMap.get("pin_bottom");
            Boolean boolB2 = r03Var6 != null ? r03Var6.b() : null;
            r03 r03Var7 = (r03) linkedHashMap.get("pin_slack");
            Double dH2 = r03Var7 != null ? r03Var7.h() : null;
            r03 r03Var8 = (r03) linkedHashMap.get("scroll_to_motion");
            gz2 gz2VarF = r03Var8 != null ? r03Var8.f() : null;
            r03 r03Var9 = (r03) linkedHashMap.get("top_fade");
            Double dH3 = r03Var9 != null ? r03Var9.h() : null;
            pc6 pc6Var = (pc6) qc5Var.k(sd6.a);
            boolean z11 = ejaVar == eja.H;
            an8 an8Var2 = an8.a;
            an8 an8Var3 = z11 ? an8.b : an8Var2;
            Object objS7 = qc5Var.S();
            Double d = dH3;
            j48 j48Var = s43.a;
            if (objS7 == j48Var) {
                objS7 = new zf6(z11 ? sf6.b : sf6.a);
                qc5Var.o0(objS7);
            }
            final zf6 zf6Var4 = (zf6) objS7;
            boolean zG = qc5Var.g(zf6Var4);
            Object objS8 = qc5Var.S();
            if (zG || objS8 == j48Var) {
                objS8 = new lia(zf6Var4);
                qc5Var.o0(objS8);
            }
            lia liaVar = (lia) objS8;
            gja gjaVarG = ojf.g(qc5Var);
            Boolean bool = boolB2;
            p24 p24Var = (p24) qc5Var.k(h63.h);
            y68 y68VarG = j.g(p24Var, qc5Var);
            boolean zG2 = qc5Var.g(gjaVarG);
            Object objS9 = qc5Var.S();
            if (zG2 || objS9 == j48Var) {
                objS9 = new zia(gjaVarG, new vz9(new e53(y68VarG, 13), 16));
                qc5Var.o0(objS9);
            }
            zia ziaVar2 = (zia) objS9;
            final float fC = p24Var.c();
            if (z11 != 0) {
                qc5Var.e0(-1638664046);
                qc5Var.q(false);
                zm1Var = null;
            } else {
                qc5Var.e0(1609708882);
                zm1Var = (zm1) qc5Var.k(jm1.a);
                qc5Var.q(false);
            }
            tm1 tm1Var3 = zm1Var != null ? zm1Var.d : null;
            boolean zI7 = qc5Var.i(rd6Var) | qc5Var.i(zf6Var4);
            Object objS10 = qc5Var.S();
            int i6 = 24;
            if (zI7 || objS10 == j48Var) {
                objS10 = new iq8(i6, rd6Var, zf6Var4);
                qc5Var.o0(objS10);
            }
            xze.c(zf6Var4, (Function1) objS10, qc5Var);
            if (zm1Var == null || tm1Var3 == null) {
                tm1Var = tm1Var3;
                gjaVar = gjaVarG;
                z = false;
                qc5Var.e0(-1638235625);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-1638409566);
                boolean zI8 = qc5Var.i(tm1Var3) | qc5Var.i(zm1Var) | qc5Var.i(zf6Var4) | qc5Var.g(gjaVarG);
                Object objS11 = qc5Var.S();
                if (zI8 || objS11 == j48Var) {
                    tm1 tm1Var4 = tm1Var3;
                    objS11 = new sr(tm1Var4, zm1Var, zf6Var4, gjaVarG, 19);
                    tm1Var = tm1Var4;
                    gjaVar = gjaVarG;
                    qc5Var.o0(objS11);
                } else {
                    tm1Var = tm1Var3;
                    gjaVar = gjaVarG;
                }
                xze.b(tm1Var, zf6Var4, (Function1) objS11, qc5Var);
                z = false;
                qc5Var.q(false);
            }
            dt0 dt0Var = rd6Var.a;
            if (z11 != 0) {
                qc5Var.e0(-1638129358);
                qc5Var.q(z);
                z2 = z;
                tm1Var = tm1Var;
                function1 = null;
            } else {
                qc5Var.e0(-1638098295);
                if (strJ3 == null) {
                    qc5Var.e0(-1638098296);
                    qc5Var.q(false);
                    z2 = false;
                    tm1Var = tm1Var;
                    function1 = null;
                } else {
                    qc5Var.e0(-1638098295);
                    boolean zI9 = qc5Var.i(dt0Var) | qc5Var.g(strJ3);
                    Object objS12 = qc5Var.S();
                    if (zI9 || objS12 == j48Var) {
                        objS12 = new ql1(dt0Var, strJ3, 4);
                        qc5Var.o0(objS12);
                    }
                    function1 = (Function1) objS12;
                    z2 = false;
                    qc5Var.q(false);
                }
                qc5Var.q(z2);
            }
            if (z11 != 0) {
                qc5Var.e0(-1637952037);
                qc5Var.q(z2);
                du9Var2 = du9Var2;
                function1 = function1;
                pc6Var = pc6Var;
                function2 = null;
            } else {
                qc5Var.e0(-1637863625);
                if (strJ2 == null) {
                    qc5Var.e0(-1637863626);
                    qc5Var.q(z2);
                    z3 = z2;
                    function2 = null;
                } else {
                    qc5Var.e0(-1637863625);
                    r28 r28Var = (r28) rd6Var.d.a.get("hide-on-scroll");
                    Map map = r28Var != null ? r28Var.c : cn4.a;
                    Double d2 = (Double) map.get("delta_threshold");
                    double dDoubleValue = d2 != null ? d2.doubleValue() : 4.0d;
                    Double d3 = (Double) map.get("top_threshold");
                    double dDoubleValue2 = d3 != null ? d3.doubleValue() : 24.0d;
                    boolean zI10 = qc5Var.i(zf6Var4) | qc5Var.c(dDoubleValue) | qc5Var.c(dDoubleValue2) | qc5Var.i(dt0Var) | qc5Var.g(strJ2);
                    Object objS13 = qc5Var.S();
                    if (zI10 || objS13 == j48Var) {
                        objS13 = new x18(zf6Var4, dDoubleValue, dDoubleValue2, dt0Var, strJ2);
                        qc5Var.o0(objS13);
                    }
                    function2 = (Function1) objS13;
                    z3 = false;
                    qc5Var.q(false);
                }
                qc5Var.q(z3);
            }
            vca vcaVar = z11 != 0 ? null : rd6Var.p;
            gp8 gp8VarB = ip8.b(qc5Var);
            if (rg6.d(boolB, Boolean.FALSE) || tm1Var != null) {
                gp8VarB = null;
            }
            boolean zG3 = qc5Var.g(gjaVar) | qc5Var.g(zf6Var4);
            Object objS14 = qc5Var.S();
            if (zG3 || objS14 == j48Var) {
                objS14 = new dja(gjaVar, zf6Var4);
                qc5Var.o0(objS14);
            }
            dja djaVar2 = (dja) objS14;
            boolean zG4 = qc5Var.g(gjaVar) | qc5Var.i(djaVar2);
            Object objS15 = qc5Var.S();
            if (zG4 || objS15 == j48Var) {
                objS15 = new sf9(gjaVar, djaVar2, null, 24);
                qc5Var.o0(objS15);
            }
            xze.f((bb5) objS15, qc5Var, djaVar2);
            boolean zG5 = qc5Var.g(gjaVar) | qc5Var.g(zm1Var);
            Object objS16 = qc5Var.S();
            if (zG5 || objS16 == j48Var) {
                gja gjaVar4 = gjaVar;
                zm1 zm1Var4 = zm1Var;
                boolean z12 = z11;
                zm1Var2 = zm1Var4;
                z4 = z12;
                ziaVar = ziaVar2;
                gjaVar2 = gjaVar4;
                final int i7 = 0;
                final int i8 = 1;
                tf6Var = new tf6(new xha(gjaVar, 0), new xha(gjaVar, 1), new xha(gjaVar, 2), new xha(gjaVar, 3), new o64(zm1Var4, z12, ziaVar2, gjaVar4, null), new xha(gjaVar2, 4), new ma5() { // from class: zha
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        boolean z13;
                        int i9 = i7;
                        zia ziaVar3 = ziaVar;
                        switch (i9) {
                            case 0:
                                z13 = ziaVar3.f;
                                break;
                            case 1:
                                return Boolean.valueOf(((xx3) ziaVar3.b.c) != null);
                            case 2:
                                z13 = ziaVar3.f;
                                break;
                            default:
                                z13 = ziaVar3.f;
                                break;
                        }
                        return Boolean.valueOf(z13);
                    }
                }, new ma5() { // from class: zha
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        boolean z13;
                        int i9 = i8;
                        zia ziaVar3 = ziaVar;
                        switch (i9) {
                            case 0:
                                z13 = ziaVar3.f;
                                break;
                            case 1:
                                return Boolean.valueOf(((xx3) ziaVar3.b.c) != null);
                            case 2:
                                z13 = ziaVar3.f;
                                break;
                            default:
                                z13 = ziaVar3.f;
                                break;
                        }
                        return Boolean.valueOf(z13);
                    }
                });
                qc5Var.o0(tf6Var);
            } else {
                tf6Var = objS16;
                ziaVar = ziaVar2;
                zm1Var2 = zm1Var;
                gjaVar2 = gjaVar;
                z4 = z11;
            }
            final tf6 tf6Var2 = (tf6) tf6Var;
            w28 w28Var = (z4 || gz2VarF == null) ? null : gz2VarF.a;
            if (w28Var == null) {
                qc5Var.e0(-1635458149);
                qc5Var.q(false);
                z4 = z4;
                function2 = function2;
                vcaVar = vcaVar;
                zm1Var2 = zm1Var2;
                djaVar = djaVar2;
                wf6Var2 = null;
                rcaVar = null;
                i4 = 2;
            } else {
                qc5Var.e0(-1635406007);
                Object objS17 = qc5Var.S();
                if (objS17 == j48Var) {
                    objS17 = xze.n(qc5Var);
                    qc5Var.o0(objS17);
                }
                xh3 xh3Var = (xh3) objS17;
                djaVar = djaVar2;
                long j = c28.j(qc5Var);
                boolean zG6 = qc5Var.g(gjaVar2) | qc5Var.g(ziaVar) | qc5Var.g(zf6Var4) | qc5Var.g(zm1Var2);
                Object objS18 = qc5Var.S();
                if (zG6 || objS18 == j48Var) {
                    if (zm1Var2 == null || (tm1Var2 = zm1Var2.d) == null) {
                        i4 = 2;
                        objS18 = new uia(gjaVar2, zf6Var4, new ma5() { // from class: zha
                            @Override // defpackage.ma5
                            public final Object invoke() {
                                boolean z13;
                                int i9 = i4;
                                zia ziaVar3 = ziaVar;
                                switch (i9) {
                                    case 0:
                                        z13 = ziaVar3.f;
                                        break;
                                    case 1:
                                        return Boolean.valueOf(((xx3) ziaVar3.b.c) != null);
                                    case 2:
                                        z13 = ziaVar3.f;
                                        break;
                                    default:
                                        z13 = ziaVar3.f;
                                        break;
                                }
                                return Boolean.valueOf(z13);
                            }
                        });
                    } else {
                        String str = zm1Var2.a;
                        str.getClass();
                        zf6Var4.getClass();
                        gjaVar2.getClass();
                        objS18 = new rm1(tm1Var2, str, zf6Var4, new uia(gjaVar2, zf6Var4, new bm1(10)));
                        i4 = 2;
                    }
                    qc5Var.o0(objS18);
                } else {
                    z4 = z4;
                    function2 = function2;
                    vcaVar = vcaVar;
                    zm1Var2 = zm1Var2;
                    djaVar = djaVar;
                    i4 = 2;
                }
                vf6 vf6Var = (vf6) objS18;
                boolean zG7 = qc5Var.g(w28Var) | qc5Var.g(xh3Var) | qc5Var.f(j) | qc5Var.g(vf6Var);
                Object objS19 = qc5Var.S();
                if (zG7 || objS19 == j48Var) {
                    uk3 uk3Var = t18.a;
                    rcaVar = null;
                    wf6Var = new wf6(t18.b(w28Var, null, 3), xh3Var, j, vf6Var);
                    qc5Var.o0(wf6Var);
                } else {
                    wf6Var = objS19;
                    rcaVar = null;
                }
                wf6Var2 = (wf6) wf6Var;
                qc5Var.q(false);
            }
            final Function1 function5 = function1;
            final Function1 function6 = function2;
            final vca vcaVar2 = vcaVar;
            final dja djaVar3 = djaVar;
            boolean zI11 = qc5Var.i(zf6Var4) | qc5Var.d(fC) | qc5Var.g(function5) | qc5Var.g(function6) | qc5Var.g(vcaVar2) | qc5Var.i(tf6Var2) | qc5Var.i(wf6Var2) | qc5Var.i(ziaVar) | qc5Var.i(djaVar3);
            Object objS20 = qc5Var.S();
            if (zI11 || objS20 == j48Var) {
                wf6Var3 = wf6Var2;
                final zia ziaVar3 = ziaVar;
                objS20 = new ma5() { // from class: cia
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        zf6 zf6Var5 = zf6Var4;
                        zf6Var5.p = fC;
                        zf6Var5.k = function5;
                        zf6Var5.l = function6;
                        zf6Var5.n = vcaVar2;
                        zf6Var5.b = tf6Var2;
                        zf6Var5.c = wf6Var3;
                        ziaVar3.g = new pk(0, djaVar3, dja.class, "publish", "publish()V", 0, 15);
                        return iic.a;
                    }
                };
                zf6Var = zf6Var4;
                f = fC;
                qc5Var.o0(objS20);
            } else {
                wf6Var3 = wf6Var2;
                f = fC;
                zf6Var = zf6Var4;
            }
            xze.j((ma5) objS20, qc5Var);
            pc6 pc6Var2 = pc6Var;
            if (pc6Var2.q) {
                du9Var = du9Var2;
            } else {
                du9Var = du9Var2;
                if (!rg6.d(du9Var.S, Boolean.TRUE)) {
                    z5 = false;
                }
                r08Var = r08.b;
                if (tm1Var == null || z5) {
                    i5 = 3;
                    z6 = false;
                    qc5Var.e0(-1634274569);
                    qc5Var.q(false);
                    modifierA = r08Var;
                } else {
                    qc5Var.e0(-1634215669);
                    if (z4) {
                        qc5Var.e0(-1634171246);
                        qc5Var.q(false);
                        modifierD = ziaVar.e;
                        i5 = 3;
                    } else {
                        qc5Var.e0(-1634095172);
                        ws6 ws6Var = pc6Var2.B;
                        boolean zI12 = qc5Var.i(ziaVar);
                        Object objS21 = qc5Var.S();
                        if (zI12 || objS21 == j48Var) {
                            i5 = 3;
                            objS21 = new ma5() { // from class: zha
                                @Override // defpackage.ma5
                                public final Object invoke() {
                                    boolean z13;
                                    int i9 = i5;
                                    zia ziaVar4 = ziaVar;
                                    switch (i9) {
                                        case 0:
                                            z13 = ziaVar4.f;
                                            break;
                                        case 1:
                                            return Boolean.valueOf(((xx3) ziaVar4.b.c) != null);
                                        case 2:
                                            z13 = ziaVar4.f;
                                            break;
                                        default:
                                            z13 = ziaVar4.f;
                                            break;
                                    }
                                    return Boolean.valueOf(z13);
                                }
                            };
                            qc5Var.o0(objS21);
                        } else {
                            i5 = 3;
                        }
                        modifierD = d7f.d(ws6Var, (ma5) objS21, qc5Var, 6);
                        qc5Var.q(false);
                    }
                    Modifier modifierE3 = modifierD.e(ziaVar.c);
                    if (((vv6) qc5Var.k(h63.n)) == vv6.b) {
                        an8Var = an8Var3;
                        boolean z13 = an8Var == an8Var2;
                        modifierA = mja.a(modifierE3, ziaVar, an8Var, gp8VarB, false, z13, ziaVar.b, null, 200);
                        z6 = false;
                        qc5Var.q(false);
                    } else {
                        an8Var = an8Var3;
                    }
                    modifierA = mja.a(modifierE3, ziaVar, an8Var, gp8VarB, false, z13, ziaVar.b, null, 200);
                    z6 = false;
                    qc5Var.q(false);
                }
                if (z5) {
                    z7 = z4;
                    modifierJ = o7f.c(r08Var, new rp(gjaVar2, z7));
                    gjaVar3 = gjaVar2;
                    r08Var2 = r08Var;
                } else {
                    z7 = z4;
                    if (z7) {
                        gja gjaVar5 = gjaVar2;
                        modifierJ = ojf.h(r08Var, gjaVar5, false, false, false, gp8VarB);
                        r08Var2 = r08Var;
                        gjaVar3 = gjaVar5;
                    } else {
                        gjaVar3 = gjaVar2;
                        r08Var2 = r08Var;
                        modifierJ = ojf.j(r08Var2, gjaVar3, gp8VarB, 24);
                    }
                }
                r28 r28Var2 = ipb.a;
                r08Var3 = r08Var2;
                Modifier modifier = modifierJ;
                Modifier modifier2 = modifierA;
                z8 = z7;
                zf6Var2 = zf6Var;
                float f2 = f;
                rcaVar2 = rcaVar;
                du9 du9Var3 = du9Var;
                gja gjaVar6 = gjaVar3;
                zm1Var3 = zm1Var2;
                Modifier modifierD2 = ipb.d(z80Var.b, z80Var.c, g9cVar, null, null, null, null, null, null, qc5Var, 0, 1016);
                if (z8 && zm1Var3 == null) {
                    obj = pc6Var2.s;
                } else {
                    obj = rcaVar2;
                }
                if (z8 && zm1Var3 == null) {
                    obj2 = pc6Var2.t;
                } else {
                    obj2 = rcaVar2;
                }
                rbaVar = (rba) qc5Var.k(oba.a);
                if (rbaVar != null || (obj == null && obj2 == null)) {
                    qc5Var.e0(-1632680549);
                    qc5Var.q(false);
                    rcaVar3 = rcaVar2;
                } else {
                    qc5Var.e0(-1632764249);
                    boolean zG8 = qc5Var.g(rbaVar);
                    Object objS22 = qc5Var.S();
                    if (zG8 || objS22 == j48Var) {
                        objS22 = new rca(rbaVar);
                        qc5Var.o0(objS22);
                    }
                    qc5Var.q(false);
                    rcaVar3 = (rca) objS22;
                }
                if (rcaVar3 != null) {
                    qc5Var.e0(-1632619200);
                    q96VarB = pc6Var2.u.b(q2b.k("bottom"));
                    zI5 = qc5Var.i(rcaVar3) | qc5Var.i(obj) | qc5Var.i(obj2) | qc5Var.i(q96VarB);
                    objS5 = qc5Var.S();
                    if (zI5 || objS5 == j48Var) {
                        t9 t9Var = new t9(rcaVar3, obj, obj2, q96VarB, 18);
                        qc5Var.o0(t9Var);
                        objS5 = t9Var;
                    }
                    xze.j((ma5) objS5, qc5Var);
                    zI6 = qc5Var.i(rcaVar3);
                    objS6 = qc5Var.S();
                    if (zI6 || objS6 == j48Var) {
                        objS6 = new pl1(rcaVar3, 3);
                        qc5Var.o0(objS6);
                    }
                    xze.c(rcaVar3, (Function1) objS6, qc5Var);
                    z9 = false;
                    qc5Var.q(false);
                } else {
                    z9 = false;
                    qc5Var.e0(-1632381833);
                    qc5Var.q(false);
                }
                function3 = a;
                if (zm1Var3 != null) {
                    qc5Var.e0(-1632310068);
                    qc5Var.q(z9);
                    function4 = zm1Var3.b;
                    z10 = false;
                } else if (rcaVar3 != null) {
                    qc5Var.e0(-1632239605);
                    zI = qc5Var.i(rcaVar3);
                    objS = qc5Var.S();
                    if (zI || objS == j48Var) {
                        objS = new pl1(rcaVar3, 4);
                        qc5Var.o0(objS);
                    }
                    function4 = (Function1) objS;
                    z10 = false;
                    qc5Var.q(false);
                } else {
                    z10 = false;
                    qc5Var.e0(-1632190346);
                    qc5Var.q(false);
                    function4 = function3;
                }
                if (zm1Var3 != null) {
                    qc5Var.e0(-1632083799);
                    qc5Var.q(z10);
                    function3 = zm1Var3.c;
                } else if (rcaVar3 != null) {
                    qc5Var.e0(-1632010236);
                    zI2 = qc5Var.i(rcaVar3);
                    objS2 = qc5Var.S();
                    if (zI2 || objS2 == j48Var) {
                        objS2 = new pl1(rcaVar3, 2);
                        qc5Var.o0(objS2);
                    }
                    function3 = (Function1) objS2;
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-1631954250);
                    qc5Var.q(false);
                }
                if (zm1Var3 != null) {
                    e21 e21Var = new e21(zm1Var3.c, 21);
                    modifierC = r08Var3;
                    modifierC2 = o7f.c(modifierC, e21Var);
                } else {
                    modifierC = r08Var3;
                    if (rcaVar3 != null) {
                        Modifier modifierC4 = oba.c(modifierC, rcaVar3, true);
                        modifierC4.getClass();
                        modifierC2 = o7f.c(modifierC4, new e21(rcaVar3, 20));
                    } else {
                        modifierC2 = modifierC;
                    }
                }
                if (rg6.d(bool, Boolean.TRUE) || z8) {
                    qc5Var.e0(-1631535534);
                    qc5Var.q(false);
                    obj3 = rcaVar2;
                } else {
                    qc5Var.e0(1609935689);
                    double dDoubleValue3 = dH2 != null ? dH2.doubleValue() : 0.0d;
                    boolean zG9 = qc5Var.g(gjaVar6);
                    Object objS23 = qc5Var.S();
                    if (zG9 || objS23 == j48Var) {
                        objS23 = new hia(gjaVar6);
                        qc5Var.o0(objS23);
                    }
                    hia hiaVar = (hia) objS23;
                    boolean zG10 = qc5Var.g(gjaVar6) | qc5Var.i(hiaVar) | qc5Var.c(dDoubleValue3) | qc5Var.d(f2);
                    Object objS24 = qc5Var.S();
                    if (zG10 || objS24 == j48Var) {
                        objS24 = new eia(gjaVar6, hiaVar, dDoubleValue3, f2, null);
                        obj3 = hiaVar;
                        qc5Var.o0(objS24);
                    } else {
                        obj3 = hiaVar;
                    }
                    xze.f((bb5) objS24, qc5Var, obj3);
                    qc5Var.q(false);
                }
                z80Var2 = z80Var;
                Modifier modifierE4 = z80Var2.f.e(modifierC2).e(modifierD2).e(m8b.c);
                if (obj3 != null) {
                    modifierC3 = o7f.c(modifierC, new e21(obj3, 22));
                } else {
                    modifierC3 = modifierC;
                }
                modifierE = modifierE4.e(modifierC3);
                if (d == null || dH != null) {
                    i3 = 25;
                    modifierE = xye.c(w2f.e(modifierE, new aaa(26)), new iq8(i3, d, dH));
                } else {
                    i3 = 25;
                }
                Modifier modifierE5 = ppb.d(modifierE.e(modifier2)).e(modifier);
                if (wf6Var3 == null) {
                    viaVar = modifierC;
                    zf6Var3 = zf6Var2;
                } else {
                    zf6Var3 = zf6Var2;
                    viaVar = new via(zf6Var3);
                }
                zI3 = qc5Var.i(liaVar);
                objS3 = qc5Var.S();
                if (zI3 || objS3 == j48Var) {
                    objS3 = new b9a(liaVar, 4);
                    qc5Var.o0(objS3);
                }
                Modifier modifierE6 = saf.e(viaVar, (Function1) objS3);
                if (rcaVar3 != null) {
                    modifierC = oba.c(modifierC, rcaVar3, false);
                }
                modifierE2 = modifierE6.e(modifierC);
                zI4 = qc5Var.i(zf6Var3);
                objS4 = qc5Var.S();
                if (zI4 || objS4 == j48Var) {
                    objS4 = new cs5(zf6Var3, 14);
                    qc5Var.o0(objS4);
                }
                bb5Var = (bb5) objS4;
                if (!z8) {
                    modifierE2 = o7f.c(modifierE2, new f21(7, function4, function3, bb5Var));
                }
                Modifier modifier3 = modifierE2;
                objK = qc5Var.k(sd6.e);
                if (objK == null) {
                    obj4 = liaVar;
                } else {
                    obj4 = objK;
                }
                ppb.a(du9Var3, g9cVar, xse.k(-1113927129, new vn(liaVar, obj4, z8, modifierE5, modifier3, iz2Var, 6), qc5Var), qc5Var, 384);
            }
            z5 = true;
            r08Var = r08.b;
            if (tm1Var == null) {
                i5 = 3;
                z6 = false;
                qc5Var.e0(-1634274569);
                qc5Var.q(false);
                modifierA = r08Var;
            } else {
                i5 = 3;
                z6 = false;
                qc5Var.e0(-1634274569);
                qc5Var.q(false);
                modifierA = r08Var;
            }
            if (z5) {
                z7 = z4;
                modifierJ = o7f.c(r08Var, new rp(gjaVar2, z7));
                gjaVar3 = gjaVar2;
                r08Var2 = r08Var;
            } else {
                z7 = z4;
                if (z7) {
                    gja gjaVar7 = gjaVar2;
                    modifierJ = ojf.h(r08Var, gjaVar7, false, false, false, gp8VarB);
                    r08Var2 = r08Var;
                    gjaVar3 = gjaVar7;
                } else {
                    gjaVar3 = gjaVar2;
                    r08Var2 = r08Var;
                    modifierJ = ojf.j(r08Var2, gjaVar3, gp8VarB, 24);
                }
            }
            r28 r28Var3 = ipb.a;
            r08Var3 = r08Var2;
            Modifier modifier4 = modifierJ;
            Modifier modifier5 = modifierA;
            z8 = z7;
            zf6Var2 = zf6Var;
            float f3 = f;
            rcaVar2 = rcaVar;
            du9 du9Var4 = du9Var;
            gja gjaVar8 = gjaVar3;
            zm1Var3 = zm1Var2;
            Modifier modifierD3 = ipb.d(z80Var.b, z80Var.c, g9cVar, null, null, null, null, null, null, qc5Var, 0, 1016);
            if (z8) {
                obj = rcaVar2;
            } else {
                obj = rcaVar2;
            }
            if (z8) {
                obj2 = rcaVar2;
            } else {
                obj2 = rcaVar2;
            }
            rbaVar = (rba) qc5Var.k(oba.a);
            if (rbaVar != null) {
                qc5Var.e0(-1632680549);
                qc5Var.q(false);
                rcaVar3 = rcaVar2;
            } else {
                qc5Var.e0(-1632680549);
                qc5Var.q(false);
                rcaVar3 = rcaVar2;
            }
            if (rcaVar3 != null) {
                qc5Var.e0(-1632619200);
                q96VarB = pc6Var2.u.b(q2b.k("bottom"));
                zI5 = qc5Var.i(rcaVar3) | qc5Var.i(obj) | qc5Var.i(obj2) | qc5Var.i(q96VarB);
                objS5 = qc5Var.S();
                if (zI5) {
                    t9 t9Var2 = new t9(rcaVar3, obj, obj2, q96VarB, 18);
                    qc5Var.o0(t9Var2);
                    objS5 = t9Var2;
                } else {
                    t9 t9Var3 = new t9(rcaVar3, obj, obj2, q96VarB, 18);
                    qc5Var.o0(t9Var3);
                    objS5 = t9Var3;
                }
                xze.j((ma5) objS5, qc5Var);
                zI6 = qc5Var.i(rcaVar3);
                objS6 = qc5Var.S();
                if (zI6) {
                    objS6 = new pl1(rcaVar3, 3);
                    qc5Var.o0(objS6);
                } else {
                    objS6 = new pl1(rcaVar3, 3);
                    qc5Var.o0(objS6);
                }
                xze.c(rcaVar3, (Function1) objS6, qc5Var);
                z9 = false;
                qc5Var.q(false);
            } else {
                z9 = false;
                qc5Var.e0(-1632381833);
                qc5Var.q(false);
            }
            function3 = a;
            if (zm1Var3 != null) {
                qc5Var.e0(-1632310068);
                qc5Var.q(z9);
                function4 = zm1Var3.b;
                z10 = false;
            } else if (rcaVar3 != null) {
                qc5Var.e0(-1632239605);
                zI = qc5Var.i(rcaVar3);
                objS = qc5Var.S();
                if (zI) {
                    objS = new pl1(rcaVar3, 4);
                    qc5Var.o0(objS);
                } else {
                    objS = new pl1(rcaVar3, 4);
                    qc5Var.o0(objS);
                }
                function4 = (Function1) objS;
                z10 = false;
                qc5Var.q(false);
            } else {
                z10 = false;
                qc5Var.e0(-1632190346);
                qc5Var.q(false);
                function4 = function3;
            }
            if (zm1Var3 != null) {
                qc5Var.e0(-1632083799);
                qc5Var.q(z10);
                function3 = zm1Var3.c;
            } else if (rcaVar3 != null) {
                qc5Var.e0(-1632010236);
                zI2 = qc5Var.i(rcaVar3);
                objS2 = qc5Var.S();
                if (zI2) {
                    objS2 = new pl1(rcaVar3, 2);
                    qc5Var.o0(objS2);
                } else {
                    objS2 = new pl1(rcaVar3, 2);
                    qc5Var.o0(objS2);
                }
                function3 = (Function1) objS2;
                qc5Var.q(false);
            } else {
                qc5Var.e0(-1631954250);
                qc5Var.q(false);
            }
            if (zm1Var3 != null) {
                e21 e21Var2 = new e21(zm1Var3.c, 21);
                modifierC = r08Var3;
                modifierC2 = o7f.c(modifierC, e21Var2);
            } else {
                modifierC = r08Var3;
                if (rcaVar3 != null) {
                    Modifier modifierC5 = oba.c(modifierC, rcaVar3, true);
                    modifierC5.getClass();
                    modifierC2 = o7f.c(modifierC5, new e21(rcaVar3, 20));
                } else {
                    modifierC2 = modifierC;
                }
            }
            if (rg6.d(bool, Boolean.TRUE)) {
                qc5Var.e0(-1631535534);
                qc5Var.q(false);
                obj3 = rcaVar2;
            } else {
                qc5Var.e0(-1631535534);
                qc5Var.q(false);
                obj3 = rcaVar2;
            }
            z80Var2 = z80Var;
            Modifier modifierE7 = z80Var2.f.e(modifierC2).e(modifierD3).e(m8b.c);
            if (obj3 != null) {
                modifierC3 = o7f.c(modifierC, new e21(obj3, 22));
            } else {
                modifierC3 = modifierC;
            }
            modifierE = modifierE7.e(modifierC3);
            if (d == null) {
                i3 = 25;
                modifierE = xye.c(w2f.e(modifierE, new aaa(26)), new iq8(i3, d, dH));
            } else {
                i3 = 25;
                modifierE = xye.c(w2f.e(modifierE, new aaa(26)), new iq8(i3, d, dH));
            }
            Modifier modifierE8 = ppb.d(modifierE.e(modifier5)).e(modifier4);
            if (wf6Var3 == null) {
                viaVar = modifierC;
                zf6Var3 = zf6Var2;
            } else {
                zf6Var3 = zf6Var2;
                viaVar = new via(zf6Var3);
            }
            zI3 = qc5Var.i(liaVar);
            objS3 = qc5Var.S();
            if (zI3) {
                objS3 = new b9a(liaVar, 4);
                qc5Var.o0(objS3);
            } else {
                objS3 = new b9a(liaVar, 4);
                qc5Var.o0(objS3);
            }
            Modifier modifierE9 = saf.e(viaVar, (Function1) objS3);
            if (rcaVar3 != null) {
                modifierC = oba.c(modifierC, rcaVar3, false);
            }
            modifierE2 = modifierE9.e(modifierC);
            zI4 = qc5Var.i(zf6Var3);
            objS4 = qc5Var.S();
            if (zI4) {
                objS4 = new cs5(zf6Var3, 14);
                qc5Var.o0(objS4);
            } else {
                objS4 = new cs5(zf6Var3, 14);
                qc5Var.o0(objS4);
            }
            bb5Var = (bb5) objS4;
            if (!z8) {
                modifierE2 = o7f.c(modifierE2, new f21(7, function4, function3, bb5Var));
            }
            Modifier modifier6 = modifierE2;
            objK = qc5Var.k(sd6.e);
            if (objK == null) {
                obj4 = liaVar;
            } else {
                obj4 = objK;
            }
            ppb.a(du9Var4, g9cVar, xse.k(-1113927129, new vn(liaVar, obj4, z8, modifierE8, modifier6, iz2Var, 6), qc5Var), qc5Var, 384);
        } else {
            i3 = 25;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var2, i, i3);
        }
    }

    public static final int b(gja gjaVar) {
        gjaVar.getClass();
        if (gjaVar.f() == Integer.MAX_VALUE) {
            return 0;
        }
        return gjaVar.f();
    }
}
