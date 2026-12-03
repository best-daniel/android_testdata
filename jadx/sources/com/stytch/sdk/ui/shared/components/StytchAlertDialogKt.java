package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.a2a;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.cua;
import defpackage.etb;
import defpackage.eua;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i6c;
import defpackage.ie6;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.mze;
import defpackage.nr;
import defpackage.osa;
import defpackage.p1a;
import defpackage.q1a;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.sta;
import defpackage.su;
import defpackage.tcf;
import defpackage.uk4;
import defpackage.xbf;
import defpackage.xh;
import defpackage.xo5;
import defpackage.xse;
import defpackage.y1a;
import defpackage.z1a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchAlertDialogKt {
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x014c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x014e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0182  */
    public static final void StytchAlertDialog(ma5 ma5Var, String str, su suVar, String str2, ma5 ma5Var2, String str3, ma5 ma5Var3, Composer composer, int i, int i2) {
        ma5 ma5Var4;
        int i3;
        final String str4;
        final su suVar2;
        String str5;
        int i4;
        ma5 ma5Var5;
        int i5;
        String str6;
        int i6;
        final ma5 ma5Var6;
        int i7;
        final String str7;
        j48 j48Var;
        final ma5 ma5Var7;
        String strI;
        boolean zG;
        Object objS;
        int i8;
        ma5 ma5Var8;
        Object objS2;
        sm9 sm9VarU;
        ma5Var.getClass();
        str.getClass();
        suVar.getClass();
        str3.getClass();
        ma5Var3.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1616057481);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
            ma5Var4 = ma5Var;
        } else if ((i & 6) == 0) {
            ma5Var4 = ma5Var;
            i3 = (qc5Var.i(ma5Var4) ? 4 : 2) | i;
        } else {
            ma5Var4 = ma5Var;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            str4 = str;
        } else {
            str4 = str;
            if ((i & 48) == 0) {
                i3 |= qc5Var.g(str4) ? 32 : 16;
            }
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
            suVar2 = suVar;
        } else {
            suVar2 = suVar;
            if ((i & 384) == 0) {
                i3 |= qc5Var.g(suVar2) ? 256 : 128;
            }
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                str5 = str2;
                i3 |= qc5Var.g(str5) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    ma5Var5 = ma5Var2;
                    if (qc5Var.i(ma5Var5)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i2 & 32) != 0) {
                    if ((i & 196608) == 0) {
                        str6 = str3;
                        if (qc5Var.g(str6)) {
                            i6 = 131072;
                        } else {
                            i6 = 65536;
                        }
                        i3 |= i6;
                    }
                    if ((i2 & 64) != 0) {
                        i3 |= 1572864;
                        ma5Var6 = ma5Var3;
                    } else {
                        ma5Var6 = ma5Var3;
                        if ((i & 1572864) == 0) {
                            if (qc5Var.i(ma5Var6)) {
                                i7 = 1048576;
                            } else {
                                i7 = 524288;
                            }
                            i3 |= i7;
                        }
                    }
                    if ((599187 & i3) == 599186 || !qc5Var.G()) {
                        if (i9 != 0) {
                            str7 = null;
                        } else {
                            str7 = str5;
                        }
                        j48Var = s43.a;
                        if (i4 != 0) {
                            qc5Var.e0(506671120);
                            objS2 = qc5Var.S();
                            if (objS2 == j48Var) {
                                objS2 = new osa(25);
                                qc5Var.o0(objS2);
                            }
                            qc5Var.q(false);
                            ma5Var7 = (ma5) objS2;
                        } else {
                            ma5Var7 = ma5Var5;
                        }
                        final StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        final StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                        qc5Var.e0(506681840);
                        zG = qc5Var.g(strI);
                        objS = qc5Var.S();
                        i8 = 14;
                        if (zG || objS == j48Var) {
                            objS = new ie6(strI, i8);
                            qc5Var.o0(objS);
                        }
                        qc5Var.q(false);
                        final String str8 = str6;
                        xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                            public final void invoke(Composer composer2, int i10) {
                                if ((i10 & 3) == 2) {
                                    qc5 qc5Var2 = (qc5) composer2;
                                    if (qc5Var2.G()) {
                                        qc5Var2.Y();
                                        return;
                                    }
                                }
                                Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                                p1a p1aVarB = q1a.b(28.0f);
                                long j = qv2.e;
                                final String str9 = str4;
                                final StytchTheme stytchTheme2 = stytchTheme;
                                final su suVar3 = suVar2;
                                final String str10 = str7;
                                final ma5 ma5Var9 = ma5Var7;
                                final ma5 ma5Var10 = ma5Var6;
                                final StytchTypography stytchTypography2 = stytchTypography;
                                final String str11 = str8;
                                etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                                    /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                                    /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                                    /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                                    /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                                    public final void invoke(Composer composer3, int i11) {
                                        String str12;
                                        Composer composer4;
                                        int iB;
                                        if ((i11 & 3) == 2) {
                                            qc5 qc5Var3 = (qc5) composer3;
                                            if (qc5Var3.G()) {
                                                qc5Var3.Y();
                                                return;
                                            }
                                        }
                                        Modifier modifierH = xbf.h(r08.b, 24.0f);
                                        String str13 = str9;
                                        final StytchTheme stytchTheme3 = stytchTheme2;
                                        su suVar4 = suVar3;
                                        final String str14 = str10;
                                        ma5 ma5Var11 = ma5Var9;
                                        ma5 ma5Var12 = ma5Var10;
                                        final StytchTypography stytchTypography3 = stytchTypography2;
                                        final String str15 = str11;
                                        iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                        int iB2 = cjf.b(composer3);
                                        qc5 qc5Var4 = (qc5) composer3;
                                        gx8 gx8VarM = qc5Var4.m();
                                        Modifier modifierF = gjf.f(composer3, modifierH);
                                        m43.r.getClass();
                                        f63 f63Var = l43.b;
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        nr nrVar = l43.f;
                                        bjf.j(nrVar, composer3, iw2VarA);
                                        nr nrVar2 = l43.e;
                                        bjf.j(nrVar2, composer3, gx8VarM);
                                        nr nrVar3 = l43.g;
                                        if (!qc5Var4.S) {
                                            str12 = str13;
                                            if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                            }
                                            nr nrVar4 = l43.d;
                                            bjf.j(nrVar4, composer3, modifierF);
                                            PageTitleKt.m114PageTitleY15OHEs(null, str12, 5, new qv2(tcf.b(stytchTheme3.getDialogTextColor())), composer3, 0, 1);
                                            composer4 = composer3;
                                            Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme3.getDialogTextColor())), composer4, 0, 5);
                                            xo5 xo5Var = new xo5(mm5.C1);
                                            z1a z1aVarA = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                            iB = cjf.b(composer4);
                                            gx8 gx8VarM2 = qc5Var4.m();
                                            Modifier modifierF2 = gjf.f(composer4, xo5Var);
                                            qc5Var4.i0();
                                            if (qc5Var4.S) {
                                                qc5Var4.l(f63Var);
                                            } else {
                                                qc5Var4.r0();
                                            }
                                            bjf.j(nrVar, composer4, z1aVarA);
                                            bjf.j(nrVar2, composer4, gx8VarM2);
                                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                                hh3.v(iB, qc5Var4, iB, nrVar3);
                                            }
                                            bjf.j(nrVar4, composer4, modifierF2);
                                            qc5Var4.e0(1420350390);
                                            if (str14 != null) {
                                                mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                        a2aVar.getClass();
                                                        if ((i12 & 17) == 16) {
                                                            qc5 qc5Var5 = (qc5) composer5;
                                                            if (qc5Var5.G()) {
                                                                qc5Var5.Y();
                                                                return;
                                                            }
                                                        }
                                                        c5c.b(str14, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography3.getBody2(), tcf.b(stytchTheme3.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function3
                                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                        return iic.a;
                                                    }
                                                }, composer4), composer3, 805306368, 510);
                                                composer4 = composer3;
                                            }
                                            qc5Var4.q(false);
                                            mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str15, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography3.getBody2(), tcf.b(stytchTheme3.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            qc5Var4.q(true);
                                            qc5Var4.q(true);
                                        }
                                        str12 = str13;
                                        hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                        nr nrVar5 = l43.d;
                                        bjf.j(nrVar5, composer3, modifierF);
                                        PageTitleKt.m114PageTitleY15OHEs(null, str12, 5, new qv2(tcf.b(stytchTheme3.getDialogTextColor())), composer3, 0, 1);
                                        composer4 = composer3;
                                        Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme3.getDialogTextColor())), composer4, 0, 5);
                                        xo5 xo5Var2 = new xo5(mm5.C1);
                                        z1a z1aVarA2 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                        iB = cjf.b(composer4);
                                        gx8 gx8VarM3 = qc5Var4.m();
                                        Modifier modifierF3 = gjf.f(composer4, xo5Var2);
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(nrVar, composer4, z1aVarA2);
                                        bjf.j(nrVar2, composer4, gx8VarM3);
                                        if (qc5Var4.S) {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        } else {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        }
                                        bjf.j(nrVar5, composer4, modifierF3);
                                        qc5Var4.e0(1420350390);
                                        if (str14 != null) {
                                            mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str14, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography3.getBody2(), tcf.b(stytchTheme3.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            composer4 = composer3;
                                        }
                                        qc5Var4.q(false);
                                        mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str15, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography3.getBody2(), tcf.b(stytchTheme3.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        qc5Var4.q(true);
                                        qc5Var4.q(true);
                                    }

                                    @Override // defpackage.bb5
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return iic.a;
                                    }
                                }, composer2), composer2, 12583302, 104);
                            }

                            @Override // defpackage.bb5
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return iic.a;
                            }
                        }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                        ma5Var8 = ma5Var7;
                    } else {
                        qc5Var.Y();
                        str7 = str5;
                        ma5Var8 = ma5Var5;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
                    }
                }
                i3 |= 196608;
                str6 = str3;
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                    ma5Var6 = ma5Var3;
                } else {
                    ma5Var6 = ma5Var3;
                    if ((i & 1572864) == 0) {
                        if (qc5Var.i(ma5Var6)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                if ((599187 & i3) == 599186) {
                    if (i9 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    j48Var = s43.a;
                    if (i4 != 0) {
                        qc5Var.e0(506671120);
                        objS2 = qc5Var.S();
                        if (objS2 == j48Var) {
                            objS2 = new osa(25);
                            qc5Var.o0(objS2);
                        }
                        qc5Var.q(false);
                        ma5Var7 = (ma5) objS2;
                    } else {
                        ma5Var7 = ma5Var5;
                    }
                    final StytchTypography stytchTypography2 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    final StytchTheme stytchTheme2 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                    qc5Var.e0(506681840);
                    zG = qc5Var.g(strI);
                    objS = qc5Var.S();
                    i8 = 14;
                    if (zG) {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    } else {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    }
                    qc5Var.q(false);
                    final String str9 = str6;
                    xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                            p1a p1aVarB = q1a.b(28.0f);
                            long j = qv2.e;
                            final String str10 = str4;
                            final StytchTheme stytchTheme3 = stytchTheme2;
                            final su suVar3 = suVar2;
                            final String str11 = str7;
                            final ma5 ma5Var9 = ma5Var7;
                            final ma5 ma5Var10 = ma5Var6;
                            final StytchTypography stytchTypography3 = stytchTypography2;
                            final String str12 = str9;
                            etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                                /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                                /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                                /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                                /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                                public final void invoke(Composer composer3, int i11) {
                                    String str13;
                                    Composer composer4;
                                    int iB;
                                    if ((i11 & 3) == 2) {
                                        qc5 qc5Var3 = (qc5) composer3;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    Modifier modifierH = xbf.h(r08.b, 24.0f);
                                    String str14 = str10;
                                    final StytchTheme stytchTheme4 = stytchTheme3;
                                    su suVar4 = suVar3;
                                    final String str15 = str11;
                                    ma5 ma5Var11 = ma5Var9;
                                    ma5 ma5Var12 = ma5Var10;
                                    final StytchTypography stytchTypography4 = stytchTypography3;
                                    final String str16 = str12;
                                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                    int iB2 = cjf.b(composer3);
                                    qc5 qc5Var4 = (qc5) composer3;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF = gjf.f(composer3, modifierH);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    nr nrVar = l43.f;
                                    bjf.j(nrVar, composer3, iw2VarA);
                                    nr nrVar2 = l43.e;
                                    bjf.j(nrVar2, composer3, gx8VarM);
                                    nr nrVar3 = l43.g;
                                    if (!qc5Var4.S) {
                                        str13 = str14;
                                        if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                        }
                                        nr nrVar5 = l43.d;
                                        bjf.j(nrVar5, composer3, modifierF);
                                        PageTitleKt.m114PageTitleY15OHEs(null, str13, 5, new qv2(tcf.b(stytchTheme4.getDialogTextColor())), composer3, 0, 1);
                                        composer4 = composer3;
                                        Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme4.getDialogTextColor())), composer4, 0, 5);
                                        xo5 xo5Var2 = new xo5(mm5.C1);
                                        z1a z1aVarA2 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                        iB = cjf.b(composer4);
                                        gx8 gx8VarM3 = qc5Var4.m();
                                        Modifier modifierF3 = gjf.f(composer4, xo5Var2);
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(nrVar, composer4, z1aVarA2);
                                        bjf.j(nrVar2, composer4, gx8VarM3);
                                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        }
                                        bjf.j(nrVar5, composer4, modifierF3);
                                        qc5Var4.e0(1420350390);
                                        if (str15 != null) {
                                            mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str15, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography4.getBody2(), tcf.b(stytchTheme4.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            composer4 = composer3;
                                        }
                                        qc5Var4.q(false);
                                        mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str16, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography4.getBody2(), tcf.b(stytchTheme4.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        qc5Var4.q(true);
                                        qc5Var4.q(true);
                                    }
                                    str13 = str14;
                                    hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                    nr nrVar6 = l43.d;
                                    bjf.j(nrVar6, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str13, 5, new qv2(tcf.b(stytchTheme4.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme4.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var3 = new xo5(mm5.C1);
                                    z1a z1aVarA3 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM4 = qc5Var4.m();
                                    Modifier modifierF4 = gjf.f(composer4, xo5Var3);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA3);
                                    bjf.j(nrVar2, composer4, gx8VarM4);
                                    if (qc5Var4.S) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    } else {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar6, composer4, modifierF4);
                                    qc5Var4.e0(1420350390);
                                    if (str15 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str15, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography4.getBody2(), tcf.b(stytchTheme4.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str16, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography4.getBody2(), tcf.b(stytchTheme4.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }

                                @Override // defpackage.bb5
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return iic.a;
                                }
                            }, composer2), composer2, 12583302, 104);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                    ma5Var8 = ma5Var7;
                } else {
                    if (i9 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    j48Var = s43.a;
                    if (i4 != 0) {
                        qc5Var.e0(506671120);
                        objS2 = qc5Var.S();
                        if (objS2 == j48Var) {
                            objS2 = new osa(25);
                            qc5Var.o0(objS2);
                        }
                        qc5Var.q(false);
                        ma5Var7 = (ma5) objS2;
                    } else {
                        ma5Var7 = ma5Var5;
                    }
                    final StytchTypography stytchTypography3 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    final StytchTheme stytchTheme3 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                    qc5Var.e0(506681840);
                    zG = qc5Var.g(strI);
                    objS = qc5Var.S();
                    i8 = 14;
                    if (zG) {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    } else {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    }
                    qc5Var.q(false);
                    final String str10 = str6;
                    xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                            p1a p1aVarB = q1a.b(28.0f);
                            long j = qv2.e;
                            final String str11 = str4;
                            final StytchTheme stytchTheme4 = stytchTheme3;
                            final su suVar3 = suVar2;
                            final String str12 = str7;
                            final ma5 ma5Var9 = ma5Var7;
                            final ma5 ma5Var10 = ma5Var6;
                            final StytchTypography stytchTypography4 = stytchTypography3;
                            final String str13 = str10;
                            etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                                /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                                /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                                /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                                /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                                public final void invoke(Composer composer3, int i11) {
                                    String str14;
                                    Composer composer4;
                                    int iB;
                                    if ((i11 & 3) == 2) {
                                        qc5 qc5Var3 = (qc5) composer3;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    Modifier modifierH = xbf.h(r08.b, 24.0f);
                                    String str15 = str11;
                                    final StytchTheme stytchTheme5 = stytchTheme4;
                                    su suVar4 = suVar3;
                                    final String str16 = str12;
                                    ma5 ma5Var11 = ma5Var9;
                                    ma5 ma5Var12 = ma5Var10;
                                    final StytchTypography stytchTypography5 = stytchTypography4;
                                    final String str17 = str13;
                                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                    int iB2 = cjf.b(composer3);
                                    qc5 qc5Var4 = (qc5) composer3;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF = gjf.f(composer3, modifierH);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    nr nrVar = l43.f;
                                    bjf.j(nrVar, composer3, iw2VarA);
                                    nr nrVar2 = l43.e;
                                    bjf.j(nrVar2, composer3, gx8VarM);
                                    nr nrVar3 = l43.g;
                                    if (!qc5Var4.S) {
                                        str14 = str15;
                                        if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                        }
                                        nr nrVar6 = l43.d;
                                        bjf.j(nrVar6, composer3, modifierF);
                                        PageTitleKt.m114PageTitleY15OHEs(null, str14, 5, new qv2(tcf.b(stytchTheme5.getDialogTextColor())), composer3, 0, 1);
                                        composer4 = composer3;
                                        Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme5.getDialogTextColor())), composer4, 0, 5);
                                        xo5 xo5Var3 = new xo5(mm5.C1);
                                        z1a z1aVarA3 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                        iB = cjf.b(composer4);
                                        gx8 gx8VarM4 = qc5Var4.m();
                                        Modifier modifierF4 = gjf.f(composer4, xo5Var3);
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(nrVar, composer4, z1aVarA3);
                                        bjf.j(nrVar2, composer4, gx8VarM4);
                                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        }
                                        bjf.j(nrVar6, composer4, modifierF4);
                                        qc5Var4.e0(1420350390);
                                        if (str16 != null) {
                                            mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str16, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography5.getBody2(), tcf.b(stytchTheme5.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            composer4 = composer3;
                                        }
                                        qc5Var4.q(false);
                                        mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str17, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography5.getBody2(), tcf.b(stytchTheme5.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        qc5Var4.q(true);
                                        qc5Var4.q(true);
                                    }
                                    str14 = str15;
                                    hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                    nr nrVar7 = l43.d;
                                    bjf.j(nrVar7, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str14, 5, new qv2(tcf.b(stytchTheme5.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme5.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var4 = new xo5(mm5.C1);
                                    z1a z1aVarA4 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM5 = qc5Var4.m();
                                    Modifier modifierF5 = gjf.f(composer4, xo5Var4);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA4);
                                    bjf.j(nrVar2, composer4, gx8VarM5);
                                    if (qc5Var4.S) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    } else {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar7, composer4, modifierF5);
                                    qc5Var4.e0(1420350390);
                                    if (str16 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str16, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography5.getBody2(), tcf.b(stytchTheme5.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str17, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography5.getBody2(), tcf.b(stytchTheme5.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }

                                @Override // defpackage.bb5
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return iic.a;
                                }
                            }, composer2), composer2, 12583302, 104);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                    ma5Var8 = ma5Var7;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
                }
            }
            i3 |= 24576;
            ma5Var5 = ma5Var2;
            if ((i2 & 32) != 0) {
                if ((i & 196608) == 0) {
                    str6 = str3;
                    if (qc5Var.g(str6)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i3 |= i6;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                    ma5Var6 = ma5Var3;
                } else {
                    ma5Var6 = ma5Var3;
                    if ((i & 1572864) == 0) {
                        if (qc5Var.i(ma5Var6)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                if ((599187 & i3) == 599186) {
                    if (i9 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    j48Var = s43.a;
                    if (i4 != 0) {
                        qc5Var.e0(506671120);
                        objS2 = qc5Var.S();
                        if (objS2 == j48Var) {
                            objS2 = new osa(25);
                            qc5Var.o0(objS2);
                        }
                        qc5Var.q(false);
                        ma5Var7 = (ma5) objS2;
                    } else {
                        ma5Var7 = ma5Var5;
                    }
                    final StytchTypography stytchTypography4 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    final StytchTheme stytchTheme4 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                    qc5Var.e0(506681840);
                    zG = qc5Var.g(strI);
                    objS = qc5Var.S();
                    i8 = 14;
                    if (zG) {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    } else {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    }
                    qc5Var.q(false);
                    final String str11 = str6;
                    xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                            p1a p1aVarB = q1a.b(28.0f);
                            long j = qv2.e;
                            final String str12 = str4;
                            final StytchTheme stytchTheme5 = stytchTheme4;
                            final su suVar3 = suVar2;
                            final String str13 = str7;
                            final ma5 ma5Var9 = ma5Var7;
                            final ma5 ma5Var10 = ma5Var6;
                            final StytchTypography stytchTypography5 = stytchTypography4;
                            final String str14 = str11;
                            etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                                /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                                /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                                /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                                /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                                public final void invoke(Composer composer3, int i11) {
                                    String str15;
                                    Composer composer4;
                                    int iB;
                                    if ((i11 & 3) == 2) {
                                        qc5 qc5Var3 = (qc5) composer3;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    Modifier modifierH = xbf.h(r08.b, 24.0f);
                                    String str16 = str12;
                                    final StytchTheme stytchTheme6 = stytchTheme5;
                                    su suVar4 = suVar3;
                                    final String str17 = str13;
                                    ma5 ma5Var11 = ma5Var9;
                                    ma5 ma5Var12 = ma5Var10;
                                    final StytchTypography stytchTypography6 = stytchTypography5;
                                    final String str18 = str14;
                                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                    int iB2 = cjf.b(composer3);
                                    qc5 qc5Var4 = (qc5) composer3;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF = gjf.f(composer3, modifierH);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    nr nrVar = l43.f;
                                    bjf.j(nrVar, composer3, iw2VarA);
                                    nr nrVar2 = l43.e;
                                    bjf.j(nrVar2, composer3, gx8VarM);
                                    nr nrVar3 = l43.g;
                                    if (!qc5Var4.S) {
                                        str15 = str16;
                                        if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                        }
                                        nr nrVar7 = l43.d;
                                        bjf.j(nrVar7, composer3, modifierF);
                                        PageTitleKt.m114PageTitleY15OHEs(null, str15, 5, new qv2(tcf.b(stytchTheme6.getDialogTextColor())), composer3, 0, 1);
                                        composer4 = composer3;
                                        Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme6.getDialogTextColor())), composer4, 0, 5);
                                        xo5 xo5Var4 = new xo5(mm5.C1);
                                        z1a z1aVarA4 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                        iB = cjf.b(composer4);
                                        gx8 gx8VarM5 = qc5Var4.m();
                                        Modifier modifierF5 = gjf.f(composer4, xo5Var4);
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(nrVar, composer4, z1aVarA4);
                                        bjf.j(nrVar2, composer4, gx8VarM5);
                                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        }
                                        bjf.j(nrVar7, composer4, modifierF5);
                                        qc5Var4.e0(1420350390);
                                        if (str17 != null) {
                                            mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str17, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography6.getBody2(), tcf.b(stytchTheme6.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            composer4 = composer3;
                                        }
                                        qc5Var4.q(false);
                                        mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str18, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography6.getBody2(), tcf.b(stytchTheme6.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        qc5Var4.q(true);
                                        qc5Var4.q(true);
                                    }
                                    str15 = str16;
                                    hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                    nr nrVar8 = l43.d;
                                    bjf.j(nrVar8, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str15, 5, new qv2(tcf.b(stytchTheme6.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme6.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var5 = new xo5(mm5.C1);
                                    z1a z1aVarA5 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM6 = qc5Var4.m();
                                    Modifier modifierF6 = gjf.f(composer4, xo5Var5);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA5);
                                    bjf.j(nrVar2, composer4, gx8VarM6);
                                    if (qc5Var4.S) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    } else {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar8, composer4, modifierF6);
                                    qc5Var4.e0(1420350390);
                                    if (str17 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str17, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography6.getBody2(), tcf.b(stytchTheme6.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str18, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography6.getBody2(), tcf.b(stytchTheme6.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }

                                @Override // defpackage.bb5
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return iic.a;
                                }
                            }, composer2), composer2, 12583302, 104);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                    ma5Var8 = ma5Var7;
                } else {
                    if (i9 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    j48Var = s43.a;
                    if (i4 != 0) {
                        qc5Var.e0(506671120);
                        objS2 = qc5Var.S();
                        if (objS2 == j48Var) {
                            objS2 = new osa(25);
                            qc5Var.o0(objS2);
                        }
                        qc5Var.q(false);
                        ma5Var7 = (ma5) objS2;
                    } else {
                        ma5Var7 = ma5Var5;
                    }
                    final StytchTypography stytchTypography5 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    final StytchTheme stytchTheme5 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                    qc5Var.e0(506681840);
                    zG = qc5Var.g(strI);
                    objS = qc5Var.S();
                    i8 = 14;
                    if (zG) {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    } else {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    }
                    qc5Var.q(false);
                    final String str12 = str6;
                    xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                            p1a p1aVarB = q1a.b(28.0f);
                            long j = qv2.e;
                            final String str13 = str4;
                            final StytchTheme stytchTheme6 = stytchTheme5;
                            final su suVar3 = suVar2;
                            final String str14 = str7;
                            final ma5 ma5Var9 = ma5Var7;
                            final ma5 ma5Var10 = ma5Var6;
                            final StytchTypography stytchTypography6 = stytchTypography5;
                            final String str15 = str12;
                            etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                                /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                                /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                                /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                                /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                                public final void invoke(Composer composer3, int i11) {
                                    String str16;
                                    Composer composer4;
                                    int iB;
                                    if ((i11 & 3) == 2) {
                                        qc5 qc5Var3 = (qc5) composer3;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    Modifier modifierH = xbf.h(r08.b, 24.0f);
                                    String str17 = str13;
                                    final StytchTheme stytchTheme7 = stytchTheme6;
                                    su suVar4 = suVar3;
                                    final String str18 = str14;
                                    ma5 ma5Var11 = ma5Var9;
                                    ma5 ma5Var12 = ma5Var10;
                                    final StytchTypography stytchTypography7 = stytchTypography6;
                                    final String str19 = str15;
                                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                    int iB2 = cjf.b(composer3);
                                    qc5 qc5Var4 = (qc5) composer3;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF = gjf.f(composer3, modifierH);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    nr nrVar = l43.f;
                                    bjf.j(nrVar, composer3, iw2VarA);
                                    nr nrVar2 = l43.e;
                                    bjf.j(nrVar2, composer3, gx8VarM);
                                    nr nrVar3 = l43.g;
                                    if (!qc5Var4.S) {
                                        str16 = str17;
                                        if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                        }
                                        nr nrVar8 = l43.d;
                                        bjf.j(nrVar8, composer3, modifierF);
                                        PageTitleKt.m114PageTitleY15OHEs(null, str16, 5, new qv2(tcf.b(stytchTheme7.getDialogTextColor())), composer3, 0, 1);
                                        composer4 = composer3;
                                        Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme7.getDialogTextColor())), composer4, 0, 5);
                                        xo5 xo5Var5 = new xo5(mm5.C1);
                                        z1a z1aVarA5 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                        iB = cjf.b(composer4);
                                        gx8 gx8VarM6 = qc5Var4.m();
                                        Modifier modifierF6 = gjf.f(composer4, xo5Var5);
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(nrVar, composer4, z1aVarA5);
                                        bjf.j(nrVar2, composer4, gx8VarM6);
                                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        }
                                        bjf.j(nrVar8, composer4, modifierF6);
                                        qc5Var4.e0(1420350390);
                                        if (str18 != null) {
                                            mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str18, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography7.getBody2(), tcf.b(stytchTheme7.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            composer4 = composer3;
                                        }
                                        qc5Var4.q(false);
                                        mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str19, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography7.getBody2(), tcf.b(stytchTheme7.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        qc5Var4.q(true);
                                        qc5Var4.q(true);
                                    }
                                    str16 = str17;
                                    hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                    nr nrVar9 = l43.d;
                                    bjf.j(nrVar9, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str16, 5, new qv2(tcf.b(stytchTheme7.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme7.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var6 = new xo5(mm5.C1);
                                    z1a z1aVarA6 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM7 = qc5Var4.m();
                                    Modifier modifierF7 = gjf.f(composer4, xo5Var6);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA6);
                                    bjf.j(nrVar2, composer4, gx8VarM7);
                                    if (qc5Var4.S) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    } else {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar9, composer4, modifierF7);
                                    qc5Var4.e0(1420350390);
                                    if (str18 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str18, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography7.getBody2(), tcf.b(stytchTheme7.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str19, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography7.getBody2(), tcf.b(stytchTheme7.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }

                                @Override // defpackage.bb5
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return iic.a;
                                }
                            }, composer2), composer2, 12583302, 104);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                    ma5Var8 = ma5Var7;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
                }
            }
            i3 |= 196608;
            str6 = str3;
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
                ma5Var6 = ma5Var3;
            } else {
                ma5Var6 = ma5Var3;
                if ((i & 1572864) == 0) {
                    if (qc5Var.i(ma5Var6)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            if ((599187 & i3) == 599186) {
                if (i9 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                j48Var = s43.a;
                if (i4 != 0) {
                    qc5Var.e0(506671120);
                    objS2 = qc5Var.S();
                    if (objS2 == j48Var) {
                        objS2 = new osa(25);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    ma5Var7 = (ma5) objS2;
                } else {
                    ma5Var7 = ma5Var5;
                }
                final StytchTypography stytchTypography6 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme6 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                qc5Var.e0(506681840);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                i8 = 14;
                if (zG) {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                } else {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                final String str13 = str6;
                xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                        p1a p1aVarB = q1a.b(28.0f);
                        long j = qv2.e;
                        final String str14 = str4;
                        final StytchTheme stytchTheme7 = stytchTheme6;
                        final su suVar3 = suVar2;
                        final String str15 = str7;
                        final ma5 ma5Var9 = ma5Var7;
                        final ma5 ma5Var10 = ma5Var6;
                        final StytchTypography stytchTypography7 = stytchTypography6;
                        final String str16 = str13;
                        etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                            /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                            /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                            /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                            /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                            public final void invoke(Composer composer3, int i11) {
                                String str17;
                                Composer composer4;
                                int iB;
                                if ((i11 & 3) == 2) {
                                    qc5 qc5Var3 = (qc5) composer3;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                Modifier modifierH = xbf.h(r08.b, 24.0f);
                                String str18 = str14;
                                final StytchTheme stytchTheme8 = stytchTheme7;
                                su suVar4 = suVar3;
                                final String str19 = str15;
                                ma5 ma5Var11 = ma5Var9;
                                ma5 ma5Var12 = ma5Var10;
                                final StytchTypography stytchTypography8 = stytchTypography7;
                                final String str110 = str16;
                                iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                int iB2 = cjf.b(composer3);
                                qc5 qc5Var4 = (qc5) composer3;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF = gjf.f(composer3, modifierH);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                nr nrVar = l43.f;
                                bjf.j(nrVar, composer3, iw2VarA);
                                nr nrVar2 = l43.e;
                                bjf.j(nrVar2, composer3, gx8VarM);
                                nr nrVar3 = l43.g;
                                if (!qc5Var4.S) {
                                    str17 = str18;
                                    if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                    }
                                    nr nrVar9 = l43.d;
                                    bjf.j(nrVar9, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str17, 5, new qv2(tcf.b(stytchTheme8.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme8.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var6 = new xo5(mm5.C1);
                                    z1a z1aVarA6 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM7 = qc5Var4.m();
                                    Modifier modifierF7 = gjf.f(composer4, xo5Var6);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA6);
                                    bjf.j(nrVar2, composer4, gx8VarM7);
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar9, composer4, modifierF7);
                                    qc5Var4.e0(1420350390);
                                    if (str19 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str19, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography8.getBody2(), tcf.b(stytchTheme8.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str110, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography8.getBody2(), tcf.b(stytchTheme8.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }
                                str17 = str18;
                                hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                nr nrVar10 = l43.d;
                                bjf.j(nrVar10, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str17, 5, new qv2(tcf.b(stytchTheme8.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme8.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var7 = new xo5(mm5.C1);
                                z1a z1aVarA7 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM8 = qc5Var4.m();
                                Modifier modifierF8 = gjf.f(composer4, xo5Var7);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA7);
                                bjf.j(nrVar2, composer4, gx8VarM8);
                                if (qc5Var4.S) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                } else {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar10, composer4, modifierF8);
                                qc5Var4.e0(1420350390);
                                if (str19 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str19, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography8.getBody2(), tcf.b(stytchTheme8.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str110, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography8.getBody2(), tcf.b(stytchTheme8.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }

                            @Override // defpackage.bb5
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return iic.a;
                            }
                        }, composer2), composer2, 12583302, 104);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                ma5Var8 = ma5Var7;
            } else {
                if (i9 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                j48Var = s43.a;
                if (i4 != 0) {
                    qc5Var.e0(506671120);
                    objS2 = qc5Var.S();
                    if (objS2 == j48Var) {
                        objS2 = new osa(25);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    ma5Var7 = (ma5) objS2;
                } else {
                    ma5Var7 = ma5Var5;
                }
                final StytchTypography stytchTypography7 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme7 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                qc5Var.e0(506681840);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                i8 = 14;
                if (zG) {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                } else {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                final String str14 = str6;
                xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                        p1a p1aVarB = q1a.b(28.0f);
                        long j = qv2.e;
                        final String str15 = str4;
                        final StytchTheme stytchTheme8 = stytchTheme7;
                        final su suVar3 = suVar2;
                        final String str16 = str7;
                        final ma5 ma5Var9 = ma5Var7;
                        final ma5 ma5Var10 = ma5Var6;
                        final StytchTypography stytchTypography8 = stytchTypography7;
                        final String str17 = str14;
                        etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                            /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                            /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                            /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                            /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                            public final void invoke(Composer composer3, int i11) {
                                String str18;
                                Composer composer4;
                                int iB;
                                if ((i11 & 3) == 2) {
                                    qc5 qc5Var3 = (qc5) composer3;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                Modifier modifierH = xbf.h(r08.b, 24.0f);
                                String str19 = str15;
                                final StytchTheme stytchTheme9 = stytchTheme8;
                                su suVar4 = suVar3;
                                final String str110 = str16;
                                ma5 ma5Var11 = ma5Var9;
                                ma5 ma5Var12 = ma5Var10;
                                final StytchTypography stytchTypography9 = stytchTypography8;
                                final String str111 = str17;
                                iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                int iB2 = cjf.b(composer3);
                                qc5 qc5Var4 = (qc5) composer3;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF = gjf.f(composer3, modifierH);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                nr nrVar = l43.f;
                                bjf.j(nrVar, composer3, iw2VarA);
                                nr nrVar2 = l43.e;
                                bjf.j(nrVar2, composer3, gx8VarM);
                                nr nrVar3 = l43.g;
                                if (!qc5Var4.S) {
                                    str18 = str19;
                                    if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                    }
                                    nr nrVar10 = l43.d;
                                    bjf.j(nrVar10, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str18, 5, new qv2(tcf.b(stytchTheme9.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme9.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var7 = new xo5(mm5.C1);
                                    z1a z1aVarA7 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM8 = qc5Var4.m();
                                    Modifier modifierF8 = gjf.f(composer4, xo5Var7);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA7);
                                    bjf.j(nrVar2, composer4, gx8VarM8);
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar10, composer4, modifierF8);
                                    qc5Var4.e0(1420350390);
                                    if (str110 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str110, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography9.getBody2(), tcf.b(stytchTheme9.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str111, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography9.getBody2(), tcf.b(stytchTheme9.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }
                                str18 = str19;
                                hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                nr nrVar11 = l43.d;
                                bjf.j(nrVar11, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str18, 5, new qv2(tcf.b(stytchTheme9.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme9.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var8 = new xo5(mm5.C1);
                                z1a z1aVarA8 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM9 = qc5Var4.m();
                                Modifier modifierF9 = gjf.f(composer4, xo5Var8);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA8);
                                bjf.j(nrVar2, composer4, gx8VarM9);
                                if (qc5Var4.S) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                } else {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar11, composer4, modifierF9);
                                qc5Var4.e0(1420350390);
                                if (str110 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str110, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography9.getBody2(), tcf.b(stytchTheme9.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str111, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography9.getBody2(), tcf.b(stytchTheme9.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }

                            @Override // defpackage.bb5
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return iic.a;
                            }
                        }, composer2), composer2, 12583302, 104);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                ma5Var8 = ma5Var7;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
            }
        }
        i3 |= 3072;
        str5 = str2;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                ma5Var5 = ma5Var2;
                if (qc5Var.i(ma5Var5)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i2 & 32) != 0) {
                if ((i & 196608) == 0) {
                    str6 = str3;
                    if (qc5Var.g(str6)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i3 |= i6;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                    ma5Var6 = ma5Var3;
                } else {
                    ma5Var6 = ma5Var3;
                    if ((i & 1572864) == 0) {
                        if (qc5Var.i(ma5Var6)) {
                            i7 = 1048576;
                        } else {
                            i7 = 524288;
                        }
                        i3 |= i7;
                    }
                }
                if ((599187 & i3) == 599186) {
                    if (i9 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    j48Var = s43.a;
                    if (i4 != 0) {
                        qc5Var.e0(506671120);
                        objS2 = qc5Var.S();
                        if (objS2 == j48Var) {
                            objS2 = new osa(25);
                            qc5Var.o0(objS2);
                        }
                        qc5Var.q(false);
                        ma5Var7 = (ma5) objS2;
                    } else {
                        ma5Var7 = ma5Var5;
                    }
                    final StytchTypography stytchTypography8 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    final StytchTheme stytchTheme8 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                    qc5Var.e0(506681840);
                    zG = qc5Var.g(strI);
                    objS = qc5Var.S();
                    i8 = 14;
                    if (zG) {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    } else {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    }
                    qc5Var.q(false);
                    final String str15 = str6;
                    xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                            p1a p1aVarB = q1a.b(28.0f);
                            long j = qv2.e;
                            final String str16 = str4;
                            final StytchTheme stytchTheme9 = stytchTheme8;
                            final su suVar3 = suVar2;
                            final String str17 = str7;
                            final ma5 ma5Var9 = ma5Var7;
                            final ma5 ma5Var10 = ma5Var6;
                            final StytchTypography stytchTypography9 = stytchTypography8;
                            final String str18 = str15;
                            etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                                /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                                /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                                /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                                /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                                public final void invoke(Composer composer3, int i11) {
                                    String str19;
                                    Composer composer4;
                                    int iB;
                                    if ((i11 & 3) == 2) {
                                        qc5 qc5Var3 = (qc5) composer3;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    Modifier modifierH = xbf.h(r08.b, 24.0f);
                                    String str110 = str16;
                                    final StytchTheme stytchTheme10 = stytchTheme9;
                                    su suVar4 = suVar3;
                                    final String str111 = str17;
                                    ma5 ma5Var11 = ma5Var9;
                                    ma5 ma5Var12 = ma5Var10;
                                    final StytchTypography stytchTypography10 = stytchTypography9;
                                    final String str112 = str18;
                                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                    int iB2 = cjf.b(composer3);
                                    qc5 qc5Var4 = (qc5) composer3;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF = gjf.f(composer3, modifierH);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    nr nrVar = l43.f;
                                    bjf.j(nrVar, composer3, iw2VarA);
                                    nr nrVar2 = l43.e;
                                    bjf.j(nrVar2, composer3, gx8VarM);
                                    nr nrVar3 = l43.g;
                                    if (!qc5Var4.S) {
                                        str19 = str110;
                                        if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                        }
                                        nr nrVar11 = l43.d;
                                        bjf.j(nrVar11, composer3, modifierF);
                                        PageTitleKt.m114PageTitleY15OHEs(null, str19, 5, new qv2(tcf.b(stytchTheme10.getDialogTextColor())), composer3, 0, 1);
                                        composer4 = composer3;
                                        Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme10.getDialogTextColor())), composer4, 0, 5);
                                        xo5 xo5Var8 = new xo5(mm5.C1);
                                        z1a z1aVarA8 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                        iB = cjf.b(composer4);
                                        gx8 gx8VarM9 = qc5Var4.m();
                                        Modifier modifierF9 = gjf.f(composer4, xo5Var8);
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(nrVar, composer4, z1aVarA8);
                                        bjf.j(nrVar2, composer4, gx8VarM9);
                                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        }
                                        bjf.j(nrVar11, composer4, modifierF9);
                                        qc5Var4.e0(1420350390);
                                        if (str111 != null) {
                                            mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str111, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography10.getBody2(), tcf.b(stytchTheme10.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            composer4 = composer3;
                                        }
                                        qc5Var4.q(false);
                                        mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str112, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography10.getBody2(), tcf.b(stytchTheme10.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        qc5Var4.q(true);
                                        qc5Var4.q(true);
                                    }
                                    str19 = str110;
                                    hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                    nr nrVar12 = l43.d;
                                    bjf.j(nrVar12, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str19, 5, new qv2(tcf.b(stytchTheme10.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme10.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var9 = new xo5(mm5.C1);
                                    z1a z1aVarA9 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM10 = qc5Var4.m();
                                    Modifier modifierF10 = gjf.f(composer4, xo5Var9);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA9);
                                    bjf.j(nrVar2, composer4, gx8VarM10);
                                    if (qc5Var4.S) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    } else {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar12, composer4, modifierF10);
                                    qc5Var4.e0(1420350390);
                                    if (str111 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str111, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography10.getBody2(), tcf.b(stytchTheme10.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str112, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography10.getBody2(), tcf.b(stytchTheme10.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }

                                @Override // defpackage.bb5
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return iic.a;
                                }
                            }, composer2), composer2, 12583302, 104);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                    ma5Var8 = ma5Var7;
                } else {
                    if (i9 != 0) {
                        str7 = null;
                    } else {
                        str7 = str5;
                    }
                    j48Var = s43.a;
                    if (i4 != 0) {
                        qc5Var.e0(506671120);
                        objS2 = qc5Var.S();
                        if (objS2 == j48Var) {
                            objS2 = new osa(25);
                            qc5Var.o0(objS2);
                        }
                        qc5Var.q(false);
                        ma5Var7 = (ma5) objS2;
                    } else {
                        ma5Var7 = ma5Var5;
                    }
                    final StytchTypography stytchTypography9 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    final StytchTheme stytchTheme9 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                    qc5Var.e0(506681840);
                    zG = qc5Var.g(strI);
                    objS = qc5Var.S();
                    i8 = 14;
                    if (zG) {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    } else {
                        objS = new ie6(strI, i8);
                        qc5Var.o0(objS);
                    }
                    qc5Var.q(false);
                    final String str16 = str6;
                    xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                        public final void invoke(Composer composer2, int i10) {
                            if ((i10 & 3) == 2) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                            p1a p1aVarB = q1a.b(28.0f);
                            long j = qv2.e;
                            final String str17 = str4;
                            final StytchTheme stytchTheme10 = stytchTheme9;
                            final su suVar3 = suVar2;
                            final String str18 = str7;
                            final ma5 ma5Var9 = ma5Var7;
                            final ma5 ma5Var10 = ma5Var6;
                            final StytchTypography stytchTypography10 = stytchTypography9;
                            final String str19 = str16;
                            etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                                /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                                /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                                /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                                /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                                public final void invoke(Composer composer3, int i11) {
                                    String str110;
                                    Composer composer4;
                                    int iB;
                                    if ((i11 & 3) == 2) {
                                        qc5 qc5Var3 = (qc5) composer3;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    Modifier modifierH = xbf.h(r08.b, 24.0f);
                                    String str111 = str17;
                                    final StytchTheme stytchTheme11 = stytchTheme10;
                                    su suVar4 = suVar3;
                                    final String str112 = str18;
                                    ma5 ma5Var11 = ma5Var9;
                                    ma5 ma5Var12 = ma5Var10;
                                    final StytchTypography stytchTypography11 = stytchTypography10;
                                    final String str113 = str19;
                                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                    int iB2 = cjf.b(composer3);
                                    qc5 qc5Var4 = (qc5) composer3;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF = gjf.f(composer3, modifierH);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    nr nrVar = l43.f;
                                    bjf.j(nrVar, composer3, iw2VarA);
                                    nr nrVar2 = l43.e;
                                    bjf.j(nrVar2, composer3, gx8VarM);
                                    nr nrVar3 = l43.g;
                                    if (!qc5Var4.S) {
                                        str110 = str111;
                                        if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                        }
                                        nr nrVar12 = l43.d;
                                        bjf.j(nrVar12, composer3, modifierF);
                                        PageTitleKt.m114PageTitleY15OHEs(null, str110, 5, new qv2(tcf.b(stytchTheme11.getDialogTextColor())), composer3, 0, 1);
                                        composer4 = composer3;
                                        Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme11.getDialogTextColor())), composer4, 0, 5);
                                        xo5 xo5Var9 = new xo5(mm5.C1);
                                        z1a z1aVarA9 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                        iB = cjf.b(composer4);
                                        gx8 gx8VarM10 = qc5Var4.m();
                                        Modifier modifierF10 = gjf.f(composer4, xo5Var9);
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(nrVar, composer4, z1aVarA9);
                                        bjf.j(nrVar2, composer4, gx8VarM10);
                                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                            hh3.v(iB, qc5Var4, iB, nrVar3);
                                        }
                                        bjf.j(nrVar12, composer4, modifierF10);
                                        qc5Var4.e0(1420350390);
                                        if (str112 != null) {
                                            mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                    a2aVar.getClass();
                                                    if ((i12 & 17) == 16) {
                                                        qc5 qc5Var5 = (qc5) composer5;
                                                        if (qc5Var5.G()) {
                                                            qc5Var5.Y();
                                                            return;
                                                        }
                                                    }
                                                    c5c.b(str112, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography11.getBody2(), tcf.b(stytchTheme11.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                    return iic.a;
                                                }
                                            }, composer4), composer3, 805306368, 510);
                                            composer4 = composer3;
                                        }
                                        qc5Var4.q(false);
                                        mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str113, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography11.getBody2(), tcf.b(stytchTheme11.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        qc5Var4.q(true);
                                        qc5Var4.q(true);
                                    }
                                    str110 = str111;
                                    hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                    nr nrVar13 = l43.d;
                                    bjf.j(nrVar13, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str110, 5, new qv2(tcf.b(stytchTheme11.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme11.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var10 = new xo5(mm5.C1);
                                    z1a z1aVarA10 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM11 = qc5Var4.m();
                                    Modifier modifierF11 = gjf.f(composer4, xo5Var10);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA10);
                                    bjf.j(nrVar2, composer4, gx8VarM11);
                                    if (qc5Var4.S) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    } else {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar13, composer4, modifierF11);
                                    qc5Var4.e0(1420350390);
                                    if (str112 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str112, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography11.getBody2(), tcf.b(stytchTheme11.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str113, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography11.getBody2(), tcf.b(stytchTheme11.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }

                                @Override // defpackage.bb5
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return iic.a;
                                }
                            }, composer2), composer2, 12583302, 104);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                    ma5Var8 = ma5Var7;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
                }
            }
            i3 |= 196608;
            str6 = str3;
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
                ma5Var6 = ma5Var3;
            } else {
                ma5Var6 = ma5Var3;
                if ((i & 1572864) == 0) {
                    if (qc5Var.i(ma5Var6)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            if ((599187 & i3) == 599186) {
                if (i9 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                j48Var = s43.a;
                if (i4 != 0) {
                    qc5Var.e0(506671120);
                    objS2 = qc5Var.S();
                    if (objS2 == j48Var) {
                        objS2 = new osa(25);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    ma5Var7 = (ma5) objS2;
                } else {
                    ma5Var7 = ma5Var5;
                }
                final StytchTypography stytchTypography10 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme10 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                qc5Var.e0(506681840);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                i8 = 14;
                if (zG) {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                } else {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                final String str17 = str6;
                xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                        p1a p1aVarB = q1a.b(28.0f);
                        long j = qv2.e;
                        final String str18 = str4;
                        final StytchTheme stytchTheme11 = stytchTheme10;
                        final su suVar3 = suVar2;
                        final String str19 = str7;
                        final ma5 ma5Var9 = ma5Var7;
                        final ma5 ma5Var10 = ma5Var6;
                        final StytchTypography stytchTypography11 = stytchTypography10;
                        final String str110 = str17;
                        etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                            /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                            /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                            /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                            /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                            public final void invoke(Composer composer3, int i11) {
                                String str111;
                                Composer composer4;
                                int iB;
                                if ((i11 & 3) == 2) {
                                    qc5 qc5Var3 = (qc5) composer3;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                Modifier modifierH = xbf.h(r08.b, 24.0f);
                                String str112 = str18;
                                final StytchTheme stytchTheme12 = stytchTheme11;
                                su suVar4 = suVar3;
                                final String str113 = str19;
                                ma5 ma5Var11 = ma5Var9;
                                ma5 ma5Var12 = ma5Var10;
                                final StytchTypography stytchTypography12 = stytchTypography11;
                                final String str114 = str110;
                                iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                int iB2 = cjf.b(composer3);
                                qc5 qc5Var4 = (qc5) composer3;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF = gjf.f(composer3, modifierH);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                nr nrVar = l43.f;
                                bjf.j(nrVar, composer3, iw2VarA);
                                nr nrVar2 = l43.e;
                                bjf.j(nrVar2, composer3, gx8VarM);
                                nr nrVar3 = l43.g;
                                if (!qc5Var4.S) {
                                    str111 = str112;
                                    if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                    }
                                    nr nrVar13 = l43.d;
                                    bjf.j(nrVar13, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str111, 5, new qv2(tcf.b(stytchTheme12.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme12.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var10 = new xo5(mm5.C1);
                                    z1a z1aVarA10 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM11 = qc5Var4.m();
                                    Modifier modifierF11 = gjf.f(composer4, xo5Var10);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA10);
                                    bjf.j(nrVar2, composer4, gx8VarM11);
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar13, composer4, modifierF11);
                                    qc5Var4.e0(1420350390);
                                    if (str113 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str113, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography12.getBody2(), tcf.b(stytchTheme12.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str114, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography12.getBody2(), tcf.b(stytchTheme12.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }
                                str111 = str112;
                                hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                nr nrVar14 = l43.d;
                                bjf.j(nrVar14, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str111, 5, new qv2(tcf.b(stytchTheme12.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme12.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var11 = new xo5(mm5.C1);
                                z1a z1aVarA11 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM12 = qc5Var4.m();
                                Modifier modifierF12 = gjf.f(composer4, xo5Var11);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA11);
                                bjf.j(nrVar2, composer4, gx8VarM12);
                                if (qc5Var4.S) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                } else {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar14, composer4, modifierF12);
                                qc5Var4.e0(1420350390);
                                if (str113 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str113, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography12.getBody2(), tcf.b(stytchTheme12.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str114, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography12.getBody2(), tcf.b(stytchTheme12.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }

                            @Override // defpackage.bb5
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return iic.a;
                            }
                        }, composer2), composer2, 12583302, 104);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                ma5Var8 = ma5Var7;
            } else {
                if (i9 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                j48Var = s43.a;
                if (i4 != 0) {
                    qc5Var.e0(506671120);
                    objS2 = qc5Var.S();
                    if (objS2 == j48Var) {
                        objS2 = new osa(25);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    ma5Var7 = (ma5) objS2;
                } else {
                    ma5Var7 = ma5Var5;
                }
                final StytchTypography stytchTypography11 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme11 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                qc5Var.e0(506681840);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                i8 = 14;
                if (zG) {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                } else {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                final String str18 = str6;
                xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                        p1a p1aVarB = q1a.b(28.0f);
                        long j = qv2.e;
                        final String str19 = str4;
                        final StytchTheme stytchTheme12 = stytchTheme11;
                        final su suVar3 = suVar2;
                        final String str110 = str7;
                        final ma5 ma5Var9 = ma5Var7;
                        final ma5 ma5Var10 = ma5Var6;
                        final StytchTypography stytchTypography12 = stytchTypography11;
                        final String str111 = str18;
                        etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                            /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                            /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                            /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                            /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                            public final void invoke(Composer composer3, int i11) {
                                String str112;
                                Composer composer4;
                                int iB;
                                if ((i11 & 3) == 2) {
                                    qc5 qc5Var3 = (qc5) composer3;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                Modifier modifierH = xbf.h(r08.b, 24.0f);
                                String str113 = str19;
                                final StytchTheme stytchTheme13 = stytchTheme12;
                                su suVar4 = suVar3;
                                final String str114 = str110;
                                ma5 ma5Var11 = ma5Var9;
                                ma5 ma5Var12 = ma5Var10;
                                final StytchTypography stytchTypography13 = stytchTypography12;
                                final String str115 = str111;
                                iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                int iB2 = cjf.b(composer3);
                                qc5 qc5Var4 = (qc5) composer3;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF = gjf.f(composer3, modifierH);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                nr nrVar = l43.f;
                                bjf.j(nrVar, composer3, iw2VarA);
                                nr nrVar2 = l43.e;
                                bjf.j(nrVar2, composer3, gx8VarM);
                                nr nrVar3 = l43.g;
                                if (!qc5Var4.S) {
                                    str112 = str113;
                                    if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                    }
                                    nr nrVar14 = l43.d;
                                    bjf.j(nrVar14, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str112, 5, new qv2(tcf.b(stytchTheme13.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme13.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var11 = new xo5(mm5.C1);
                                    z1a z1aVarA11 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM12 = qc5Var4.m();
                                    Modifier modifierF12 = gjf.f(composer4, xo5Var11);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA11);
                                    bjf.j(nrVar2, composer4, gx8VarM12);
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar14, composer4, modifierF12);
                                    qc5Var4.e0(1420350390);
                                    if (str114 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str114, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography13.getBody2(), tcf.b(stytchTheme13.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str115, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography13.getBody2(), tcf.b(stytchTheme13.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }
                                str112 = str113;
                                hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                nr nrVar15 = l43.d;
                                bjf.j(nrVar15, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str112, 5, new qv2(tcf.b(stytchTheme13.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme13.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var12 = new xo5(mm5.C1);
                                z1a z1aVarA12 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM13 = qc5Var4.m();
                                Modifier modifierF13 = gjf.f(composer4, xo5Var12);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA12);
                                bjf.j(nrVar2, composer4, gx8VarM13);
                                if (qc5Var4.S) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                } else {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar15, composer4, modifierF13);
                                qc5Var4.e0(1420350390);
                                if (str114 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str114, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography13.getBody2(), tcf.b(stytchTheme13.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str115, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography13.getBody2(), tcf.b(stytchTheme13.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }

                            @Override // defpackage.bb5
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return iic.a;
                            }
                        }, composer2), composer2, 12583302, 104);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                ma5Var8 = ma5Var7;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
            }
        }
        i3 |= 24576;
        ma5Var5 = ma5Var2;
        if ((i2 & 32) != 0) {
            if ((i & 196608) == 0) {
                str6 = str3;
                if (qc5Var.g(str6)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
                ma5Var6 = ma5Var3;
            } else {
                ma5Var6 = ma5Var3;
                if ((i & 1572864) == 0) {
                    if (qc5Var.i(ma5Var6)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
            }
            if ((599187 & i3) == 599186) {
                if (i9 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                j48Var = s43.a;
                if (i4 != 0) {
                    qc5Var.e0(506671120);
                    objS2 = qc5Var.S();
                    if (objS2 == j48Var) {
                        objS2 = new osa(25);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    ma5Var7 = (ma5) objS2;
                } else {
                    ma5Var7 = ma5Var5;
                }
                final StytchTypography stytchTypography12 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme12 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                qc5Var.e0(506681840);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                i8 = 14;
                if (zG) {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                } else {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                final String str19 = str6;
                xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                        p1a p1aVarB = q1a.b(28.0f);
                        long j = qv2.e;
                        final String str110 = str4;
                        final StytchTheme stytchTheme13 = stytchTheme12;
                        final su suVar3 = suVar2;
                        final String str111 = str7;
                        final ma5 ma5Var9 = ma5Var7;
                        final ma5 ma5Var10 = ma5Var6;
                        final StytchTypography stytchTypography13 = stytchTypography12;
                        final String str112 = str19;
                        etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                            /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                            /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                            /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                            /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                            public final void invoke(Composer composer3, int i11) {
                                String str113;
                                Composer composer4;
                                int iB;
                                if ((i11 & 3) == 2) {
                                    qc5 qc5Var3 = (qc5) composer3;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                Modifier modifierH = xbf.h(r08.b, 24.0f);
                                String str114 = str110;
                                final StytchTheme stytchTheme14 = stytchTheme13;
                                su suVar4 = suVar3;
                                final String str115 = str111;
                                ma5 ma5Var11 = ma5Var9;
                                ma5 ma5Var12 = ma5Var10;
                                final StytchTypography stytchTypography14 = stytchTypography13;
                                final String str116 = str112;
                                iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                int iB2 = cjf.b(composer3);
                                qc5 qc5Var4 = (qc5) composer3;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF = gjf.f(composer3, modifierH);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                nr nrVar = l43.f;
                                bjf.j(nrVar, composer3, iw2VarA);
                                nr nrVar2 = l43.e;
                                bjf.j(nrVar2, composer3, gx8VarM);
                                nr nrVar3 = l43.g;
                                if (!qc5Var4.S) {
                                    str113 = str114;
                                    if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                    }
                                    nr nrVar15 = l43.d;
                                    bjf.j(nrVar15, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str113, 5, new qv2(tcf.b(stytchTheme14.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme14.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var12 = new xo5(mm5.C1);
                                    z1a z1aVarA12 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM13 = qc5Var4.m();
                                    Modifier modifierF13 = gjf.f(composer4, xo5Var12);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA12);
                                    bjf.j(nrVar2, composer4, gx8VarM13);
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar15, composer4, modifierF13);
                                    qc5Var4.e0(1420350390);
                                    if (str115 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str115, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography14.getBody2(), tcf.b(stytchTheme14.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str116, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography14.getBody2(), tcf.b(stytchTheme14.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }
                                str113 = str114;
                                hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                nr nrVar16 = l43.d;
                                bjf.j(nrVar16, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str113, 5, new qv2(tcf.b(stytchTheme14.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme14.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var13 = new xo5(mm5.C1);
                                z1a z1aVarA13 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM14 = qc5Var4.m();
                                Modifier modifierF14 = gjf.f(composer4, xo5Var13);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA13);
                                bjf.j(nrVar2, composer4, gx8VarM14);
                                if (qc5Var4.S) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                } else {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar16, composer4, modifierF14);
                                qc5Var4.e0(1420350390);
                                if (str115 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str115, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography14.getBody2(), tcf.b(stytchTheme14.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str116, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography14.getBody2(), tcf.b(stytchTheme14.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }

                            @Override // defpackage.bb5
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return iic.a;
                            }
                        }, composer2), composer2, 12583302, 104);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                ma5Var8 = ma5Var7;
            } else {
                if (i9 != 0) {
                    str7 = null;
                } else {
                    str7 = str5;
                }
                j48Var = s43.a;
                if (i4 != 0) {
                    qc5Var.e0(506671120);
                    objS2 = qc5Var.S();
                    if (objS2 == j48Var) {
                        objS2 = new osa(25);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    ma5Var7 = (ma5) objS2;
                } else {
                    ma5Var7 = ma5Var5;
                }
                final StytchTypography stytchTypography13 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme13 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
                qc5Var.e0(506681840);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                i8 = 14;
                if (zG) {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                } else {
                    objS = new ie6(strI, i8);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                final String str110 = str6;
                xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                    public final void invoke(Composer composer2, int i10) {
                        if ((i10 & 3) == 2) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                        p1a p1aVarB = q1a.b(28.0f);
                        long j = qv2.e;
                        final String str111 = str4;
                        final StytchTheme stytchTheme14 = stytchTheme13;
                        final su suVar3 = suVar2;
                        final String str112 = str7;
                        final ma5 ma5Var9 = ma5Var7;
                        final ma5 ma5Var10 = ma5Var6;
                        final StytchTypography stytchTypography14 = stytchTypography13;
                        final String str113 = str110;
                        etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                            /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                            /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                            /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                            /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                            public final void invoke(Composer composer3, int i11) {
                                String str114;
                                Composer composer4;
                                int iB;
                                if ((i11 & 3) == 2) {
                                    qc5 qc5Var3 = (qc5) composer3;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                Modifier modifierH = xbf.h(r08.b, 24.0f);
                                String str115 = str111;
                                final StytchTheme stytchTheme15 = stytchTheme14;
                                su suVar4 = suVar3;
                                final String str116 = str112;
                                ma5 ma5Var11 = ma5Var9;
                                ma5 ma5Var12 = ma5Var10;
                                final StytchTypography stytchTypography15 = stytchTypography14;
                                final String str117 = str113;
                                iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                                int iB2 = cjf.b(composer3);
                                qc5 qc5Var4 = (qc5) composer3;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF = gjf.f(composer3, modifierH);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                nr nrVar = l43.f;
                                bjf.j(nrVar, composer3, iw2VarA);
                                nr nrVar2 = l43.e;
                                bjf.j(nrVar2, composer3, gx8VarM);
                                nr nrVar3 = l43.g;
                                if (!qc5Var4.S) {
                                    str114 = str115;
                                    if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                    }
                                    nr nrVar16 = l43.d;
                                    bjf.j(nrVar16, composer3, modifierF);
                                    PageTitleKt.m114PageTitleY15OHEs(null, str114, 5, new qv2(tcf.b(stytchTheme15.getDialogTextColor())), composer3, 0, 1);
                                    composer4 = composer3;
                                    Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme15.getDialogTextColor())), composer4, 0, 5);
                                    xo5 xo5Var13 = new xo5(mm5.C1);
                                    z1a z1aVarA13 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                    iB = cjf.b(composer4);
                                    gx8 gx8VarM14 = qc5Var4.m();
                                    Modifier modifierF14 = gjf.f(composer4, xo5Var13);
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(nrVar, composer4, z1aVarA13);
                                    bjf.j(nrVar2, composer4, gx8VarM14);
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar3);
                                    }
                                    bjf.j(nrVar16, composer4, modifierF14);
                                    qc5Var4.e0(1420350390);
                                    if (str116 != null) {
                                        mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                            public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                                a2aVar.getClass();
                                                if ((i12 & 17) == 16) {
                                                    qc5 qc5Var5 = (qc5) composer5;
                                                    if (qc5Var5.G()) {
                                                        qc5Var5.Y();
                                                        return;
                                                    }
                                                }
                                                c5c.b(str116, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography15.getBody2(), tcf.b(stytchTheme15.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                            }

                                            @Override // kotlin.jvm.functions.Function3
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                                return iic.a;
                                            }
                                        }, composer4), composer3, 805306368, 510);
                                        composer4 = composer3;
                                    }
                                    qc5Var4.q(false);
                                    mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str117, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography15.getBody2(), tcf.b(stytchTheme15.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    qc5Var4.q(true);
                                    qc5Var4.q(true);
                                }
                                str114 = str115;
                                hh3.v(iB2, qc5Var4, iB2, nrVar3);
                                nr nrVar17 = l43.d;
                                bjf.j(nrVar17, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str114, 5, new qv2(tcf.b(stytchTheme15.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme15.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var14 = new xo5(mm5.C1);
                                z1a z1aVarA14 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM15 = qc5Var4.m();
                                Modifier modifierF15 = gjf.f(composer4, xo5Var14);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA14);
                                bjf.j(nrVar2, composer4, gx8VarM15);
                                if (qc5Var4.S) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                } else {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar17, composer4, modifierF15);
                                qc5Var4.e0(1420350390);
                                if (str116 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str116, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography15.getBody2(), tcf.b(stytchTheme15.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str117, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography15.getBody2(), tcf.b(stytchTheme15.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }

                            @Override // defpackage.bb5
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return iic.a;
                            }
                        }, composer2), composer2, 12583302, 104);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
                ma5Var8 = ma5Var7;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
            }
        }
        i3 |= 196608;
        str6 = str3;
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
            ma5Var6 = ma5Var3;
        } else {
            ma5Var6 = ma5Var3;
            if ((i & 1572864) == 0) {
                if (qc5Var.i(ma5Var6)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
        }
        if ((599187 & i3) == 599186) {
            if (i9 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            j48Var = s43.a;
            if (i4 != 0) {
                qc5Var.e0(506671120);
                objS2 = qc5Var.S();
                if (objS2 == j48Var) {
                    objS2 = new osa(25);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(false);
                ma5Var7 = (ma5) objS2;
            } else {
                ma5Var7 = ma5Var5;
            }
            final StytchTypography stytchTypography14 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            final StytchTheme stytchTheme14 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
            qc5Var.e0(506681840);
            zG = qc5Var.g(strI);
            objS = qc5Var.S();
            i8 = 14;
            if (zG) {
                objS = new ie6(strI, i8);
                qc5Var.o0(objS);
            } else {
                objS = new ie6(strI, i8);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            final String str111 = str6;
            xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                public final void invoke(Composer composer2, int i10) {
                    if ((i10 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                    p1a p1aVarB = q1a.b(28.0f);
                    long j = qv2.e;
                    final String str112 = str4;
                    final StytchTheme stytchTheme15 = stytchTheme14;
                    final su suVar3 = suVar2;
                    final String str113 = str7;
                    final ma5 ma5Var9 = ma5Var7;
                    final ma5 ma5Var10 = ma5Var6;
                    final StytchTypography stytchTypography15 = stytchTypography14;
                    final String str114 = str111;
                    etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                        /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                        /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                        /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                        /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                        public final void invoke(Composer composer3, int i11) {
                            String str115;
                            Composer composer4;
                            int iB;
                            if ((i11 & 3) == 2) {
                                qc5 qc5Var3 = (qc5) composer3;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            Modifier modifierH = xbf.h(r08.b, 24.0f);
                            String str116 = str112;
                            final StytchTheme stytchTheme16 = stytchTheme15;
                            su suVar4 = suVar3;
                            final String str117 = str113;
                            ma5 ma5Var11 = ma5Var9;
                            ma5 ma5Var12 = ma5Var10;
                            final StytchTypography stytchTypography16 = stytchTypography15;
                            final String str118 = str114;
                            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                            int iB2 = cjf.b(composer3);
                            qc5 qc5Var4 = (qc5) composer3;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF = gjf.f(composer3, modifierH);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            nr nrVar = l43.f;
                            bjf.j(nrVar, composer3, iw2VarA);
                            nr nrVar2 = l43.e;
                            bjf.j(nrVar2, composer3, gx8VarM);
                            nr nrVar3 = l43.g;
                            if (!qc5Var4.S) {
                                str115 = str116;
                                if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                }
                                nr nrVar17 = l43.d;
                                bjf.j(nrVar17, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str115, 5, new qv2(tcf.b(stytchTheme16.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme16.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var14 = new xo5(mm5.C1);
                                z1a z1aVarA14 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM15 = qc5Var4.m();
                                Modifier modifierF15 = gjf.f(composer4, xo5Var14);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA14);
                                bjf.j(nrVar2, composer4, gx8VarM15);
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar17, composer4, modifierF15);
                                qc5Var4.e0(1420350390);
                                if (str117 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str117, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography16.getBody2(), tcf.b(stytchTheme16.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str118, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography16.getBody2(), tcf.b(stytchTheme16.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }
                            str115 = str116;
                            hh3.v(iB2, qc5Var4, iB2, nrVar3);
                            nr nrVar18 = l43.d;
                            bjf.j(nrVar18, composer3, modifierF);
                            PageTitleKt.m114PageTitleY15OHEs(null, str115, 5, new qv2(tcf.b(stytchTheme16.getDialogTextColor())), composer3, 0, 1);
                            composer4 = composer3;
                            Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme16.getDialogTextColor())), composer4, 0, 5);
                            xo5 xo5Var15 = new xo5(mm5.C1);
                            z1a z1aVarA15 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                            iB = cjf.b(composer4);
                            gx8 gx8VarM16 = qc5Var4.m();
                            Modifier modifierF16 = gjf.f(composer4, xo5Var15);
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(nrVar, composer4, z1aVarA15);
                            bjf.j(nrVar2, composer4, gx8VarM16);
                            if (qc5Var4.S) {
                                hh3.v(iB, qc5Var4, iB, nrVar3);
                            } else {
                                hh3.v(iB, qc5Var4, iB, nrVar3);
                            }
                            bjf.j(nrVar18, composer4, modifierF16);
                            qc5Var4.e0(1420350390);
                            if (str117 != null) {
                                mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str117, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography16.getBody2(), tcf.b(stytchTheme16.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                composer4 = composer3;
                            }
                            qc5Var4.q(false);
                            mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                    a2aVar.getClass();
                                    if ((i12 & 17) == 16) {
                                        qc5 qc5Var5 = (qc5) composer5;
                                        if (qc5Var5.G()) {
                                            qc5Var5.Y();
                                            return;
                                        }
                                    }
                                    c5c.b(str118, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography16.getBody2(), tcf.b(stytchTheme16.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, composer4), composer3, 805306368, 510);
                            qc5Var4.q(true);
                            qc5Var4.q(true);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, composer2), composer2, 12583302, 104);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
            ma5Var8 = ma5Var7;
        } else {
            if (i9 != 0) {
                str7 = null;
            } else {
                str7 = str5;
            }
            j48Var = s43.a;
            if (i4 != 0) {
                qc5Var.e0(506671120);
                objS2 = qc5Var.S();
                if (objS2 == j48Var) {
                    objS2 = new osa(25);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(false);
                ma5Var7 = (ma5) objS2;
            } else {
                ma5Var7 = ma5Var5;
            }
            final StytchTypography stytchTypography15 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            final StytchTheme stytchTheme15 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            strI = j5f.i(qc5Var, R.string.stytch_semantics_alert_dialog);
            qc5Var.e0(506681840);
            zG = qc5Var.g(strI);
            objS = qc5Var.S();
            i8 = 14;
            if (zG) {
                objS = new ie6(strI, i8);
                qc5Var.o0(objS);
            } else {
                objS = new ie6(strI, i8);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            final String str112 = str6;
            xh.d(ma5Var4, sta.b(r08.b, false, (Function1) objS), null, xse.k(-28088451, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3
                public final void invoke(Composer composer2, int i10) {
                    if ((i10 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    Modifier modifierS = m8b.s(m8b.u(r08.b, 3), 3);
                    p1a p1aVarB = q1a.b(28.0f);
                    long j = qv2.e;
                    final String str113 = str4;
                    final StytchTheme stytchTheme16 = stytchTheme15;
                    final su suVar3 = suVar2;
                    final String str114 = str7;
                    final ma5 ma5Var9 = ma5Var7;
                    final ma5 ma5Var10 = ma5Var6;
                    final StytchTypography stytchTypography16 = stytchTypography15;
                    final String str115 = str112;
                    etb.a(modifierS, p1aVarB, j, 0L, 0.0f, xse.k(-513094760, new bb5() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt.StytchAlertDialog.3.1
                        /* JADX WARN: Code duplicated, block: B:22:0x00ee  */
                        /* JADX WARN: Code duplicated, block: B:23:0x00f2  */
                        /* JADX WARN: Code duplicated, block: B:28:0x010d  */
                        /* JADX WARN: Code duplicated, block: B:31:0x011b  */
                        public final void invoke(Composer composer3, int i11) {
                            String str116;
                            Composer composer4;
                            int iB;
                            if ((i11 & 3) == 2) {
                                qc5 qc5Var3 = (qc5) composer3;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            Modifier modifierH = xbf.h(r08.b, 24.0f);
                            String str117 = str113;
                            final StytchTheme stytchTheme17 = stytchTheme16;
                            su suVar4 = suVar3;
                            final String str118 = str114;
                            ma5 ma5Var11 = ma5Var9;
                            ma5 ma5Var12 = ma5Var10;
                            final StytchTypography stytchTypography17 = stytchTypography16;
                            final String str119 = str115;
                            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, composer3, 0);
                            int iB2 = cjf.b(composer3);
                            qc5 qc5Var4 = (qc5) composer3;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF = gjf.f(composer3, modifierH);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            nr nrVar = l43.f;
                            bjf.j(nrVar, composer3, iw2VarA);
                            nr nrVar2 = l43.e;
                            bjf.j(nrVar2, composer3, gx8VarM);
                            nr nrVar3 = l43.g;
                            if (!qc5Var4.S) {
                                str116 = str117;
                                if (!rg6.d(qc5Var4.S(), Integer.valueOf(iB2))) {
                                }
                                nr nrVar18 = l43.d;
                                bjf.j(nrVar18, composer3, modifierF);
                                PageTitleKt.m114PageTitleY15OHEs(null, str116, 5, new qv2(tcf.b(stytchTheme17.getDialogTextColor())), composer3, 0, 1);
                                composer4 = composer3;
                                Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme17.getDialogTextColor())), composer4, 0, 5);
                                xo5 xo5Var15 = new xo5(mm5.C1);
                                z1a z1aVarA15 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                                iB = cjf.b(composer4);
                                gx8 gx8VarM16 = qc5Var4.m();
                                Modifier modifierF16 = gjf.f(composer4, xo5Var15);
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(nrVar, composer4, z1aVarA15);
                                bjf.j(nrVar2, composer4, gx8VarM16);
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar3);
                                }
                                bjf.j(nrVar18, composer4, modifierF16);
                                qc5Var4.e0(1420350390);
                                if (str118 != null) {
                                    mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                        public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                            a2aVar.getClass();
                                            if ((i12 & 17) == 16) {
                                                qc5 qc5Var5 = (qc5) composer5;
                                                if (qc5Var5.G()) {
                                                    qc5Var5.Y();
                                                    return;
                                                }
                                            }
                                            c5c.b(str118, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography17.getBody2(), tcf.b(stytchTheme17.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                            return iic.a;
                                        }
                                    }, composer4), composer3, 805306368, 510);
                                    composer4 = composer3;
                                }
                                qc5Var4.q(false);
                                mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str119, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography17.getBody2(), tcf.b(stytchTheme17.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                qc5Var4.q(true);
                                qc5Var4.q(true);
                            }
                            str116 = str117;
                            hh3.v(iB2, qc5Var4, iB2, nrVar3);
                            nr nrVar19 = l43.d;
                            bjf.j(nrVar19, composer3, modifierF);
                            PageTitleKt.m114PageTitleY15OHEs(null, str116, 5, new qv2(tcf.b(stytchTheme17.getDialogTextColor())), composer3, 0, 1);
                            composer4 = composer3;
                            Body2TextKt.m106Body2TextY15OHEs(null, suVar4, 0, new qv2(tcf.b(stytchTheme17.getDialogTextColor())), composer4, 0, 5);
                            xo5 xo5Var16 = new xo5(mm5.C1);
                            z1a z1aVarA16 = y1a.a(kjd.a, mm5.Z, composer4, 0);
                            iB = cjf.b(composer4);
                            gx8 gx8VarM17 = qc5Var4.m();
                            Modifier modifierF17 = gjf.f(composer4, xo5Var16);
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(nrVar, composer4, z1aVarA16);
                            bjf.j(nrVar2, composer4, gx8VarM17);
                            if (qc5Var4.S) {
                                hh3.v(iB, qc5Var4, iB, nrVar3);
                            } else {
                                hh3.v(iB, qc5Var4, iB, nrVar3);
                            }
                            bjf.j(nrVar19, composer4, modifierF17);
                            qc5Var4.e0(1420350390);
                            if (str118 != null) {
                                mze.b(ma5Var11, null, false, null, null, null, xse.k(601211558, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$1
                                    public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                        a2aVar.getClass();
                                        if ((i12 & 17) == 16) {
                                            qc5 qc5Var5 = (qc5) composer5;
                                            if (qc5Var5.G()) {
                                                qc5Var5.Y();
                                                return;
                                            }
                                        }
                                        c5c.b(str118, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography17.getBody2(), tcf.b(stytchTheme17.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, composer4), composer3, 805306368, 510);
                                composer4 = composer3;
                            }
                            qc5Var4.q(false);
                            mze.b(ma5Var12, null, false, null, null, null, xse.k(360729377, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchAlertDialogKt$StytchAlertDialog$3$1$1$1$2
                                public final void invoke(a2a a2aVar, Composer composer5, int i12) {
                                    a2aVar.getClass();
                                    if ((i12 & 17) == 16) {
                                        qc5 qc5Var5 = (qc5) composer5;
                                        if (qc5Var5.G()) {
                                            qc5Var5.Y();
                                            return;
                                        }
                                    }
                                    c5c.b(str119, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography17.getBody2(), tcf.b(stytchTheme17.getDialogTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214), composer5, 0, 0, 65534);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, composer4), composer3, 805306368, 510);
                            qc5Var4.q(true);
                            qc5Var4.q(true);
                        }

                        @Override // defpackage.bb5
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return iic.a;
                        }
                    }, composer2), composer2, 12583302, 104);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, (i3 & 14) | 3072, 4);
            ma5Var8 = ma5Var7;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new uk4(ma5Var, str, suVar, str7, ma5Var8, str3, ma5Var3, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchAlertDialog$lambda$3$lambda$2(String str, eua euaVar) {
        euaVar.getClass();
        cua.c(str, euaVar);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchAlertDialog$lambda$4(ma5 ma5Var, String str, su suVar, String str2, ma5 ma5Var2, String str3, ma5 ma5Var3, int i, int i2, Composer composer, int i3) {
        StytchAlertDialog(ma5Var, str, suVar, str2, ma5Var2, str3, ma5Var3, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
