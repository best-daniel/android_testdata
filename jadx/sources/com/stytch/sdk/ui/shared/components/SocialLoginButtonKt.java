package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.a2a;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.e56;
import defpackage.es0;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gq8;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.i6c;
import defpackage.iic;
import defpackage.ir8;
import defpackage.ix0;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.mze;
import defpackage.n31;
import defpackage.nr;
import defpackage.osa;
import defpackage.paf;
import defpackage.q1a;
import defpackage.q2b;
import defpackage.qc5;
import defpackage.r08;
import defpackage.r70;
import defpackage.re3;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.tjf;
import defpackage.xbf;
import defpackage.xse;
import defpackage.y1a;
import defpackage.z1a;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SocialLoginButtonKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0193  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void SocialLoginButton(Modifier modifier, ma5 ma5Var, ir8 ir8Var, String str, e56 e56Var, final String str2, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        ma5 ma5Var2;
        int i4;
        ir8 ir8Var2;
        int i5;
        int i6;
        String str3;
        int i7;
        int i8;
        e56 e56Var2;
        int i9;
        int i10;
        Modifier modifier3;
        ma5 ma5Var3;
        final ir8 ir8Var3;
        final String str4;
        final e56 e56Var3;
        qc5 qc5Var;
        ir8 ir8Var4;
        String str5;
        e56 e56Var4;
        Object objS;
        sm9 sm9VarU;
        str2.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(498727913);
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (qc5Var2.g(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 == 0) {
            if ((i & 48) == 0) {
                ma5Var2 = ma5Var;
                i3 |= qc5Var2.i(ma5Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    ir8Var2 = ir8Var;
                    if (qc5Var2.i(ir8Var2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        str3 = str;
                        if (qc5Var2.g(str3)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            e56Var2 = e56Var;
                            if (qc5Var2.g(e56Var2)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i2 & 32) != 0) {
                            if ((i & 196608) == 0) {
                                if (qc5Var2.g(str2)) {
                                    i10 = 131072;
                                } else {
                                    i10 = 65536;
                                }
                                i3 |= i10;
                            }
                            if ((74899 & i3) == 74898 || !qc5Var2.G()) {
                                if (i11 != 0) {
                                    modifier3 = r08.b;
                                } else {
                                    modifier3 = modifier2;
                                }
                                if (i12 != 0) {
                                    qc5Var2.e0(-1217284261);
                                    objS = qc5Var2.S();
                                    if (objS == s43.a) {
                                        objS = new osa(19);
                                        qc5Var2.o0(objS);
                                    }
                                    ma5Var3 = (ma5) objS;
                                    qc5Var2.q(false);
                                } else {
                                    ma5Var3 = ma5Var2;
                                }
                                if (i4 != 0) {
                                    ir8Var3 = null;
                                } else {
                                    ir8Var3 = ir8Var2;
                                }
                                if (i6 != 0) {
                                    str4 = null;
                                } else {
                                    str4 = str3;
                                }
                                if (i8 != 0) {
                                    e56Var3 = null;
                                } else {
                                    e56Var3 = e56Var2;
                                }
                                final StytchTheme stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                                final StytchTypography stytchTypography = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                                Modifier modifierD = m8b.d(modifier3, 1.0f);
                                ix0 ix0VarA = q2b.a(1.0f, tcf.b(stytchTheme.getInputBorderColor()));
                                gq8 gq8Var = n31.a;
                                mze.a(ma5Var3, modifierD, false, q1a.a(stytchTheme.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                        String str6;
                                        a2aVar.getClass();
                                        if ((i13 & 17) == 16) {
                                            qc5 qc5Var3 = (qc5) composer2;
                                            if (qc5Var3.G()) {
                                                qc5Var3.Y();
                                                return;
                                            }
                                        }
                                        es0 es0Var = mm5.y1;
                                        r08 r08Var = r08.b;
                                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                                        ir8 ir8Var5 = ir8Var3;
                                        String str7 = str4;
                                        e56 e56Var5 = e56Var3;
                                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                        int iB = cjf.b(composer2);
                                        qc5 qc5Var4 = (qc5) composer2;
                                        gx8 gx8VarM = qc5Var4.m();
                                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                                        m43.r.getClass();
                                        f63 f63Var = l43.b;
                                        qc5Var4.i0();
                                        if (qc5Var4.S) {
                                            qc5Var4.l(f63Var);
                                        } else {
                                            qc5Var4.r0();
                                        }
                                        bjf.j(l43.f, composer2, z1aVarA);
                                        bjf.j(l43.e, composer2, gx8VarM);
                                        nr nrVar = l43.g;
                                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                            hh3.v(iB, qc5Var4, iB, nrVar);
                                        }
                                        bjf.j(l43.d, composer2, modifierF2);
                                        qc5Var4.e0(2004492569);
                                        if (ir8Var5 != null) {
                                            str6 = str7;
                                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                        } else {
                                            str6 = str7;
                                        }
                                        qc5Var4.q(false);
                                        qc5Var4.e0(2004501243);
                                        if (e56Var5 != null) {
                                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                        }
                                        qc5Var4.q(false);
                                        qc5Var4.q(true);
                                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography.getButtonLabel(), tcf.b(stytchTheme.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                        return iic.a;
                                    }
                                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                                qc5Var = qc5Var2;
                                ir8Var4 = ir8Var3;
                                str5 = str4;
                                e56Var4 = e56Var3;
                            } else {
                                qc5Var2.Y();
                                qc5Var = qc5Var2;
                                modifier3 = modifier2;
                                ma5Var3 = ma5Var2;
                                ir8Var4 = ir8Var2;
                                str5 = str3;
                                e56Var4 = e56Var2;
                            }
                            sm9VarU = qc5Var.u();
                            if (sm9VarU != null) {
                                sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                            }
                        }
                        i3 |= 196608;
                        if ((74899 & i3) == 74898) {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme2 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography2 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD2 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA2 = q2b.a(1.0f, tcf.b(stytchTheme2.getInputBorderColor()));
                            gq8 gq8Var2 = n31.a;
                            mze.a(ma5Var3, modifierD2, false, q1a.a(stytchTheme2.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme2.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme2.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA2, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography2.getButtonLabel(), tcf.b(stytchTheme2.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        } else {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme3 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography3 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD3 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA3 = q2b.a(1.0f, tcf.b(stytchTheme3.getInputBorderColor()));
                            gq8 gq8Var3 = n31.a;
                            mze.a(ma5Var3, modifierD3, false, q1a.a(stytchTheme3.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme3.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme3.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA3, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography3.getButtonLabel(), tcf.b(stytchTheme3.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        }
                        sm9VarU = qc5Var.u();
                        if (sm9VarU != null) {
                            sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                        }
                    }
                    i3 |= 24576;
                    e56Var2 = e56Var;
                    if ((i2 & 32) != 0) {
                        if ((i & 196608) == 0) {
                            if (qc5Var2.g(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) == 74898) {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme4 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography4 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD4 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA4 = q2b.a(1.0f, tcf.b(stytchTheme4.getInputBorderColor()));
                            gq8 gq8Var4 = n31.a;
                            mze.a(ma5Var3, modifierD4, false, q1a.a(stytchTheme4.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme4.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme4.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA4, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography4.getButtonLabel(), tcf.b(stytchTheme4.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        } else {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme5 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography5 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD5 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA5 = q2b.a(1.0f, tcf.b(stytchTheme5.getInputBorderColor()));
                            gq8 gq8Var5 = n31.a;
                            mze.a(ma5Var3, modifierD5, false, q1a.a(stytchTheme5.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme5.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme5.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA5, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography5.getButtonLabel(), tcf.b(stytchTheme5.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        }
                        sm9VarU = qc5Var.u();
                        if (sm9VarU != null) {
                            sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                        }
                    }
                    i3 |= 196608;
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme6 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography6 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD6 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA6 = q2b.a(1.0f, tcf.b(stytchTheme6.getInputBorderColor()));
                        gq8 gq8Var6 = n31.a;
                        mze.a(ma5Var3, modifierD6, false, q1a.a(stytchTheme6.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme6.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme6.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA6, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography6.getButtonLabel(), tcf.b(stytchTheme6.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme7 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography7 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD7 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA7 = q2b.a(1.0f, tcf.b(stytchTheme7.getInputBorderColor()));
                        gq8 gq8Var7 = n31.a;
                        mze.a(ma5Var3, modifierD7, false, q1a.a(stytchTheme7.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme7.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme7.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA7, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography7.getButtonLabel(), tcf.b(stytchTheme7.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 3072;
                str3 = str;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        e56Var2 = e56Var;
                        if (qc5Var2.g(e56Var2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        if ((i & 196608) == 0) {
                            if (qc5Var2.g(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) == 74898) {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme8 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography8 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD8 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA8 = q2b.a(1.0f, tcf.b(stytchTheme8.getInputBorderColor()));
                            gq8 gq8Var8 = n31.a;
                            mze.a(ma5Var3, modifierD8, false, q1a.a(stytchTheme8.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme8.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme8.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA8, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography8.getButtonLabel(), tcf.b(stytchTheme8.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        } else {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme9 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography9 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD9 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA9 = q2b.a(1.0f, tcf.b(stytchTheme9.getInputBorderColor()));
                            gq8 gq8Var9 = n31.a;
                            mze.a(ma5Var3, modifierD9, false, q1a.a(stytchTheme9.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme9.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme9.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA9, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography9.getButtonLabel(), tcf.b(stytchTheme9.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        }
                        sm9VarU = qc5Var.u();
                        if (sm9VarU != null) {
                            sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                        }
                    }
                    i3 |= 196608;
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme10 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography10 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD10 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA10 = q2b.a(1.0f, tcf.b(stytchTheme10.getInputBorderColor()));
                        gq8 gq8Var10 = n31.a;
                        mze.a(ma5Var3, modifierD10, false, q1a.a(stytchTheme10.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme10.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme10.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA10, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography10.getButtonLabel(), tcf.b(stytchTheme10.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme11 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography11 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD11 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA11 = q2b.a(1.0f, tcf.b(stytchTheme11.getInputBorderColor()));
                        gq8 gq8Var11 = n31.a;
                        mze.a(ma5Var3, modifierD11, false, q1a.a(stytchTheme11.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11.getButtonLabel(), tcf.b(stytchTheme11.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 24576;
                e56Var2 = e56Var;
                if ((i2 & 32) != 0) {
                    if ((i & 196608) == 0) {
                        if (qc5Var2.g(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme12 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography12 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD12 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA12 = q2b.a(1.0f, tcf.b(stytchTheme12.getInputBorderColor()));
                        gq8 gq8Var12 = n31.a;
                        mze.a(ma5Var3, modifierD12, false, q1a.a(stytchTheme12.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme12.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme12.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA12, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography12.getButtonLabel(), tcf.b(stytchTheme12.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme13 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography13 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD13 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA13 = q2b.a(1.0f, tcf.b(stytchTheme13.getInputBorderColor()));
                        gq8 gq8Var13 = n31.a;
                        mze.a(ma5Var3, modifierD13, false, q1a.a(stytchTheme13.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme13.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme13.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA13, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography13.getButtonLabel(), tcf.b(stytchTheme13.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 196608;
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme14 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography14 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD14 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA14 = q2b.a(1.0f, tcf.b(stytchTheme14.getInputBorderColor()));
                    gq8 gq8Var14 = n31.a;
                    mze.a(ma5Var3, modifierD14, false, q1a.a(stytchTheme14.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme14.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme14.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA14, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography14.getButtonLabel(), tcf.b(stytchTheme14.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme15 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography15 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD15 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA15 = q2b.a(1.0f, tcf.b(stytchTheme15.getInputBorderColor()));
                    gq8 gq8Var15 = n31.a;
                    mze.a(ma5Var3, modifierD15, false, q1a.a(stytchTheme15.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme15.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme15.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA15, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography15.getButtonLabel(), tcf.b(stytchTheme15.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 384;
            ir8Var2 = ir8Var;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    str3 = str;
                    if (qc5Var2.g(str3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        e56Var2 = e56Var;
                        if (qc5Var2.g(e56Var2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        if ((i & 196608) == 0) {
                            if (qc5Var2.g(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) == 74898) {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme16 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography16 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD16 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA16 = q2b.a(1.0f, tcf.b(stytchTheme16.getInputBorderColor()));
                            gq8 gq8Var16 = n31.a;
                            mze.a(ma5Var3, modifierD16, false, q1a.a(stytchTheme16.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme16.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme16.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA16, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography16.getButtonLabel(), tcf.b(stytchTheme16.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        } else {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme17 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography17 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD17 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA17 = q2b.a(1.0f, tcf.b(stytchTheme17.getInputBorderColor()));
                            gq8 gq8Var17 = n31.a;
                            mze.a(ma5Var3, modifierD17, false, q1a.a(stytchTheme17.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme17.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme17.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA17, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography17.getButtonLabel(), tcf.b(stytchTheme17.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        }
                        sm9VarU = qc5Var.u();
                        if (sm9VarU != null) {
                            sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                        }
                    }
                    i3 |= 196608;
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme18 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography18 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD18 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA18 = q2b.a(1.0f, tcf.b(stytchTheme18.getInputBorderColor()));
                        gq8 gq8Var18 = n31.a;
                        mze.a(ma5Var3, modifierD18, false, q1a.a(stytchTheme18.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme18.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme18.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA18, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography18.getButtonLabel(), tcf.b(stytchTheme18.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme19 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography19 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD19 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA19 = q2b.a(1.0f, tcf.b(stytchTheme19.getInputBorderColor()));
                        gq8 gq8Var19 = n31.a;
                        mze.a(ma5Var3, modifierD19, false, q1a.a(stytchTheme19.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme19.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme19.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA19, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography19.getButtonLabel(), tcf.b(stytchTheme19.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 24576;
                e56Var2 = e56Var;
                if ((i2 & 32) != 0) {
                    if ((i & 196608) == 0) {
                        if (qc5Var2.g(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme110 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography110 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD110 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA110 = q2b.a(1.0f, tcf.b(stytchTheme110.getInputBorderColor()));
                        gq8 gq8Var110 = n31.a;
                        mze.a(ma5Var3, modifierD110, false, q1a.a(stytchTheme110.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme110.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme110.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA110, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography110.getButtonLabel(), tcf.b(stytchTheme110.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme111 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography111 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD111 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA111 = q2b.a(1.0f, tcf.b(stytchTheme111.getInputBorderColor()));
                        gq8 gq8Var111 = n31.a;
                        mze.a(ma5Var3, modifierD111, false, q1a.a(stytchTheme111.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111.getButtonLabel(), tcf.b(stytchTheme111.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 196608;
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme112 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography112 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD112 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA112 = q2b.a(1.0f, tcf.b(stytchTheme112.getInputBorderColor()));
                    gq8 gq8Var112 = n31.a;
                    mze.a(ma5Var3, modifierD112, false, q1a.a(stytchTheme112.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme112.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme112.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA112, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography112.getButtonLabel(), tcf.b(stytchTheme112.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme113 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography113 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD113 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA113 = q2b.a(1.0f, tcf.b(stytchTheme113.getInputBorderColor()));
                    gq8 gq8Var113 = n31.a;
                    mze.a(ma5Var3, modifierD113, false, q1a.a(stytchTheme113.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme113.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme113.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA113, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography113.getButtonLabel(), tcf.b(stytchTheme113.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 3072;
            str3 = str;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    e56Var2 = e56Var;
                    if (qc5Var2.g(e56Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    if ((i & 196608) == 0) {
                        if (qc5Var2.g(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme114 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography114 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD114 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA114 = q2b.a(1.0f, tcf.b(stytchTheme114.getInputBorderColor()));
                        gq8 gq8Var114 = n31.a;
                        mze.a(ma5Var3, modifierD114, false, q1a.a(stytchTheme114.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme114.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme114.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA114, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography114.getButtonLabel(), tcf.b(stytchTheme114.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme115 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography115 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD115 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA115 = q2b.a(1.0f, tcf.b(stytchTheme115.getInputBorderColor()));
                        gq8 gq8Var115 = n31.a;
                        mze.a(ma5Var3, modifierD115, false, q1a.a(stytchTheme115.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme115.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme115.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA115, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography115.getButtonLabel(), tcf.b(stytchTheme115.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 196608;
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme116 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography116 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD116 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA116 = q2b.a(1.0f, tcf.b(stytchTheme116.getInputBorderColor()));
                    gq8 gq8Var116 = n31.a;
                    mze.a(ma5Var3, modifierD116, false, q1a.a(stytchTheme116.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme116.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme116.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA116, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography116.getButtonLabel(), tcf.b(stytchTheme116.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme117 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography117 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD117 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA117 = q2b.a(1.0f, tcf.b(stytchTheme117.getInputBorderColor()));
                    gq8 gq8Var117 = n31.a;
                    mze.a(ma5Var3, modifierD117, false, q1a.a(stytchTheme117.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme117.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme117.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA117, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography117.getButtonLabel(), tcf.b(stytchTheme117.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 24576;
            e56Var2 = e56Var;
            if ((i2 & 32) != 0) {
                if ((i & 196608) == 0) {
                    if (qc5Var2.g(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme118 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography118 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD118 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA118 = q2b.a(1.0f, tcf.b(stytchTheme118.getInputBorderColor()));
                    gq8 gq8Var118 = n31.a;
                    mze.a(ma5Var3, modifierD118, false, q1a.a(stytchTheme118.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme118.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme118.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA118, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography118.getButtonLabel(), tcf.b(stytchTheme118.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme119 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography119 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD119 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA119 = q2b.a(1.0f, tcf.b(stytchTheme119.getInputBorderColor()));
                    gq8 gq8Var119 = n31.a;
                    mze.a(ma5Var3, modifierD119, false, q1a.a(stytchTheme119.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme119.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme119.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA119, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography119.getButtonLabel(), tcf.b(stytchTheme119.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 196608;
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme1110 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography1110 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD1110 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA1110 = q2b.a(1.0f, tcf.b(stytchTheme1110.getInputBorderColor()));
                gq8 gq8Var1110 = n31.a;
                mze.a(ma5Var3, modifierD1110, false, q1a.a(stytchTheme1110.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1110.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1110.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1110, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1110.getButtonLabel(), tcf.b(stytchTheme1110.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            } else {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme1111 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography1111 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD1111 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA1111 = q2b.a(1.0f, tcf.b(stytchTheme1111.getInputBorderColor()));
                gq8 gq8Var1111 = n31.a;
                mze.a(ma5Var3, modifierD1111, false, q1a.a(stytchTheme1111.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1111.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1111.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1111, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1111.getButtonLabel(), tcf.b(stytchTheme1111.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
            }
        }
        i3 |= 48;
        ma5Var2 = ma5Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                ir8Var2 = ir8Var;
                if (qc5Var2.i(ir8Var2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    str3 = str;
                    if (qc5Var2.g(str3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        e56Var2 = e56Var;
                        if (qc5Var2.g(e56Var2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        if ((i & 196608) == 0) {
                            if (qc5Var2.g(str2)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) == 74898) {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme1112 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography1112 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD1112 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA1112 = q2b.a(1.0f, tcf.b(stytchTheme1112.getInputBorderColor()));
                            gq8 gq8Var1112 = n31.a;
                            mze.a(ma5Var3, modifierD1112, false, q1a.a(stytchTheme1112.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1112.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1112.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1112, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1112.getButtonLabel(), tcf.b(stytchTheme1112.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        } else {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                qc5Var2.e0(-1217284261);
                                objS = qc5Var2.S();
                                if (objS == s43.a) {
                                    objS = new osa(19);
                                    qc5Var2.o0(objS);
                                }
                                ma5Var3 = (ma5) objS;
                                qc5Var2.q(false);
                            } else {
                                ma5Var3 = ma5Var2;
                            }
                            if (i4 != 0) {
                                ir8Var3 = null;
                            } else {
                                ir8Var3 = ir8Var2;
                            }
                            if (i6 != 0) {
                                str4 = null;
                            } else {
                                str4 = str3;
                            }
                            if (i8 != 0) {
                                e56Var3 = null;
                            } else {
                                e56Var3 = e56Var2;
                            }
                            final StytchTheme stytchTheme1113 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            final StytchTypography stytchTypography1113 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            Modifier modifierD1113 = m8b.d(modifier3, 1.0f);
                            ix0 ix0VarA1113 = q2b.a(1.0f, tcf.b(stytchTheme1113.getInputBorderColor()));
                            gq8 gq8Var1113 = n31.a;
                            mze.a(ma5Var3, modifierD1113, false, q1a.a(stytchTheme1113.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1113.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1113.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1113, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                    String str6;
                                    a2aVar.getClass();
                                    if ((i13 & 17) == 16) {
                                        qc5 qc5Var3 = (qc5) composer2;
                                        if (qc5Var3.G()) {
                                            qc5Var3.Y();
                                            return;
                                        }
                                    }
                                    es0 es0Var = mm5.y1;
                                    r08 r08Var = r08.b;
                                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                                    ir8 ir8Var5 = ir8Var3;
                                    String str7 = str4;
                                    e56 e56Var5 = e56Var3;
                                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                    int iB = cjf.b(composer2);
                                    qc5 qc5Var4 = (qc5) composer2;
                                    gx8 gx8VarM = qc5Var4.m();
                                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                                    m43.r.getClass();
                                    f63 f63Var = l43.b;
                                    qc5Var4.i0();
                                    if (qc5Var4.S) {
                                        qc5Var4.l(f63Var);
                                    } else {
                                        qc5Var4.r0();
                                    }
                                    bjf.j(l43.f, composer2, z1aVarA);
                                    bjf.j(l43.e, composer2, gx8VarM);
                                    nr nrVar = l43.g;
                                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                        hh3.v(iB, qc5Var4, iB, nrVar);
                                    }
                                    bjf.j(l43.d, composer2, modifierF2);
                                    qc5Var4.e0(2004492569);
                                    if (ir8Var5 != null) {
                                        str6 = str7;
                                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                    } else {
                                        str6 = str7;
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.e0(2004501243);
                                    if (e56Var5 != null) {
                                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                    }
                                    qc5Var4.q(false);
                                    qc5Var4.q(true);
                                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1113.getButtonLabel(), tcf.b(stytchTheme1113.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                    return iic.a;
                                }
                            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                            qc5Var = qc5Var2;
                            ir8Var4 = ir8Var3;
                            str5 = str4;
                            e56Var4 = e56Var3;
                        }
                        sm9VarU = qc5Var.u();
                        if (sm9VarU != null) {
                            sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                        }
                    }
                    i3 |= 196608;
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme1114 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography1114 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD1114 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA1114 = q2b.a(1.0f, tcf.b(stytchTheme1114.getInputBorderColor()));
                        gq8 gq8Var1114 = n31.a;
                        mze.a(ma5Var3, modifierD1114, false, q1a.a(stytchTheme1114.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1114.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1114.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1114, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1114.getButtonLabel(), tcf.b(stytchTheme1114.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme1115 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography1115 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD1115 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA1115 = q2b.a(1.0f, tcf.b(stytchTheme1115.getInputBorderColor()));
                        gq8 gq8Var1115 = n31.a;
                        mze.a(ma5Var3, modifierD1115, false, q1a.a(stytchTheme1115.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1115.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1115.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1115, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1115.getButtonLabel(), tcf.b(stytchTheme1115.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 24576;
                e56Var2 = e56Var;
                if ((i2 & 32) != 0) {
                    if ((i & 196608) == 0) {
                        if (qc5Var2.g(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme1116 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography1116 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD1116 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA1116 = q2b.a(1.0f, tcf.b(stytchTheme1116.getInputBorderColor()));
                        gq8 gq8Var1116 = n31.a;
                        mze.a(ma5Var3, modifierD1116, false, q1a.a(stytchTheme1116.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1116.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1116.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1116, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1116.getButtonLabel(), tcf.b(stytchTheme1116.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme1117 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography1117 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD1117 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA1117 = q2b.a(1.0f, tcf.b(stytchTheme1117.getInputBorderColor()));
                        gq8 gq8Var1117 = n31.a;
                        mze.a(ma5Var3, modifierD1117, false, q1a.a(stytchTheme1117.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1117.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1117.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1117, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1117.getButtonLabel(), tcf.b(stytchTheme1117.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 196608;
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme1118 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography1118 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD1118 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA1118 = q2b.a(1.0f, tcf.b(stytchTheme1118.getInputBorderColor()));
                    gq8 gq8Var1118 = n31.a;
                    mze.a(ma5Var3, modifierD1118, false, q1a.a(stytchTheme1118.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1118.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1118.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1118, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1118.getButtonLabel(), tcf.b(stytchTheme1118.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme1119 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography1119 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD1119 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA1119 = q2b.a(1.0f, tcf.b(stytchTheme1119.getInputBorderColor()));
                    gq8 gq8Var1119 = n31.a;
                    mze.a(ma5Var3, modifierD1119, false, q1a.a(stytchTheme1119.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1119.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1119.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1119, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1119.getButtonLabel(), tcf.b(stytchTheme1119.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 3072;
            str3 = str;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    e56Var2 = e56Var;
                    if (qc5Var2.g(e56Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    if ((i & 196608) == 0) {
                        if (qc5Var2.g(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme11110 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography11110 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD11110 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA11110 = q2b.a(1.0f, tcf.b(stytchTheme11110.getInputBorderColor()));
                        gq8 gq8Var11110 = n31.a;
                        mze.a(ma5Var3, modifierD11110, false, q1a.a(stytchTheme11110.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11110.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11110.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11110, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11110.getButtonLabel(), tcf.b(stytchTheme11110.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme11111 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography11111 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD11111 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA11111 = q2b.a(1.0f, tcf.b(stytchTheme11111.getInputBorderColor()));
                        gq8 gq8Var11111 = n31.a;
                        mze.a(ma5Var3, modifierD11111, false, q1a.a(stytchTheme11111.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11111.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11111.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11111, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11111.getButtonLabel(), tcf.b(stytchTheme11111.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 196608;
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme11112 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography11112 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD11112 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA11112 = q2b.a(1.0f, tcf.b(stytchTheme11112.getInputBorderColor()));
                    gq8 gq8Var11112 = n31.a;
                    mze.a(ma5Var3, modifierD11112, false, q1a.a(stytchTheme11112.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11112.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11112.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11112, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11112.getButtonLabel(), tcf.b(stytchTheme11112.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme11113 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography11113 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD11113 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA11113 = q2b.a(1.0f, tcf.b(stytchTheme11113.getInputBorderColor()));
                    gq8 gq8Var11113 = n31.a;
                    mze.a(ma5Var3, modifierD11113, false, q1a.a(stytchTheme11113.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11113.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11113.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11113, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11113.getButtonLabel(), tcf.b(stytchTheme11113.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 24576;
            e56Var2 = e56Var;
            if ((i2 & 32) != 0) {
                if ((i & 196608) == 0) {
                    if (qc5Var2.g(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme11114 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography11114 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD11114 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA11114 = q2b.a(1.0f, tcf.b(stytchTheme11114.getInputBorderColor()));
                    gq8 gq8Var11114 = n31.a;
                    mze.a(ma5Var3, modifierD11114, false, q1a.a(stytchTheme11114.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11114.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11114.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11114, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11114.getButtonLabel(), tcf.b(stytchTheme11114.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme11115 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography11115 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD11115 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA11115 = q2b.a(1.0f, tcf.b(stytchTheme11115.getInputBorderColor()));
                    gq8 gq8Var11115 = n31.a;
                    mze.a(ma5Var3, modifierD11115, false, q1a.a(stytchTheme11115.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11115.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11115.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11115, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11115.getButtonLabel(), tcf.b(stytchTheme11115.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 196608;
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme11116 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography11116 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD11116 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA11116 = q2b.a(1.0f, tcf.b(stytchTheme11116.getInputBorderColor()));
                gq8 gq8Var11116 = n31.a;
                mze.a(ma5Var3, modifierD11116, false, q1a.a(stytchTheme11116.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11116.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11116.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11116, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11116.getButtonLabel(), tcf.b(stytchTheme11116.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            } else {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme11117 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography11117 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD11117 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA11117 = q2b.a(1.0f, tcf.b(stytchTheme11117.getInputBorderColor()));
                gq8 gq8Var11117 = n31.a;
                mze.a(ma5Var3, modifierD11117, false, q1a.a(stytchTheme11117.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11117.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11117.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11117, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11117.getButtonLabel(), tcf.b(stytchTheme11117.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
            }
        }
        i3 |= 384;
        ir8Var2 = ir8Var;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                str3 = str;
                if (qc5Var2.g(str3)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    e56Var2 = e56Var;
                    if (qc5Var2.g(e56Var2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    if ((i & 196608) == 0) {
                        if (qc5Var2.g(str2)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme11118 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography11118 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD11118 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA11118 = q2b.a(1.0f, tcf.b(stytchTheme11118.getInputBorderColor()));
                        gq8 gq8Var11118 = n31.a;
                        mze.a(ma5Var3, modifierD11118, false, q1a.a(stytchTheme11118.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11118.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11118.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11118, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11118.getButtonLabel(), tcf.b(stytchTheme11118.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            qc5Var2.e0(-1217284261);
                            objS = qc5Var2.S();
                            if (objS == s43.a) {
                                objS = new osa(19);
                                qc5Var2.o0(objS);
                            }
                            ma5Var3 = (ma5) objS;
                            qc5Var2.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            ir8Var3 = null;
                        } else {
                            ir8Var3 = ir8Var2;
                        }
                        if (i6 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i8 != 0) {
                            e56Var3 = null;
                        } else {
                            e56Var3 = e56Var2;
                        }
                        final StytchTheme stytchTheme11119 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        final StytchTypography stytchTypography11119 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        Modifier modifierD11119 = m8b.d(modifier3, 1.0f);
                        ix0 ix0VarA11119 = q2b.a(1.0f, tcf.b(stytchTheme11119.getInputBorderColor()));
                        gq8 gq8Var11119 = n31.a;
                        mze.a(ma5Var3, modifierD11119, false, q1a.a(stytchTheme11119.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme11119.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme11119.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA11119, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                            public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                                String str6;
                                a2aVar.getClass();
                                if ((i13 & 17) == 16) {
                                    qc5 qc5Var3 = (qc5) composer2;
                                    if (qc5Var3.G()) {
                                        qc5Var3.Y();
                                        return;
                                    }
                                }
                                es0 es0Var = mm5.y1;
                                r08 r08Var = r08.b;
                                Modifier modifierF = m8b.f(r08Var, 45.0f);
                                ir8 ir8Var5 = ir8Var3;
                                String str7 = str4;
                                e56 e56Var5 = e56Var3;
                                z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                                int iB = cjf.b(composer2);
                                qc5 qc5Var4 = (qc5) composer2;
                                gx8 gx8VarM = qc5Var4.m();
                                Modifier modifierF2 = gjf.f(composer2, modifierF);
                                m43.r.getClass();
                                f63 f63Var = l43.b;
                                qc5Var4.i0();
                                if (qc5Var4.S) {
                                    qc5Var4.l(f63Var);
                                } else {
                                    qc5Var4.r0();
                                }
                                bjf.j(l43.f, composer2, z1aVarA);
                                bjf.j(l43.e, composer2, gx8VarM);
                                nr nrVar = l43.g;
                                if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                    hh3.v(iB, qc5Var4, iB, nrVar);
                                }
                                bjf.j(l43.d, composer2, modifierF2);
                                qc5Var4.e0(2004492569);
                                if (ir8Var5 != null) {
                                    str6 = str7;
                                    xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                                } else {
                                    str6 = str7;
                                }
                                qc5Var4.q(false);
                                qc5Var4.e0(2004501243);
                                if (e56Var5 != null) {
                                    xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                                }
                                qc5Var4.q(false);
                                qc5Var4.q(true);
                                c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography11119.getButtonLabel(), tcf.b(stytchTheme11119.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return iic.a;
                            }
                        }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                        qc5Var = qc5Var2;
                        ir8Var4 = ir8Var3;
                        str5 = str4;
                        e56Var4 = e56Var3;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                    }
                }
                i3 |= 196608;
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme111110 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography111110 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD111110 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA111110 = q2b.a(1.0f, tcf.b(stytchTheme111110.getInputBorderColor()));
                    gq8 gq8Var111110 = n31.a;
                    mze.a(ma5Var3, modifierD111110, false, q1a.a(stytchTheme111110.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111110.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111110.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111110, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111110.getButtonLabel(), tcf.b(stytchTheme111110.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme111111 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography111111 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD111111 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA111111 = q2b.a(1.0f, tcf.b(stytchTheme111111.getInputBorderColor()));
                    gq8 gq8Var111111 = n31.a;
                    mze.a(ma5Var3, modifierD111111, false, q1a.a(stytchTheme111111.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111111.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111111.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111111, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111111.getButtonLabel(), tcf.b(stytchTheme111111.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 24576;
            e56Var2 = e56Var;
            if ((i2 & 32) != 0) {
                if ((i & 196608) == 0) {
                    if (qc5Var2.g(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme111112 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography111112 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD111112 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA111112 = q2b.a(1.0f, tcf.b(stytchTheme111112.getInputBorderColor()));
                    gq8 gq8Var111112 = n31.a;
                    mze.a(ma5Var3, modifierD111112, false, q1a.a(stytchTheme111112.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111112.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111112.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111112, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111112.getButtonLabel(), tcf.b(stytchTheme111112.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme111113 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography111113 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD111113 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA111113 = q2b.a(1.0f, tcf.b(stytchTheme111113.getInputBorderColor()));
                    gq8 gq8Var111113 = n31.a;
                    mze.a(ma5Var3, modifierD111113, false, q1a.a(stytchTheme111113.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111113.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111113.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111113, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111113.getButtonLabel(), tcf.b(stytchTheme111113.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 196608;
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme111114 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography111114 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD111114 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA111114 = q2b.a(1.0f, tcf.b(stytchTheme111114.getInputBorderColor()));
                gq8 gq8Var111114 = n31.a;
                mze.a(ma5Var3, modifierD111114, false, q1a.a(stytchTheme111114.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111114.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111114.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111114, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111114.getButtonLabel(), tcf.b(stytchTheme111114.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            } else {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme111115 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography111115 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD111115 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA111115 = q2b.a(1.0f, tcf.b(stytchTheme111115.getInputBorderColor()));
                gq8 gq8Var111115 = n31.a;
                mze.a(ma5Var3, modifierD111115, false, q1a.a(stytchTheme111115.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111115.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111115.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111115, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111115.getButtonLabel(), tcf.b(stytchTheme111115.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
            }
        }
        i3 |= 3072;
        str3 = str;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                e56Var2 = e56Var;
                if (qc5Var2.g(e56Var2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i2 & 32) != 0) {
                if ((i & 196608) == 0) {
                    if (qc5Var2.g(str2)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme111116 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography111116 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD111116 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA111116 = q2b.a(1.0f, tcf.b(stytchTheme111116.getInputBorderColor()));
                    gq8 gq8Var111116 = n31.a;
                    mze.a(ma5Var3, modifierD111116, false, q1a.a(stytchTheme111116.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111116.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111116.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111116, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111116.getButtonLabel(), tcf.b(stytchTheme111116.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        qc5Var2.e0(-1217284261);
                        objS = qc5Var2.S();
                        if (objS == s43.a) {
                            objS = new osa(19);
                            qc5Var2.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var2.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        ir8Var3 = null;
                    } else {
                        ir8Var3 = ir8Var2;
                    }
                    if (i6 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i8 != 0) {
                        e56Var3 = null;
                    } else {
                        e56Var3 = e56Var2;
                    }
                    final StytchTheme stytchTheme111117 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography111117 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD111117 = m8b.d(modifier3, 1.0f);
                    ix0 ix0VarA111117 = q2b.a(1.0f, tcf.b(stytchTheme111117.getInputBorderColor()));
                    gq8 gq8Var111117 = n31.a;
                    mze.a(ma5Var3, modifierD111117, false, q1a.a(stytchTheme111117.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111117.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111117.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111117, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                            String str6;
                            a2aVar.getClass();
                            if ((i13 & 17) == 16) {
                                qc5 qc5Var3 = (qc5) composer2;
                                if (qc5Var3.G()) {
                                    qc5Var3.Y();
                                    return;
                                }
                            }
                            es0 es0Var = mm5.y1;
                            r08 r08Var = r08.b;
                            Modifier modifierF = m8b.f(r08Var, 45.0f);
                            ir8 ir8Var5 = ir8Var3;
                            String str7 = str4;
                            e56 e56Var5 = e56Var3;
                            z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                            int iB = cjf.b(composer2);
                            qc5 qc5Var4 = (qc5) composer2;
                            gx8 gx8VarM = qc5Var4.m();
                            Modifier modifierF2 = gjf.f(composer2, modifierF);
                            m43.r.getClass();
                            f63 f63Var = l43.b;
                            qc5Var4.i0();
                            if (qc5Var4.S) {
                                qc5Var4.l(f63Var);
                            } else {
                                qc5Var4.r0();
                            }
                            bjf.j(l43.f, composer2, z1aVarA);
                            bjf.j(l43.e, composer2, gx8VarM);
                            nr nrVar = l43.g;
                            if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, qc5Var4, iB, nrVar);
                            }
                            bjf.j(l43.d, composer2, modifierF2);
                            qc5Var4.e0(2004492569);
                            if (ir8Var5 != null) {
                                str6 = str7;
                                xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                            } else {
                                str6 = str7;
                            }
                            qc5Var4.q(false);
                            qc5Var4.e0(2004501243);
                            if (e56Var5 != null) {
                                xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                            }
                            qc5Var4.q(false);
                            qc5Var4.q(true);
                            c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111117.getButtonLabel(), tcf.b(stytchTheme111117.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                    qc5Var = qc5Var2;
                    ir8Var4 = ir8Var3;
                    str5 = str4;
                    e56Var4 = e56Var3;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
                }
            }
            i3 |= 196608;
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme111118 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography111118 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD111118 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA111118 = q2b.a(1.0f, tcf.b(stytchTheme111118.getInputBorderColor()));
                gq8 gq8Var111118 = n31.a;
                mze.a(ma5Var3, modifierD111118, false, q1a.a(stytchTheme111118.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111118.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111118.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111118, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111118.getButtonLabel(), tcf.b(stytchTheme111118.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            } else {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme111119 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography111119 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD111119 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA111119 = q2b.a(1.0f, tcf.b(stytchTheme111119.getInputBorderColor()));
                gq8 gq8Var111119 = n31.a;
                mze.a(ma5Var3, modifierD111119, false, q1a.a(stytchTheme111119.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme111119.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme111119.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA111119, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography111119.getButtonLabel(), tcf.b(stytchTheme111119.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
            }
        }
        i3 |= 24576;
        e56Var2 = e56Var;
        if ((i2 & 32) != 0) {
            if ((i & 196608) == 0) {
                if (qc5Var2.g(str2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme1111110 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography1111110 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD1111110 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA1111110 = q2b.a(1.0f, tcf.b(stytchTheme1111110.getInputBorderColor()));
                gq8 gq8Var1111110 = n31.a;
                mze.a(ma5Var3, modifierD1111110, false, q1a.a(stytchTheme1111110.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1111110.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1111110.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1111110, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1111110.getButtonLabel(), tcf.b(stytchTheme1111110.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            } else {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    qc5Var2.e0(-1217284261);
                    objS = qc5Var2.S();
                    if (objS == s43.a) {
                        objS = new osa(19);
                        qc5Var2.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var2.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    ir8Var3 = null;
                } else {
                    ir8Var3 = ir8Var2;
                }
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i8 != 0) {
                    e56Var3 = null;
                } else {
                    e56Var3 = e56Var2;
                }
                final StytchTheme stytchTheme1111111 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography1111111 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD1111111 = m8b.d(modifier3, 1.0f);
                ix0 ix0VarA1111111 = q2b.a(1.0f, tcf.b(stytchTheme1111111.getInputBorderColor()));
                gq8 gq8Var1111111 = n31.a;
                mze.a(ma5Var3, modifierD1111111, false, q1a.a(stytchTheme1111111.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1111111.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1111111.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1111111, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                        String str6;
                        a2aVar.getClass();
                        if ((i13 & 17) == 16) {
                            qc5 qc5Var3 = (qc5) composer2;
                            if (qc5Var3.G()) {
                                qc5Var3.Y();
                                return;
                            }
                        }
                        es0 es0Var = mm5.y1;
                        r08 r08Var = r08.b;
                        Modifier modifierF = m8b.f(r08Var, 45.0f);
                        ir8 ir8Var5 = ir8Var3;
                        String str7 = str4;
                        e56 e56Var5 = e56Var3;
                        z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                        int iB = cjf.b(composer2);
                        qc5 qc5Var4 = (qc5) composer2;
                        gx8 gx8VarM = qc5Var4.m();
                        Modifier modifierF2 = gjf.f(composer2, modifierF);
                        m43.r.getClass();
                        f63 f63Var = l43.b;
                        qc5Var4.i0();
                        if (qc5Var4.S) {
                            qc5Var4.l(f63Var);
                        } else {
                            qc5Var4.r0();
                        }
                        bjf.j(l43.f, composer2, z1aVarA);
                        bjf.j(l43.e, composer2, gx8VarM);
                        nr nrVar = l43.g;
                        if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                            hh3.v(iB, qc5Var4, iB, nrVar);
                        }
                        bjf.j(l43.d, composer2, modifierF2);
                        qc5Var4.e0(2004492569);
                        if (ir8Var5 != null) {
                            str6 = str7;
                            xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                        } else {
                            str6 = str7;
                        }
                        qc5Var4.q(false);
                        qc5Var4.e0(2004501243);
                        if (e56Var5 != null) {
                            xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                        }
                        qc5Var4.q(false);
                        qc5Var4.q(true);
                        c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1111111.getButtonLabel(), tcf.b(stytchTheme1111111.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
                qc5Var = qc5Var2;
                ir8Var4 = ir8Var3;
                str5 = str4;
                e56Var4 = e56Var3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
            }
        }
        i3 |= 196608;
        if ((74899 & i3) == 74898) {
            if (i11 != 0) {
                modifier3 = r08.b;
            } else {
                modifier3 = modifier2;
            }
            if (i12 != 0) {
                qc5Var2.e0(-1217284261);
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new osa(19);
                    qc5Var2.o0(objS);
                }
                ma5Var3 = (ma5) objS;
                qc5Var2.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            if (i4 != 0) {
                ir8Var3 = null;
            } else {
                ir8Var3 = ir8Var2;
            }
            if (i6 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i8 != 0) {
                e56Var3 = null;
            } else {
                e56Var3 = e56Var2;
            }
            final StytchTheme stytchTheme1111112 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            final StytchTypography stytchTypography1111112 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            Modifier modifierD1111112 = m8b.d(modifier3, 1.0f);
            ix0 ix0VarA1111112 = q2b.a(1.0f, tcf.b(stytchTheme1111112.getInputBorderColor()));
            gq8 gq8Var1111112 = n31.a;
            mze.a(ma5Var3, modifierD1111112, false, q1a.a(stytchTheme1111112.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1111112.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1111112.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1111112, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                    String str6;
                    a2aVar.getClass();
                    if ((i13 & 17) == 16) {
                        qc5 qc5Var3 = (qc5) composer2;
                        if (qc5Var3.G()) {
                            qc5Var3.Y();
                            return;
                        }
                    }
                    es0 es0Var = mm5.y1;
                    r08 r08Var = r08.b;
                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                    ir8 ir8Var5 = ir8Var3;
                    String str7 = str4;
                    e56 e56Var5 = e56Var3;
                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                    int iB = cjf.b(composer2);
                    qc5 qc5Var4 = (qc5) composer2;
                    gx8 gx8VarM = qc5Var4.m();
                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var4.i0();
                    if (qc5Var4.S) {
                        qc5Var4.l(f63Var);
                    } else {
                        qc5Var4.r0();
                    }
                    bjf.j(l43.f, composer2, z1aVarA);
                    bjf.j(l43.e, composer2, gx8VarM);
                    nr nrVar = l43.g;
                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                        hh3.v(iB, qc5Var4, iB, nrVar);
                    }
                    bjf.j(l43.d, composer2, modifierF2);
                    qc5Var4.e0(2004492569);
                    if (ir8Var5 != null) {
                        str6 = str7;
                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                    } else {
                        str6 = str7;
                    }
                    qc5Var4.q(false);
                    qc5Var4.e0(2004501243);
                    if (e56Var5 != null) {
                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                    }
                    qc5Var4.q(false);
                    qc5Var4.q(true);
                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1111112.getButtonLabel(), tcf.b(stytchTheme1111112.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return iic.a;
                }
            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
            qc5Var = qc5Var2;
            ir8Var4 = ir8Var3;
            str5 = str4;
            e56Var4 = e56Var3;
        } else {
            if (i11 != 0) {
                modifier3 = r08.b;
            } else {
                modifier3 = modifier2;
            }
            if (i12 != 0) {
                qc5Var2.e0(-1217284261);
                objS = qc5Var2.S();
                if (objS == s43.a) {
                    objS = new osa(19);
                    qc5Var2.o0(objS);
                }
                ma5Var3 = (ma5) objS;
                qc5Var2.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            if (i4 != 0) {
                ir8Var3 = null;
            } else {
                ir8Var3 = ir8Var2;
            }
            if (i6 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i8 != 0) {
                e56Var3 = null;
            } else {
                e56Var3 = e56Var2;
            }
            final StytchTheme stytchTheme1111113 = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            final StytchTypography stytchTypography1111113 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            Modifier modifierD1111113 = m8b.d(modifier3, 1.0f);
            ix0 ix0VarA1111113 = q2b.a(1.0f, tcf.b(stytchTheme1111113.getInputBorderColor()));
            gq8 gq8Var1111113 = n31.a;
            mze.a(ma5Var3, modifierD1111113, false, q1a.a(stytchTheme1111113.getButtonBorderRadius()), n31.a(tcf.b(stytchTheme1111113.getSocialButtonBackgroundColor()), 0L, tcf.b(stytchTheme1111113.getSocialButtonBackgroundColor()), 0L, qc5Var2, 10), null, ix0VarA1111113, null, xse.k(646837209, new Function3() { // from class: com.stytch.sdk.ui.shared.components.SocialLoginButtonKt.SocialLoginButton.2
                public final void invoke(a2a a2aVar, Composer composer2, int i13) {
                    String str6;
                    a2aVar.getClass();
                    if ((i13 & 17) == 16) {
                        qc5 qc5Var3 = (qc5) composer2;
                        if (qc5Var3.G()) {
                            qc5Var3.Y();
                            return;
                        }
                    }
                    es0 es0Var = mm5.y1;
                    r08 r08Var = r08.b;
                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                    ir8 ir8Var5 = ir8Var3;
                    String str7 = str4;
                    e56 e56Var5 = e56Var3;
                    z1a z1aVarA = y1a.a(kjd.a, es0Var, composer2, 48);
                    int iB = cjf.b(composer2);
                    qc5 qc5Var4 = (qc5) composer2;
                    gx8 gx8VarM = qc5Var4.m();
                    Modifier modifierF2 = gjf.f(composer2, modifierF);
                    m43.r.getClass();
                    f63 f63Var = l43.b;
                    qc5Var4.i0();
                    if (qc5Var4.S) {
                        qc5Var4.l(f63Var);
                    } else {
                        qc5Var4.r0();
                    }
                    bjf.j(l43.f, composer2, z1aVarA);
                    bjf.j(l43.e, composer2, gx8VarM);
                    nr nrVar = l43.g;
                    if (qc5Var4.S || !rg6.d(qc5Var4.S(), Integer.valueOf(iB))) {
                        hh3.v(iB, qc5Var4, iB, nrVar);
                    }
                    bjf.j(l43.d, composer2, modifierF2);
                    qc5Var4.e0(2004492569);
                    if (ir8Var5 != null) {
                        str6 = str7;
                        xse.a(ir8Var5, str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), null, null, 0.0f, null, composer2, 384, 120);
                    } else {
                        str6 = str7;
                    }
                    qc5Var4.q(false);
                    qc5Var4.e0(2004501243);
                    if (e56Var5 != null) {
                        xse.a(tjf.m(e56Var5, composer2), str6, xbf.l(m8b.p(r08Var, 24.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), mm5.e, re3.b, 1.0f, null, composer2, 392, 0);
                    }
                    qc5Var4.q(false);
                    qc5Var4.q(true);
                    c5c.b(str2, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, i6c.a(stytchTypography1111113.getButtonLabel(), tcf.b(stytchTheme1111113.getSocialButtonTextColor()), 0L, null, null, null, 0L, 0, paf.e(45), null, null, 16646142), composer2, 0, 3120, 55294);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return iic.a;
                }
            }, qc5Var2), qc5Var2, ((i3 >> 3) & 14) | 805306368, 420);
            qc5Var = qc5Var2;
            ir8Var4 = ir8Var3;
            str5 = str4;
            e56Var4 = e56Var3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new r70(modifier3, ma5Var3, ir8Var4, str5, e56Var4, str2, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic SocialLoginButton$lambda$2(Modifier modifier, ma5 ma5Var, ir8 ir8Var, String str, e56 e56Var, String str2, int i, int i2, Composer composer, int i3) {
        SocialLoginButton(modifier, ma5Var, ir8Var, str, e56Var, str2, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
