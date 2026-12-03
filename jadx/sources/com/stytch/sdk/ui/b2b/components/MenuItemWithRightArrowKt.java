package com.stytch.sdk.ui.b2b.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.i6c;
import defpackage.iic;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.n16;
import defpackage.n5e;
import defpackage.nr;
import defpackage.p2f;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.ts1;
import defpackage.w65;
import defpackage.xbf;
import defpackage.y1a;
import defpackage.yg;
import defpackage.z1a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MenuItemWithRightArrowKt {
    public static final void MenuItemWithRightArrow(String str, ma5 ma5Var, Composer composer, int i) {
        int i2;
        str.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-2098313085);
        if ((i & 6) == 0) {
            i2 = i | (qc5Var.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        int i3 = 23;
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            Modifier modifierJ = xbf.j(m8b.d(r08.b, 1.0f), 0.0f, 16.0f, 1);
            qc5Var.e0(-615084376);
            boolean z = (i2 & 112) == 32;
            Object objS = qc5Var.S();
            if (z || objS == s43.a) {
                objS = new ts1(i3, ma5Var);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            Modifier modifierD = n5e.d(modifierJ, (ma5) objS);
            z1a z1aVarA = y1a.a(kjd.f, mm5.y1, qc5Var, 54);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierD);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, z1aVarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF);
            c5c.b(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getBody(), tcf.b(stytchTheme.getPrimaryTextColor()), 0L, w65.X, null, null, 0L, 0, 0L, null, null, 16777210), qc5Var, i2 & 14, 0, 65534);
            qc5Var = qc5Var;
            n16.a(p2f.b(), null, null, tcf.b(stytchTheme.getPrimaryTextColor()), qc5Var, 48, 4);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(str, ma5Var, i, 23);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MenuItemWithRightArrow$lambda$1$lambda$0(ma5 ma5Var) {
        ma5Var.invoke();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MenuItemWithRightArrow$lambda$3(String str, ma5 ma5Var, int i, Composer composer, int i2) {
        MenuItemWithRightArrow(str, ma5Var, composer, bc3.h(i | 1));
        return iic.a;
    }
}
