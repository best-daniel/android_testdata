package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h9f {
    public static boolean a;

    public static final void a(final List list, w65 w65Var, long j, final long j2, g9c g9cVar, Modifier modifier, Composer composer, int i) {
        int i2;
        final w65 w65Var2;
        final long j3;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(2005951632);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var2.g(list) : qc5Var2.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            w65Var2 = w65Var;
            i2 |= qc5Var2.g(w65Var2) ? 32 : 16;
        } else {
            w65Var2 = w65Var;
        }
        if ((i & 384) == 0) {
            j3 = j;
            i2 |= qc5Var2.f(j3) ? 256 : 128;
        } else {
            j3 = j;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var2.f(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var2.i(g9cVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var2.g(modifier) ? 131072 : 65536;
        }
        if (qc5Var2.V(i2 & 1, (74899 & i2) != 74898)) {
            Set set = v42.a;
            final long jC = v42.c(g9cVar, azc.a());
            final float fD0 = ((p24) qc5Var2.k(h63.h)).d0();
            es0 es0Var = mm5.Z;
            Modifier modifierD = m8b.d(modifier, 1.0f);
            z23 z23VarK = xse.k(-680431756, new bb5() { // from class: vg2
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    Composer composer2 = (Composer) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    qc5 qc5Var3 = (qc5) composer2;
                    if (qc5Var3.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Set set2 = v42.a;
                        List list2 = list;
                        String str = (String) list2.get(0);
                        long j4 = jC;
                        qv2 qv2Var = new qv2(j4);
                        w65 w65Var3 = w65Var2;
                        long j5 = j3;
                        n32 n32Var = new n32(16.0d, w65Var3, w65Var3, j5, qv2Var);
                        boolean zA = azc.a();
                        float f = fD0;
                        c5c.e(v42.b(str, n32Var, f, null, zA), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, e72.G(16.0d, w65Var3, j5, 20.0d, qc5Var3, 3078, 0), qc5Var3, 0, 0, 262142);
                        String str2 = (String) list2.get(1);
                        qv2 qv2Var2 = new qv2(j4);
                        long j6 = j2;
                        c5c.e(v42.b(str2, new n32(16.0d, w65Var3, w65Var3, j6, qv2Var2), f, null, azc.a()), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(e72.G(16.0d, w65Var3, j6, 20.0d, qc5Var3, 3078, 0), 0L, 0L, null, null, "tnum", 0L, 6, 0L, null, null, 16744383), qc5Var3, 0, 0, 262142);
                    } else {
                        qc5Var3.Y();
                    }
                    return iic.a;
                }
            }, qc5Var2);
            qc5Var = qc5Var2;
            e72.t(es0Var, modifierD, z23VarK, qc5Var, 3126, 0);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ayb(list, w65Var, j, j2, g9cVar, modifier, i);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r34v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v10 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v16 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v20 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v20 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v1 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r34v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r34v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v4 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void b(defpackage.r72 r31, defpackage.g9c r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9f.b(r72, g9c, androidx.compose.runtime.Composer, int):void");
    }

    public static final void c(boolean z, r72 r72Var, g9c g9cVar, y28 y28Var, ma5 ma5Var, ma5 ma5Var2, Composer composer, int i) {
        w4b w4bVar;
        ma5Var.getClass();
        ma5Var2.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-233770244);
        int i2 = i | (qc5Var.h(z) ? 4 : 2) | (qc5Var.i(r72Var) ? 32 : 16) | (qc5Var.i(g9cVar) ? 256 : 128) | (qc5Var.i(y28Var) ? 2048 : 1024) | (qc5Var.i(ma5Var2) ? 131072 : 65536);
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            jf3 jf3Var = null;
            w4b w4bVarF = a08.f(true, null, qc5Var, 6, 2);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zG = ((i2 & 14) == 4) | qc5Var.g(w4bVarF) | ((458752 & i2) == 131072);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                w4bVar = w4bVarF;
                vt1 vt1Var = new vt1(z, w4bVar, ma5Var2, jf3Var, 2);
                qc5Var.o0(vt1Var);
                objS = vt1Var;
            } else {
                w4bVar = w4bVarF;
            }
            xze.f((bb5) objS, qc5Var, boolValueOf);
            int i3 = (i2 & 896) | 12582960 | ((i2 >> 6) & 7168);
            nnf.b(w4bVar, fn8.a, g9cVar, ma5Var2, 0L, 0L, 0.0f, xse.k(-1783586978, new gg(r72Var, g9cVar, y28Var, ma5Var, 9), qc5Var), qc5Var, i3, 112);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vn(z, r72Var, g9cVar, y28Var, ma5Var, ma5Var2, i);
        }
    }

    public static final void d(List list, boolean z, Function1 function1, g9c g9cVar, r28 r28Var, Modifier modifier, Composer composer, int i) {
        int i2;
        Function1 function2 = function1;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1923365921);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(list) : qc5Var.i(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(function2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(g9cVar) ? 2048 : 1024;
        }
        r28 r28Var2 = r28Var;
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(r28Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.g(modifier) ? 131072 : 65536;
        }
        if (qc5Var.V(i2 & 1, (74899 & i2) != 74898)) {
            long jE = e72.E(g9cVar, "textPrimary", qv2.b, azc.a());
            y68 y68Var = azc.a;
            long jB = azc.b(jw7.b, e72.E(g9cVar, "surfaceRaised", qv2.c(0.09f, qv2.e), true));
            e3b e3bVarA = new qn5(10.0d, 10.0d, 10.0d, 10.0d).a();
            Modifier modifierI = xbf.i(m8b.t(m8b.p(modifier, 274.0f), mm5.g, false), 10.0f, 12.0f);
            long j = jE;
            iw2 iw2VarA = hw2.a(new z30(2.0f, true, new oq3(14)), mm5.A1, qc5Var, 6);
            int iHashCode = Long.hashCode(qc5Var.T);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierI);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, iw2VarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            qc5Var.e0(-2136138998);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fw7 fw7Var = (fw7) it.next();
                r08 r08Var = r08.b;
                Modifier modifierD = m8b.d(r08Var, 1.0f);
                boolean zG = ((i2 & 896) == 256) | qc5Var.g(fw7Var);
                Object objS = qc5Var.S();
                if (zG || objS == s43.a) {
                    objS = new ge6(12, function2, fw7Var);
                    qc5Var.o0(objS);
                }
                e3b e3bVar = e3bVarA;
                int i3 = i2;
                Iterator it2 = it;
                long j2 = j;
                Modifier modifierH = xbf.h(mx1.B(modifierD, r28Var2, null, z, null, null, (ma5) objS, qc5Var, 26), 8.0f);
                z1a z1aVarA = y1a.a(new z30(12.0f, true, new oq3(14)), mm5.y1, qc5Var, 54);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierH);
                m43.r.getClass();
                f63 f63Var2 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                nr nrVar = l43.f;
                bjf.j(nrVar, qc5Var, z1aVarA);
                nr nrVar2 = l43.e;
                bjf.j(nrVar2, qc5Var, gx8VarM2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                nr nrVar3 = l43.g;
                bjf.j(nrVar3, qc5Var, numValueOf);
                e43 e43Var = l43.h;
                bjf.i(qc5Var, e43Var);
                nr nrVar4 = l43.d;
                bjf.j(nrVar4, qc5Var, modifierF2);
                Modifier modifierB = dmd.b(m8b.l(r08Var, 40.0f), jB, e3bVar);
                js7 js7VarC = my0.c(mm5.e, false);
                int iHashCode3 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM3 = qc5Var.m();
                Modifier modifierF3 = gjf.f(qc5Var, modifierB);
                qc5Var.i0();
                long j3 = jB;
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar, qc5Var, js7VarC);
                bjf.j(nrVar2, qc5Var, gx8VarM3);
                ih1.o(iHashCode3, qc5Var, nrVar3, qc5Var, e43Var);
                bjf.j(nrVar4, qc5Var, modifierF3);
                qc5 qc5Var2 = qc5Var;
                w50.a.a(fw7Var.a, null, new qv2(j2), null, null, qc5Var2, 196608, 26);
                qc5Var2.q(true);
                c5c.d(fw7Var.b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, e72.G(18.0d, w65.b, j2, 22.0d, qc5Var2, 3126, 0), qc5Var2, 0, 24576, 114686);
                qc5Var = qc5Var2;
                qc5Var.q(true);
                function2 = function1;
                r28Var2 = r28Var;
                j = j2;
                it = it2;
                e3bVarA = e3bVar;
                jB = j3;
                i2 = i3;
            }
            qc5Var.q(false);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new hr0(list, z, function1, g9cVar, r28Var, modifier, i, 4);
        }
    }

    public static final void e(yt1 yt1Var, List list, final ma5 ma5Var, final ma5 ma5Var2, boolean z, g9c g9cVar, r28 r28Var, Modifier modifier, Composer composer, int i) {
        qc5 qc5Var;
        Modifier modifier2;
        boolean z2;
        yr yrVar;
        j48 j48Var;
        final y68 y68Var;
        boolean z3;
        Object od6Var;
        Boolean bool;
        y68 y68Var2;
        int i2;
        yr yrVar2;
        yt1 yt1Var2;
        int i3;
        long jA;
        yr yrVar3;
        boolean z4;
        y68 y68Var3;
        r08 r08Var;
        boolean z5;
        list.getClass();
        ma5Var.getClass();
        ma5Var2.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(569945887);
        int i4 = i | (qc5Var2.g(yt1Var) ? 4 : 2) | (qc5Var2.g(list) ? 32 : 16) | (qc5Var2.i(ma5Var) ? 2048 : 1024) | (qc5Var2.i(ma5Var2) ? 16384 : 8192) | (qc5Var2.h(z) ? 131072 : 65536) | (qc5Var2.i(g9cVar) ? 1048576 : 524288) | (qc5Var2.i(r28Var) ? 8388608 : 4194304) | 100663296;
        if (qc5Var2.V(i4 & 1, (38347923 & i4) != 38347922)) {
            boolean zA = yt1Var.a();
            if (zA) {
                qc5Var2.e0(-2037802355);
                z2 = ((pc6) qc5Var2.k(sd6.a)).d;
                qc5Var2.q(false);
            } else {
                qc5Var2.e0(1252637672);
                qc5Var2.q(false);
                z2 = false;
            }
            int i5 = i4 & 14;
            boolean z6 = i5 == 4;
            Object objS = qc5Var2.S();
            j48 j48Var2 = s43.a;
            if (z6 || objS == j48Var2) {
                objS = new nd6(yt1Var, 8);
                qc5Var2.o0(objS);
            }
            fte.a(z2, (ma5) objS, qc5Var2, 0, 0);
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean z7 = ((458752 & i4) == 131072) | (i5 == 4);
            Object objS2 = qc5Var2.S();
            jf3 jf3Var = null;
            if (z7 || objS2 == j48Var2) {
                objS2 = new kr0(2, jf3Var, yt1Var, z);
                qc5Var2.o0(objS2);
            }
            xze.f((bb5) objS2, qc5Var2, boolValueOf);
            Object objS3 = qc5Var2.S();
            if (objS3 == j48Var2) {
                objS3 = j.f(Boolean.FALSE);
                qc5Var2.o0(objS3);
            }
            y68 y68Var4 = (y68) objS3;
            Object objS4 = qc5Var2.S();
            if (objS4 == j48Var2) {
                objS4 = yl3.a(0.0f);
                qc5Var2.o0(objS4);
            }
            yr yrVar4 = (yr) objS4;
            Object objS5 = qc5Var2.S();
            if (objS5 == j48Var2) {
                objS5 = yl3.a(1.0f);
                qc5Var2.o0(objS5);
            }
            yr yrVar5 = (yr) objS5;
            Object objS6 = qc5Var2.S();
            if (objS6 == j48Var2) {
                objS6 = j.f(new xa6(0L));
                qc5Var2.o0(objS6);
            }
            final y68 y68Var5 = (y68) objS6;
            Object objS7 = qc5Var2.S();
            if (objS7 == j48Var2) {
                objS7 = j.f(null);
                qc5Var2.o0(objS7);
            }
            y68 y68Var6 = (y68) objS7;
            boolean zI = (i5 == 4) | qc5Var2.i(yrVar4);
            Object objS8 = qc5Var2.S();
            if (zI || objS8 == j48Var2) {
                yrVar = yrVar4;
                j48Var = j48Var2;
                objS8 = new er5(yt1Var, yrVar, y68Var6, jf3Var, 10);
                y68Var = y68Var6;
                z3 = true;
                qc5Var2.o0(objS8);
            } else {
                j48Var = j48Var2;
                y68Var = y68Var6;
                yrVar = yrVar4;
                z3 = true;
            }
            xze.f((bb5) objS8, qc5Var2, iic.a);
            Boolean boolValueOf2 = Boolean.valueOf(zA);
            boolean zH = qc5Var2.h(zA) | qc5Var2.i(yrVar5) | qc5Var2.i(yrVar) | (i5 == 4 ? z3 : false);
            Object objS9 = qc5Var2.S();
            if (zH || objS9 == j48Var) {
                bool = boolValueOf2;
                y68Var2 = y68Var4;
                i2 = i5;
                yr yrVar6 = yrVar;
                od6Var = new od6(zA, yrVar5, yrVar6, y68Var2, yt1Var, null, 1);
                yrVar2 = yrVar5;
                yrVar = yrVar6;
                zA = zA;
                yt1Var2 = yt1Var;
                qc5Var2.o0(od6Var);
            } else {
                yt1Var2 = yt1Var;
                i2 = i5;
                y68Var2 = y68Var4;
                bool = boolValueOf2;
                od6Var = objS9;
                yrVar2 = yrVar5;
            }
            xze.f((bb5) od6Var, qc5Var2, bool);
            uz4 uz4Var = m8b.c;
            js7 js7VarC = my0.c(mm5.a, false);
            int iHashCode = Long.hashCode(qc5Var2.T);
            gx8 gx8VarM = qc5Var2.m();
            Modifier modifierF = gjf.f(qc5Var2, uz4Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var2.i0();
            y68 y68Var7 = y68Var2;
            if (qc5Var2.S) {
                qc5Var2.l(f63Var);
            } else {
                qc5Var2.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var2, js7VarC);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var2, gx8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            nr nrVar3 = l43.g;
            bjf.j(nrVar3, qc5Var2, numValueOf);
            e43 e43Var = l43.h;
            bjf.i(qc5Var2, e43Var);
            boolean z8 = zA;
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var2, modifierF);
            if (z8) {
                qc5Var2.e0(-138685863);
                i3 = i2;
                boolean z9 = i3 == 4 ? z3 : false;
                Object objS10 = qc5Var2.S();
                if (z9 || objS10 == j48Var) {
                    objS10 = new om(yt1Var2, 6);
                    qc5Var2.o0(objS10);
                }
                my0.a(wtb.a(uz4Var, yt1Var2, (PointerInputEventHandler) objS10), qc5Var2, 0);
                qc5Var2.q(false);
            } else {
                i3 = i2;
                qc5Var2.e0(-138547479);
                qc5Var2.q(false);
            }
            boolean z10 = (((Float) y68Var.getValue()) == null || z8 || ((Boolean) y68Var7.getValue()).booleanValue()) ? false : z3;
            r08 r08Var2 = r08.b;
            if (z8 || ((Boolean) y68Var7.getValue()).booleanValue() || z10) {
                qc5Var2.e0(-138283886);
                d9c d9cVar = (d9c) g9cVar.h.get("surfaceSystem");
                if (d9cVar != null) {
                    jA = lf5.a(d9cVar.a, qv2.b);
                } else {
                    jA = qv2.e;
                }
                final boolean z11 = z10;
                boolean zH2 = ((r19 & 7168) == 2048 ? z3 : false) | qc5Var2.h(z10) | qc5Var2.i(yrVar) | ((r19 & 57344) == 16384 ? z3 : false);
                Object objS11 = qc5Var2.S();
                if (zH2 || objS11 == j48Var) {
                    final yr yrVar7 = yrVar;
                    objS11 = new Function3() { // from class: hw7
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            float fFloatValue;
                            ls7 ls7Var = (ls7) obj;
                            fs7 fs7Var = (fs7) obj2;
                            final bd3 bd3Var = (bd3) obj3;
                            ls7Var.getClass();
                            fs7Var.getClass();
                            if (z11) {
                                Float f = (Float) y68Var.getValue();
                                fFloatValue = f != null ? f.floatValue() : 0.0f;
                            } else {
                                fFloatValue = ((Number) yrVar7.e()).floatValue();
                            }
                            double d = fFloatValue;
                            y68 y68Var8 = y68Var5;
                            double dMax = Math.max(((double) ((int) (((xa6) y68Var8.getValue()).a >> 32))) / ((double) ls7Var.c()), 36.0d);
                            double dMax2 = Math.max(((double) ((int) (((xa6) y68Var8.getValue()).a & 4294967295L))) / ((double) ls7Var.c()), 36.0d);
                            int iN = qr7.n(ksb.e(dMax, 36.0d, d, 36.0d) * ((double) ls7Var.c()));
                            final int iN2 = qr7.n(ksb.e(dMax2, 36.0d, d, 36.0d) * ((double) ls7Var.c()));
                            double d2 = 1.0d - d;
                            final double d3 = (d2 * 6.0d) + 16.0d;
                            final double dDoubleValue = (((Number) ma5Var2.invoke()).doubleValue() * d) + ((((Number) ma5Var.invoke()).doubleValue() + 6.0d) * d2);
                            if (!((iN2 >= 0) & (iN >= 0))) {
                                q86.a("width and height must be >= 0");
                            }
                            final p09 p09VarZ = fs7Var.z(dd3.h(iN, iN, iN2, iN2));
                            return ls7Var.w(bd3.h(bd3Var.a), bd3.g(bd3Var.a), cn4.a, new Function1() { // from class: gw7
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    o09 o09Var = (o09) obj4;
                                    o09Var.getClass();
                                    o09Var.j(0.0f, qr7.n(d3 * ((double) o09Var.c())), (bd3.g(bd3Var.a) - qr7.n(dDoubleValue * ((double) o09Var.c()))) - iN2, p09VarZ);
                                    return iic.a;
                                }
                            });
                        }
                    };
                    yrVar3 = yrVar7;
                    z4 = z11;
                    y68Var3 = y68Var5;
                    qc5Var2.o0(objS11);
                } else {
                    yrVar3 = yrVar;
                    y68Var3 = y68Var5;
                    z4 = z11;
                }
                Modifier modifierC = o7f.c(r17, (Function3) objS11);
                boolean zI2 = qc5Var2.i(yrVar2);
                boolean z12 = z4;
                Object objS12 = qc5Var2.S();
                if (zI2 || objS12 == j48Var) {
                    objS12 = new ex1(yrVar2, 10);
                    qc5Var2.o0(objS12);
                }
                Modifier modifierE = w2f.e(modifierC, (Function1) objS12);
                if (z12) {
                    qc5Var2.e0(-136637352);
                    Object objS13 = qc5Var2.S();
                    if (objS13 == j48Var) {
                        objS13 = new hg7(4);
                        qc5Var2.o0(objS13);
                    }
                    modifierE = w2f.e(modifierE, (Function1) objS13);
                    qc5Var2.q(false);
                } else {
                    qc5Var2.e0(-136405751);
                    qc5Var2.q(false);
                }
                List list2 = (List) g9cVar.g.get("shadowMenuPanel");
                qn5 qn5Var = jw7.a;
                long j = qv2.b;
                boolean z13 = qv2.d(jA) == 1.0f ? z3 : false;
                modifierE.getClass();
                qn5Var.getClass();
                if (list2 != null && !list2.isEmpty()) {
                    modifierE = xye.c(modifierE, new w2b(z13, jv2.n0(list2, 4), qn5Var, j, 1.0f));
                }
                Modifier modifierA = acf.a(dmd.b(modifierE, jA, qn5Var.a()), qn5Var.a());
                js7 js7VarC2 = my0.c(mm5.g, false);
                int iHashCode2 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM2 = qc5Var2.m();
                Modifier modifierF2 = gjf.f(qc5Var2, modifierA);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar, qc5Var2, js7VarC2);
                bjf.j(nrVar2, qc5Var2, gx8VarM2);
                ih1.o(iHashCode2, qc5Var2, nrVar3, qc5Var2, e43Var);
                bjf.j(nrVar4, qc5Var2, modifierF2);
                Object objS14 = qc5Var2.S();
                if (objS14 == j48Var) {
                    objS14 = im.k;
                    qc5Var2.o0(objS14);
                }
                js7 js7Var = (js7) objS14;
                int iHashCode3 = Long.hashCode(qc5Var2.T);
                gx8 gx8VarM3 = qc5Var2.m();
                Modifier modifierF3 = gjf.f(qc5Var2, r17);
                qc5Var2.i0();
                if (qc5Var2.S) {
                    qc5Var2.l(f63Var);
                } else {
                    qc5Var2.r0();
                }
                bjf.j(nrVar, qc5Var2, js7Var);
                bjf.j(nrVar2, qc5Var2, gx8VarM3);
                ih1.o(iHashCode3, qc5Var2, nrVar3, qc5Var2, e43Var);
                bjf.j(nrVar4, qc5Var2, modifierF3);
                boolean z14 = i3 == 4 ? z3 : false;
                Object objS15 = qc5Var2.S();
                if (z14 || objS15 == j48Var) {
                    objS15 = new iw7(yt1Var2, 0);
                    qc5Var2.o0(objS15);
                }
                Function1 function1 = (Function1) objS15;
                Object objS16 = qc5Var2.S();
                if (objS16 == j48Var) {
                    objS16 = new gq(y68Var3, 24);
                    qc5Var2.o0(objS16);
                }
                Modifier modifierF4 = waf.f(r17, (Function1) objS16);
                yr yrVar8 = yrVar3;
                boolean zH3 = qc5Var2.h(z12) | qc5Var2.i(yrVar8);
                Object objS17 = qc5Var2.S();
                if (zH3 || objS17 == j48Var) {
                    objS17 = new l11(z12, yrVar8, y68Var, 4);
                    qc5Var2.o0(objS17);
                }
                int i6 = i4 >> 9;
                r08Var = r08Var2;
                qc5Var = qc5Var2;
                z5 = z3;
                d(list, z8, function1, g9cVar, r28Var, w2f.e(modifierF4, (Function1) objS17), qc5Var, ((r19 >> 3) & 14) | (i6 & 7168) | (i6 & 57344));
                hh3.x(qc5Var, z5, z5, false);
            } else {
                qc5Var2.e0(-133956503);
                qc5Var2.q(false);
                qc5Var = qc5Var2;
                r08Var = r08Var2;
                z5 = z3;
            }
            qc5Var.q(z5);
            modifier2 = r08Var;
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
            modifier2 = modifier;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new tr1(yt1Var, list, ma5Var, ma5Var2, z, g9cVar, r28Var, modifier2, i);
        }
    }

    public static String f(c51 c51Var) {
        StringBuilder sb = new StringBuilder(c51Var.size());
        for (int i = 0; i < c51Var.size(); i++) {
            byte bA = c51Var.a(i);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                        } else {
                            sb.append((char) bA);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static LocalDate g(String str) {
        Object ev9Var;
        Object obj = 1;
        str.getClass();
        List listX = sob.X(str, new char[]{'-'}, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = listX.iterator();
        while (it.hasNext()) {
            Integer numW = zob.w((String) it.next());
            if (numW != null) {
                arrayList.add(numW);
            }
        }
        if (arrayList.isEmpty()) {
            LocalDate localDate = Instant.ofEpochMilli(System.currentTimeMillis()).atZone(ZoneId.systemDefault()).toLocalDate();
            localDate.getClass();
            return localDate;
        }
        try {
            ev9Var = LocalDate.of(((Number) arrayList.get(0)).intValue(), ((Number) (1 < arrayList.size() ? arrayList.get(1) : obj)).intValue(), ((Number) (2 < arrayList.size() ? arrayList.get(2) : 1)).intValue());
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        LocalDate localDate2 = (LocalDate) ev9Var;
        if (localDate2 != null) {
            return localDate2;
        }
        LocalDate localDate3 = Instant.ofEpochMilli(System.currentTimeMillis()).atZone(ZoneId.systemDefault()).toLocalDate();
        localDate3.getClass();
        return localDate3;
    }
}
