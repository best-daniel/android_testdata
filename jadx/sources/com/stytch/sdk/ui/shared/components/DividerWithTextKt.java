package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.b2a;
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
import defpackage.iof;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.mm5;
import defpackage.nr;
import defpackage.o11;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.y1a;
import defpackage.z1a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DividerWithTextKt {
    public static final void DividerWithText(Modifier modifier, String str, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        str.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1562207193);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = i | (qc5Var.g(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= qc5Var.g(str) ? 32 : 16;
        }
        int i5 = i3;
        if ((i5 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            r08 r08Var = r08.b;
            Modifier modifier3 = i4 != 0 ? r08Var : modifier2;
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            Modifier modifierF = m8b.f(m8b.d(modifier3, 1.0f), 25.0f);
            z1a z1aVarA = y1a.a(kjd.f, mm5.y1, qc5Var, 54);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, modifierF);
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
            bjf.j(l43.d, qc5Var, modifierF2);
            b2a b2aVar = b2a.a;
            iof.a(b2aVar.a(r08Var, 1.0f, true), 1.0f, tcf.b(stytchTheme.getDisabledTextColor()), qc5Var, 48, 0);
            c5c.b(str, b2aVar.a(r08Var, 0.5f, true), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getBody(), tcf.b(stytchTheme.getDisabledTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), qc5Var, (i5 >> 3) & 14, 0, 65532);
            qc5Var = qc5Var;
            iof.a(b2aVar.a(r08Var, 1.0f, true), 1.0f, tcf.b(stytchTheme.getDisabledTextColor()), qc5Var, 48, 0);
            qc5Var.q(true);
            modifier2 = modifier3;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new o11(modifier2, str, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DividerWithText$lambda$1(Modifier modifier, String str, int i, int i2, Composer composer, int i3) {
        DividerWithText(modifier, str, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
