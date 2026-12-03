package com.stytch.sdk.ui.b2c;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.screens.MainScreen;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.bx6;
import defpackage.cjf;
import defpackage.dmd;
import defpackage.es0;
import defpackage.etb;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hp;
import defpackage.hw2;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.mm5;
import defpackage.n11;
import defpackage.nr;
import defpackage.ojf;
import defpackage.pb8;
import defpackage.pof;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.ub8;
import defpackage.uz4;
import defpackage.x40;
import defpackage.xbf;
import defpackage.xse;
import defpackage.y1a;
import defpackage.z1a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchAuthenticationAppKt {
    public static final void StytchAuthenticationApp(Modifier modifier, final BootstrapData bootstrapData, StytchProductConfig stytchProductConfig, hp hpVar, Function1 function1, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        Modifier modifier3;
        final hp hpVar2 = hpVar;
        bootstrapData.getClass();
        stytchProductConfig.getClass();
        function1.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1934835958);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (qc5Var.g(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= qc5Var.i(bootstrapData) ? 32 : 16;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? qc5Var.g(hpVar2) : qc5Var.i(hpVar2) ? 2048 : 1024;
        }
        if ((i3 & 1043) == 1042 && qc5Var.G()) {
            qc5Var.Y();
            modifier3 = modifier2;
        } else {
            modifier3 = i4 != 0 ? r08.b : modifier2;
            if (i5 != 0) {
                hpVar2 = null;
            }
            etb.a(modifier3.e(m8b.c), null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, xse.k(696920741, new bb5() { // from class: com.stytch.sdk.ui.b2c.StytchAuthenticationAppKt.StytchAuthenticationApp.1
                public final void invoke(Composer composer2, int i6) {
                    boolean z;
                    if ((i6 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    r08 r08Var = r08.b;
                    Modifier modifierK = xbf.k(r08Var, 0.0f, 64.0f, 0.0f, 0.0f);
                    uz4 uz4Var = m8b.c;
                    Modifier modifierI = ojf.i(modifierK.e(uz4Var), ojf.g(composer2));
                    BootstrapData bootstrapData2 = bootstrapData;
                    final hp hpVar3 = hpVar2;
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
                    nr nrVar = l43.f;
                    bjf.j(nrVar, composer2, iw2VarA);
                    nr nrVar2 = l43.e;
                    bjf.j(nrVar2, composer2, gx8VarM);
                    nr nrVar3 = l43.g;
                    if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                        hh3.v(iB, qc5Var3, iB, nrVar3);
                    }
                    nr nrVar4 = l43.d;
                    bjf.j(nrVar4, composer2, modifierF);
                    Modifier modifierI2 = xbf.i(uz4Var.e(new bx6(1.0f, true)), 32.0f, 0.0f);
                    es0 es0Var = mm5.Z;
                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 0);
                    int iB2 = cjf.b(composer2);
                    gx8 gx8VarM2 = qc5Var3.m();
                    Modifier modifierF2 = gjf.f(composer2, modifierI2);
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    bjf.j(nrVar, composer2, z1aVarA);
                    bjf.j(nrVar2, composer2, gx8VarM2);
                    if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB2))) {
                        hh3.v(iB2, qc5Var3, iB2, nrVar3);
                    }
                    bjf.j(nrVar4, composer2, modifierF2);
                    ub8.b(x40.v(new hp[]{MainScreen.INSTANCE, hpVar3}), xse.k(-270963358, new Function3() { // from class: com.stytch.sdk.ui.b2c.StytchAuthenticationAppKt$StytchAuthenticationApp$1$1$1$1
                        public final void invoke(pb8 pb8Var, Composer composer3, int i7) {
                            pb8Var.getClass();
                            if ((i7 & 6) == 0) {
                                i7 |= (i7 & 8) == 0 ? ((qc5) composer3).g(pb8Var) : ((qc5) composer3).i(pb8Var) ? 4 : 2;
                            }
                            if ((i7 & 19) == 18) {
                                qc5 qc5Var4 = (qc5) composer3;
                                if (qc5Var4.G()) {
                                    qc5Var4.Y();
                                    return;
                                }
                            }
                            hp hpVar4 = hpVar3;
                            if (hpVar4 != null) {
                                pb8Var.c(hpVar4);
                            }
                            ub8.a(composer3, 0);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((pb8) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, composer2), composer2, hp.$stable | 24576);
                    qc5Var3.q(true);
                    qc5Var3.e0(-307747580);
                    if (bootstrapData2.getDisableSDKWatermark()) {
                        z = true;
                    } else {
                        Modifier modifierI3 = xbf.i(dmd.b(m8b.d(r08Var, 1.0f), tcf.c(255, 255, 255, 128), cjf.a), 0.0f, 8.0f);
                        z1a z1aVarA2 = y1a.a(kjd.e, es0Var, composer2, 6);
                        int iB3 = cjf.b(composer2);
                        gx8 gx8VarM3 = qc5Var3.m();
                        Modifier modifierF3 = gjf.f(composer2, modifierI3);
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        bjf.j(nrVar, composer2, z1aVarA2);
                        bjf.j(nrVar2, composer2, gx8VarM3);
                        if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB3))) {
                            hh3.v(iB3, qc5Var3, iB3, nrVar3);
                        }
                        bjf.j(nrVar4, composer2, modifierF3);
                        xse.a(pof.d(composer2, R.drawable.powered_by_stytch), j5f.i(composer2, R.string.stytch_watermark_text), m8b.f(r08Var, 19.0f), null, null, 0.0f, null, composer2, 384, 120);
                        z = true;
                        qc5Var3.q(true);
                    }
                    qc5Var3.q(false);
                    qc5Var3.q(z);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, 12582912, 122);
        }
        hp hpVar3 = hpVar2;
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new n11(modifier3, bootstrapData, stytchProductConfig, hpVar3, function1, i, i2, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchAuthenticationApp$lambda$0(Modifier modifier, BootstrapData bootstrapData, StytchProductConfig stytchProductConfig, hp hpVar, Function1 function1, int i, int i2, Composer composer, int i3) {
        StytchAuthenticationApp(modifier, bootstrapData, stytchProductConfig, hpVar, function1, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
