package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.common.network.models.LUDSRequirements;
import com.stytch.sdk.common.network.models.PasswordConfig;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bg5;
import defpackage.bjf;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.es0;
import defpackage.etb;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i6c;
import defpackage.iic;
import defpackage.ir8;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.mm5;
import defpackage.nr;
import defpackage.pof;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.vk4;
import defpackage.w30;
import defpackage.xbf;
import defpackage.xse;
import defpackage.y1a;
import defpackage.z1a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class LUDSIndicatorKt {
    public static final void LUDSIndicator(LUDSRequirements lUDSRequirements, boolean z, Composer composer, int i) {
        int i2;
        int i3;
        ir8 ir8VarD;
        int i4;
        f63 f63Var;
        nr nrVar;
        ir8 ir8VarD2;
        lUDSRequirements.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-752754603);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? qc5Var.g(lUDSRequirements) : qc5Var.i(lUDSRequirements) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
            i4 = 1;
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            BootstrapData bootstrapData = (BootstrapData) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchBootstrapData());
            boolean z2 = lUDSRequirements.getMissingCharacters() == 0;
            boolean z3 = lUDSRequirements.getMissingComplexity() == 0;
            r08 r08Var = r08.b;
            Modifier modifierL = xbf.l(r08Var, 0.0f, 0.0f, 0.0f, 16.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierL);
            m43.r.getClass();
            f63 f63Var2 = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var2);
            } else {
                qc5Var.r0();
            }
            nr nrVar2 = l43.f;
            bjf.j(nrVar2, qc5Var, iw2VarA);
            nr nrVar3 = l43.e;
            bjf.j(nrVar3, qc5Var, gx8VarM);
            nr nrVar4 = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar4);
            }
            nr nrVar5 = l43.d;
            bjf.j(nrVar5, qc5Var, modifierF);
            es0 es0Var = mm5.Z;
            w30 w30Var = kjd.a;
            z1a z1aVarA = y1a.a(w30Var, es0Var, qc5Var, 0);
            int iB2 = cjf.b(qc5Var);
            gx8 gx8VarM2 = qc5Var.m();
            Modifier modifierF2 = gjf.f(qc5Var, r08Var);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var2);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar2, qc5Var, z1aVarA);
            bjf.j(nrVar3, qc5Var, gx8VarM2);
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB2))) {
                hh3.v(iB2, qc5Var, iB2, nrVar4);
            }
            bjf.j(nrVar5, qc5Var, modifierF2);
            if (z2) {
                qc5Var.e0(-1999987192);
                ir8VarD = pof.d(qc5Var, R.drawable.checkicon);
                i3 = 0;
                qc5Var.q(false);
            } else {
                i3 = 0;
                qc5Var.e0(-1999891960);
                ir8VarD = pof.d(qc5Var, R.drawable.crossicon);
                qc5Var.q(false);
            }
            xse.a(ir8VarD, null, xbf.l(m8b.p(r08Var, 16.0f), 0.0f, 6.0f, 4.0f, 0.0f, 9), null, null, 0.0f, null, qc5Var, 432, 120);
            int i5 = R.string.stytch_feedback_luds_missing_characters_message;
            PasswordConfig passwordConfig = bootstrapData.getPasswordConfig();
            i4 = 1;
            c5c.b(j5f.h(i5, new Object[]{Integer.valueOf(passwordConfig != null ? passwordConfig.getLudsMinimumCount() : i3)}, qc5Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getCaption(), z2 ? tcf.b(stytchTheme.getSuccessColor()) : tcf.b(stytchTheme.getErrorColor()), 0L, null, null, null, 0L, 5, 0L, null, null, 16744446), qc5Var, 0, 0, 65534);
            qc5Var.q(true);
            z1a z1aVarA2 = y1a.a(w30Var, es0Var, qc5Var, 0);
            int iB3 = cjf.b(qc5Var);
            gx8 gx8VarM3 = qc5Var.m();
            Modifier modifierF3 = gjf.f(qc5Var, r08Var);
            qc5Var.i0();
            if (qc5Var.S) {
                f63Var = f63Var2;
                qc5Var.l(f63Var);
            } else {
                f63Var = f63Var2;
                qc5Var.r0();
            }
            bjf.j(nrVar2, qc5Var, z1aVarA2);
            bjf.j(nrVar3, qc5Var, gx8VarM3);
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB3))) {
                nrVar = nrVar4;
                hh3.v(iB3, qc5Var, iB3, nrVar);
            } else {
                nrVar = nrVar4;
            }
            bjf.j(nrVar5, qc5Var, modifierF3);
            if (z3) {
                qc5Var.e0(-1998811672);
                ir8VarD2 = pof.d(qc5Var, R.drawable.checkicon);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-1998716440);
                ir8VarD2 = pof.d(qc5Var, R.drawable.crossicon);
                qc5Var.q(false);
            }
            nr nrVar6 = nrVar;
            f63 f63Var3 = f63Var;
            xse.a(ir8VarD2, null, xbf.l(m8b.p(r08Var, 16.0f), 0.0f, 6.0f, 4.0f, 0.0f, 9), null, null, 0.0f, null, qc5Var, 432, 120);
            int i6 = R.string.stytch_feedback_luds_missing_complexity_message;
            PasswordConfig passwordConfig2 = bootstrapData.getPasswordConfig();
            c5c.b(j5f.h(i6, new Object[]{Integer.valueOf(passwordConfig2 != null ? passwordConfig2.getLudsComplexity() : 0)}, qc5Var), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getCaption(), z3 ? tcf.b(stytchTheme.getSuccessColor()) : tcf.b(stytchTheme.getErrorColor()), 0L, null, null, null, 0L, 5, 0L, null, null, 16744446), qc5Var, 0, 0, 65534);
            qc5Var = qc5Var;
            qc5Var.q(true);
            qc5Var.e0(167592001);
            boolean z4 = false;
            if (z) {
                z1a z1aVarA3 = y1a.a(w30Var, es0Var, qc5Var, 0);
                int iB4 = cjf.b(qc5Var);
                gx8 gx8VarM4 = qc5Var.m();
                Modifier modifierF4 = gjf.f(qc5Var, r08Var);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var3);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar2, qc5Var, z1aVarA3);
                bjf.j(nrVar3, qc5Var, gx8VarM4);
                if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB4))) {
                    hh3.v(iB4, qc5Var, iB4, nrVar6);
                }
                bjf.j(nrVar5, qc5Var, modifierF4);
                xse.a(pof.d(qc5Var, R.drawable.crossicon), null, xbf.l(m8b.p(r08Var, 16.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, qc5Var, 432, 120);
                c5c.b(j5f.i(qc5Var, R.string.stytch_feedback_luds_breached_password_warning), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getCaption(), tcf.b(stytchTheme.getErrorColor()), 0L, null, null, null, 0L, 5, 0L, null, null, 16744446), qc5Var, 0, 0, 65534);
                qc5Var = qc5Var;
                qc5Var.q(true);
                z4 = false;
            }
            qc5Var.q(z4);
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bg5(lUDSRequirements, z, i, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic LUDSIndicator$lambda$4(LUDSRequirements lUDSRequirements, boolean z, int i, Composer composer, int i2) {
        LUDSIndicator(lUDSRequirements, z, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void PreviewLUDSIndicator(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(85223277);
        if (i == 0 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            final LUDSRequirements lUDSRequirements = new LUDSRequirements(false, false, false, false, 0, 0);
            etb.a(m8b.c, null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, xse.k(973620338, new bb5() { // from class: com.stytch.sdk.ui.shared.components.LUDSIndicatorKt.PreviewLUDSIndicator.1
                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    LUDSIndicatorKt.LUDSIndicator(lUDSRequirements, false, composer2, 48);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, 12582918, 122);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vk4(i, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PreviewLUDSIndicator$lambda$5(int i, Composer composer, int i2) {
        PreviewLUDSIndicator(composer, bc3.h(i | 1));
        return iic.a;
    }
}
