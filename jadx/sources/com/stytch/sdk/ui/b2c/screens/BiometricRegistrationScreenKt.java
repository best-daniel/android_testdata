package com.stytch.sdk.ui.b2c.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.fragment.app.g;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.nr;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.se7;
import defpackage.sm9;
import defpackage.xbf;
import defpackage.yg;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BiometricRegistrationScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void BiometricRegistrationScreenComposable(Function1 function1, ma5 ma5Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(340849990);
        char c = 2;
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            Object objK = qc5Var.k(se7.a);
            objK.getClass();
            g gVar = (g) objK;
            Modifier modifierL = xbf.l(r08.b, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierL);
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
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2c_biometric_registration_title), 5, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2c_biometric_registration_body), 0, (qv2) null, qc5Var, 0, 13);
            String strI = j5f.i(qc5Var, R.string.stytch_b2c_button_enroll_biometrics);
            qc5Var.e0(743567168);
            boolean zI = ((i2 & 14) == 4) | qc5Var.i(gVar);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new m8(14, function1, gVar);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            StytchButtonKt.StytchButton(null, strI, true, (ma5) objS, qc5Var, 384, 1);
            StytchTextButtonKt.StytchTextButton((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2c_button_skip_for_now), (Integer) null, ma5Var, qc5Var, (i2 << 6) & 7168, 5);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(function1, ma5Var, i, c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic BiometricRegistrationScreenComposable$lambda$2$lambda$1$lambda$0(Function1 function1, g gVar) {
        function1.invoke(gVar);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic BiometricRegistrationScreenComposable$lambda$3(Function1 function1, ma5 ma5Var, int i, Composer composer, int i2) {
        BiometricRegistrationScreenComposable(function1, ma5Var, composer, bc3.h(i | 1));
        return iic.a;
    }
}
