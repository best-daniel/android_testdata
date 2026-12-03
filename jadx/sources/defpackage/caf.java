package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class caf {
    public static final void a(su suVar, i6c i6cVar, Modifier modifier, qv2 qv2Var, Composer composer, int i, int i2) {
        qv2 qv2Var2;
        int i3;
        qv2 qv2Var3;
        Modifier modifier2;
        w5c w5cVar;
        suVar.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-452946451);
        int i4 = i | (qc5Var.g(suVar) ? 4 : 2) | (qc5Var.g(i6cVar) ? 32 : 16);
        int i5 = i4 | 384;
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i4 | 3456;
            qv2Var2 = qv2Var;
        } else {
            qv2Var2 = qv2Var;
            i3 = i5 | (qc5Var.g(qv2Var2) ? 2048 : 1024);
        }
        int i7 = 0;
        if (qc5Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            if (i6 != 0) {
                qv2Var2 = null;
            }
            if (qv2Var2 == null) {
                qc5Var.e0(1059702589);
                w5cVar = (w5c) qc5Var.k(x5c.a);
                qc5Var.q(false);
            } else {
                qc5Var.e0(1059765643);
                qc5Var.q(false);
                long j = qv2Var2.a;
                w5cVar = new w5c(j, qv2.c(0.4f, j));
            }
            boolean z = (i3 & 14) == 4;
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                String str = suVar.b;
                List<ru> listB = suVar.b(str.length(), "chat.selectable.block_gap");
                double d = 0.0d;
                if (listB.isEmpty()) {
                    objS = kv2.m(new vn2(suVar, 0.0d));
                } else {
                    ArrayList arrayList = new ArrayList(listB.size() + 1);
                    int i8 = 0;
                    for (ru ruVar : listB) {
                        arrayList.add(new vn2(suVar.subSequence(i8, ruVar.b), d));
                        d = Double.parseDouble((String) ruVar.a);
                        i8 = ruVar.c;
                    }
                    arrayList.add(new vn2(suVar.subSequence(i8, str.length()), d));
                    objS = arrayList;
                }
                qc5Var.o0(objS);
            }
            jjf.a(x5c.a.a(w5cVar), xse.k(-1062524627, new wn2((List) objS, i6cVar, i7), qc5Var), qc5Var, 56);
            qv2Var3 = qv2Var2;
            modifier2 = r08.b;
        } else {
            qc5Var.Y();
            qv2Var3 = qv2Var2;
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gr0(suVar, i6cVar, modifier2, qv2Var3, i, i2, 4);
        }
    }

    public static final Object b(f59 f59Var, j2c j2cVar, jf3 jf3Var) {
        Object objD = qkf.d(new s8(f59Var, j2cVar, (jf3) null, 25), jf3Var);
        return objD == zh3.a ? objD : iic.a;
    }

    public static void c(pc4 pc4Var, f5c f5cVar, long j) {
        long j2 = qv2.j;
        jhb jhbVar = f5cVar.a.b.a;
        b3b b3bVar = jhbVar.n;
        g2c g2cVar = jhbVar.m;
        qc4 qc4Var = jhbVar.p;
        b20 b20VarP0 = pc4Var.p0();
        long jL = b20VarP0.L();
        b20VarP0.B().i();
        try {
            h9d h9dVar = (h9d) b20VarP0.a;
            h9dVar.z(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            boolean zE = f5cVar.e();
            m48 m48Var = f5cVar.b;
            e5c e5cVar = f5cVar.a;
            if (zE && e5cVar.f != 3) {
                long j3 = f5cVar.c;
                h9d.r(h9dVar, (int) (j3 >> 32), (int) (j3 & 4294967295L), 16);
            }
            i6c i6cVar = e5cVar.b;
            f11 f11VarB = i6cVar.a.a.b();
            if (f11VarB == null || j2 != 16) {
                m48Var.i(pc4Var.p0().B(), g8f.b(Float.NaN, j2 != 16 ? j2 : i6cVar.b()), b3bVar, g2cVar, qc4Var);
            } else {
                he9.a(m48Var, pc4Var.p0().B(), f11VarB, Float.isNaN(Float.NaN) ? i6cVar.a.a.c() : Float.NaN, b3bVar, g2cVar, qc4Var);
            }
        } finally {
            ch0.u(b20VarP0, jL);
        }
    }

    public static final Modifier d(Modifier modifier, mc8 mc8Var, pc8 pc8Var) {
        return modifier.e(new qc8(mc8Var, pc8Var));
    }
}
