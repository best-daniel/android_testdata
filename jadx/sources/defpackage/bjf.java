package defpackage;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.c;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bjf {
    public static final void a(final ma5 ma5Var, final long j, final b08 b08Var, final yr yrVar, final z23 z23Var, Composer composer, final int i) {
        int i2;
        b08 b08Var2;
        Object obj;
        vv6 vv6Var;
        int i3;
        Object obj2;
        int i4;
        Object obj3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(766784632);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(ma5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            b08Var2 = b08Var;
            i2 |= qc5Var.g(b08Var2) ? 256 : 128;
        } else {
            b08Var2 = b08Var;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? qc5Var.g(yrVar) : qc5Var.i(yrVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(z23Var) ? 16384 : 8192;
        }
        if (qc5Var.V(i2 & 1, (i2 & 9363) != 9362)) {
            View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
            p24 p24Var = (p24) qc5Var.k(h63.h);
            vv6 vv6Var2 = (vv6) qc5Var.k(h63.n);
            c cVarH = cjf.h(qc5Var);
            y68 y68VarG = j.g(z23Var, qc5Var);
            Object[] objArr = new Object[0];
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                vn6 vn6Var = new vn6(23);
                qc5Var.o0(vn6Var);
                obj = vn6Var;
            } else {
                obj = objS;
            }
            UUID uuid = (UUID) qr7.k(objArr, (ma5) obj, qc5Var);
            Object objS2 = qc5Var.S();
            Object obj4 = objS2;
            if (objS2 == j48Var) {
                xh3 xh3VarN = xze.n(qc5Var);
                qc5Var.o0(xh3VarN);
                obj4 = xh3VarN;
            }
            xh3 xh3Var = (xh3) obj4;
            boolean zG = qc5Var.g(view) | qc5Var.g(p24Var);
            Object objS3 = qc5Var.S();
            if (zG || objS3 == j48Var) {
                vv6Var = vv6Var2;
                i3 = 1;
                oz7 oz7Var = new oz7(ma5Var, b08Var2, j, view, vv6Var, p24Var, uuid, yrVar, xh3Var);
                z23 z23Var2 = new z23(new es3(y68VarG, 2), true, -1051373467);
                lz7 lz7Var = oz7Var.Y;
                lz7Var.setParentCompositionContext(cVarH);
                ((tbb) lz7Var.B1).setValue(z23Var2);
                lz7Var.C1 = true;
                lz7Var.d();
                qc5Var.o0(oz7Var);
                obj2 = oz7Var;
            } else {
                vv6Var = vv6Var2;
                i3 = 1;
                obj2 = objS3;
            }
            final oz7 oz7Var2 = (oz7) obj2;
            boolean zI = qc5Var.i(oz7Var2);
            Object objS4 = qc5Var.S();
            if (zI || objS4 == j48Var) {
                i4 = 0;
                c08 c08Var = new c08(oz7Var2, i4);
                qc5Var.o0(c08Var);
                obj3 = c08Var;
            } else {
                i4 = 0;
                obj3 = objS4;
            }
            xze.c(oz7Var2, (Function1) obj3, qc5Var);
            int i5 = i2;
            int i6 = (qc5Var.i(oz7Var2) ? 1 : 0) | ((i5 & 14) == 4 ? i3 : i4) | ((i5 & 896) == 256 ? i3 : i4) | ((i5 & 112) == 32 ? i3 : i4) | (qc5Var.e(vv6Var.ordinal()) ? 1 : 0);
            Object objS5 = qc5Var.S();
            Object obj5 = objS5;
            if (i6 != 0 || objS5 == j48Var) {
                final vv6 vv6Var3 = vv6Var;
                ma5 ma5Var2 = new ma5() { // from class: d08
                    @Override // defpackage.ma5
                    public final Object invoke() {
                        oz7Var2.d(ma5Var, b08Var, j, vv6Var3);
                        return iic.a;
                    }
                };
                qc5Var.o0(ma5Var2);
                obj5 = ma5Var2;
            }
            xze.j((ma5) obj5, qc5Var);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: e08
                @Override // defpackage.bb5
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    bjf.a(ma5Var, j, b08Var, yrVar, z23Var, (Composer) obj6, bc3.h(i | 1));
                    return iic.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x013d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0191  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x01db  */
    public static final void b(z80 z80Var, Composer composer, int i) {
        int i2;
        LatLng latLng;
        xg7 xg7Var;
        LatLng latLng2;
        r28 r28Var;
        f05 f05VarF;
        f63 f63Var;
        w28 w28Var;
        iz2 iz2Var = z80Var.a;
        rd6 rd6Var = z80Var.d;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(484113084);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            boolean zG = qc5Var.g(iz2Var);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                objS = new hl9(iz2Var);
                qc5Var.o0(objS);
            }
            hl9 hl9Var = (hl9) objS;
            nr4 nr4Var = z80Var.c;
            long j = ((qv2) qc5Var.k(lf5.a)).a;
            Double dB = hl9Var.e.b(nr4Var);
            double dMax = Math.max(0.0d, dB != null ? dB.doubleValue() : 0.0d);
            long jA = lf5.a(hl9Var.a.a, j);
            boolean z = dMax > 0.0d;
            long jA2 = lf5.a(hl9Var.b.a, j);
            long jA3 = lf5.a(hl9Var.f.a, j);
            Double d = hl9Var.g;
            gl9 gl9Var = new gl9(z, jA2, jA3, d != null ? d.doubleValue() : 1.0d, jA, qv2.d(jA) > 0.0f);
            boolean z2 = ((pc6) qc5Var.k(sd6.a)).f;
            Double dF = f(hl9Var.c, nr4Var);
            Double dF2 = f(hl9Var.d, nr4Var);
            if (dF == null || dF2 == null || (rg6.b(0.0d, dF) && rg6.b(0.0d, dF2))) {
                qc6 qc6Var = rd6Var.r;
                if (qc6Var != null) {
                    Object obj = qc6Var.e.get("map");
                    op7 op7Var = obj instanceof op7 ? (op7) obj : null;
                    if (op7Var != null && (xg7Var = (xg7) op7Var.a.invoke()) != null) {
                        latLng2 = new LatLng(xg7Var.a, xg7Var.b);
                    }
                    r28Var = (r28) rd6Var.d.a.get("popover-in");
                    if (r28Var != null || (w28Var = (w28) r28Var.b.get("main")) == null) {
                        uk3 uk3Var = t18.a;
                        f05VarF = uhd.f();
                    } else {
                        uk3 uk3Var2 = t18.a;
                        f05VarF = t18.b(w28Var, null, 3);
                    }
                    f05 f05Var = f05VarF;
                    Modifier modifier = z80Var.f;
                    r28 r28Var2 = ipb.a;
                    Modifier modifierE = modifier.e(ipb.d(z80Var.b, nr4Var, rd6Var.c, null, null, null, null, null, null, qc5Var, 0, 1016));
                    js7 js7VarC = my0.c(mm5.a, false);
                    int iHashCode = Long.hashCode(qc5Var.T);
                    gx8 gx8VarM = qc5Var.m();
                    Modifier modifierF = gjf.f(qc5Var, modifierE);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    j(l43.f, qc5Var, js7VarC);
                    j(l43.e, qc5Var, gx8VarM);
                    j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                    i(qc5Var, l43.h);
                    j(l43.d, qc5Var, modifierF);
                    if (latLng != null || z2) {
                        qc5Var.e0(-794990848);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(-795336808);
                        qc5Var.e0(-795154435);
                        d(latLng, dMax, f05Var, qc5Var, 0);
                        qc5Var.q(false);
                        c(gl9Var, f05Var, qc5Var, 0);
                        qc5Var.q(false);
                    }
                    qc5Var.q(true);
                }
                latLng = null;
                r28Var = (r28) rd6Var.d.a.get("popover-in");
                if (r28Var != null) {
                    uk3 uk3Var3 = t18.a;
                    f05VarF = uhd.f();
                } else {
                    uk3 uk3Var4 = t18.a;
                    f05VarF = uhd.f();
                }
                f05 f05Var2 = f05VarF;
                Modifier modifier2 = z80Var.f;
                r28 r28Var3 = ipb.a;
                Modifier modifierE2 = modifier2.e(ipb.d(z80Var.b, nr4Var, rd6Var.c, null, null, null, null, null, null, qc5Var, 0, 1016));
                js7 js7VarC2 = my0.c(mm5.a, false);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierE2);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                j(l43.f, qc5Var, js7VarC2);
                j(l43.e, qc5Var, gx8VarM2);
                j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                i(qc5Var, l43.h);
                j(l43.d, qc5Var, modifierF2);
                if (latLng != null) {
                    qc5Var.e0(-794990848);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(-794990848);
                    qc5Var.q(false);
                }
                qc5Var.q(true);
            } else {
                latLng2 = new LatLng(dF.doubleValue(), dF2.doubleValue());
            }
            latLng = latLng2;
            r28Var = (r28) rd6Var.d.a.get("popover-in");
            if (r28Var != null) {
                uk3 uk3Var5 = t18.a;
                f05VarF = uhd.f();
            } else {
                uk3 uk3Var6 = t18.a;
                f05VarF = uhd.f();
            }
            f05 f05Var3 = f05VarF;
            Modifier modifier3 = z80Var.f;
            r28 r28Var4 = ipb.a;
            Modifier modifierE3 = modifier3.e(ipb.d(z80Var.b, nr4Var, rd6Var.c, null, null, null, null, null, null, qc5Var, 0, 1016));
            js7 js7VarC3 = my0.c(mm5.a, false);
            int iHashCode3 = Long.hashCode(qc5Var.T);
            gx8 gx8VarM3 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, modifierE3);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            j(l43.f, qc5Var, js7VarC3);
            j(l43.e, qc5Var, gx8VarM3);
            j(l43.g, qc5Var, Integer.valueOf(iHashCode3));
            i(qc5Var, l43.h);
            j(l43.d, qc5Var, modifierF3);
            if (latLng != null) {
                qc5Var.e0(-794990848);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-794990848);
                qc5Var.q(false);
            }
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var, i, 19);
        }
    }

    public static final void c(gl9 gl9Var, f05 f05Var, Composer composer, int i) {
        f05 f05Var2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(2091344054);
        int i2 = 2;
        int i3 = (qc5Var.g(gl9Var) ? 4 : 2) | i | (qc5Var.g(f05Var) ? 32 : 16);
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            f05Var2 = f05Var;
            ykb ykbVarB = as.b(gl9Var.a ? 1.0f : 0.0f, f05Var2, "radius_map_ring", qc5Var, (i3 & 112) | 3072, 20);
            uz4 uz4Var = m8b.c;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                objS = new pg9(i2);
                qc5Var.o0(objS);
            }
            Modifier modifierB = ppb.b(sta.a(uz4Var, (Function1) objS));
            boolean zG = qc5Var.g(ykbVarB) | ((i3 & 14) == 4);
            Object objS2 = qc5Var.S();
            if (zG || objS2 == j48Var) {
                objS2 = new iq8(ykbVarB, gl9Var);
                qc5Var.o0(objS2);
            }
            u2f.a(modifierB, (Function1) objS2, qc5Var, 0);
        } else {
            f05Var2 = f05Var;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zv3(gl9Var, f05Var2, i, 28);
        }
    }

    public static final void d(LatLng latLng, double d, f05 f05Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-849633093);
        int i2 = (qc5Var.i(latLng) ? 4 : 2) | i | (qc5Var.c(d) ? 32 : 16) | (qc5Var.g(f05Var) ? 256 : 128);
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            yxe.a(m8b.c, null, xse.k(-1928648667, new dl9(latLng, d, f05Var), qc5Var), qc5Var, 3078, 6);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new x60(latLng, d, f05Var, i);
        }
    }

    public static final CameraPosition e(LatLng latLng, double d, double d2) {
        double d3 = d > 0.0d ? d * 4.0d : 400.0d;
        return new CameraPosition(latLng, (d3 <= 0.0d || d2 <= 0.0d) ? 15.0f : pj1.c((float) (Math.log((((Math.max(Math.cos(Math.toRadians(latLng.a)), 0.01d) * 4.0075016686E7d) / 256.0d) * d2) / d3) / Math.log(2.0d)), 2.0f, 21.0f), 0.0f, 0.0f);
    }

    public static final Double f(pif pifVar, nr4 nr4Var) {
        Double dH;
        if (pifVar != null) {
            if (pifVar instanceof kz2) {
                return Double.valueOf(((kz2) pifVar).b);
            }
            if (!(pifVar instanceof jz2)) {
                x21.d();
                return null;
            }
            Set set = bv4.a;
            b bVarB = bv4.b(((jz2) pifVar).b, nr4Var);
            d dVar = bVarB instanceof d ? (d) bVarB : null;
            if (dVar != null && (dH = yob.h(dVar.a())) != null) {
                return dH;
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                String strA = dVar instanceof JsonNull ? null : dVar.a();
                if (strA != null) {
                    return yob.h(strA);
                }
            }
        }
        return null;
    }

    public static k23 g(b bVar) {
        b bVar2;
        Map mapJ;
        kotlinx.serialization.json.c cVarJ;
        b bVar3;
        String strK;
        kotlinx.serialization.json.c cVarJ2 = frf.j(bVar);
        if (cVarJ2 != null && (bVar2 = (b) cVarJ2.get("tree")) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            b bVar4 = (b) cVarJ2.get("props");
            Map map = cn4.a;
            if (bVar4 == null || (mapJ = frf.j(bVar4)) == null) {
                mapJ = map;
            }
            for (Map.Entry entry : mapJ.entrySet()) {
                String str = (String) entry.getKey();
                kotlinx.serialization.json.c cVarJ3 = frf.j((b) entry.getValue());
                if (cVarJ3 != null && (bVar3 = (b) cVarJ3.get("type")) != null && (strK = frf.k(bVar3)) != null) {
                    linkedHashMap.put(str, new j23(strK, (b) cVarJ3.get("default"), cVarJ3.containsKey("default")));
                }
            }
            b bVar5 = (b) cVarJ2.get("derived");
            if (bVar5 != null && (cVarJ = frf.j(bVar5)) != null) {
                map = cVarJ;
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry2 : map.entrySet()) {
                String str2 = (String) entry2.getKey();
                String strK2 = frf.k((b) entry2.getValue());
                lr8 lr8Var = strK2 != null ? new lr8(str2, strK2) : null;
                if (lr8Var != null) {
                    arrayList.add(lr8Var);
                }
            }
            return new k23(linkedHashMap, jq7.o(arrayList), bVar2);
        }
        return null;
    }

    public static final void h(Composer composer, Integer num, bb5 bb5Var) {
        if (((qc5) composer).S) {
            ((qc5) composer).b(num, bb5Var);
        }
    }

    public static final void i(Composer composer, Function1 function1) {
        ((qc5) composer).b(iic.a, new wr1(3, function1));
    }

    public static final void j(bb5 bb5Var, Composer composer, Object obj) {
        if (((qc5) composer).S || !rg6.d(((qc5) composer).S(), obj)) {
            qc5 qc5Var = (qc5) composer;
            qc5Var.o0(obj);
            qc5Var.b(obj, bb5Var);
        }
    }

    public static final void k(qc5 qc5Var, Object obj, bb5 bb5Var) {
        boolean z = qc5Var.S;
        if (z || !rg6.d(qc5Var.S(), obj)) {
            qc5Var.o0(obj);
            if (z) {
                return;
            }
            qc5Var.b(obj, bb5Var);
        }
    }
}
