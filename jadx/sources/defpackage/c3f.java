package defpackage;

import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.pickle.client.interpreter.compile.UiDefinitionCompileError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c3f {
    /* JADX WARN: Code duplicated, block: B:130:0x0371  */
    /* JADX WARN: Code duplicated, block: B:131:0x0375  */
    /* JADX WARN: Code duplicated, block: B:134:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:135:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:138:0x0426  */
    /* JADX WARN: Code duplicated, block: B:139:0x042a  */
    /* JADX WARN: Code duplicated, block: B:142:0x0447  */
    /* JADX WARN: Code duplicated, block: B:144:0x0451  */
    /* JADX WARN: Code duplicated, block: B:146:0x0483  */
    /* JADX WARN: Code duplicated, block: B:149:0x0494  */
    /* JADX WARN: Code duplicated, block: B:150:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:153:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:155:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:159:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:162:0x052d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0531  */
    /* JADX WARN: Code duplicated, block: B:167:0x0572  */
    /* JADX WARN: Code duplicated, block: B:170:0x0582  */
    /* JADX WARN: Code duplicated, block: B:171:0x058a  */
    /* JADX WARN: Code duplicated, block: B:174:0x0599  */
    /* JADX WARN: Code duplicated, block: B:176:0x059e  */
    /* JADX WARN: Code duplicated, block: B:180:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:183:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:184:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:188:0x0616  */
    /* JADX WARN: Code duplicated, block: B:204:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00cc  */
    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        Object kl1Var;
        int i3;
        nl1 nl1Var;
        double d;
        ArrayList arrayList;
        double d2;
        char c;
        double dM;
        z80 z80Var2;
        boolean z;
        nl1 nl1Var2;
        int i4;
        double d3;
        boolean z2;
        r08 r08Var;
        Modifier modifierA;
        gp8 gp8Var;
        f63 f63Var;
        fs0 fs0Var;
        float f;
        Function1 function1;
        int size;
        int i5;
        final int i6;
        Object obj;
        int i7;
        int i8;
        ll1 ll1Var;
        final float f2;
        final float f3;
        y68 y68VarG;
        Object objS;
        c89 c89VarI;
        o89 o89Var;
        int i9;
        final boolean z3;
        final Function1 function2;
        boolean zH;
        Object objS2;
        f63 f63Var2;
        boolean zD;
        Object objS3;
        Modifier modifierQ;
        c89 c89Var;
        boolean zG;
        Object objS4;
        List list;
        boolean zI;
        Object objS5;
        b bVar;
        Double dE;
        List listM;
        String strValueOf;
        b bVar2;
        fs0 fs0Var2 = mm5.a;
        iz2 iz2Var = z80Var.a;
        rd6 rd6Var = z80Var.d;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1779744365);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? qc5Var2.g(z80Var) : qc5Var2.i(z80Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 3) != 2)) {
            bh1 bh1Var = new bh1(iz2Var, 1);
            nr4 nr4Var = z80Var.c;
            List list2 = iz2Var.e;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list2.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    kv2.s();
                    throw null;
                }
                iz2 iz2Var2 = (iz2) next;
                ns9 ns9Var = iz2Var2.h;
                if (ns9Var == null) {
                    listM = kv2.m(new ll1(String.valueOf(i10), iz2Var2, nr4Var.b, null));
                } else {
                    List listP = pd6.p(ns9Var, nr4Var);
                    iz2 iz2Var3 = iz2Var2.o;
                    if (iz2Var3 != null) {
                        iz2Var2 = iz2Var3;
                    }
                    sa6 sa6VarJ = kv2.j(listP);
                    ArrayList arrayList3 = new ArrayList(kv2.d(sa6VarJ, 10));
                    Iterator it2 = sa6VarJ.iterator();
                    while (((ra6) it2).d) {
                        int iNextInt = ((xp1) it2).nextInt();
                        Iterator it3 = it2;
                        String str = ns9Var.c;
                        if (str == null) {
                            strValueOf = String.valueOf(iNextInt);
                        } else {
                            c cVarF = sd6.f((b) listP.get(iNextInt));
                            strValueOf = (cVarF == null || (bVar2 = (b) cVarF.get(str)) == null) ? null : sd6.g(bVar2);
                            if (strValueOf == null) {
                                strValueOf = String.valueOf(iNextInt);
                            }
                        }
                        List list3 = listP;
                        arrayList3.add(new ll1(i10 + ":" + strValueOf, iz2Var2, nr4Var.f(ns9Var.b, (b) listP.get(iNextInt), iNextInt, list3.size()).b, strValueOf));
                        it2 = it3;
                        i10 = i10;
                        listP = list3;
                        ns9Var = ns9Var;
                        fs0Var2 = fs0Var2;
                    }
                    listM = arrayList3;
                }
                fs0 fs0Var3 = fs0Var2;
                ov2.A(arrayList2, listM);
                i10 = i11;
                it = it;
                fs0Var2 = fs0Var3;
            }
            fs0 fs0Var4 = fs0Var2;
            Double dB = ((pif) bh1Var.e).b(nr4Var);
            double dDoubleValue = dB != null ? dB.doubleValue() : 0.0d;
            cg7 cg7VarE = rd6Var.a.e((String) bh1Var.d);
            clb clbVar = cg7VarE != null ? cg7VarE.a : null;
            ((obb) rd6Var.v).k();
            int iDoubleValue = (clbVar == null || (bVar = (b) clbVar.getValue()) == null || (dE = sd6.e(bVar)) == null) ? 0 : (int) dE.doubleValue();
            Double d4 = (Double) bh1Var.b;
            double dDoubleValue2 = d4 != null ? d4.doubleValue() : 94.0d;
            Double d5 = (Double) bh1Var.a;
            double dDoubleValue3 = d5 != null ? d5.doubleValue() : 117.0d;
            Double d6 = (Double) bh1Var.h;
            double dDoubleValue4 = d6 != null ? d6.doubleValue() : 11.0d;
            Double d7 = (Double) bh1Var.c;
            double dDoubleValue5 = d7 != null ? d7.doubleValue() : 8.0d;
            Double d8 = (Double) bh1Var.g;
            double dDoubleValue6 = d8 != null ? d8.doubleValue() : 0.829d;
            Double d9 = (Double) bh1Var.f;
            double dDoubleValue7 = d9 != null ? d9.doubleValue() : 0.6d;
            nf4 nf4Var = h63.h;
            y68 y68VarG2 = j.g(qc5Var2.k(nf4Var), qc5Var2);
            Object objS6 = qc5Var2.S();
            j48 j48Var = s43.a;
            if (objS6 == j48Var) {
                objS6 = new nl1(new iq(y68VarG2, 4));
                qc5Var2.o0(objS6);
            }
            nl1 nl1Var3 = (nl1) objS6;
            gp8 gp8VarB = ip8.b(qc5Var2);
            float fC = ((p24) qc5Var2.k(nf4Var)).c();
            boolean zE = bpf.e(qc5Var2);
            ol5 ol5VarH = fld.h(qc5Var2);
            nf4 nf4Var2 = sd6.a;
            List list4 = ((pc6) qc5Var2.k(nf4Var2)).c;
            Integer numValueOf = Integer.valueOf(iDoubleValue);
            boolean zI2 = qc5Var2.i(nl1Var3) | qc5Var2.e(iDoubleValue) | qc5Var2.i(arrayList2) | qc5Var2.c(dDoubleValue) | qc5Var2.c(dDoubleValue2) | qc5Var2.c(dDoubleValue6) | qc5Var2.c(dDoubleValue4) | qc5Var2.d(fC) | qc5Var2.h(zE);
            double d10 = dDoubleValue;
            Object objS7 = qc5Var2.S();
            if (zI2 || objS7 == j48Var) {
                i3 = iDoubleValue;
                nl1Var = nl1Var3;
                d = dDoubleValue2;
                kl1Var = new kl1(nl1Var, i3, arrayList2, d10, d, dDoubleValue6, dDoubleValue4, fC, zE, null);
                arrayList = arrayList2;
                d2 = dDoubleValue6;
                qc5Var2.o0(kl1Var);
            } else {
                kl1Var = objS7;
                i3 = iDoubleValue;
                arrayList = arrayList2;
                nl1Var = nl1Var3;
                d2 = dDoubleValue6;
                d = dDoubleValue2;
            }
            xze.f((bb5) kl1Var, qc5Var2, numValueOf);
            boolean zI3 = qc5Var2.i(ol5VarH) | qc5Var2.i(rd6Var) | qc5Var2.i(bh1Var) | qc5Var2.i(iz2Var) | qc5Var2.i(nr4Var);
            Object objS8 = qc5Var2.S();
            if (zI3 || objS8 == j48Var) {
                c = 4;
                ec ecVar = new ec(ol5VarH, rd6Var, bh1Var, iz2Var, nr4Var, 3);
                qc5Var2.o0(ecVar);
                objS8 = ecVar;
            } else {
                c = 4;
            }
            Function1 function3 = (Function1) objS8;
            r28 r28Var = (r28) rd6Var.d.a.get("press-scale");
            if (r28Var != null) {
                uk3 uk3Var = t18.a;
                dM = t18.m(r28Var);
            } else {
                dM = 0.0d;
            }
            boolean z4 = ((vv6) qc5Var2.k(h63.n)) != vv6.b;
            if (((pc6) qc5Var2.k(nf4Var2)).q) {
                z80Var2 = z80Var;
            } else {
                z80Var2 = z80Var;
                if (!rg6.d(z80Var2.b.S, Boolean.TRUE)) {
                    z = false;
                }
                Modifier modifier = z80Var2.f;
                r28 r28Var2 = ipb.a;
                nl1Var2 = nl1Var;
                i4 = i3;
                d3 = d;
                z2 = z;
                qc5Var = qc5Var2;
                Modifier modifierE = modifier.e(ipb.d(z80Var2.b, nr4Var, rd6Var.c, null, null, null, null, null, null, qc5Var2, 0, 1016));
                float f4 = (float) dDoubleValue3;
                Modifier modifierF = m8b.f(modifierE, f4);
                r08Var = r08.b;
                if (z2) {
                    modifierA = r08Var;
                    gp8Var = gp8VarB;
                } else {
                    zia ziaVar = nl1Var2.f;
                    modifierA = mja.a(ziaVar.c, ziaVar, an8.b, gp8VarB, false, z4, ziaVar.b, null, 200);
                    gp8Var = gp8VarB;
                }
                Modifier modifierD = ppb.d(modifierF.e(modifierA));
                js7 js7VarC = my0.c(fs0Var4, false);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierD);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                nr nrVar = l43.f;
                bjf.j(nrVar, qc5Var, js7VarC);
                nr nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var, gx8VarM);
                Integer numValueOf2 = Integer.valueOf(iHashCode);
                nr nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var, numValueOf2);
                e43 e43Var = l43.h;
                bjf.i(qc5Var, e43Var);
                fs0Var = fs0Var4;
                nr nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var, modifierF2);
                f = f4;
                Modifier modifierC = o7f.c(ip8.a(r08Var, gp8Var), new e21(nl1Var2, 4));
                function1 = function3;
                z1a z1aVarA = y1a.a(new z30((float) dDoubleValue4, true, new oq3(14)), mm5.z1, qc5Var, 48);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF3 = gjf.f(qc5Var, modifierC);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar, qc5Var, z1aVarA);
                bjf.j(nrVar2, qc5Var, gx8VarM2);
                ih1.o(iHashCode2, qc5Var, nrVar3, qc5Var, e43Var);
                bjf.j(nrVar4, qc5Var, modifierF3);
                qc5Var.e0(-1796088290);
                size = arrayList.size();
                i5 = 0;
                i6 = 0;
                while (i5 < size) {
                    obj = arrayList.get(i5);
                    i7 = i5 + 1;
                    i8 = i6 + 1;
                    if (i6 >= 0) {
                        kv2.s();
                        throw null;
                    }
                    ll1Var = (ll1) obj;
                    qc5Var.c0(1791419342, ll1Var.a);
                    double dMin = Math.min(Math.abs(d10 - ((double) i6)), 1.0d);
                    f2 = (float) (1.0d - ((1.0d - d2) * dMin));
                    f3 = (float) (1.0d - ((1.0d - dDoubleValue7) * dMin));
                    y68VarG = j.g(Float.valueOf(f3), qc5Var);
                    objS = qc5Var.S();
                    if (objS == j48Var) {
                        objS = new iq(y68VarG, 5);
                        qc5Var.o0(objS);
                    }
                    ma5 ma5Var = (ma5) objS;
                    c89VarI = ppb.i(qc5Var);
                    if (r28Var != null) {
                        c89VarI.getClass();
                        o89Var = new o89(r28Var, c89VarI.b(), c89VarI.c());
                    } else {
                        o89Var = null;
                    }
                    double d11 = dDoubleValue5;
                    qn5 qn5Var = new qn5(d11, dDoubleValue5, dDoubleValue5, dDoubleValue5);
                    i9 = i4;
                    if (i6 == i9) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    r28 r28Var3 = r28Var;
                    i4 = i9;
                    double d12 = f2;
                    int i12 = size;
                    double d13 = d3;
                    Modifier modifierM = m8b.m(r08Var, (float) (d13 * d12), (float) (dDoubleValue3 * d12));
                    function2 = function1;
                    zH = qc5Var.h(z3) | qc5Var.g(function2) | qc5Var.e(i6);
                    objS2 = qc5Var.S();
                    if (zH || objS2 == j48Var) {
                        objS2 = new Function1() { // from class: il1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                eua euaVar = (eua) obj2;
                                euaVar.getClass();
                                cua.g(euaVar, 0);
                                cua.h(euaVar, z3);
                                cua.b(euaVar, new hl1(function2, i6, 0));
                                return iic.a;
                            }
                        };
                        qc5Var.o0(objS2);
                    }
                    Modifier modifierB = sta.b(modifierM, true, (Function1) objS2);
                    js7 js7VarC2 = my0.c(mm5.g, false);
                    int iHashCode3 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM3 = qc5Var.m();
                    Modifier modifierF4 = gjf.f(qc5Var, modifierB);
                    m43.r.getClass();
                    f63Var2 = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
                    } else {
                        qc5Var.r0();
                    }
                    nr nrVar5 = l43.f;
                    bjf.j(nrVar5, qc5Var, js7VarC2);
                    nr nrVar6 = l43.e;
                    bjf.j(nrVar6, qc5Var, gx8VarM3);
                    Integer numValueOf3 = Integer.valueOf(iHashCode3);
                    nr nrVar7 = l43.g;
                    bjf.j(nrVar7, qc5Var, numValueOf3);
                    e43 e43Var2 = l43.h;
                    bjf.i(qc5Var, e43Var2);
                    nr nrVar8 = l43.d;
                    bjf.j(nrVar8, qc5Var, modifierF4);
                    float f5 = (float) d13;
                    d3 = d13;
                    float f6 = f;
                    Modifier modifierM2 = m8b.m(r08Var, f5, f6);
                    zD = qc5Var.d(f2) | qc5Var.d(f3);
                    f = f6;
                    objS3 = qc5Var.S();
                    if (zD || objS3 == j48Var) {
                        objS3 = new Function1() { // from class: jl1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                fw9 fw9Var = (fw9) obj2;
                                fw9Var.getClass();
                                float f7 = f2;
                                fw9Var.m(f7);
                                fw9Var.n(f7);
                                c28.n(fw9Var, f3);
                                fw9Var.v(icf.a(0.0f, 1.0f));
                                return iic.a;
                            }
                        };
                        qc5Var.o0(objS3);
                    }
                    Modifier modifierE2 = w2f.e(modifierM2, (Function1) objS3);
                    if (o89Var != null) {
                        modifierQ = c28.q(r08Var, o89Var, false, null, 6);
                    } else {
                        modifierQ = r08Var;
                    }
                    Modifier modifierA2 = acf.a(modifierE2.e(modifierQ), qn5Var.a());
                    if (o89Var != null) {
                        c89Var = c89VarI;
                    } else {
                        c89Var = null;
                    }
                    zG = qc5Var.g(function2) | qc5Var.e(i6);
                    objS4 = qc5Var.S();
                    if (zG || objS4 == j48Var) {
                        objS4 = new hl1(function2, i6, 1);
                        qc5Var.o0(objS4);
                    }
                    Modifier modifierF5 = ppb.f(modifierA2, qn5Var, true, false, c89Var, dM, null, null, false, (ma5) objS4, 480);
                    fs0 fs0Var5 = fs0Var;
                    js7 js7VarC3 = my0.c(fs0Var5, false);
                    r08 r08Var2 = r08Var;
                    int iHashCode4 = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM4 = qc5Var.m();
                    Modifier modifierF6 = gjf.f(qc5Var, modifierF5);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var2);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar5, qc5Var, js7VarC3);
                    bjf.j(nrVar6, qc5Var, gx8VarM4);
                    ih1.o(iHashCode4, qc5Var, nrVar7, qc5Var, e43Var2);
                    bjf.j(nrVar8, qc5Var, modifierF6);
                    list = list4;
                    zI = qc5Var.i(ll1Var) | qc5Var.i(list);
                    objS5 = qc5Var.S();
                    if (zI || objS5 == j48Var) {
                        objS5 = new o1(21, ll1Var, list);
                        qc5Var.o0(objS5);
                    }
                    sd6.a((Function1) objS5, xse.k(2078998061, new yl1(12, ma5Var, ll1Var), qc5Var), qc5Var, 48);
                    hh3.x(qc5Var, true, true, false);
                    function1 = function2;
                    list4 = list;
                    r08Var = r08Var2;
                    fs0Var = fs0Var5;
                    dDoubleValue5 = d11;
                    r28Var = r28Var3;
                    i6 = i8;
                    size = i12;
                    i5 = i7;
                    arrayList = arrayList;
                }
                hh3.x(qc5Var, false, true, true);
            }
            z = true;
            Modifier modifier2 = z80Var2.f;
            r28 r28Var4 = ipb.a;
            nl1Var2 = nl1Var;
            i4 = i3;
            d3 = d;
            z2 = z;
            qc5Var = qc5Var2;
            Modifier modifierE3 = modifier2.e(ipb.d(z80Var2.b, nr4Var, rd6Var.c, null, null, null, null, null, null, qc5Var2, 0, 1016));
            float f7 = (float) dDoubleValue3;
            Modifier modifierF7 = m8b.f(modifierE3, f7);
            r08Var = r08.b;
            if (z2) {
                modifierA = r08Var;
                gp8Var = gp8VarB;
            } else {
                zia ziaVar2 = nl1Var2.f;
                modifierA = mja.a(ziaVar2.c, ziaVar2, an8.b, gp8VarB, false, z4, ziaVar2.b, null, 200);
                gp8Var = gp8VarB;
            }
            Modifier modifierD2 = ppb.d(modifierF7.e(modifierA));
            js7 js7VarC4 = my0.c(fs0Var4, false);
            int iHashCode5 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM5 = qc5Var.m();
            Modifier modifierF8 = gjf.f(qc5Var, modifierD2);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar9 = l43.f;
            bjf.j(nrVar9, qc5Var, js7VarC4);
            nr nrVar10 = l43.e;
            bjf.j(nrVar10, qc5Var, gx8VarM5);
            Integer numValueOf4 = Integer.valueOf(iHashCode5);
            nr nrVar11 = l43.g;
            bjf.j(nrVar11, qc5Var, numValueOf4);
            e43 e43Var3 = l43.h;
            bjf.i(qc5Var, e43Var3);
            fs0Var = fs0Var4;
            nr nrVar12 = l43.d;
            bjf.j(nrVar12, qc5Var, modifierF8);
            f = f7;
            Modifier modifierC2 = o7f.c(ip8.a(r08Var, gp8Var), new e21(nl1Var2, 4));
            function1 = function3;
            z1a z1aVarA2 = y1a.a(new z30((float) dDoubleValue4, true, new oq3(14)), mm5.z1, qc5Var, 48);
            int iHashCode6 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM6 = qc5Var.m();
            Modifier modifierF9 = gjf.f(qc5Var, modifierC2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar9, qc5Var, z1aVarA2);
            bjf.j(nrVar10, qc5Var, gx8VarM6);
            ih1.o(iHashCode6, qc5Var, nrVar11, qc5Var, e43Var3);
            bjf.j(nrVar12, qc5Var, modifierF9);
            qc5Var.e0(-1796088290);
            size = arrayList.size();
            i5 = 0;
            i6 = 0;
            while (i5 < size) {
                obj = arrayList.get(i5);
                i7 = i5 + 1;
                i8 = i6 + 1;
                if (i6 >= 0) {
                    kv2.s();
                    throw null;
                }
                ll1Var = (ll1) obj;
                qc5Var.c0(1791419342, ll1Var.a);
                double dMin2 = Math.min(Math.abs(d10 - ((double) i6)), 1.0d);
                f2 = (float) (1.0d - ((1.0d - d2) * dMin2));
                f3 = (float) (1.0d - ((1.0d - dDoubleValue7) * dMin2));
                y68VarG = j.g(Float.valueOf(f3), qc5Var);
                objS = qc5Var.S();
                if (objS == j48Var) {
                    objS = new iq(y68VarG, 5);
                    qc5Var.o0(objS);
                }
                ma5 ma5Var2 = (ma5) objS;
                c89VarI = ppb.i(qc5Var);
                if (r28Var != null) {
                    c89VarI.getClass();
                    o89Var = new o89(r28Var, c89VarI.b(), c89VarI.c());
                } else {
                    o89Var = null;
                }
                double d14 = dDoubleValue5;
                qn5 qn5Var2 = new qn5(d14, dDoubleValue5, dDoubleValue5, dDoubleValue5);
                i9 = i4;
                if (i6 == i9) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                r28 r28Var5 = r28Var;
                i4 = i9;
                double d15 = f2;
                int i13 = size;
                double d16 = d3;
                Modifier modifierM3 = m8b.m(r08Var, (float) (d16 * d15), (float) (dDoubleValue3 * d15));
                function2 = function1;
                zH = qc5Var.h(z3) | qc5Var.g(function2) | qc5Var.e(i6);
                objS2 = qc5Var.S();
                if (zH) {
                    objS2 = new Function1() { // from class: il1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            eua euaVar = (eua) obj2;
                            euaVar.getClass();
                            cua.g(euaVar, 0);
                            cua.h(euaVar, z3);
                            cua.b(euaVar, new hl1(function2, i6, 0));
                            return iic.a;
                        }
                    };
                    qc5Var.o0(objS2);
                } else {
                    objS2 = new Function1() { // from class: il1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            eua euaVar = (eua) obj2;
                            euaVar.getClass();
                            cua.g(euaVar, 0);
                            cua.h(euaVar, z3);
                            cua.b(euaVar, new hl1(function2, i6, 0));
                            return iic.a;
                        }
                    };
                    qc5Var.o0(objS2);
                }
                Modifier modifierB2 = sta.b(modifierM3, true, (Function1) objS2);
                js7 js7VarC5 = my0.c(mm5.g, false);
                int iHashCode7 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM7 = qc5Var.m();
                Modifier modifierF10 = gjf.f(qc5Var, modifierB2);
                m43.r.getClass();
                f63Var2 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                nr nrVar13 = l43.f;
                bjf.j(nrVar13, qc5Var, js7VarC5);
                nr nrVar14 = l43.e;
                bjf.j(nrVar14, qc5Var, gx8VarM7);
                Integer numValueOf5 = Integer.valueOf(iHashCode7);
                nr nrVar15 = l43.g;
                bjf.j(nrVar15, qc5Var, numValueOf5);
                e43 e43Var4 = l43.h;
                bjf.i(qc5Var, e43Var4);
                nr nrVar16 = l43.d;
                bjf.j(nrVar16, qc5Var, modifierF10);
                float f8 = (float) d16;
                d3 = d16;
                float f9 = f;
                Modifier modifierM4 = m8b.m(r08Var, f8, f9);
                zD = qc5Var.d(f2) | qc5Var.d(f3);
                f = f9;
                objS3 = qc5Var.S();
                if (zD) {
                    objS3 = new Function1() { // from class: jl1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            fw9 fw9Var = (fw9) obj2;
                            fw9Var.getClass();
                            float f10 = f2;
                            fw9Var.m(f10);
                            fw9Var.n(f10);
                            c28.n(fw9Var, f3);
                            fw9Var.v(icf.a(0.0f, 1.0f));
                            return iic.a;
                        }
                    };
                    qc5Var.o0(objS3);
                } else {
                    objS3 = new Function1() { // from class: jl1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            fw9 fw9Var = (fw9) obj2;
                            fw9Var.getClass();
                            float f10 = f2;
                            fw9Var.m(f10);
                            fw9Var.n(f10);
                            c28.n(fw9Var, f3);
                            fw9Var.v(icf.a(0.0f, 1.0f));
                            return iic.a;
                        }
                    };
                    qc5Var.o0(objS3);
                }
                Modifier modifierE4 = w2f.e(modifierM4, (Function1) objS3);
                if (o89Var != null) {
                    modifierQ = c28.q(r08Var, o89Var, false, null, 6);
                } else {
                    modifierQ = r08Var;
                }
                Modifier modifierA3 = acf.a(modifierE4.e(modifierQ), qn5Var2.a());
                if (o89Var != null) {
                    c89Var = c89VarI;
                } else {
                    c89Var = null;
                }
                zG = qc5Var.g(function2) | qc5Var.e(i6);
                objS4 = qc5Var.S();
                if (zG) {
                    objS4 = new hl1(function2, i6, 1);
                    qc5Var.o0(objS4);
                } else {
                    objS4 = new hl1(function2, i6, 1);
                    qc5Var.o0(objS4);
                }
                Modifier modifierF11 = ppb.f(modifierA3, qn5Var2, true, false, c89Var, dM, null, null, false, (ma5) objS4, 480);
                fs0 fs0Var6 = fs0Var;
                js7 js7VarC6 = my0.c(fs0Var6, false);
                r08 r08Var3 = r08Var;
                int iHashCode8 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM8 = qc5Var.m();
                Modifier modifierF12 = gjf.f(qc5Var, modifierF11);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar13, qc5Var, js7VarC6);
                bjf.j(nrVar14, qc5Var, gx8VarM8);
                ih1.o(iHashCode8, qc5Var, nrVar15, qc5Var, e43Var4);
                bjf.j(nrVar16, qc5Var, modifierF12);
                list = list4;
                zI = qc5Var.i(ll1Var) | qc5Var.i(list);
                objS5 = qc5Var.S();
                if (zI) {
                    objS5 = new o1(21, ll1Var, list);
                    qc5Var.o0(objS5);
                } else {
                    objS5 = new o1(21, ll1Var, list);
                    qc5Var.o0(objS5);
                }
                sd6.a((Function1) objS5, xse.k(2078998061, new yl1(12, ma5Var2, ll1Var), qc5Var), qc5Var, 48);
                hh3.x(qc5Var, true, true, false);
                function1 = function2;
                list4 = list;
                r08Var = r08Var3;
                fs0Var = fs0Var6;
                dDoubleValue5 = d14;
                r28Var = r28Var5;
                i6 = i8;
                size = i13;
                i5 = i7;
                arrayList = arrayList;
            }
            hh3.x(qc5Var, false, true, true);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fg(z80Var, i, 12);
        }
    }

    public static final void b(final z80 z80Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var;
        int i3;
        gj5 gj5Var;
        double dDoubleValue;
        String strJ;
        Object next;
        g9c g9cVar = z80Var.d.c;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(673040203);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(z80Var) : qc5Var2.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var2.V(i2 & 1, (i2 & 3) != 2)) {
            LinkedHashMap linkedHashMap = z80Var.a.b;
            r03 r03Var = (r03) linkedHashMap.get("align");
            lia liaVar = null;
            if (r03Var == null || (strJ = r03Var.j()) == null) {
                gj5Var = null;
            } else {
                gj5.b.getClass();
                Iterator it = gj5.e.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((gj5) next).a.equals(strJ));
                gj5Var = (gj5) next;
            }
            r03 r03Var2 = (r03) linkedHashMap.get("column_spacing");
            Double dH = r03Var2 != null ? r03Var2.h() : null;
            double dB = hh3.b((r03) jq7.e("columns", linkedHashMap));
            r03 r03Var3 = (r03) linkedHashMap.get("row_spacing");
            Double dH2 = r03Var3 != null ? r03Var3.h() : null;
            final int iMax = Math.max(1, (int) dB);
            boolean z = gj5Var == gj5.Trailing;
            double dDoubleValue2 = 8.0d;
            if (dH != null) {
                dDoubleValue = dH.doubleValue();
            } else {
                dDoubleValue = z ? 0.0d : 8.0d;
            }
            final float f = (float) dDoubleValue;
            if (dH2 != null) {
                dDoubleValue2 = dH2.doubleValue();
            } else if (z) {
                dDoubleValue2 = 0.0d;
            }
            final float f2 = (float) dDoubleValue2;
            Modifier modifier = z80Var.f;
            r28 r28Var = ipb.a;
            qc5Var = qc5Var2;
            final Modifier modifierE = modifier.e(ipb.d(z80Var.b, z80Var.c, g9cVar, null, null, null, null, null, null, qc5Var2, 0, 1016));
            lia liaVar2 = (lia) qc5Var.k(sd6.d);
            if (liaVar2 != null && liaVar2.a.a == sf6.a) {
                liaVar = liaVar2;
            }
            final lia liaVar3 = liaVar;
            i3 = 2;
            final boolean z2 = z;
            ppb.a(z80Var.b, g9cVar, xse.k(-1991428857, new bb5() { // from class: ui5
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    lia liaVar4;
                    z80 z80Var2 = z80Var;
                    iz2 iz2Var = z80Var2.a;
                    Composer composer2 = (Composer) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    qc5 qc5Var3 = (qc5) composer2;
                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                        boolean z3 = z2;
                        int i4 = iMax;
                        float f3 = f;
                        float f4 = f2;
                        Modifier modifier2 = modifierE;
                        if (z3 || (liaVar4 = liaVar3) == null) {
                            qc5Var3.e0(-273537850);
                            boolean zD = qc5Var3.d(f3) | qc5Var3.d(f4) | qc5Var3.e(i4) | qc5Var3.h(z3);
                            Object objS = qc5Var3.S();
                            if (zD || objS == s43.a) {
                                objS = new aj5(f3, f4, i4, z3);
                                qc5Var3.o0(objS);
                            }
                            js7 js7Var = (js7) objS;
                            int iHashCode = Long.hashCode(qc5Var3.T);
                            gx8 gx8VarM = qc5Var3.m();
                            Modifier modifierF = gjf.f(qc5Var3, modifier2);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var3.i0();
                            if (qc5Var3.S) {
                                qc5Var3.l(f63Var);
                            } else {
                                qc5Var3.r0();
                            }
                            bjf.j(l43.f, qc5Var3, js7Var);
                            bjf.j(l43.e, qc5Var3, gx8VarM);
                            bjf.j(l43.g, qc5Var3, Integer.valueOf(iHashCode));
                            bjf.i(qc5Var3, l43.h);
                            bjf.j(l43.d, qc5Var3, modifierF);
                            tsf.X.b(iz2Var.e, null, 384, qc5Var3, 2);
                            qc5Var3.q(true);
                            qc5Var3.q(false);
                        } else {
                            qc5Var3.e0(-273772582);
                            nr4 nr4Var = z80Var2.c;
                            rd6 rd6Var = z80Var2.d;
                            qi qiVar = rd6.C;
                            c3f.c(iz2Var, nr4Var, rd6Var, liaVar4, i4, f3, f4, modifier2, qc5Var3, 4608);
                            qc5Var3.q(false);
                        }
                    } else {
                        qc5Var3.Y();
                    }
                    return iic.a;
                }
            }, qc5Var), qc5Var, 384);
        } else {
            qc5Var = qc5Var2;
            i3 = 2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var, i, i3);
        }
    }

    public static final void c(final iz2 iz2Var, final nr4 nr4Var, final rd6 rd6Var, final lia liaVar, final int i, final float f, final float f2, final Modifier modifier, Composer composer, final int i2) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(2065133622);
        int i3 = i2 | (qc5Var.i(iz2Var) ? 4 : 2) | (qc5Var.i(nr4Var) ? 32 : 16) | (qc5Var.i(rd6Var) ? 256 : 128) | (qc5Var.i(liaVar) ? 2048 : 1024) | (qc5Var.e(i) ? 16384 : 8192) | (qc5Var.d(f) ? 131072 : 65536) | (qc5Var.d(f2) ? 1048576 : 524288) | (qc5Var.g(modifier) ? 8388608 : 4194304);
        if (qc5Var.V(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean z = ((pc6) qc5Var.k(sd6.a)).e;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new hx6();
                qc5Var.o0(objS);
            }
            ArrayList arrayListF = ljb.f(iz2Var, nr4Var, rd6Var, z, r08.b, (hx6) objS);
            boolean zG = qc5Var.g(arrayListF);
            Object objS2 = qc5Var.S();
            if (zG || objS2 == j48Var) {
                objS2 = new ix6(arrayListF);
                qc5Var.o0(objS2);
            }
            int i4 = i3 >> 6;
            d((ix6) objS2, liaVar, i, f, f2, modifier, qc5Var, (i4 & 458752) | (i4 & 112) | 64 | (i4 & 896) | (i4 & 7168) | (57344 & i4));
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(nr4Var, rd6Var, liaVar, i, f, f2, modifier, i2) { // from class: vi5
                public final /* synthetic */ Modifier X;
                public final /* synthetic */ nr4 b;
                public final /* synthetic */ rd6 c;
                public final /* synthetic */ lia d;
                public final /* synthetic */ int e;
                public final /* synthetic */ float f;
                public final /* synthetic */ float g;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(4609);
                    c3f.c(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final void d(final ix6 ix6Var, final lia liaVar, final int i, final float f, final float f2, final Modifier modifier, Composer composer, final int i2) {
        int i3;
        int i4;
        float f3;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-169606644);
        if ((i2 & 6) == 0) {
            i3 = (qc5Var2.g(ix6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? qc5Var2.g(liaVar) : qc5Var2.i(liaVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 = i;
            i3 |= qc5Var2.e(i4) ? 256 : 128;
        } else {
            i4 = i;
        }
        if ((i2 & 3072) == 0) {
            i3 |= qc5Var2.d(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            f3 = f2;
            i3 |= qc5Var2.d(f3) ? 16384 : 8192;
        } else {
            f3 = f2;
        }
        if ((196608 & i2) == 0) {
            i3 |= qc5Var2.g(modifier) ? 131072 : 65536;
        }
        int i5 = 0;
        if (qc5Var2.V(i3 & 1, (74899 & i3) != 74898)) {
            Object objS = qc5Var2.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new hy6();
                qc5Var2.o0(objS);
            }
            hy6 hy6Var = (hy6) objS;
            int iA = (int) (((h17) ((izc) qc5Var2.k(h63.u))).a() & 4294967295L);
            int i6 = i3 & 14;
            boolean z = i6 == 4;
            Object objS2 = qc5Var2.S();
            if (z || objS2 == j48Var) {
                objS2 = new wi5(ix6Var, i5);
                qc5Var2.o0(objS2);
            }
            ma5 ma5Var = (ma5) objS2;
            td0 td0Var = hy6Var.c;
            nf4 nf4Var = ljb.a;
            modifier.getClass();
            Modifier modifierE = liaVar == null ? modifier : modifier.e(new e17(liaVar, td0Var));
            boolean zI = (i6 == 4) | qc5Var2.i(hy6Var) | ((i3 & 112) == 32 || ((i3 & 64) != 0 && qc5Var2.i(liaVar))) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((i3 & 57344) == 16384) | qc5Var2.e(iA);
            Object objS3 = qc5Var2.S();
            if (zI || objS3 == j48Var) {
                bj5 bj5Var = new bj5(ix6Var, hy6Var, liaVar, i4, f, f3, iA);
                qc5Var2.o0(bj5Var);
                objS3 = bj5Var;
            }
            qc5Var = qc5Var2;
            c6f.a(ma5Var, modifierE, null, (kz6) objS3, qc5Var, 0, 4);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: xi5
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    c3f.d(ix6Var, liaVar, i, f, f2, modifier, (Composer) obj, bc3.h(i2 | 1));
                    return iic.a;
                }
            };
        }
    }

    public static final void e(mo9 mo9Var, mo9 mo9Var2, int i, n58 n58Var, mo9 mo9Var3, n58 n58Var2, int i2, jo9 jo9Var, int i3, int i4, int i5, int i6) {
        mo9Var.a = Math.max(mo9Var.a, i6);
        int i7 = mo9Var2.a + 1;
        mo9Var2.a = i7;
        if (i7 < i) {
            return;
        }
        n58Var.a(mo9Var3.a);
        n58Var2.a(mo9Var.a);
        mo9Var3.a = mo9Var.a + i2 + mo9Var3.a;
        mo9Var.a = 0;
        mo9Var2.a = 0;
        int i8 = mo9Var3.a;
        jo9Var.a = i8 <= i3 && i8 + i4 >= i5;
    }

    public static final List f(lz6 lz6Var, o58 o58Var, int i, ArrayList arrayList, hy6 hy6Var, int i2) {
        List list = (List) o58Var.b(i2);
        if (list != null) {
            return list;
        }
        List listA = lz6Var.a(i2);
        ArrayList arrayList2 = new ArrayList(listA.size());
        int size = listA.size();
        for (int i3 = 0; i3 < size; i3++) {
            fs7 fs7Var = (fs7) listA.get(i3);
            Object objV = pd6.v(fs7Var.C());
            arrayList2.add(fs7Var.z(dd3.b(0, ppb.k(objV instanceof tw9 ? (tw9) objV : null, i), 0, 0, 13)));
        }
        o58Var.i(i2, arrayList2);
        String str = ((gx6) arrayList.get(i2)).a;
        int size2 = arrayList2.size();
        int i4 = 0;
        int iMax = 0;
        for (int i5 = 0; i5 < size2; i5++) {
            p09 p09Var = (p09) arrayList2.get(i5);
            if (!pd6.q(p09Var.C())) {
                i4++;
            }
            iMax = Math.max(iMax, p09Var.U());
        }
        hy6Var.b.h(i4, str);
        hy6Var.a.h(iMax, str);
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b g(String str, b bVar) throws UiDefinitionCompileError {
        if (bVar instanceof c) {
            c cVar = (c) bVar;
            b bVar2 = (b) cVar.get("$t");
            if (bVar2 != null) {
                if (cVar.a.size() != 1) {
                    throw new UiDefinitionCompileError("$t object has sibling keys");
                }
                c cVarJ = frf.j(bVar2);
                if (cVarJ == null) {
                    throw new UiDefinitionCompileError("$t value must be an object of language strings");
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : cVarJ.a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String strK = frf.k((b) entry.getValue());
                    if (strK == null) {
                        throw new UiDefinitionCompileError(oe9.m("$t variant ", str2, " must be a string"));
                    }
                    linkedHashMap.put(str2, strK);
                }
                String str3 = (String) linkedHashMap.get(str);
                if (str3 == null && (str3 = (String) linkedHashMap.get("en")) == null) {
                    throw new UiDefinitionCompileError(oe9.m("$t lacks ", str, " and en"));
                }
                return tn6.c(str3);
            }
            Map map = (Map) bVar;
            LinkedHashMap linkedHashMap2 = null;
            for (Map.Entry entry2 : map.entrySet()) {
                String str4 = (String) entry2.getKey();
                b bVarG = g(str, (b) entry2.getValue());
                if (bVarG != null) {
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap(map);
                    }
                    linkedHashMap2.put(str4, bVarG);
                }
            }
            if (linkedHashMap2 != null) {
                return new c(linkedHashMap2);
            }
        } else if (bVar instanceof a) {
            Iterator it = ((Iterable) bVar).iterator();
            int i = 0;
            ArrayList arrayList = null;
            while (it.hasNext()) {
                int i2 = i + 1;
                b bVarG2 = g(str, (b) it.next());
                if (bVarG2 != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList((Collection) bVar);
                    }
                    arrayList.set(i, bVarG2);
                }
                i = i2;
            }
            if (arrayList != null) {
                return new a(arrayList);
            }
        }
        return null;
    }

    public static b h(String str, b bVar) throws UiDefinitionCompileError {
        bVar.getClass();
        str.getClass();
        b bVarG = g(str, bVar);
        return bVarG == null ? bVar : bVarG;
    }

    public static final ImageDecoder.Source i(b56 b56Var, vm8 vm8Var, boolean z) {
        du8 du8VarE0;
        if (b56Var.getFileSystem() == iz4.a && (du8VarE0 = b56Var.e0()) != null) {
            return ImageDecoder.createSource(du8VarE0.toFile());
        }
        ite iteVarE = b56Var.e();
        if (iteVarE instanceof r50) {
            return ImageDecoder.createSource(vm8Var.a.getAssets(), ((r50) iteVarE).c);
        }
        if (iteVarE instanceof oe3) {
            try {
                AssetFileDescriptor assetFileDescriptor = ((oe3) iteVarE).c;
                Os.lseek(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource(new dl6(assetFileDescriptor, 1));
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (iteVarE instanceof su9) {
            su9 su9Var = (su9) iteVarE;
            if (su9Var.c.equals(vm8Var.a.getPackageName())) {
                return ImageDecoder.createSource(vm8Var.a.getResources(), su9Var.d);
            }
        }
        if (!(iteVarE instanceof g41)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z || ((g41) iteVarE).c.isDirect()) {
            return ImageDecoder.createSource(((g41) iteVarE).c);
        }
        return null;
    }
}
