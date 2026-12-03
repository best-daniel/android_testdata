package com.stytch.sdk.ui.b2b.screens.recoveryCodesSave;

import android.content.Context;
import android.content.Intent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.a65;
import defpackage.au8;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.bx6;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.dmd;
import defpackage.dn9;
import defpackage.ds0;
import defpackage.f63;
import defpackage.fc9;
import defpackage.fm7;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gt2;
import defpackage.gx8;
import defpackage.h63;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i1f;
import defpackage.i6c;
import defpackage.iic;
import defpackage.ik;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.js7;
import defpackage.jv2;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m0f;
import defpackage.m43;
import defpackage.m86;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.my0;
import defpackage.nr;
import defpackage.paf;
import defpackage.pxe;
import defpackage.q1a;
import defpackage.qc5;
import defpackage.qg6;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.su;
import defpackage.tcf;
import defpackage.uz4;
import defpackage.w65;
import defpackage.x30;
import defpackage.xbf;
import defpackage.xp6;
import defpackage.y1a;
import defpackage.y68;
import defpackage.z1a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class RecoveryCodesSaveScreenKt {
    public static final void RecoveryCodesSaveScreen(RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel, Composer composer, int i) {
        int i2;
        recoveryCodesSaveScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(285376187);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(recoveryCodesSaveScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            List<String> backupCodes = ((RecoveryCodesSaveScreenState) m0f.b(recoveryCodesSaveScreenViewModel.getRecoveryCodesSaveState(), qc5Var, 0).getValue()).getBackupCodes();
            qc5Var.e0(379647362);
            boolean zI = qc5Var.i(recoveryCodesSaveScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new RecoveryCodesSaveScreenKt$RecoveryCodesSaveScreen$1$1(recoveryCodesSaveScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            RecoveryCodesSaveScreenComposable(backupCodes, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(recoveryCodesSaveScreenViewModel, i, 20);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesSaveScreen$lambda$1(RecoveryCodesSaveScreenViewModel recoveryCodesSaveScreenViewModel, int i, Composer composer, int i2) {
        RecoveryCodesSaveScreen(recoveryCodesSaveScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:103:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:106:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x017a  */
    /* JADX WARN: Code duplicated, block: B:40:0x017e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0199  */
    /* JADX WARN: Code duplicated, block: B:48:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f7 A[LOOP:0: B:56:0x01f1->B:58:0x01f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:76:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0319  */
    /* JADX WARN: Code duplicated, block: B:82:0x031e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0321  */
    /* JADX WARN: Code duplicated, block: B:88:0x0348  */
    /* JADX WARN: Code duplicated, block: B:91:0x0351  */
    /* JADX WARN: Code duplicated, block: B:93:0x0354  */
    /* JADX WARN: Code duplicated, block: B:96:0x0378 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x037d  */
    /* JADX WARN: Multi-variable type inference failed */
    private static final void RecoveryCodesSaveScreenComposable(List<String> list, Function1 function1, Composer composer, int i) {
        nr nrVar;
        float f;
        int iB;
        int iB2;
        float f2;
        int i2;
        int iB3;
        f63 f63Var;
        nr nrVar2;
        float f3;
        boolean zI;
        Object objS;
        j48 j48Var;
        y68 y68Var;
        y68 y68Var2;
        float f4;
        boolean zI2;
        Object objS2;
        boolean z;
        boolean z2;
        Object objS3;
        Function1 function2;
        int i3;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-709447609);
        int i4 = (i & 6) == 0 ? i | (qc5Var.i(list) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i4 |= qc5Var.i(function1) ? 32 : 16;
        }
        int i5 = i4;
        if ((i5 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
            function2 = function1;
            i3 = 1;
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            gt2 gt2Var = (gt2) qc5Var.k(h63.e);
            String strV = jv2.V(list, "\n", null, null, null, 62);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", strV);
            intent.setType("text/plain");
            Intent intentCreateChooser = Intent.createChooser(intent, null);
            Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            qc5Var.e0(-1166611648);
            Object objS4 = qc5Var.S();
            j48 j48Var2 = s43.a;
            if (objS4 == j48Var2) {
                objS4 = j.f(Boolean.FALSE);
                qc5Var.o0(objS4);
            }
            y68 y68Var3 = (y68) objS4;
            qc5Var.q(false);
            ds0 ds0Var = mm5.A1;
            x30 x30Var = kjd.c;
            iw2 iw2VarA = hw2.a(x30Var, ds0Var, qc5Var, 0);
            int iB4 = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            r08 r08Var = r08.b;
            Modifier modifierF = gjf.f(qc5Var, r08Var);
            m43.r.getClass();
            f63 f63Var2 = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var2);
            } else {
                qc5Var.r0();
            }
            nr nrVar3 = l43.f;
            bjf.j(nrVar3, qc5Var, iw2VarA);
            nr nrVar4 = l43.e;
            bjf.j(nrVar4, qc5Var, gx8VarM);
            nr nrVar5 = l43.g;
            if (qc5Var.S) {
                nrVar = nrVar4;
            } else {
                nrVar = nrVar4;
                if (!rg6.d(qc5Var.S(), Integer.valueOf(iB4))) {
                }
                nr nrVar6 = l43.d;
                bjf.j(nrVar6, qc5Var, modifierF);
                nr nrVar7 = nrVar;
                PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_recovery_codes_save_title), 1, null, qc5Var, 0, 9);
                BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_recovery_codes_save_body), 0, (qv2) null, qc5Var, 0, 13);
                uz4 uz4Var = m8b.c;
                f = 1.0f;
                Modifier modifierC = pxe.c(dmd.b(uz4Var, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), cjf.a), 1.0f, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), q1a.a(stytchTheme.getButtonBorderRadius()));
                js7 js7VarC = my0.c(mm5.a, false);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierC);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar3, qc5Var, js7VarC);
                bjf.j(nrVar7, qc5Var, gx8VarM2);
                if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                    hh3.v(iB, qc5Var, iB, nrVar5);
                }
                bjf.j(nrVar6, qc5Var, modifierF2);
                Modifier modifierH = xbf.h(uz4Var, 16.0f);
                iw2 iw2VarA2 = hw2.a(x30Var, mm5.B1, qc5Var, 48);
                iB2 = cjf.b(qc5Var);
                gx8 gx8VarM3 = qc5Var.m();
                Modifier modifierF3 = gjf.f(qc5Var, modifierH);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar3, qc5Var, iw2VarA2);
                bjf.j(nrVar7, qc5Var, gx8VarM3);
                if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB2))) {
                    hh3.v(iB2, qc5Var, iB2, nrVar5);
                }
                bjf.j(nrVar6, qc5Var, modifierF3);
                qc5Var.e0(1267211504);
                for (String str : list) {
                    Modifier modifierL = xbf.l(m8b.d(r08Var, f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                    List listAsList = Arrays.asList(qg6.c(R.font.ibm_plex_mono_regular));
                    listAsList.getClass();
                    qc5 qc5Var2 = qc5Var;
                    c5c.b(str, modifierL, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, new i6c(tcf.b(stytchTheme.getPrimaryTextColor()), paf.e(16), w65.b, new a65(listAsList), null, 0L, null, 3, paf.e(20), null, null, 0, 16613336), qc5Var2, 48, 0, 65532);
                    f = f;
                    r08Var = r08Var;
                    qc5Var = qc5Var2;
                }
                f2 = f;
                r08 r08Var2 = r08Var;
                i2 = 2;
                hh3.x(qc5Var, false, true, true);
                i1f.a(qc5Var, m8b.f(r08Var2, 16.0f));
                Modifier modifierD = m8b.d(r08Var2, f2);
                z1a z1aVarA = y1a.a(kjd.f, mm5.y1, qc5Var, 54);
                iB3 = cjf.b(qc5Var);
                gx8 gx8VarM4 = qc5Var.m();
                Modifier modifierF4 = gjf.f(qc5Var, modifierD);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, z1aVarA);
                bjf.j(l43.e, qc5Var, gx8VarM4);
                nrVar2 = l43.g;
                if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB3))) {
                    hh3.v(iB3, qc5Var, iB3, nrVar2);
                }
                bjf.j(l43.d, qc5Var, modifierF4);
                if (f2 <= 0.0d) {
                    m86.a("invalid weight; must be greater than zero");
                }
                if (f2 > Float.MAX_VALUE) {
                    f3 = Float.MAX_VALUE;
                } else {
                    f3 = f2;
                }
                bx6 bx6Var = new bx6(f3, true);
                String strI = j5f.i(qc5Var, R.string.stytch_b2b_button_download_codes);
                qc5Var.e0(-1301513111);
                zI = qc5Var.i(context) | qc5Var.i(intentCreateChooser);
                objS = qc5Var.S();
                if (zI) {
                    j48Var = j48Var2;
                } else {
                    j48Var = j48Var2;
                    if (objS == j48Var) {
                        y68Var = y68Var3;
                    }
                    qc5Var.q(false);
                    y68Var2 = y68Var;
                    j48 j48Var3 = j48Var;
                    StytchTextButtonKt.StytchTextButton(bx6Var, strI, (Integer) null, (ma5) objS, qc5Var, 0, 4);
                    if (f2 <= 0.0d) {
                        m86.a("invalid weight; must be greater than zero");
                    }
                    if (f2 > Float.MAX_VALUE) {
                        f4 = Float.MAX_VALUE;
                    } else {
                        f4 = f2;
                    }
                    bx6 bx6Var2 = new bx6(f4, true);
                    String strI2 = j5f.i(qc5Var, R.string.stytch_b2b_button_copy_all);
                    qc5Var.e0(-1301504192);
                    zI2 = qc5Var.i(gt2Var) | qc5Var.g(strV);
                    objS2 = qc5Var.S();
                    if (!zI2 || objS2 == j48Var3) {
                        z = false;
                        objS2 = new dn9(gt2Var, strV, y68Var2, 0 == true ? 1 : 0);
                        qc5Var.o0(objS2);
                    } else {
                        z = false;
                    }
                    qc5Var.q(z);
                    StytchTextButtonKt.StytchTextButton(bx6Var2, strI2, (Integer) null, (ma5) objS2, qc5Var, 0, 4);
                    qc5Var.q(true);
                    i1f.a(qc5Var, m8b.f(r08Var2, 16.0f));
                    String strI3 = j5f.i(qc5Var, R.string.stytch_b2b_button_done);
                    boolean zRecoveryCodesSaveScreenComposable$lambda$4 = RecoveryCodesSaveScreenComposable$lambda$4(y68Var2);
                    qc5Var.e0(818136934);
                    if ((i5 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS3 = qc5Var.S();
                    if (!z2 || objS3 == j48Var3) {
                        function2 = function1;
                        objS3 = new au8(i2, function2);
                        qc5Var.o0(objS3);
                    } else {
                        function2 = function1;
                    }
                    qc5Var.q(false);
                    StytchButtonKt.StytchButton(null, strI3, zRecoveryCodesSaveScreenComposable$lambda$4, (ma5) objS3, qc5Var, 0, 1);
                    i3 = 1;
                    qc5Var.q(true);
                }
                y68Var = y68Var3;
                objS = new fc9(1, context, intentCreateChooser, y68Var);
                qc5Var.o0(objS);
                qc5Var.q(false);
                y68Var2 = y68Var;
                j48 j48Var4 = j48Var;
                StytchTextButtonKt.StytchTextButton(bx6Var, strI, (Integer) null, (ma5) objS, qc5Var, 0, 4);
                if (f2 <= 0.0d) {
                    m86.a("invalid weight; must be greater than zero");
                }
                if (f2 > Float.MAX_VALUE) {
                    f4 = Float.MAX_VALUE;
                } else {
                    f4 = f2;
                }
                bx6 bx6Var3 = new bx6(f4, true);
                String strI4 = j5f.i(qc5Var, R.string.stytch_b2b_button_copy_all);
                qc5Var.e0(-1301504192);
                zI2 = qc5Var.i(gt2Var) | qc5Var.g(strV);
                objS2 = qc5Var.S();
                if (zI2) {
                    z = false;
                    objS2 = new dn9(gt2Var, strV, y68Var2, 0 == true ? 1 : 0);
                    qc5Var.o0(objS2);
                } else {
                    z = false;
                    objS2 = new dn9(gt2Var, strV, y68Var2, 0 == true ? 1 : 0);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(z);
                StytchTextButtonKt.StytchTextButton(bx6Var3, strI4, (Integer) null, (ma5) objS2, qc5Var, 0, 4);
                qc5Var.q(true);
                i1f.a(qc5Var, m8b.f(r08Var2, 16.0f));
                String strI5 = j5f.i(qc5Var, R.string.stytch_b2b_button_done);
                boolean zRecoveryCodesSaveScreenComposable$lambda$5 = RecoveryCodesSaveScreenComposable$lambda$4(y68Var2);
                qc5Var.e0(818136934);
                if ((i5 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS3 = qc5Var.S();
                if (z2) {
                    function2 = function1;
                    objS3 = new au8(i2, function2);
                    qc5Var.o0(objS3);
                } else {
                    function2 = function1;
                    objS3 = new au8(i2, function2);
                    qc5Var.o0(objS3);
                }
                qc5Var.q(false);
                StytchButtonKt.StytchButton(null, strI5, zRecoveryCodesSaveScreenComposable$lambda$5, (ma5) objS3, qc5Var, 0, 1);
                i3 = 1;
                qc5Var.q(true);
            }
            hh3.v(iB4, qc5Var, iB4, nrVar5);
            nr nrVar8 = l43.d;
            bjf.j(nrVar8, qc5Var, modifierF);
            nr nrVar9 = nrVar;
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_recovery_codes_save_title), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_recovery_codes_save_body), 0, (qv2) null, qc5Var, 0, 13);
            uz4 uz4Var2 = m8b.c;
            f = 1.0f;
            Modifier modifierC2 = pxe.c(dmd.b(uz4Var2, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), cjf.a), 1.0f, tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), q1a.a(stytchTheme.getButtonBorderRadius()));
            js7 js7VarC2 = my0.c(mm5.a, false);
            iB = cjf.b(qc5Var);
            gx8 gx8VarM5 = qc5Var.m();
            Modifier modifierF5 = gjf.f(qc5Var, modifierC2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var2);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar3, qc5Var, js7VarC2);
            bjf.j(nrVar9, qc5Var, gx8VarM5);
            if (qc5Var.S) {
                hh3.v(iB, qc5Var, iB, nrVar5);
            } else {
                hh3.v(iB, qc5Var, iB, nrVar5);
            }
            bjf.j(nrVar8, qc5Var, modifierF5);
            Modifier modifierH2 = xbf.h(uz4Var2, 16.0f);
            iw2 iw2VarA3 = hw2.a(x30Var, mm5.B1, qc5Var, 48);
            iB2 = cjf.b(qc5Var);
            gx8 gx8VarM6 = qc5Var.m();
            Modifier modifierF6 = gjf.f(qc5Var, modifierH2);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var2);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar3, qc5Var, iw2VarA3);
            bjf.j(nrVar9, qc5Var, gx8VarM6);
            if (qc5Var.S) {
                hh3.v(iB2, qc5Var, iB2, nrVar5);
            } else {
                hh3.v(iB2, qc5Var, iB2, nrVar5);
            }
            bjf.j(nrVar8, qc5Var, modifierF6);
            qc5Var.e0(1267211504);
            while (r0.hasNext()) {
                Modifier modifierL2 = xbf.l(m8b.d(r08Var, f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                List listAsList2 = Arrays.asList(qg6.c(R.font.ibm_plex_mono_regular));
                listAsList2.getClass();
                qc5 qc5Var3 = qc5Var;
                c5c.b(str, modifierL2, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, new i6c(tcf.b(stytchTheme.getPrimaryTextColor()), paf.e(16), w65.b, new a65(listAsList2), null, 0L, null, 3, paf.e(20), null, null, 0, 16613336), qc5Var3, 48, 0, 65532);
                f = f;
                r08Var = r08Var;
                qc5Var = qc5Var3;
            }
            f2 = f;
            r08 r08Var3 = r08Var;
            i2 = 2;
            hh3.x(qc5Var, false, true, true);
            i1f.a(qc5Var, m8b.f(r08Var3, 16.0f));
            Modifier modifierD2 = m8b.d(r08Var3, f2);
            z1a z1aVarA2 = y1a.a(kjd.f, mm5.y1, qc5Var, 54);
            iB3 = cjf.b(qc5Var);
            gx8 gx8VarM7 = qc5Var.m();
            Modifier modifierF7 = gjf.f(qc5Var, modifierD2);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, z1aVarA2);
            bjf.j(l43.e, qc5Var, gx8VarM7);
            nrVar2 = l43.g;
            if (qc5Var.S) {
                hh3.v(iB3, qc5Var, iB3, nrVar2);
            } else {
                hh3.v(iB3, qc5Var, iB3, nrVar2);
            }
            bjf.j(l43.d, qc5Var, modifierF7);
            if (f2 <= 0.0d) {
                m86.a("invalid weight; must be greater than zero");
            }
            if (f2 > Float.MAX_VALUE) {
                f3 = Float.MAX_VALUE;
            } else {
                f3 = f2;
            }
            bx6 bx6Var4 = new bx6(f3, true);
            String strI6 = j5f.i(qc5Var, R.string.stytch_b2b_button_download_codes);
            qc5Var.e0(-1301513111);
            zI = qc5Var.i(context) | qc5Var.i(intentCreateChooser);
            objS = qc5Var.S();
            if (zI) {
                j48Var = j48Var2;
                if (objS == j48Var) {
                    y68Var = y68Var3;
                }
                qc5Var.q(false);
                y68Var2 = y68Var;
                j48 j48Var5 = j48Var;
                StytchTextButtonKt.StytchTextButton(bx6Var4, strI6, (Integer) null, (ma5) objS, qc5Var, 0, 4);
                if (f2 <= 0.0d) {
                    m86.a("invalid weight; must be greater than zero");
                }
                if (f2 > Float.MAX_VALUE) {
                    f4 = Float.MAX_VALUE;
                } else {
                    f4 = f2;
                }
                bx6 bx6Var5 = new bx6(f4, true);
                String strI7 = j5f.i(qc5Var, R.string.stytch_b2b_button_copy_all);
                qc5Var.e0(-1301504192);
                zI2 = qc5Var.i(gt2Var) | qc5Var.g(strV);
                objS2 = qc5Var.S();
                if (zI2) {
                    z = false;
                    objS2 = new dn9(gt2Var, strV, y68Var2, 0 == true ? 1 : 0);
                    qc5Var.o0(objS2);
                } else {
                    z = false;
                    objS2 = new dn9(gt2Var, strV, y68Var2, 0 == true ? 1 : 0);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(z);
                StytchTextButtonKt.StytchTextButton(bx6Var5, strI7, (Integer) null, (ma5) objS2, qc5Var, 0, 4);
                qc5Var.q(true);
                i1f.a(qc5Var, m8b.f(r08Var3, 16.0f));
                String strI8 = j5f.i(qc5Var, R.string.stytch_b2b_button_done);
                boolean zRecoveryCodesSaveScreenComposable$lambda$6 = RecoveryCodesSaveScreenComposable$lambda$4(y68Var2);
                qc5Var.e0(818136934);
                if ((i5 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS3 = qc5Var.S();
                if (z2) {
                    function2 = function1;
                    objS3 = new au8(i2, function2);
                    qc5Var.o0(objS3);
                } else {
                    function2 = function1;
                    objS3 = new au8(i2, function2);
                    qc5Var.o0(objS3);
                }
                qc5Var.q(false);
                StytchButtonKt.StytchButton(null, strI8, zRecoveryCodesSaveScreenComposable$lambda$6, (ma5) objS3, qc5Var, 0, 1);
                i3 = 1;
                qc5Var.q(true);
            } else {
                j48Var = j48Var2;
            }
            y68Var = y68Var3;
            objS = new fc9(1, context, intentCreateChooser, y68Var);
            qc5Var.o0(objS);
            qc5Var.q(false);
            y68Var2 = y68Var;
            j48 j48Var6 = j48Var;
            StytchTextButtonKt.StytchTextButton(bx6Var4, strI6, (Integer) null, (ma5) objS, qc5Var, 0, 4);
            if (f2 <= 0.0d) {
                m86.a("invalid weight; must be greater than zero");
            }
            if (f2 > Float.MAX_VALUE) {
                f4 = Float.MAX_VALUE;
            } else {
                f4 = f2;
            }
            bx6 bx6Var6 = new bx6(f4, true);
            String strI9 = j5f.i(qc5Var, R.string.stytch_b2b_button_copy_all);
            qc5Var.e0(-1301504192);
            zI2 = qc5Var.i(gt2Var) | qc5Var.g(strV);
            objS2 = qc5Var.S();
            if (zI2) {
                z = false;
                objS2 = new dn9(gt2Var, strV, y68Var2, 0 == true ? 1 : 0);
                qc5Var.o0(objS2);
            } else {
                z = false;
                objS2 = new dn9(gt2Var, strV, y68Var2, 0 == true ? 1 : 0);
                qc5Var.o0(objS2);
            }
            qc5Var.q(z);
            StytchTextButtonKt.StytchTextButton(bx6Var6, strI9, (Integer) null, (ma5) objS2, qc5Var, 0, 4);
            qc5Var.q(true);
            i1f.a(qc5Var, m8b.f(r08Var3, 16.0f));
            String strI10 = j5f.i(qc5Var, R.string.stytch_b2b_button_done);
            boolean zRecoveryCodesSaveScreenComposable$lambda$7 = RecoveryCodesSaveScreenComposable$lambda$4(y68Var2);
            qc5Var.e0(818136934);
            if ((i5 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS3 = qc5Var.S();
            if (z2) {
                function2 = function1;
                objS3 = new au8(i2, function2);
                qc5Var.o0(objS3);
            } else {
                function2 = function1;
                objS3 = new au8(i2, function2);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            StytchButtonKt.StytchButton(null, strI10, zRecoveryCodesSaveScreenComposable$lambda$7, (ma5) objS3, qc5Var, 0, 1);
            i3 = 1;
            qc5Var.q(true);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new fm7(list, function2, i, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesSaveScreenComposable$lambda$16$lambda$13$lambda$10$lambda$9(Context context, Intent intent, y68 y68Var) {
        context.startActivity(intent);
        RecoveryCodesSaveScreenComposable$lambda$5(y68Var, true);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesSaveScreenComposable$lambda$16$lambda$13$lambda$12$lambda$11(gt2 gt2Var, String str, y68 y68Var) {
        ik ikVar = (ik) gt2Var;
        ikVar.b(new su(6, str, (ArrayList) null));
        RecoveryCodesSaveScreenComposable$lambda$5(y68Var, true);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesSaveScreenComposable$lambda$16$lambda$15$lambda$14(Function1 function1) {
        function1.invoke(RecoveryCodesSaveAction.AcknowledgeSave.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic RecoveryCodesSaveScreenComposable$lambda$17(List list, Function1 function1, int i, Composer composer, int i2) {
        RecoveryCodesSaveScreenComposable(list, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final boolean RecoveryCodesSaveScreenComposable$lambda$4(y68 y68Var) {
        return ((Boolean) y68Var.getValue()).booleanValue();
    }

    private static final void RecoveryCodesSaveScreenComposable$lambda$5(y68 y68Var, boolean z) {
        y68Var.setValue(Boolean.valueOf(z));
    }
}
