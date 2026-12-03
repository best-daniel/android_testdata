package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i2f {
    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        Double d;
        rd6 rd6Var = z80Var.d;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1155879403);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            LinkedHashMap linkedHashMap = z80Var.a.b;
            r03 r03Var = (r03) linkedHashMap.get("line_width");
            Double dH = r03Var != null ? r03Var.h() : null;
            r03 r03Var2 = (r03) linkedHashMap.get("tint");
            dy2 dy2VarC = r03Var2 != null ? r03Var2.c() : null;
            long jA = dy2VarC != null ? lf5.a(dy2VarC.a, ((qv2) qc5Var.k(lf5.a)).a) : b();
            double dDoubleValue = dH != null ? dH.doubleValue() : 2.0d;
            Double d2 = z80Var.b.e;
            double dDoubleValue2 = d2 != null ? d2.doubleValue() : 20.0d;
            r28 r28Var = (r28) rd6Var.d.a.get("spinner-rotate");
            ma5 ma5VarD = d(r28Var, (r28Var == null || (d = (Double) r28Var.c.get("period")) == null) ? 1.2d : d.doubleValue(), qc5Var);
            Modifier modifier = z80Var.f;
            r28 r28Var2 = ipb.a;
            Modifier modifierL = m8b.l(modifier.e(ipb.d(z80Var.b, z80Var.c, rd6Var.c, null, null, null, null, null, null, qc5Var, 0, 1016)), (float) dDoubleValue2);
            boolean zC = qc5Var.c(dDoubleValue) | qc5Var.f(jA) | qc5Var.g(ma5VarD);
            Object objS = qc5Var.S();
            if (zC || objS == s43.a) {
                objS = new ri2(dDoubleValue, jA, ma5VarD);
                qc5Var.o0(objS);
            }
            i1f.a(qc5Var, xye.c(modifierL, (Function1) objS));
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g5b(z80Var, i, 4);
        }
    }

    public static final long b() {
        y68 y68Var = azc.a;
        return azc.b(qv2.c(0.35f, qv2.b), qv2.c(0.55f, qv2.e));
    }

    public static boolean c(int i) {
        return i == 6 || i == 1 || i == 2 || i == 4;
    }

    public static final ma5 d(r28 r28Var, double d, Composer composer) {
        qc5 qc5Var = (qc5) composer;
        dx8 dx8Var = new dx8(((pc6) qc5Var.k(sd6.a)).d, bpf.e(qc5Var), r28Var != null ? r28Var.b() : false);
        kbb kbbVarA = bpf.a(!dx8Var.b, qc5Var);
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = new ae4();
            qc5Var.o0(objS);
        }
        ae4 ae4Var = (ae4) objS;
        boolean zI = qc5Var.i(dx8Var) | qc5Var.i(ae4Var) | qc5Var.g(kbbVarA) | qc5Var.c(d);
        Object objS2 = qc5Var.S();
        if (zI || objS2 == j48Var) {
            el9 el9Var = new el9(dx8Var, ae4Var, kbbVarA, d, 1);
            qc5Var.o0(el9Var);
            objS2 = el9Var;
        }
        return (ma5) objS2;
    }

    public static String e(c cVar, String str) {
        Object obj = cVar.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            if (!dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                return dVar.a();
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0008  */
    /* JADX WARN: Code duplicated, block: B:9:0x000c A[PHI: r1
      0x000c: PHI (r1v6 int) = (r1v0 int), (r1v1 int), (r1v2 int) binds: [B:8:0x000a, B:11:0x0010, B:30:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    public static vh0 f(int i) {
        int i2 = 6;
        if (i != 0) {
            int i3 = 1;
            if (i == 1) {
                i2 = 2;
            } else if (i == 2) {
                i2 = i3;
            } else {
                i3 = 5;
                if (i == 3) {
                    i2 = i3;
                } else if (i == 4) {
                    i2 = 3;
                } else if (i != 5) {
                    if (i == 6) {
                        i2 = 2;
                    } else {
                        i3 = 7;
                        if (i != 7 && i != 8) {
                            if (i == 9) {
                                i2 = 4;
                            } else if (i == 10) {
                                i2 = i3;
                            } else if (i != 11 && i != 12 && i != 13) {
                                rr3.h(ae1.a(i), "Unexpected CameraError: ");
                                return null;
                            }
                        }
                    }
                }
            }
        }
        return new vh0(i2);
    }
}
