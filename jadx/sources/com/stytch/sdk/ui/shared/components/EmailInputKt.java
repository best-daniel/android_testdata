package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.data.EmailState;
import defpackage.ad2;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.cua;
import defpackage.dt6;
import defpackage.eua;
import defpackage.f63;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.mm5;
import defpackage.n11;
import defpackage.nr;
import defpackage.os6;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.sta;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailInputKt {
    /* JADX WARN: Code duplicated, block: B:100:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01df  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:110:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:115:0x021d  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x011d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:90:0x013e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x015a  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:99:0x01be A[ADDED_TO_REGION] */
    public static final void EmailInput(Modifier modifier, EmailState emailState, String str, os6 os6Var, Function1 function1, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        int i4;
        os6 os6Var2;
        int i5;
        Function1 function2;
        int i6;
        r08 r08Var;
        String str3;
        os6 os6Var3;
        boolean z;
        String strI;
        String strI2;
        int iB;
        f63 f63Var;
        nr nrVar;
        boolean zG;
        Object objS;
        os6 os6Var4;
        String str4;
        boolean zG2;
        Object objS2;
        Integer errorMessageId;
        String strI3;
        sm9 sm9VarU;
        emailState.getClass();
        function1.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-765369465);
        int i7 = i2 & 1;
        if (i7 != 0) {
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
            i3 |= (i & 64) == 0 ? qc5Var.g(emailState) : qc5Var.i(emailState) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= qc5Var.g(str2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    os6Var2 = os6Var;
                    if (qc5Var.g(os6Var2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                    function2 = function1;
                } else {
                    function2 = function1;
                    if ((i & 24576) == 0) {
                        if (qc5Var.i(function2)) {
                            i6 = 16384;
                        } else {
                            i6 = 8192;
                        }
                        i3 |= i6;
                    }
                }
                if ((i3 & 9363) == 9362 || !qc5Var.G()) {
                    r08Var = r08.b;
                    if (i7 != 0) {
                        modifier2 = r08Var;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i4 != 0) {
                        os6Var3 = null;
                    } else {
                        os6Var3 = os6Var2;
                    }
                    String emailAddress = emailState.getEmailAddress();
                    if (emailState.getErrorMessage() == null || emailState.getErrorMessageId() != null || rg6.d(emailState.getValidEmail(), Boolean.FALSE)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    strI = j5f.i(qc5Var, R.string.stytch_semantics_email_input);
                    strI2 = j5f.i(qc5Var, R.string.stytch_semantics_email_error);
                    iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                    iB = cjf.b(qc5Var);
                    gx8 gx8VarM = qc5Var.m();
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
                    qc5Var.e0(741592009);
                    zG = qc5Var.g(strI);
                    objS = qc5Var.S();
                    j48 j48Var = s43.a;
                    if (zG || objS == j48Var) {
                        objS = new ad2(strI, 23);
                        qc5Var.o0(objS);
                    }
                    qc5Var.q(false);
                    Modifier modifierB = sta.b(modifier2, false, (Function1) objS);
                    String strI4 = j5f.i(qc5Var, R.string.stytch_placeholder_email_address);
                    dt6 dt6Var = dt6.f;
                    StytchInputKt.m115StytchInputsg9s6nI(modifierB, emailState.getReadOnly(), emailAddress, function2, z, null, strI4, dt6.a(6), os6Var3, null, null, 0, str3, qc5Var, ((i3 >> 3) & 7168) | ((i3 << 15) & 234881024), i3 & 896, 3616);
                    qc5Var = qc5Var;
                    qc5Var.e0(741610965);
                    if (z) {
                        qc5Var.e0(741613481);
                        zG2 = qc5Var.g(strI2);
                        objS2 = qc5Var.S();
                        if (zG2 || objS2 == j48Var) {
                            objS2 = new ad2(strI2, 24);
                            qc5Var.o0(objS2);
                        }
                        qc5Var.q(false);
                        Modifier modifierB2 = sta.b(r08Var, false, (Function1) objS2);
                        errorMessageId = emailState.getErrorMessageId();
                        qc5Var.e0(741617020);
                        if (errorMessageId == null) {
                            strI3 = null;
                        } else {
                            strI3 = j5f.i(qc5Var, errorMessageId.intValue());
                        }
                        qc5Var.q(false);
                        if (strI3 == null) {
                            strI3 = emailState.getErrorMessage();
                        }
                        qc5Var.e0(741616302);
                        if (strI3 == null) {
                            strI3 = j5f.i(qc5Var, R.string.stytch_error_invalid_email_address);
                        }
                        qc5Var.q(false);
                        FormFieldStatusKt.m112FormFieldStatusUvT535Q(modifierB2, true, strI3, 0, null, qc5Var, 48, 24);
                    }
                    qc5Var.q(false);
                    qc5Var.q(true);
                    os6Var4 = os6Var3;
                    str4 = str3;
                } else {
                    qc5Var.Y();
                    str4 = str2;
                    os6Var4 = os6Var2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new n11(modifier2, emailState, str4, os6Var4, function1, i, i2, 1);
                }
            }
            i3 |= 3072;
            os6Var2 = os6Var;
            if ((i2 & 16) != 0) {
                i3 |= 24576;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i & 24576) == 0) {
                    if (qc5Var.i(function2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
            }
            if ((i3 & 9363) == 9362) {
                r08Var = r08.b;
                if (i7 != 0) {
                    modifier2 = r08Var;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                String emailAddress2 = emailState.getEmailAddress();
                if (emailState.getErrorMessage() == null) {
                    z = true;
                } else {
                    z = true;
                }
                strI = j5f.i(qc5Var, R.string.stytch_semantics_email_input);
                strI2 = j5f.i(qc5Var, R.string.stytch_semantics_email_error);
                iw2 iw2VarA2 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, r08Var);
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
                qc5Var.e0(741592009);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                j48 j48Var2 = s43.a;
                if (zG) {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                } else {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                Modifier modifierB3 = sta.b(modifier2, false, (Function1) objS);
                String strI5 = j5f.i(qc5Var, R.string.stytch_placeholder_email_address);
                dt6 dt6Var2 = dt6.f;
                StytchInputKt.m115StytchInputsg9s6nI(modifierB3, emailState.getReadOnly(), emailAddress2, function2, z, null, strI5, dt6.a(6), os6Var3, null, null, 0, str3, qc5Var, ((i3 >> 3) & 7168) | ((i3 << 15) & 234881024), i3 & 896, 3616);
                qc5Var = qc5Var;
                qc5Var.e0(741610965);
                if (z) {
                    qc5Var.e0(741613481);
                    zG2 = qc5Var.g(strI2);
                    objS2 = qc5Var.S();
                    if (zG2) {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    } else {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    Modifier modifierB4 = sta.b(r08Var, false, (Function1) objS2);
                    errorMessageId = emailState.getErrorMessageId();
                    qc5Var.e0(741617020);
                    if (errorMessageId == null) {
                        strI3 = null;
                    } else {
                        strI3 = j5f.i(qc5Var, errorMessageId.intValue());
                    }
                    qc5Var.q(false);
                    if (strI3 == null) {
                        strI3 = emailState.getErrorMessage();
                    }
                    qc5Var.e0(741616302);
                    if (strI3 == null) {
                        strI3 = j5f.i(qc5Var, R.string.stytch_error_invalid_email_address);
                    }
                    qc5Var.q(false);
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(modifierB4, true, strI3, 0, null, qc5Var, 48, 24);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str4 = str3;
            } else {
                r08Var = r08.b;
                if (i7 != 0) {
                    modifier2 = r08Var;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                String emailAddress3 = emailState.getEmailAddress();
                if (emailState.getErrorMessage() == null) {
                    z = true;
                } else {
                    z = true;
                }
                strI = j5f.i(qc5Var, R.string.stytch_semantics_email_input);
                strI2 = j5f.i(qc5Var, R.string.stytch_semantics_email_error);
                iw2 iw2VarA3 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM3 = qc5Var.m();
                Modifier modifierF3 = gjf.f(qc5Var, r08Var);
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
                qc5Var.e0(741592009);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                j48 j48Var3 = s43.a;
                if (zG) {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                } else {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                Modifier modifierB5 = sta.b(modifier2, false, (Function1) objS);
                String strI6 = j5f.i(qc5Var, R.string.stytch_placeholder_email_address);
                dt6 dt6Var3 = dt6.f;
                StytchInputKt.m115StytchInputsg9s6nI(modifierB5, emailState.getReadOnly(), emailAddress3, function2, z, null, strI6, dt6.a(6), os6Var3, null, null, 0, str3, qc5Var, ((i3 >> 3) & 7168) | ((i3 << 15) & 234881024), i3 & 896, 3616);
                qc5Var = qc5Var;
                qc5Var.e0(741610965);
                if (z) {
                    qc5Var.e0(741613481);
                    zG2 = qc5Var.g(strI2);
                    objS2 = qc5Var.S();
                    if (zG2) {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    } else {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    Modifier modifierB6 = sta.b(r08Var, false, (Function1) objS2);
                    errorMessageId = emailState.getErrorMessageId();
                    qc5Var.e0(741617020);
                    if (errorMessageId == null) {
                        strI3 = null;
                    } else {
                        strI3 = j5f.i(qc5Var, errorMessageId.intValue());
                    }
                    qc5Var.q(false);
                    if (strI3 == null) {
                        strI3 = emailState.getErrorMessage();
                    }
                    qc5Var.e0(741616302);
                    if (strI3 == null) {
                        strI3 = j5f.i(qc5Var, R.string.stytch_error_invalid_email_address);
                    }
                    qc5Var.q(false);
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(modifierB6, true, strI3, 0, null, qc5Var, 48, 24);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str4 = str3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new n11(modifier2, emailState, str4, os6Var4, function1, i, i2, 1);
            }
        }
        i3 |= 384;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                os6Var2 = os6Var;
                if (qc5Var.g(os6Var2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i2 & 16) != 0) {
                i3 |= 24576;
                function2 = function1;
            } else {
                function2 = function1;
                if ((i & 24576) == 0) {
                    if (qc5Var.i(function2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
            }
            if ((i3 & 9363) == 9362) {
                r08Var = r08.b;
                if (i7 != 0) {
                    modifier2 = r08Var;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                String emailAddress4 = emailState.getEmailAddress();
                if (emailState.getErrorMessage() == null) {
                    z = true;
                } else {
                    z = true;
                }
                strI = j5f.i(qc5Var, R.string.stytch_semantics_email_input);
                strI2 = j5f.i(qc5Var, R.string.stytch_semantics_email_error);
                iw2 iw2VarA4 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM4 = qc5Var.m();
                Modifier modifierF4 = gjf.f(qc5Var, r08Var);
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
                qc5Var.e0(741592009);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                j48 j48Var4 = s43.a;
                if (zG) {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                } else {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                Modifier modifierB7 = sta.b(modifier2, false, (Function1) objS);
                String strI7 = j5f.i(qc5Var, R.string.stytch_placeholder_email_address);
                dt6 dt6Var4 = dt6.f;
                StytchInputKt.m115StytchInputsg9s6nI(modifierB7, emailState.getReadOnly(), emailAddress4, function2, z, null, strI7, dt6.a(6), os6Var3, null, null, 0, str3, qc5Var, ((i3 >> 3) & 7168) | ((i3 << 15) & 234881024), i3 & 896, 3616);
                qc5Var = qc5Var;
                qc5Var.e0(741610965);
                if (z) {
                    qc5Var.e0(741613481);
                    zG2 = qc5Var.g(strI2);
                    objS2 = qc5Var.S();
                    if (zG2) {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    } else {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    Modifier modifierB8 = sta.b(r08Var, false, (Function1) objS2);
                    errorMessageId = emailState.getErrorMessageId();
                    qc5Var.e0(741617020);
                    if (errorMessageId == null) {
                        strI3 = null;
                    } else {
                        strI3 = j5f.i(qc5Var, errorMessageId.intValue());
                    }
                    qc5Var.q(false);
                    if (strI3 == null) {
                        strI3 = emailState.getErrorMessage();
                    }
                    qc5Var.e0(741616302);
                    if (strI3 == null) {
                        strI3 = j5f.i(qc5Var, R.string.stytch_error_invalid_email_address);
                    }
                    qc5Var.q(false);
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(modifierB8, true, strI3, 0, null, qc5Var, 48, 24);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str4 = str3;
            } else {
                r08Var = r08.b;
                if (i7 != 0) {
                    modifier2 = r08Var;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i4 != 0) {
                    os6Var3 = null;
                } else {
                    os6Var3 = os6Var2;
                }
                String emailAddress5 = emailState.getEmailAddress();
                if (emailState.getErrorMessage() == null) {
                    z = true;
                } else {
                    z = true;
                }
                strI = j5f.i(qc5Var, R.string.stytch_semantics_email_input);
                strI2 = j5f.i(qc5Var, R.string.stytch_semantics_email_error);
                iw2 iw2VarA5 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM5 = qc5Var.m();
                Modifier modifierF5 = gjf.f(qc5Var, r08Var);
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
                qc5Var.e0(741592009);
                zG = qc5Var.g(strI);
                objS = qc5Var.S();
                j48 j48Var5 = s43.a;
                if (zG) {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                } else {
                    objS = new ad2(strI, 23);
                    qc5Var.o0(objS);
                }
                qc5Var.q(false);
                Modifier modifierB9 = sta.b(modifier2, false, (Function1) objS);
                String strI8 = j5f.i(qc5Var, R.string.stytch_placeholder_email_address);
                dt6 dt6Var5 = dt6.f;
                StytchInputKt.m115StytchInputsg9s6nI(modifierB9, emailState.getReadOnly(), emailAddress5, function2, z, null, strI8, dt6.a(6), os6Var3, null, null, 0, str3, qc5Var, ((i3 >> 3) & 7168) | ((i3 << 15) & 234881024), i3 & 896, 3616);
                qc5Var = qc5Var;
                qc5Var.e0(741610965);
                if (z) {
                    qc5Var.e0(741613481);
                    zG2 = qc5Var.g(strI2);
                    objS2 = qc5Var.S();
                    if (zG2) {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    } else {
                        objS2 = new ad2(strI2, 24);
                        qc5Var.o0(objS2);
                    }
                    qc5Var.q(false);
                    Modifier modifierB10 = sta.b(r08Var, false, (Function1) objS2);
                    errorMessageId = emailState.getErrorMessageId();
                    qc5Var.e0(741617020);
                    if (errorMessageId == null) {
                        strI3 = null;
                    } else {
                        strI3 = j5f.i(qc5Var, errorMessageId.intValue());
                    }
                    qc5Var.q(false);
                    if (strI3 == null) {
                        strI3 = emailState.getErrorMessage();
                    }
                    qc5Var.e0(741616302);
                    if (strI3 == null) {
                        strI3 = j5f.i(qc5Var, R.string.stytch_error_invalid_email_address);
                    }
                    qc5Var.q(false);
                    FormFieldStatusKt.m112FormFieldStatusUvT535Q(modifierB10, true, strI3, 0, null, qc5Var, 48, 24);
                }
                qc5Var.q(false);
                qc5Var.q(true);
                os6Var4 = os6Var3;
                str4 = str3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new n11(modifier2, emailState, str4, os6Var4, function1, i, i2, 1);
            }
        }
        i3 |= 3072;
        os6Var2 = os6Var;
        if ((i2 & 16) != 0) {
            i3 |= 24576;
            function2 = function1;
        } else {
            function2 = function1;
            if ((i & 24576) == 0) {
                if (qc5Var.i(function2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
        }
        if ((i3 & 9363) == 9362) {
            r08Var = r08.b;
            if (i7 != 0) {
                modifier2 = r08Var;
            }
            if (i8 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i4 != 0) {
                os6Var3 = null;
            } else {
                os6Var3 = os6Var2;
            }
            String emailAddress6 = emailState.getEmailAddress();
            if (emailState.getErrorMessage() == null) {
                z = true;
            } else {
                z = true;
            }
            strI = j5f.i(qc5Var, R.string.stytch_semantics_email_input);
            strI2 = j5f.i(qc5Var, R.string.stytch_semantics_email_error);
            iw2 iw2VarA6 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            iB = cjf.b(qc5Var);
            gx8 gx8VarM6 = qc5Var.m();
            Modifier modifierF6 = gjf.f(qc5Var, r08Var);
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
            qc5Var.e0(741592009);
            zG = qc5Var.g(strI);
            objS = qc5Var.S();
            j48 j48Var6 = s43.a;
            if (zG) {
                objS = new ad2(strI, 23);
                qc5Var.o0(objS);
            } else {
                objS = new ad2(strI, 23);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            Modifier modifierB11 = sta.b(modifier2, false, (Function1) objS);
            String strI9 = j5f.i(qc5Var, R.string.stytch_placeholder_email_address);
            dt6 dt6Var6 = dt6.f;
            StytchInputKt.m115StytchInputsg9s6nI(modifierB11, emailState.getReadOnly(), emailAddress6, function2, z, null, strI9, dt6.a(6), os6Var3, null, null, 0, str3, qc5Var, ((i3 >> 3) & 7168) | ((i3 << 15) & 234881024), i3 & 896, 3616);
            qc5Var = qc5Var;
            qc5Var.e0(741610965);
            if (z) {
                qc5Var.e0(741613481);
                zG2 = qc5Var.g(strI2);
                objS2 = qc5Var.S();
                if (zG2) {
                    objS2 = new ad2(strI2, 24);
                    qc5Var.o0(objS2);
                } else {
                    objS2 = new ad2(strI2, 24);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(false);
                Modifier modifierB12 = sta.b(r08Var, false, (Function1) objS2);
                errorMessageId = emailState.getErrorMessageId();
                qc5Var.e0(741617020);
                if (errorMessageId == null) {
                    strI3 = null;
                } else {
                    strI3 = j5f.i(qc5Var, errorMessageId.intValue());
                }
                qc5Var.q(false);
                if (strI3 == null) {
                    strI3 = emailState.getErrorMessage();
                }
                qc5Var.e0(741616302);
                if (strI3 == null) {
                    strI3 = j5f.i(qc5Var, R.string.stytch_error_invalid_email_address);
                }
                qc5Var.q(false);
                FormFieldStatusKt.m112FormFieldStatusUvT535Q(modifierB12, true, strI3, 0, null, qc5Var, 48, 24);
            }
            qc5Var.q(false);
            qc5Var.q(true);
            os6Var4 = os6Var3;
            str4 = str3;
        } else {
            r08Var = r08.b;
            if (i7 != 0) {
                modifier2 = r08Var;
            }
            if (i8 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i4 != 0) {
                os6Var3 = null;
            } else {
                os6Var3 = os6Var2;
            }
            String emailAddress7 = emailState.getEmailAddress();
            if (emailState.getErrorMessage() == null) {
                z = true;
            } else {
                z = true;
            }
            strI = j5f.i(qc5Var, R.string.stytch_semantics_email_input);
            strI2 = j5f.i(qc5Var, R.string.stytch_semantics_email_error);
            iw2 iw2VarA7 = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            iB = cjf.b(qc5Var);
            gx8 gx8VarM7 = qc5Var.m();
            Modifier modifierF7 = gjf.f(qc5Var, r08Var);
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
            qc5Var.e0(741592009);
            zG = qc5Var.g(strI);
            objS = qc5Var.S();
            j48 j48Var7 = s43.a;
            if (zG) {
                objS = new ad2(strI, 23);
                qc5Var.o0(objS);
            } else {
                objS = new ad2(strI, 23);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            Modifier modifierB13 = sta.b(modifier2, false, (Function1) objS);
            String strI10 = j5f.i(qc5Var, R.string.stytch_placeholder_email_address);
            dt6 dt6Var7 = dt6.f;
            StytchInputKt.m115StytchInputsg9s6nI(modifierB13, emailState.getReadOnly(), emailAddress7, function2, z, null, strI10, dt6.a(6), os6Var3, null, null, 0, str3, qc5Var, ((i3 >> 3) & 7168) | ((i3 << 15) & 234881024), i3 & 896, 3616);
            qc5Var = qc5Var;
            qc5Var.e0(741610965);
            if (z) {
                qc5Var.e0(741613481);
                zG2 = qc5Var.g(strI2);
                objS2 = qc5Var.S();
                if (zG2) {
                    objS2 = new ad2(strI2, 24);
                    qc5Var.o0(objS2);
                } else {
                    objS2 = new ad2(strI2, 24);
                    qc5Var.o0(objS2);
                }
                qc5Var.q(false);
                Modifier modifierB14 = sta.b(r08Var, false, (Function1) objS2);
                errorMessageId = emailState.getErrorMessageId();
                qc5Var.e0(741617020);
                if (errorMessageId == null) {
                    strI3 = null;
                } else {
                    strI3 = j5f.i(qc5Var, errorMessageId.intValue());
                }
                qc5Var.q(false);
                if (strI3 == null) {
                    strI3 = emailState.getErrorMessage();
                }
                qc5Var.e0(741616302);
                if (strI3 == null) {
                    strI3 = j5f.i(qc5Var, R.string.stytch_error_invalid_email_address);
                }
                qc5Var.q(false);
                FormFieldStatusKt.m112FormFieldStatusUvT535Q(modifierB14, true, strI3, 0, null, qc5Var, 48, 24);
            }
            qc5Var.q(false);
            qc5Var.q(true);
            os6Var4 = os6Var3;
            str4 = str3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new n11(modifier2, emailState, str4, os6Var4, function1, i, i2, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailInput$lambda$5$lambda$1$lambda$0(String str, eua euaVar) {
        euaVar.getClass();
        cua.c(str, euaVar);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailInput$lambda$5$lambda$3$lambda$2(String str, eua euaVar) {
        euaVar.getClass();
        cua.c(str, euaVar);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailInput$lambda$6(Modifier modifier, EmailState emailState, String str, os6 os6Var, Function1 function1, int i, int i2, Composer composer, int i3) {
        EmailInput(modifier, emailState, str, os6Var, function1, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
