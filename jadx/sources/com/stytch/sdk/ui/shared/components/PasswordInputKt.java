package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.common.network.models.LUDSRequirements;
import com.stytch.sdk.common.network.models.StrengthPolicy;
import com.stytch.sdk.ui.shared.data.PasswordState;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.cu8;
import defpackage.dt6;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.ih1;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.mm5;
import defpackage.nr;
import defpackage.os6;
import defpackage.ph;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.xbf;
import defpackage.xse;
import defpackage.y68;
import defpackage.yuc;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordInputKt {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StrengthPolicy.values().length];
            try {
                iArr[StrengthPolicy.ZXCVBN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StrengthPolicy.LUDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020d  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00da  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:71:0x0108  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0129  */
    /* JADX WARN: Code duplicated, block: B:79:0x0156  */
    /* JADX WARN: Code duplicated, block: B:80:0x0159  */
    /* JADX WARN: Code duplicated, block: B:83:0x019d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:89:0x01be  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f1  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0096, please report this as an issue */
    public static final void PasswordInput(PasswordState passwordState, Function1 function1, os6 os6Var, String str, Composer composer, int i, int i2) {
        PasswordState passwordState2;
        int i3;
        Function1 function2;
        os6 os6Var2;
        int i4;
        String str2;
        int i5;
        os6 os6Var3;
        String str3;
        Object objS;
        y68 y68Var;
        String strI;
        String str4;
        int iB;
        f63 f63Var;
        nr nrVar;
        yuc cu8Var;
        os6 os6Var4;
        String str5;
        int i6;
        LUDSRequirements ludsRequirements;
        sm9 sm9VarU;
        passwordState.getClass();
        function1.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(401290281);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
            passwordState2 = passwordState;
        } else if ((i & 6) == 0) {
            passwordState2 = passwordState;
            i3 = (qc5Var.i(passwordState2) ? 4 : 2) | i;
        } else {
            passwordState2 = passwordState;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            function2 = function1;
        } else {
            function2 = function1;
            if ((i & 48) == 0) {
                i3 |= qc5Var.i(function2) ? 32 : 16;
            }
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                os6Var2 = os6Var;
                i3 |= qc5Var.g(os6Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    str2 = str;
                    if (qc5Var.g(str2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) == 1170 || !qc5Var.G()) {
                    if (i7 != 0) {
                        os6Var3 = null;
                    } else {
                        os6Var3 = os6Var2;
                    }
                    if (i4 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    qc5Var.e0(510083292);
                    objS = qc5Var.S();
                    if (objS == s43.a) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    Integer errorMessageId = passwordState2.getErrorMessageId();
                    qc5Var.e0(510086324);
                    strI = errorMessageId != null ? j5f.i(qc5Var, errorMessageId.intValue()) : null;
                    qc5Var.q(false);
                    if (strI == null) {
                        strI = passwordState2.getErrorMessage();
                    }
                    str4 = strI;
                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                    iB = cjf.b(qc5Var);
                    gx8 gx8VarM = qc5Var.m();
                    r08 r08Var = r08.b;
                    Modifier modifierF = gjf.f(qc5Var, r08Var);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(l43.f, qc5Var, iw2VarA);
                    bjf.j(l43.e, qc5Var, gx8VarM);
                    nrVar = l43.g;
                    if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                        hh3.v(iB, qc5Var, iB, nrVar);
                    }
                    bjf.j(l43.d, qc5Var, modifierF);
                    Modifier modifierL = xbf.l(m8b.d(r08Var, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                    String password = passwordState2.getPassword();
                    dt6 dt6Var = dt6.f;
                    dt6 dt6VarA = dt6.a(7);
                    if (PasswordInput$lambda$1(y68Var)) {
                        cu8Var = j48.A1;
                    } else {
                        cu8Var = new cu8();
                    }
                    StytchInputKt.m115StytchInputsg9s6nI(modifierL, false, password, function2, false, cu8Var, null, dt6VarA, os6Var3, xse.k(-1061002572, new PasswordInputKt$PasswordInput$1$1(y68Var), qc5Var), null, 0, str3, qc5Var, ((i3 << 6) & 7168) | 805306374 | ((i3 << 18) & 234881024), (i3 >> 3) & 896, 3154);
                    qc5Var = qc5Var;
                    qc5Var.e0(-1564894651);
                    if (passwordState2.getFeedback() != null) {
                        i6 = WhenMappings.$EnumSwitchMapping$0[passwordState2.getStrengthPolicy().ordinal()];
                        if (i6 == 1) {
                            qc5Var.e0(-1266980959);
                            PasswordStrengthIndicatorKt.PasswordStrengthIndicator(passwordState2.getFeedback(), passwordState2.getScore(), qc5Var, 0);
                            qc5Var.q(false);
                        } else {
                            if (i6 != 2) {
                                throw ih1.n(qc5Var, -1564893111, false);
                            }
                            qc5Var.e0(-1266740058);
                            ludsRequirements = passwordState2.getFeedback().getLudsRequirements();
                            if (ludsRequirements != null) {
                                LUDSIndicatorKt.LUDSIndicator(ludsRequirements, passwordState2.getBreachedPassword(), qc5Var, 0);
                            }
                            qc5Var.q(false);
                        }
                    }
                    qc5Var.q(false);
                    qc5Var.e0(-1564872370);
                    if (str4 != null) {
                        FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str4, 0, null, qc5Var, 48, 25);
                    }
                    qc5Var.q(false);
                    qc5Var.q(true);
                    os6Var4 = os6Var3;
                    str5 = str3;
                } else {
                    qc5Var.Y();
                    os6Var4 = os6Var2;
                    str5 = str2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new ph(passwordState, function1, os6Var4, str5, i, i2, 3);
                }
            }
            i3 |= 3072;
            str2 = str;
            if ((i3 & 1171) == 1170) {
                if (i7 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                if (i4 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                qc5Var.e0(510083292);
                objS = qc5Var.S();
                if (objS == s43.a) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                Integer errorMessageId2 = passwordState2.getErrorMessageId();
                qc5Var.e0(510086324);
                if (errorMessageId2 != null) {
                }
                qc5Var.q(false);
                if (strI == null) {
                    strI = passwordState2.getErrorMessage();
                }
                str4 = strI;
                iw2 iw2VarA2 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM2 = qc5Var.m();
                r08 r08Var2 = r08.b;
                Modifier modifierF2 = gjf.f(qc5Var, r08Var2);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, iw2VarA2);
                bjf.j(l43.e, qc5Var, gx8VarM2);
                nrVar = l43.g;
                if (qc5Var.S) {
                    hh3.v(iB, qc5Var, iB, nrVar);
                } else {
                    hh3.v(iB, qc5Var, iB, nrVar);
                }
                bjf.j(l43.d, qc5Var, modifierF2);
                Modifier modifierL2 = xbf.l(m8b.d(r08Var2, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                String password2 = passwordState2.getPassword();
                dt6 dt6Var2 = dt6.f;
                dt6 dt6VarA2 = dt6.a(7);
                if (PasswordInput$lambda$1(y68Var)) {
                    cu8Var = j48.A1;
                } else {
                    cu8Var = new cu8();
                }
                StytchInputKt.m115StytchInputsg9s6nI(modifierL2, false, password2, function2, false, cu8Var, null, dt6VarA2, os6Var3, xse.k(-1061002572, new PasswordInputKt$PasswordInput$1$1(y68Var), qc5Var), null, 0, str3, qc5Var, ((i3 << 6) & 7168) | 805306374 | ((i3 << 18) & 234881024), (i3 >> 3) & 896, 3154);
                qc5Var = qc5Var;
                qc5Var.e0(-1564894651);
                if (passwordState2.getFeedback() != null) {
                    i6 = WhenMappings.$EnumSwitchMapping$0[passwordState2.getStrengthPolicy().ordinal()];
                    if (i6 == 1) {
                        qc5Var.e0(-1266980959);
                        PasswordStrengthIndicatorKt.PasswordStrengthIndicator(passwordState2.getFeedback(), passwordState2.getScore(), qc5Var, 0);
                        qc5Var.q(false);
                    } else {
                        if (i6 != 2) {
                            throw ih1.n(qc5Var, -1564893111, false);
                        }
                        qc5Var.e0(-1266740058);
                        ludsRequirements = passwordState2.getFeedback().getLudsRequirements();
                        if (ludsRequirements != null) {
                            LUDSIndicatorKt.LUDSIndicator(ludsRequirements, passwordState2.getBreachedPassword(), qc5Var, 0);
                        }
                        qc5Var.q(false);
                    }
                }
                qc5Var.q(false);
                qc5Var.e0(-1564872370);
                if (str4 != null) {
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str4, 0, null, qc5Var, 48, 25);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str5 = str3;
            } else {
                if (i7 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                if (i4 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                qc5Var.e0(510083292);
                objS = qc5Var.S();
                if (objS == s43.a) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                Integer errorMessageId3 = passwordState2.getErrorMessageId();
                qc5Var.e0(510086324);
                if (errorMessageId3 != null) {
                }
                qc5Var.q(false);
                if (strI == null) {
                    strI = passwordState2.getErrorMessage();
                }
                str4 = strI;
                iw2 iw2VarA3 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM3 = qc5Var.m();
                r08 r08Var3 = r08.b;
                Modifier modifierF3 = gjf.f(qc5Var, r08Var3);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, iw2VarA3);
                bjf.j(l43.e, qc5Var, gx8VarM3);
                nrVar = l43.g;
                if (qc5Var.S) {
                    hh3.v(iB, qc5Var, iB, nrVar);
                } else {
                    hh3.v(iB, qc5Var, iB, nrVar);
                }
                bjf.j(l43.d, qc5Var, modifierF3);
                Modifier modifierL3 = xbf.l(m8b.d(r08Var3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                String password3 = passwordState2.getPassword();
                dt6 dt6Var3 = dt6.f;
                dt6 dt6VarA3 = dt6.a(7);
                if (PasswordInput$lambda$1(y68Var)) {
                    cu8Var = j48.A1;
                } else {
                    cu8Var = new cu8();
                }
                StytchInputKt.m115StytchInputsg9s6nI(modifierL3, false, password3, function2, false, cu8Var, null, dt6VarA3, os6Var3, xse.k(-1061002572, new PasswordInputKt$PasswordInput$1$1(y68Var), qc5Var), null, 0, str3, qc5Var, ((i3 << 6) & 7168) | 805306374 | ((i3 << 18) & 234881024), (i3 >> 3) & 896, 3154);
                qc5Var = qc5Var;
                qc5Var.e0(-1564894651);
                if (passwordState2.getFeedback() != null) {
                    i6 = WhenMappings.$EnumSwitchMapping$0[passwordState2.getStrengthPolicy().ordinal()];
                    if (i6 == 1) {
                        qc5Var.e0(-1266980959);
                        PasswordStrengthIndicatorKt.PasswordStrengthIndicator(passwordState2.getFeedback(), passwordState2.getScore(), qc5Var, 0);
                        qc5Var.q(false);
                    } else {
                        if (i6 != 2) {
                            throw ih1.n(qc5Var, -1564893111, false);
                        }
                        qc5Var.e0(-1266740058);
                        ludsRequirements = passwordState2.getFeedback().getLudsRequirements();
                        if (ludsRequirements != null) {
                            LUDSIndicatorKt.LUDSIndicator(ludsRequirements, passwordState2.getBreachedPassword(), qc5Var, 0);
                        }
                        qc5Var.q(false);
                    }
                }
                qc5Var.q(false);
                qc5Var.e0(-1564872370);
                if (str4 != null) {
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str4, 0, null, qc5Var, 48, 25);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str5 = str3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new ph(passwordState, function1, os6Var4, str5, i, i2, 3);
            }
        }
        i3 |= 384;
        os6Var2 = os6Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                if (qc5Var.g(str2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) == 1170) {
                if (i7 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                if (i4 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                qc5Var.e0(510083292);
                objS = qc5Var.S();
                if (objS == s43.a) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                Integer errorMessageId4 = passwordState2.getErrorMessageId();
                qc5Var.e0(510086324);
                if (errorMessageId4 != null) {
                }
                qc5Var.q(false);
                if (strI == null) {
                    strI = passwordState2.getErrorMessage();
                }
                str4 = strI;
                iw2 iw2VarA4 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM4 = qc5Var.m();
                r08 r08Var4 = r08.b;
                Modifier modifierF4 = gjf.f(qc5Var, r08Var4);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, iw2VarA4);
                bjf.j(l43.e, qc5Var, gx8VarM4);
                nrVar = l43.g;
                if (qc5Var.S) {
                    hh3.v(iB, qc5Var, iB, nrVar);
                } else {
                    hh3.v(iB, qc5Var, iB, nrVar);
                }
                bjf.j(l43.d, qc5Var, modifierF4);
                Modifier modifierL4 = xbf.l(m8b.d(r08Var4, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                String password4 = passwordState2.getPassword();
                dt6 dt6Var4 = dt6.f;
                dt6 dt6VarA4 = dt6.a(7);
                if (PasswordInput$lambda$1(y68Var)) {
                    cu8Var = j48.A1;
                } else {
                    cu8Var = new cu8();
                }
                StytchInputKt.m115StytchInputsg9s6nI(modifierL4, false, password4, function2, false, cu8Var, null, dt6VarA4, os6Var3, xse.k(-1061002572, new PasswordInputKt$PasswordInput$1$1(y68Var), qc5Var), null, 0, str3, qc5Var, ((i3 << 6) & 7168) | 805306374 | ((i3 << 18) & 234881024), (i3 >> 3) & 896, 3154);
                qc5Var = qc5Var;
                qc5Var.e0(-1564894651);
                if (passwordState2.getFeedback() != null) {
                    i6 = WhenMappings.$EnumSwitchMapping$0[passwordState2.getStrengthPolicy().ordinal()];
                    if (i6 == 1) {
                        qc5Var.e0(-1266980959);
                        PasswordStrengthIndicatorKt.PasswordStrengthIndicator(passwordState2.getFeedback(), passwordState2.getScore(), qc5Var, 0);
                        qc5Var.q(false);
                    } else {
                        if (i6 != 2) {
                            throw ih1.n(qc5Var, -1564893111, false);
                        }
                        qc5Var.e0(-1266740058);
                        ludsRequirements = passwordState2.getFeedback().getLudsRequirements();
                        if (ludsRequirements != null) {
                            LUDSIndicatorKt.LUDSIndicator(ludsRequirements, passwordState2.getBreachedPassword(), qc5Var, 0);
                        }
                        qc5Var.q(false);
                    }
                }
                qc5Var.q(false);
                qc5Var.e0(-1564872370);
                if (str4 != null) {
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str4, 0, null, qc5Var, 48, 25);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str5 = str3;
            } else {
                if (i7 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                if (i4 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                qc5Var.e0(510083292);
                objS = qc5Var.S();
                if (objS == s43.a) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                Integer errorMessageId5 = passwordState2.getErrorMessageId();
                qc5Var.e0(510086324);
                if (errorMessageId5 != null) {
                }
                qc5Var.q(false);
                if (strI == null) {
                    strI = passwordState2.getErrorMessage();
                }
                str4 = strI;
                iw2 iw2VarA5 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM5 = qc5Var.m();
                r08 r08Var5 = r08.b;
                Modifier modifierF5 = gjf.f(qc5Var, r08Var5);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, iw2VarA5);
                bjf.j(l43.e, qc5Var, gx8VarM5);
                nrVar = l43.g;
                if (qc5Var.S) {
                    hh3.v(iB, qc5Var, iB, nrVar);
                } else {
                    hh3.v(iB, qc5Var, iB, nrVar);
                }
                bjf.j(l43.d, qc5Var, modifierF5);
                Modifier modifierL5 = xbf.l(m8b.d(r08Var5, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                String password5 = passwordState2.getPassword();
                dt6 dt6Var5 = dt6.f;
                dt6 dt6VarA5 = dt6.a(7);
                if (PasswordInput$lambda$1(y68Var)) {
                    cu8Var = j48.A1;
                } else {
                    cu8Var = new cu8();
                }
                StytchInputKt.m115StytchInputsg9s6nI(modifierL5, false, password5, function2, false, cu8Var, null, dt6VarA5, os6Var3, xse.k(-1061002572, new PasswordInputKt$PasswordInput$1$1(y68Var), qc5Var), null, 0, str3, qc5Var, ((i3 << 6) & 7168) | 805306374 | ((i3 << 18) & 234881024), (i3 >> 3) & 896, 3154);
                qc5Var = qc5Var;
                qc5Var.e0(-1564894651);
                if (passwordState2.getFeedback() != null) {
                    i6 = WhenMappings.$EnumSwitchMapping$0[passwordState2.getStrengthPolicy().ordinal()];
                    if (i6 == 1) {
                        qc5Var.e0(-1266980959);
                        PasswordStrengthIndicatorKt.PasswordStrengthIndicator(passwordState2.getFeedback(), passwordState2.getScore(), qc5Var, 0);
                        qc5Var.q(false);
                    } else {
                        if (i6 != 2) {
                            throw ih1.n(qc5Var, -1564893111, false);
                        }
                        qc5Var.e0(-1266740058);
                        ludsRequirements = passwordState2.getFeedback().getLudsRequirements();
                        if (ludsRequirements != null) {
                            LUDSIndicatorKt.LUDSIndicator(ludsRequirements, passwordState2.getBreachedPassword(), qc5Var, 0);
                        }
                        qc5Var.q(false);
                    }
                }
                qc5Var.q(false);
                qc5Var.e0(-1564872370);
                if (str4 != null) {
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str4, 0, null, qc5Var, 48, 25);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str5 = str3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new ph(passwordState, function1, os6Var4, str5, i, i2, 3);
            }
        }
        i3 |= 3072;
        str2 = str;
        if ((i3 & 1171) == 1170) {
            if (i7 != 0) {
                os6Var3 = null;
            } else {
                os6Var3 = os6Var2;
            }
            if (i4 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            qc5Var.e0(510083292);
            objS = qc5Var.S();
            if (objS == s43.a) {
                objS = j.f(Boolean.FALSE);
                qc5Var.o0(objS);
            }
            y68Var = (y68) objS;
            qc5Var.q(false);
            Integer errorMessageId6 = passwordState2.getErrorMessageId();
            qc5Var.e0(510086324);
            if (errorMessageId6 != null) {
            }
            qc5Var.q(false);
            if (strI == null) {
                strI = passwordState2.getErrorMessage();
            }
            str4 = strI;
            iw2 iw2VarA6 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            iB = cjf.b(qc5Var);
            gx8 gx8VarM6 = qc5Var.m();
            r08 r08Var6 = r08.b;
            Modifier modifierF6 = gjf.f(qc5Var, r08Var6);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, iw2VarA6);
            bjf.j(l43.e, qc5Var, gx8VarM6);
            nrVar = l43.g;
            if (qc5Var.S) {
                hh3.v(iB, qc5Var, iB, nrVar);
            } else {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF6);
            Modifier modifierL6 = xbf.l(m8b.d(r08Var6, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            String password6 = passwordState2.getPassword();
            dt6 dt6Var6 = dt6.f;
            dt6 dt6VarA6 = dt6.a(7);
            if (PasswordInput$lambda$1(y68Var)) {
                cu8Var = j48.A1;
            } else {
                cu8Var = new cu8();
            }
            StytchInputKt.m115StytchInputsg9s6nI(modifierL6, false, password6, function2, false, cu8Var, null, dt6VarA6, os6Var3, xse.k(-1061002572, new PasswordInputKt$PasswordInput$1$1(y68Var), qc5Var), null, 0, str3, qc5Var, ((i3 << 6) & 7168) | 805306374 | ((i3 << 18) & 234881024), (i3 >> 3) & 896, 3154);
            qc5Var = qc5Var;
            qc5Var.e0(-1564894651);
            if (passwordState2.getFeedback() != null) {
                i6 = WhenMappings.$EnumSwitchMapping$0[passwordState2.getStrengthPolicy().ordinal()];
                if (i6 == 1) {
                    qc5Var.e0(-1266980959);
                    PasswordStrengthIndicatorKt.PasswordStrengthIndicator(passwordState2.getFeedback(), passwordState2.getScore(), qc5Var, 0);
                    qc5Var.q(false);
                } else {
                    if (i6 != 2) {
                        throw ih1.n(qc5Var, -1564893111, false);
                    }
                    qc5Var.e0(-1266740058);
                    ludsRequirements = passwordState2.getFeedback().getLudsRequirements();
                    if (ludsRequirements != null) {
                        LUDSIndicatorKt.LUDSIndicator(ludsRequirements, passwordState2.getBreachedPassword(), qc5Var, 0);
                    }
                    qc5Var.q(false);
                }
            }
            qc5Var.q(false);
            qc5Var.e0(-1564872370);
            if (str4 != null) {
                FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str4, 0, null, qc5Var, 48, 25);
            }
            qc5Var.q(false);
            qc5Var.q(true);
            os6Var4 = os6Var3;
            str5 = str3;
        } else {
            if (i7 != 0) {
                os6Var3 = null;
            } else {
                os6Var3 = os6Var2;
            }
            if (i4 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            qc5Var.e0(510083292);
            objS = qc5Var.S();
            if (objS == s43.a) {
                objS = j.f(Boolean.FALSE);
                qc5Var.o0(objS);
            }
            y68Var = (y68) objS;
            qc5Var.q(false);
            Integer errorMessageId7 = passwordState2.getErrorMessageId();
            qc5Var.e0(510086324);
            if (errorMessageId7 != null) {
            }
            qc5Var.q(false);
            if (strI == null) {
                strI = passwordState2.getErrorMessage();
            }
            str4 = strI;
            iw2 iw2VarA7 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            iB = cjf.b(qc5Var);
            gx8 gx8VarM7 = qc5Var.m();
            r08 r08Var7 = r08.b;
            Modifier modifierF7 = gjf.f(qc5Var, r08Var7);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, iw2VarA7);
            bjf.j(l43.e, qc5Var, gx8VarM7);
            nrVar = l43.g;
            if (qc5Var.S) {
                hh3.v(iB, qc5Var, iB, nrVar);
            } else {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF7);
            Modifier modifierL7 = xbf.l(m8b.d(r08Var7, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            String password7 = passwordState2.getPassword();
            dt6 dt6Var7 = dt6.f;
            dt6 dt6VarA7 = dt6.a(7);
            if (PasswordInput$lambda$1(y68Var)) {
                cu8Var = j48.A1;
            } else {
                cu8Var = new cu8();
            }
            StytchInputKt.m115StytchInputsg9s6nI(modifierL7, false, password7, function2, false, cu8Var, null, dt6VarA7, os6Var3, xse.k(-1061002572, new PasswordInputKt$PasswordInput$1$1(y68Var), qc5Var), null, 0, str3, qc5Var, ((i3 << 6) & 7168) | 805306374 | ((i3 << 18) & 234881024), (i3 >> 3) & 896, 3154);
            qc5Var = qc5Var;
            qc5Var.e0(-1564894651);
            if (passwordState2.getFeedback() != null) {
                i6 = WhenMappings.$EnumSwitchMapping$0[passwordState2.getStrengthPolicy().ordinal()];
                if (i6 == 1) {
                    qc5Var.e0(-1266980959);
                    PasswordStrengthIndicatorKt.PasswordStrengthIndicator(passwordState2.getFeedback(), passwordState2.getScore(), qc5Var, 0);
                    qc5Var.q(false);
                } else {
                    if (i6 != 2) {
                        throw ih1.n(qc5Var, -1564893111, false);
                    }
                    qc5Var.e0(-1266740058);
                    ludsRequirements = passwordState2.getFeedback().getLudsRequirements();
                    if (ludsRequirements != null) {
                        LUDSIndicatorKt.LUDSIndicator(ludsRequirements, passwordState2.getBreachedPassword(), qc5Var, 0);
                    }
                    qc5Var.q(false);
                }
            }
            qc5Var.q(false);
            qc5Var.e0(-1564872370);
            if (str4 != null) {
                FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, str4, 0, null, qc5Var, 48, 25);
            }
            qc5Var.q(false);
            qc5Var.q(true);
            os6Var4 = os6Var3;
            str5 = str3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ph(passwordState, function1, os6Var4, str5, i, i2, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PasswordInput$lambda$1(y68 y68Var) {
        return ((Boolean) y68Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PasswordInput$lambda$2(y68 y68Var, boolean z) {
        y68Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PasswordInput$lambda$7(PasswordState passwordState, Function1 function1, os6 os6Var, String str, int i, int i2, Composer composer, int i3) {
        PasswordInput(passwordState, function1, os6Var, str, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
