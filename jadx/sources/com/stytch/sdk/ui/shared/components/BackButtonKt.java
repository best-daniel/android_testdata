package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.aw2;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.be3;
import defpackage.cua;
import defpackage.eua;
import defpackage.g18;
import defpackage.iic;
import defpackage.j5f;
import defpackage.k16;
import defpackage.ma5;
import defpackage.n16;
import defpackage.pof;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.s43;
import defpackage.sm9;
import defpackage.sta;
import defpackage.tcf;
import defpackage.ty;
import defpackage.u2f;
import defpackage.v3f;
import defpackage.xbf;
import defpackage.xse;
import defpackage.yv2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BackButtonKt {
    public static final void BackButton(ma5 ma5Var, Composer composer, int i) {
        int i2;
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(815118173);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(ma5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            final String strI = j5f.i(qc5Var, R.string.stytch_semantics_back_button);
            Modifier modifierL = xbf.l(r08.b, 0.0f, 0.0f, 0.0f, 24.0f, 7);
            qc5Var.e0(540729781);
            boolean zG = qc5Var.g(strI);
            Object objS = qc5Var.S();
            if (zG || objS == s43.a) {
                objS = new ty(strI, 8);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            Modifier modifierB = sta.b(modifierL, false, (Function1) objS);
            long jB = tcf.b(stytchTheme.getPrimaryTextColor());
            long j = qv2.j;
            float f = u2f.f;
            long jC = qv2.c(f, jB);
            yv2 yv2Var = (yv2) qc5Var.k(aw2.a);
            long j2 = ((qv2) qc5Var.k(be3.a)).a;
            k16 k16Var = yv2Var.Y;
            if (k16Var == null) {
                long j3 = qv2.i;
                k16Var = new k16(j3, j2, j3, qv2.c(f, j2));
                yv2Var.Y = k16Var;
            }
            v3f.c(ma5Var, modifierB, false, k16Var.a(j, jB, j, jC), xse.k(-1641886112, new bb5() { // from class: com.stytch.sdk.ui.shared.components.BackButtonKt.BackButton.2
                public final void invoke(Composer composer2, int i3) {
                    if ((i3 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    n16.b(pof.d(composer2, R.drawable.arrow_back), strI, null, 0L, composer2, 0, 12);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, 196608 | (i2 & 14), 20);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(ma5Var, i, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic BackButton$lambda$1$lambda$0(String str, eua euaVar) {
        euaVar.getClass();
        cua.c(str, euaVar);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic BackButton$lambda$2(ma5 ma5Var, int i, Composer composer, int i2) {
        BackButton(ma5Var, composer, bc3.h(i | 1));
        return iic.a;
    }
}
