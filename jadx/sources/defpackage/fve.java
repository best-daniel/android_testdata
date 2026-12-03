package defpackage;

import androidx.compose.runtime.Composer;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fve {
    public static final z23 a = new z23(new d33(10), false, -1984375736);

    public static final jsa a(eta etaVar, dy0 dy0Var) {
        boolean z = etaVar.h() == ek3.a;
        return new jsa(b(etaVar.j(), z, true, etaVar.k(), dy0Var), b(etaVar.g(), z, false, etaVar.f(), dy0Var), z);
    }

    public static final isa b(csa csaVar, boolean z, boolean z2, int i, dy0 dy0Var) {
        long j;
        int i2 = z2 ? csaVar.c : csaVar.d;
        if (i != csaVar.b) {
            return csaVar.a(i2);
        }
        long jI = dy0Var.i(csaVar, i2);
        if (z ^ z2) {
            int i3 = p5c.c;
            j = jI >> 32;
        } else {
            int i4 = p5c.c;
            j = 4294967295L & jI;
        }
        return csaVar.a((int) j);
    }

    public static final b86 c(d86 d86Var, float f, float f2, a86 a86Var, String str, Composer composer, int i, int i2) {
        b86 b86Var;
        Float fValueOf = Float.valueOf(f);
        Float fValueOf2 = Float.valueOf(f2);
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = new b86(d86Var, fValueOf, fValueOf2, a86Var);
            qc5Var.o0(objS);
        }
        b86 b86Var2 = (b86) objS;
        boolean zI = qc5Var.i(a86Var);
        Object objS2 = qc5Var.S();
        if (zI || objS2 == j48Var) {
            b86Var = b86Var2;
            t9 t9Var = new t9(fValueOf, b86Var, fValueOf2, a86Var, 15);
            qc5Var.o0(t9Var);
            objS2 = t9Var;
        } else {
            b86Var = b86Var2;
        }
        xze.j((ma5) objS2, qc5Var);
        boolean zI2 = qc5Var.i(d86Var);
        Object objS3 = qc5Var.S();
        if (zI2 || objS3 == j48Var) {
            objS3 = new e86(0, d86Var, b86Var);
            qc5Var.o0(objS3);
        }
        xze.c(b86Var, (Function1) objS3, qc5Var);
        return b86Var;
    }

    public static final isa d(isa isaVar, csa csaVar, int i) {
        return new isa(csaVar.f.a(i), i, isaVar.c);
    }

    public static boolean e(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = e(file2) && z;
        }
        return z;
    }

    public static final d86 f(String str, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        if (objS == s43.a) {
            objS = new d86();
            qc5Var.o0(objS);
        }
        d86 d86Var = (d86) objS;
        d86Var.a(qc5Var, 0);
        return d86Var;
    }

    public static final isa g(final eta etaVar, final csa csaVar, isa isaVar) {
        final int i = etaVar.b() ? csaVar.c : csaVar.d;
        int iK = etaVar.b() ? etaVar.k() : etaVar.f();
        int i2 = csaVar.b;
        f5c f5cVar = csaVar.f;
        int i3 = csaVar.e;
        if (iK != i2) {
            return csaVar.a(i);
        }
        je2 je2Var = new je2(csaVar, i, 5);
        d17 d17Var = d17.b;
        final ex6 ex6VarC = tob.c(d17Var, je2Var);
        final int i4 = etaVar.b() ? csaVar.d : csaVar.c;
        ex6 ex6VarC2 = tob.c(d17Var, new ma5() { // from class: lsa
            @Override // defpackage.ma5
            public final Object invoke() {
                int iIntValue = ((Number) ex6VarC.getValue()).intValue();
                eta etaVar2 = etaVar;
                boolean zB = etaVar2.b();
                boolean z = etaVar2.h() == ek3.a;
                csa csaVar2 = csaVar;
                f5c f5cVar2 = csaVar2.f;
                int i5 = i;
                long jK = f5cVar2.k(i5);
                f5c f5cVar3 = csaVar2.f;
                m48 m48Var = f5cVar3.b;
                int i6 = p5c.c;
                int iH = (int) (jK >> 32);
                int i7 = m48Var.f;
                if (m48Var.d(iH) != iIntValue) {
                    iH = iIntValue >= i7 ? f5cVar3.h(i7 - 1) : f5cVar3.h(iIntValue);
                }
                int iC = (int) (jK & 4294967295L);
                if (m48Var.d(iC) != iIntValue) {
                    iC = iIntValue >= i7 ? m48Var.c(i7 - 1, false) : m48Var.c(iIntValue, false);
                }
                int i8 = i4;
                if (iH == i8) {
                    return csaVar2.a(iC);
                }
                if (iC == i8) {
                    return csaVar2.a(iH);
                }
                if (!(zB ^ z) ? i5 >= iH : i5 > iC) {
                    iH = iC;
                }
                return csaVar2.a(iH);
            }
        });
        if (csaVar.a != isaVar.c) {
            return (isa) ex6VarC2.getValue();
        }
        if (i == i3) {
            return isaVar;
        }
        if (((Number) ex6VarC.getValue()).intValue() != f5cVar.b.d(i3)) {
            return (isa) ex6VarC2.getValue();
        }
        int i5 = isaVar.b;
        long jK = f5cVar.k(i5);
        boolean zB = etaVar.b();
        if (i3 != -1) {
            if (i != i3) {
                if (!(zB ^ (csaVar.b() == ek3.a))) {
                }
            }
            return csaVar.a(i);
        }
        int i6 = p5c.c;
        return (i5 == ((int) (jK >> 32)) || i5 == ((int) (jK & 4294967295L))) ? (isa) ex6VarC2.getValue() : csaVar.a(i);
    }
}
