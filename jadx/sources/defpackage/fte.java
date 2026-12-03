package defpackage;

import android.media.ImageReader;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fte {
    public static final z23 a = new z23(new c33(12), false, -1003864587);

    public static final void a(boolean z, ma5 ma5Var, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-361453782);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (qc5Var.h(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        if (qc5Var.V(i3 & 1, (i3 & 19) != 18)) {
            boolean z3 = i4 != 0 ? true : z2;
            Object objA = gf7.a(qc5Var);
            if (objA == null) {
                qc5Var.e0(535274673);
                objA = hf7.a(qc5Var);
            } else {
                qc5Var.e0(535271790);
            }
            qc5Var.q(false);
            if (objA == null) {
                oq3.j("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zG = qc5Var.g(objA);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zG || objS == j48Var) {
                za8 za8Var = objA instanceof za8 ? (za8) objA : null;
                ya8 navigationEventDispatcher = za8Var != null ? za8Var.getNavigationEventDispatcher() : null;
                ri8 ri8Var = objA instanceof ri8 ? (ri8) objA : null;
                objS = new fo0(navigationEventDispatcher, ri8Var != null ? ri8Var.getOnBackPressedDispatcher() : null);
                qc5Var.o0(objS);
            }
            fo0 fo0Var = (fo0) objS;
            long j = qc5Var.T;
            boolean zG2 = qc5Var.g(fo0Var) | qc5Var.f(j);
            Object objS2 = qc5Var.S();
            Object obj = objS2;
            if (zG2 || objS2 == j48Var) {
                r33 r33Var = new r33(new go0(objA, j));
                r33Var.c = new vo2(7);
                qc5Var.o0(r33Var);
                obj = r33Var;
            }
            r33 r33Var2 = (r33) obj;
            qc5Var.e0(-585307852);
            boolean zI = qc5Var.i(r33Var2) | ((i3 & 112) == 32);
            Object objS3 = qc5Var.S();
            if (zI || objS3 == j48Var) {
                objS3 = new m8(8, r33Var2, ma5Var);
                qc5Var.o0(objS3);
            }
            xze.j((ma5) objS3, qc5Var);
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i5 = i3 & 14;
            boolean zI2 = qc5Var.i(r33Var2) | (i5 == 4);
            Object objS4 = qc5Var.S();
            if (zI2 || objS4 == j48Var) {
                objS4 = new ho0(r33Var2, z3, 0);
                qc5Var.o0(objS4);
            }
            j7f.a(boolValueOf, r33Var2, null, (Function1) objS4, qc5Var, i5);
            boolean zI3 = qc5Var.i(fo0Var) | qc5Var.i(r33Var2);
            Object objS5 = qc5Var.S();
            if (zI3 || objS5 == j48Var) {
                objS5 = new o1(9, fo0Var, r33Var2);
                qc5Var.o0(objS5);
            }
            xze.b(fo0Var, r33Var2, (Function1) objS5, qc5Var);
            qc5Var.q(false);
            z2 = z3;
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new io0(z2, ma5Var, i, i2);
        }
    }

    public static s7b b(int i, int i2, int i3, int i4) {
        return new s7b(ImageReader.newInstance(i, i2, i3, i4));
    }

    public static dpa c(b bVar) {
        c cVarJ;
        b bVar2;
        String strK;
        Map mapJ;
        if (bVar != null && (cVarJ = frf.j(bVar)) != null && (bVar2 = (b) cVarJ.get("source")) != null && (strK = frf.k(bVar2)) != null) {
            String str = strK.length() > 0 ? strK : null;
            if (str != null) {
                b bVar3 = (b) cVarJ.get("signatures");
                if (bVar3 == null || (mapJ = frf.j(bVar3)) == null) {
                    mapJ = cn4.a;
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : mapJ.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String strK2 = frf.k((b) entry.getValue());
                    lr8 lr8Var = strK2 != null ? new lr8(str2, strK2) : null;
                    if (lr8Var != null) {
                        arrayList.add(lr8Var);
                    }
                }
                return new dpa(str, jq7.o(arrayList), cpa.Server, (b) cVarJ.get(BuildConfig.BUILD_TYPE), (b) cVarJ.get("provenance"));
            }
        }
        return null;
    }
}
