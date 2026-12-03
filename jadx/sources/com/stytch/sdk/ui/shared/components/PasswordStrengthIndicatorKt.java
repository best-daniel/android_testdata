package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.common.network.models.Feedback;
import com.stytch.sdk.ui.shared.components.PasswordStrengthIndicatorKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.bx6;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.dmd;
import defpackage.es0;
import defpackage.etb;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i1f;
import defpackage.i6c;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.kv2;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.my0;
import defpackage.nr;
import defpackage.ojf;
import defpackage.pof;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.sm9;
import defpackage.sob;
import defpackage.tcf;
import defpackage.vk4;
import defpackage.w30;
import defpackage.wu0;
import defpackage.xbf;
import defpackage.xse;
import defpackage.y1a;
import defpackage.z1a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordStrengthIndicatorKt {
    private static final int MAX_SCORE = 3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public static final void PasswordStrengthIndicator(final Feedback feedback, final int i, Composer composer, final int i2) {
        qc5 qc5Var;
        w30 w30Var;
        r08 r08Var;
        ?? r2;
        qc5 qc5Var2;
        qc5 qc5Var3;
        es0 es0Var = mm5.Z;
        feedback.getClass();
        qc5 qc5Var4 = (qc5) composer;
        qc5Var4.g0(1967330545);
        int i3 = (i2 & 6) == 0 ? i2 | (qc5Var4.i(feedback) ? 4 : 2) : i2;
        if ((i2 & 48) == 0) {
            i3 |= qc5Var4.e(i) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && qc5Var4.G()) {
            qc5Var4.Y();
            qc5Var3 = qc5Var4;
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var4.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography = (StytchTypography) qc5Var4.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            long jB = tcf.b(stytchTheme.getInputBorderColor());
            long jB2 = tcf.b(i < 3 ? stytchTheme.getErrorColor() : stytchTheme.getSuccessColor());
            r08 r08Var2 = r08.b;
            Modifier modifierL = xbf.l(m8b.d(r08Var2, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var4, 0);
            int iB = cjf.b(qc5Var4);
            gx8 gx8VarM = qc5Var4.m();
            Modifier modifierF = gjf.f(qc5Var4, modifierL);
            m43.r.getClass();
            ma5 ma5Var = l43.b;
            qc5Var4.i0();
            if (qc5Var4.S) {
                qc5Var4.l(ma5Var);
            } else {
                qc5Var4.r0();
            }
            nr nrVar = l43.f;
            bjf.j(nrVar, qc5Var4, iw2VarA);
            nr nrVar2 = l43.e;
            bjf.j(nrVar2, qc5Var4, gx8VarM);
            nr nrVar3 = l43.g;
            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var4, iB, nrVar3);
            }
            nr nrVar4 = l43.d;
            bjf.j(nrVar4, qc5Var4, modifierF);
            Modifier modifierL2 = xbf.l(m8b.d(r08Var2, 1.0f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
            z1a z1aVarA = y1a.a(kjd.f, es0Var, qc5Var4, 6);
            int iB2 = cjf.b(qc5Var4);
            gx8 gx8VarM2 = qc5Var4.m();
            Modifier modifierF2 = gjf.f(qc5Var4, modifierL2);
            qc5Var4.i0();
            if (qc5Var4.S) {
                qc5Var4.l(ma5Var);
            } else {
                qc5Var4.r0();
            }
            bjf.j(nrVar, qc5Var4, z1aVarA);
            bjf.j(nrVar2, qc5Var4, gx8VarM2);
            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                hh3.v(iB2, qc5Var4, iB2, nrVar3);
            }
            bjf.j(nrVar4, qc5Var4, modifierF2);
            qc5Var4.e0(-984897679);
            int i4 = 0;
            while (i4 < 4) {
                my0.a(dmd.b(m8b.f(m8b.d(r08Var2, 1.0f).e(new bx6(1.0f, true)), 4.0f), i >= i4 ? jB2 : jB, cjf.a), qc5Var4, 0);
                qc5Var4.e0(-984886657);
                if (i4 < 3) {
                    i1f.a(qc5Var4, m8b.p(r08Var2, 4.0f));
                }
                qc5Var4.q(false);
                i4++;
            }
            qc5Var4.q(false);
            qc5Var4.q(true);
            if (i < 3) {
                qc5Var4.e0(-12714896);
                qc5Var4.e0(-410589);
                boolean zK = sob.K(feedback.getWarning());
                w30 w30Var2 = kjd.a;
                if (zK) {
                    w30Var = w30Var2;
                    r08Var = r08Var2;
                    r2 = 0;
                    qc5Var2 = qc5Var4;
                } else {
                    z1a z1aVarA2 = y1a.a(w30Var2, es0Var, qc5Var4, 0);
                    int iB3 = cjf.b(qc5Var4);
                    gx8 gx8VarM3 = qc5Var4.m();
                    Modifier modifierF3 = gjf.f(qc5Var4, r08Var2);
                    m43.r.getClass();
                    ma5 ma5Var2 = l43.b;
                    qc5Var4.i0();
                    if (qc5Var4.S) {
                        qc5Var4.l(ma5Var2);
                    } else {
                        qc5Var4.r0();
                    }
                    bjf.j(l43.f, qc5Var4, z1aVarA2);
                    bjf.j(l43.e, qc5Var4, gx8VarM3);
                    nr nrVar5 = l43.g;
                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB3))) {
                        hh3.v(iB3, qc5Var4, iB3, nrVar5);
                    }
                    bjf.j(l43.d, qc5Var4, modifierF3);
                    r08Var = r08Var2;
                    w30Var = w30Var2;
                    r2 = 0;
                    xse.a(pof.d(qc5Var4, R.drawable.crossicon), null, xbf.l(m8b.p(r08Var2, 16.0f), 0.0f, 6.0f, 4.0f, 0.0f, 9), null, null, 0.0f, new wu0(jB2, 5), qc5Var4, 432, 56);
                    c5c.b(StringExtensionsKt.mapZxcvbnToStringResource(feedback.getWarning(), qc5Var4, 0), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getCaption(), jB2, 0L, null, null, null, 0L, 5, 0L, null, null, 16744446), qc5Var4, 0, 0, 65534);
                    qc5 qc5Var5 = qc5Var4;
                    qc5Var5.q(true);
                    qc5Var2 = qc5Var5;
                }
                qc5Var2.q(r2);
                List<String> suggestions = feedback.getSuggestions();
                ArrayList arrayList = new ArrayList(kv2.d(suggestions, 10));
                qc5 qc5Var6 = qc5Var2;
                for (String str : suggestions) {
                    w30 w30Var3 = w30Var;
                    z1a z1aVarA3 = y1a.a(w30Var3, es0Var, qc5Var6, r2);
                    int iB4 = cjf.b(qc5Var6);
                    gx8 gx8VarM4 = qc5Var6.m();
                    Modifier modifierF4 = gjf.f(qc5Var6, r08Var);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var6.i0();
                    if (qc5Var6.S) {
                        qc5Var6.l(f63Var);
                    } else {
                        qc5Var6.r0();
                    }
                    bjf.j(l43.f, qc5Var6, z1aVarA3);
                    bjf.j(l43.e, qc5Var6, gx8VarM4);
                    nr nrVar6 = l43.g;
                    if (qc5Var6.S || !rg6.d(qc5Var6.S(), Integer.valueOf(iB4))) {
                        hh3.v(iB4, qc5Var6, iB4, nrVar6);
                    }
                    bjf.j(l43.d, qc5Var6, modifierF4);
                    w30Var = w30Var3;
                    ArrayList arrayList2 = arrayList;
                    qc5 qc5Var7 = qc5Var6;
                    c5c.b("•", xbf.l(m8b.p(r08Var, 16.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getCaption(), tcf.b(stytchTheme.getSecondaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), qc5Var7, 54, 0, 65532);
                    c5c.b(StringExtensionsKt.mapZxcvbnToStringResource(str, qc5Var7, r2), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getCaption(), tcf.b(stytchTheme.getSecondaryTextColor()), 0L, null, null, null, 0L, 5, 0L, null, null, 16744446), qc5Var7, 0, 0, 65534);
                    qc5 qc5Var8 = qc5Var7;
                    qc5Var8.q(true);
                    arrayList2.add(iic.a);
                    arrayList = arrayList2;
                    es0Var = es0Var;
                    r08Var = r08Var;
                    qc5Var6 = qc5Var8;
                }
                qc5Var6.q(r2);
                qc5Var = qc5Var6;
            } else {
                qc5Var4.e0(-11018266);
                c5c.b(j5f.i(qc5Var4, R.string.stytch_feedback_good_password_message), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getCaption(), jB2, 0L, null, null, null, 0L, 5, 0L, null, null, 16744446), qc5Var4, 0, 0, 65534);
                qc5 qc5Var9 = qc5Var4;
                qc5Var9.q(false);
                qc5Var = qc5Var9;
            }
            qc5Var.q(true);
            qc5Var3 = qc5Var;
        }
        sm9 sm9VarU = qc5Var3.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: bu8
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return PasswordStrengthIndicatorKt.PasswordStrengthIndicator$lambda$6(feedback, i, i2, (Composer) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordStrengthIndicator$lambda$6(Feedback feedback, int i, int i2, Composer composer, int i3) {
        PasswordStrengthIndicator(feedback, i, composer, bc3.h(i2 | 1));
        return iic.a;
    }

    private static final void PreviewPasswordStrengthIndicator(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1850908307);
        if (i == 0 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            final Feedback feedback = new Feedback(kv2.n("Repeats like \"aaa\" are easy to guess.", "Avoid recent years."), "Names and surnames by themselves are easy to guess.", null);
            etb.a(m8b.c, null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, xse.k(621526898, new bb5() { // from class: com.stytch.sdk.ui.shared.components.PasswordStrengthIndicatorKt.PreviewPasswordStrengthIndicator.1
                public final void invoke(Composer composer2, int i2) {
                    if ((i2 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    Modifier modifierI = ojf.i(xbf.k(r08.b, 32.0f, 64.0f, 32.0f, 24.0f).e(m8b.c), ojf.g(composer2));
                    Feedback feedback2 = feedback;
                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer2, 0);
                    int iB = cjf.b(composer2);
                    qc5 qc5Var3 = (qc5) composer2;
                    gx8 gx8VarM = qc5Var3.m();
                    Modifier modifierF = gjf.f(composer2, modifierI);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(l43.f, composer2, iw2VarA);
                    bjf.j(l43.e, composer2, gx8VarM);
                    nr nrVar = l43.g;
                    if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                        hh3.v(iB, qc5Var3, iB, nrVar);
                    }
                    bjf.j(l43.d, composer2, modifierF);
                    PasswordStrengthIndicatorKt.PasswordStrengthIndicator(feedback2, 2, composer2, 48);
                    qc5Var3.q(true);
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
            sm9VarU.d = new vk4(i, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PreviewPasswordStrengthIndicator$lambda$7(int i, Composer composer, int i2) {
        PreviewPasswordStrengthIndicator(composer, bc3.h(i | 1));
        return iic.a;
    }
}
