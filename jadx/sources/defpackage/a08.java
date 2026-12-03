package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pickle.client.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a08 {
    public static final long a = icf.a(0.5f, 0.0f);

    /* JADX WARN: Failed to calculate best type for var: r23v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v0 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r23v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v1 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r4v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v16 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r5v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v3 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r6v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v27 ??, new type: qc5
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
    /* JADX WARN: Failed to calculate best type for var: r6v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v7 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v7 ??, new type: qc5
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
    /* JADX WARN: Failed to calculate best type for var: r6v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v8 ??, new type: qc5
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r6v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v8 ??, new type: qc5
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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v4 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void a(defpackage.ma5 r30, androidx.compose.ui.Modifier r31, defpackage.w4b r32, float r33, boolean r34, defpackage.e3b r35, long r36, long r38, long r40, defpackage.z23 r42, defpackage.bb5 r43, defpackage.b08 r44, defpackage.z23 r45, androidx.compose.runtime.Composer r46, int r47) {
        /*
            Method dump skipped, instruction units count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a08.a(ma5, androidx.compose.ui.Modifier, w4b, float, boolean, e3b, long, long, long, z23, bb5, b08, z23, androidx.compose.runtime.Composer, int):void");
    }

    public static final void b(final yr yrVar, final xh3 xh3Var, final ma5 ma5Var, final Function1 function1, final Modifier modifier, final w4b w4bVar, final float f, final boolean z, final e3b e3bVar, final long j, final long j2, final float f2, final z23 z23Var, final bb5 bb5Var, final z23 z23Var2, Composer composer, final int i) {
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-37400432);
        int i2 = i | (qc5Var2.i(yrVar) ? 32 : 16) | (qc5Var2.i(xh3Var) ? 256 : 128) | (qc5Var2.i(ma5Var) ? 2048 : 1024) | (qc5Var2.i(function1) ? 16384 : 8192) | (qc5Var2.g(modifier) ? 131072 : 65536) | (qc5Var2.g(w4bVar) ? 1048576 : 524288) | (qc5Var2.d(f) ? 8388608 : 4194304) | (qc5Var2.h(z) ? 67108864 : 33554432) | (qc5Var2.g(e3bVar) ? 536870912 : 268435456);
        int i3 = (qc5Var2.f(j) ? 4 : 2) | (qc5Var2.f(j2) ? 32 : 16) | (qc5Var2.d(f2) ? 256 : 128) | (qc5Var2.i(z23Var) ? 2048 : 1024) | (qc5Var2.i(bb5Var) ? 16384 : 8192) | (qc5Var2.i(z23Var2) ? 131072 : 65536);
        if (qc5Var2.V(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 74899) == 74898) ? false : true)) {
            qc5Var2.a0();
            if ((i & 1) != 0 && !qc5Var2.D()) {
                qc5Var2.Y();
            }
            qc5Var2.r();
            String strB = s5f.b(qc5Var2, R.string.m3c_bottom_sheet_pane_title);
            Modifier modifierD = m8b.d(m8b.q(xy0.a.a(modifier, mm5.b), 0.0f, f, 1), 1.0f);
            Modifier modifierD2 = r08.b;
            j48 j48Var = s43.a;
            if (z) {
                qc5Var2.e0(-1582035383);
                boolean z2 = (((i2 & 3670016) ^ 1572864) > 1048576 && qc5Var2.g(w4bVar)) || (i2 & 1572864) == 1048576;
                Object objS = qc5Var2.S();
                if (z2 || objS == j48Var) {
                    wec wecVar = r4b.a;
                    objS = new q4b(w4bVar, function1);
                    qc5Var2.o0(objS);
                }
                modifierD2 = caf.d(modifierD2, (mc8) objS, null);
                qc5Var2.q(false);
            } else {
                qc5Var2.e0(-1582020872);
                qc5Var2.q(false);
            }
            Modifier modifierE = modifierD.e(modifierD2);
            ej ejVar = w4bVar.d;
            ej ejVar2 = w4bVar.d;
            int i4 = (i2 & 3670016) ^ 1572864;
            boolean z3 = (i4 > 1048576 && qc5Var2.g(w4bVar)) || (i2 & 1572864) == 1048576;
            Object objS2 = qc5Var2.S();
            int i5 = 6;
            if (z3 || objS2 == j48Var) {
                objS2 = new cs5(w4bVar, i5);
                qc5Var2.o0(objS2);
            }
            Modifier modifierE2 = modifierE.e(new ec4(ejVar, (bb5) objS2));
            c96 c96Var = (c96) ejVar2.f;
            boolean z4 = z && w4bVar.e();
            boolean z5 = ((tbb) ((y68) ejVar2.h)).getValue() != null;
            boolean z6 = (i2 & 57344) == 16384;
            Object objS3 = qc5Var2.S();
            if (z6 || objS3 == j48Var) {
                objS3 = new xz7(function1, null);
                qc5Var2.o0(objS3);
            }
            Modifier modifierE3 = modifierE2.e(new hc4(c96Var, z4, z5, ic4.a, (Function3) objS3));
            boolean zG = qc5Var2.g(strB);
            Object objS4 = qc5Var2.S();
            if (zG || objS4 == j48Var) {
                objS4 = new ie6(strB, 8);
                qc5Var2.o0(objS4);
            }
            Modifier modifierB = sta.b(modifierE3, false, (Function1) objS4);
            int iK = (int) ((mbb) ejVar2.k).k();
            if (iK < 0) {
                iK = 0;
            }
            Modifier modifierE4 = modifierB.e(new gic(new f15(iK)));
            boolean z7 = ((i4 > 1048576 && qc5Var2.g(w4bVar)) || (i2 & 1572864) == 1048576) | ((i2 & 112) == 32 || qc5Var2.i(yrVar));
            Object objS5 = qc5Var2.S();
            if (z7 || objS5 == j48Var) {
                objS5 = new e86(20, w4bVar, yrVar);
                qc5Var2.o0(objS5);
            }
            int i6 = i3 << 6;
            qc5Var = qc5Var2;
            etb.a(w2f.e(w2f.e(modifierE4, (Function1) objS5), new vx0(w4bVar, 0)), e3bVar, j, j2, f2, xse.k(728743275, new zz7(bb5Var, yrVar, w4bVar, z23Var, z23Var2, ma5Var, xh3Var, z), qc5Var2), qc5Var, ((i2 >> 24) & 112) | 12582912 | (i6 & 896) | (i6 & 7168) | (i6 & 57344), 96);
        } else {
            qc5Var = qc5Var2;
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(xh3Var, ma5Var, function1, modifier, w4bVar, f, z, e3bVar, j, j2, f2, z23Var, bb5Var, z23Var2, i) { // from class: uz7
                public final /* synthetic */ z23 A1;
                public final /* synthetic */ bb5 B1;
                public final /* synthetic */ z23 C1;
                public final /* synthetic */ boolean X;
                public final /* synthetic */ e3b Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ xh3 b;
                public final /* synthetic */ ma5 c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ Modifier e;
                public final /* synthetic */ w4b f;
                public final /* synthetic */ float g;
                public final /* synthetic */ long y1;
                public final /* synthetic */ float z1;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(71);
                    a08.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, this.A1, this.B1, this.C1, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final void c(final long j, final ma5 ma5Var, final boolean z, Composer composer, final int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-391613911);
        int i2 = 4;
        int i3 = i | (qc5Var.f(j) ? 4 : 2) | (qc5Var.i(ma5Var) ? 32 : 16) | (qc5Var.h(z) ? 256 : 128) | (qc5Var.h(true) ? 2048 : 1024);
        if (!qc5Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            qc5Var.Y();
        } else if (j != 16) {
            qc5Var.e0(-1438582326);
            ykb ykbVarB = as.b(z ? 1.0f : 0.0f, gjf.m(o28.c, qc5Var), null, qc5Var, 0, 28);
            String strB = s5f.b(qc5Var, R.string.close_sheet);
            qc5Var.e0(-1438283579);
            int i4 = i3 & 112;
            boolean z2 = i4 == 32;
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (z2 || objS == j48Var) {
                objS = new mv1(i2, ma5Var);
                qc5Var.o0(objS);
            }
            Modifier modifierA = wtb.a(r08.b, ma5Var, (PointerInputEventHandler) objS);
            boolean zG = (i4 == 32) | qc5Var.g(strB);
            Object objS2 = qc5Var.S();
            if (zG || objS2 == j48Var) {
                objS2 = new sz7(strB, ma5Var, 0);
                qc5Var.o0(objS2);
            }
            Modifier modifierB = sta.b(modifierA, true, (Function1) objS2);
            qc5Var.q(false);
            Modifier modifierE = m8b.c.e(modifierB);
            boolean zG2 = qc5Var.g(ykbVarB) | ((i3 & 14) == 4);
            Object objS3 = qc5Var.S();
            if (zG2 || objS3 == j48Var) {
                objS3 = new dv0(j, ykbVarB);
                qc5Var.o0(objS3);
            }
            u2f.a(modifierE, (Function1) objS3, qc5Var, 0);
            qc5Var.q(false);
        } else {
            qc5Var.e0(-1437676103);
            qc5Var.q(false);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5(j, ma5Var, z, i) { // from class: tz7
                public final /* synthetic */ long a;
                public final /* synthetic */ ma5 b;
                public final /* synthetic */ boolean c;

                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iH = bc3.h(1);
                    a08.c(this.a, this.b, this.c, (Composer) obj, iH);
                    return iic.a;
                }
            };
        }
    }

    public static final float d(fw9 fw9Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fw9Var.D1 >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (dcf.c(0.0f, Math.min(fw9Var.E1.c() * 48.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final float e(fw9 fw9Var, float f) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fw9Var.D1 & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (dcf.c(0.0f, Math.min(fw9Var.E1.c() * 24.0f, fIntBitsToFloat), f) / fIntBitsToFloat);
    }

    public static final w4b f(boolean z, Function1 function1, Composer composer, int i, int i2) {
        byte b = 0;
        boolean z2 = (i2 & 1) != 0 ? false : z;
        int i3 = i2 & 2;
        j48 j48Var = s43.a;
        if (i3 != 0) {
            qc5 qc5Var = (qc5) composer;
            Object objS = qc5Var.S();
            if (objS == j48Var) {
                objS = new hg7(7);
                qc5Var.o0(objS);
            }
            function1 = (Function1) objS;
        }
        Function1 function2 = function1;
        int i4 = (i & 14) | 384 | (i & 112);
        wec wecVar = r4b.a;
        float f = ox0.b;
        float f2 = ox0.c;
        qc5 qc5Var2 = (qc5) composer;
        p24 p24Var = (p24) qc5Var2.k(h63.h);
        boolean zG = qc5Var2.g(p24Var) | qc5Var2.d(f);
        Object objS2 = qc5Var2.S();
        Object obj = objS2;
        if (zG || objS2 == j48Var) {
            p4b p4bVar = new p4b(p24Var, f, b);
            qc5Var2.o0(p4bVar);
            obj = p4bVar;
        }
        ma5 ma5Var = (ma5) obj;
        boolean zG2 = qc5Var2.g(p24Var) | qc5Var2.d(f2);
        Object objS3 = qc5Var2.S();
        int i5 = 1;
        Object obj2 = objS3;
        if (zG2 || objS3 == j48Var) {
            p4b p4bVar2 = new p4b(p24Var, f2, i5);
            qc5Var2.o0(p4bVar2);
            obj2 = p4bVar2;
        }
        ma5 ma5Var2 = (ma5) obj2;
        Object[] objArr = {Boolean.valueOf(z2), function2, Boolean.FALSE};
        z9a z9aVar = new z9a(new baa(20, b), new tp(z2, ma5Var, ma5Var2, function2, 4));
        int i6 = (((((i4 & 14) ^ 6) <= 4 || !qc5Var2.h(z2)) && (i4 & 6) != 4) ? 0 : 1) | (qc5Var2.g(ma5Var) ? 1 : 0) | (qc5Var2.g(ma5Var2) ? 1 : 0);
        if ((((i4 & 112) ^ 48) <= 32 || !qc5Var2.g(function2)) && (i4 & 48) != 32) {
            i5 = 0;
        }
        int i7 = i6 | i5 | (qc5Var2.h(false) ? 1 : 0);
        Object objS4 = qc5Var2.S();
        if (i7 != 0 || objS4 == j48Var) {
            tf3 tf3Var = new tf3(z2, ma5Var, ma5Var2, y4b.a, function2);
            qc5Var2.o0(tf3Var);
            objS4 = tf3Var;
        }
        return (w4b) qr7.l(objArr, z9aVar, (ma5) objS4, qc5Var2, 0);
    }
}
