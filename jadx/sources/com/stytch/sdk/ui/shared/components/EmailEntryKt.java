package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import defpackage.bc3;
import defpackage.etb;
import defpackage.iic;
import defpackage.j5f;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.os6;
import defpackage.ph;
import defpackage.qc5;
import defpackage.r08;
import defpackage.rg6;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.vk4;
import defpackage.xbf;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailEntryKt {
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void EmailEntry(EmailState emailState, os6 os6Var, Function1 function1, ma5 ma5Var, Composer composer, int i, int i2) {
        int i3;
        os6 os6Var2;
        Function1 function2;
        int i4;
        ma5 ma5Var2;
        int i5;
        int i6;
        boolean z;
        os6 os6Var3;
        sm9 sm9VarU;
        emailState.getClass();
        function1.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(123665125);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? qc5Var.g(emailState) : qc5Var.i(emailState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                os6Var2 = os6Var;
                i3 |= qc5Var.g(os6Var2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                if ((i & 384) == 0) {
                    function2 = function1;
                    if (qc5Var.i(function2)) {
                        i4 = 256;
                    } else {
                        i4 = 128;
                    }
                    i3 |= i4;
                }
                if ((i2 & 8) != 0) {
                    i3 |= 3072;
                    ma5Var2 = ma5Var;
                } else {
                    ma5Var2 = ma5Var;
                    if ((i & 3072) == 0) {
                        if (qc5Var.i(ma5Var2)) {
                            i5 = 2048;
                        } else {
                            i5 = 1024;
                        }
                        i3 |= i5;
                    }
                }
                i6 = i3;
                if ((i6 & 1171) == 1170 || !qc5Var.G()) {
                    if (i7 != 0) {
                        os6Var2 = null;
                    }
                    r08 r08Var = r08.b;
                    int i8 = i6 << 6;
                    EmailInputKt.EmailInput(xbf.l(m8b.d(r08Var, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), emailState, j5f.i(qc5Var, R.string.stytch_label_email), os6Var2, function2, qc5Var, ((i6 << 3) & 112) | 6 | (i8 & 7168) | (i8 & 57344), 0);
                    os6 os6Var4 = os6Var2;
                    qc5Var = qc5Var;
                    Modifier modifierF = m8b.f(r08Var, 45.0f);
                    String strI = j5f.i(qc5Var, R.string.stytch_button_continue);
                    if (emailState.getShouldValidateEmail() || rg6.d(emailState.getValidEmail(), Boolean.TRUE)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StytchButtonKt.StytchButton(modifierF, strI, z, ma5Var2, qc5Var, (i6 & 7168) | 6, 0);
                    os6Var3 = os6Var4;
                } else {
                    qc5Var.Y();
                    os6Var3 = os6Var2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new ph((Object) emailState, (Object) os6Var3, (Object) function1, ma5Var, i, i2, 2);
                }
            }
            i3 |= 384;
            function2 = function1;
            if ((i2 & 8) != 0) {
                i3 |= 3072;
                ma5Var2 = ma5Var;
            } else {
                ma5Var2 = ma5Var;
                if ((i & 3072) == 0) {
                    if (qc5Var.i(ma5Var2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
            }
            i6 = i3;
            if ((i6 & 1171) == 1170) {
                if (i7 != 0) {
                    os6Var2 = null;
                }
                r08 r08Var2 = r08.b;
                int i9 = i6 << 6;
                EmailInputKt.EmailInput(xbf.l(m8b.d(r08Var2, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), emailState, j5f.i(qc5Var, R.string.stytch_label_email), os6Var2, function2, qc5Var, ((i6 << 3) & 112) | 6 | (i9 & 7168) | (i9 & 57344), 0);
                os6 os6Var5 = os6Var2;
                qc5Var = qc5Var;
                Modifier modifierF2 = m8b.f(r08Var2, 45.0f);
                String strI2 = j5f.i(qc5Var, R.string.stytch_button_continue);
                if (emailState.getShouldValidateEmail()) {
                    z = true;
                } else {
                    z = true;
                }
                StytchButtonKt.StytchButton(modifierF2, strI2, z, ma5Var2, qc5Var, (i6 & 7168) | 6, 0);
                os6Var3 = os6Var5;
            } else {
                if (i7 != 0) {
                    os6Var2 = null;
                }
                r08 r08Var3 = r08.b;
                int i10 = i6 << 6;
                EmailInputKt.EmailInput(xbf.l(m8b.d(r08Var3, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), emailState, j5f.i(qc5Var, R.string.stytch_label_email), os6Var2, function2, qc5Var, ((i6 << 3) & 112) | 6 | (i10 & 7168) | (i10 & 57344), 0);
                os6 os6Var6 = os6Var2;
                qc5Var = qc5Var;
                Modifier modifierF3 = m8b.f(r08Var3, 45.0f);
                String strI3 = j5f.i(qc5Var, R.string.stytch_button_continue);
                if (emailState.getShouldValidateEmail()) {
                    z = true;
                } else {
                    z = true;
                }
                StytchButtonKt.StytchButton(modifierF3, strI3, z, ma5Var2, qc5Var, (i6 & 7168) | 6, 0);
                os6Var3 = os6Var6;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new ph((Object) emailState, (Object) os6Var3, (Object) function1, ma5Var, i, i2, 2);
            }
        }
        i3 |= 48;
        os6Var2 = os6Var;
        if ((i2 & 4) != 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                if (qc5Var.i(function2)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
                ma5Var2 = ma5Var;
            } else {
                ma5Var2 = ma5Var;
                if ((i & 3072) == 0) {
                    if (qc5Var.i(ma5Var2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
            }
            i6 = i3;
            if ((i6 & 1171) == 1170) {
                if (i7 != 0) {
                    os6Var2 = null;
                }
                r08 r08Var4 = r08.b;
                int i11 = i6 << 6;
                EmailInputKt.EmailInput(xbf.l(m8b.d(r08Var4, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), emailState, j5f.i(qc5Var, R.string.stytch_label_email), os6Var2, function2, qc5Var, ((i6 << 3) & 112) | 6 | (i11 & 7168) | (i11 & 57344), 0);
                os6 os6Var7 = os6Var2;
                qc5Var = qc5Var;
                Modifier modifierF4 = m8b.f(r08Var4, 45.0f);
                String strI4 = j5f.i(qc5Var, R.string.stytch_button_continue);
                if (emailState.getShouldValidateEmail()) {
                    z = true;
                } else {
                    z = true;
                }
                StytchButtonKt.StytchButton(modifierF4, strI4, z, ma5Var2, qc5Var, (i6 & 7168) | 6, 0);
                os6Var3 = os6Var7;
            } else {
                if (i7 != 0) {
                    os6Var2 = null;
                }
                r08 r08Var5 = r08.b;
                int i12 = i6 << 6;
                EmailInputKt.EmailInput(xbf.l(m8b.d(r08Var5, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), emailState, j5f.i(qc5Var, R.string.stytch_label_email), os6Var2, function2, qc5Var, ((i6 << 3) & 112) | 6 | (i12 & 7168) | (i12 & 57344), 0);
                os6 os6Var8 = os6Var2;
                qc5Var = qc5Var;
                Modifier modifierF5 = m8b.f(r08Var5, 45.0f);
                String strI5 = j5f.i(qc5Var, R.string.stytch_button_continue);
                if (emailState.getShouldValidateEmail()) {
                    z = true;
                } else {
                    z = true;
                }
                StytchButtonKt.StytchButton(modifierF5, strI5, z, ma5Var2, qc5Var, (i6 & 7168) | 6, 0);
                os6Var3 = os6Var8;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new ph((Object) emailState, (Object) os6Var3, (Object) function1, ma5Var, i, i2, 2);
            }
        }
        i3 |= 384;
        function2 = function1;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
            ma5Var2 = ma5Var;
        } else {
            ma5Var2 = ma5Var;
            if ((i & 3072) == 0) {
                if (qc5Var.i(ma5Var2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
        }
        i6 = i3;
        if ((i6 & 1171) == 1170) {
            if (i7 != 0) {
                os6Var2 = null;
            }
            r08 r08Var6 = r08.b;
            int i13 = i6 << 6;
            EmailInputKt.EmailInput(xbf.l(m8b.d(r08Var6, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), emailState, j5f.i(qc5Var, R.string.stytch_label_email), os6Var2, function2, qc5Var, ((i6 << 3) & 112) | 6 | (i13 & 7168) | (i13 & 57344), 0);
            os6 os6Var9 = os6Var2;
            qc5Var = qc5Var;
            Modifier modifierF6 = m8b.f(r08Var6, 45.0f);
            String strI6 = j5f.i(qc5Var, R.string.stytch_button_continue);
            if (emailState.getShouldValidateEmail()) {
                z = true;
            } else {
                z = true;
            }
            StytchButtonKt.StytchButton(modifierF6, strI6, z, ma5Var2, qc5Var, (i6 & 7168) | 6, 0);
            os6Var3 = os6Var9;
        } else {
            if (i7 != 0) {
                os6Var2 = null;
            }
            r08 r08Var7 = r08.b;
            int i14 = i6 << 6;
            EmailInputKt.EmailInput(xbf.l(m8b.d(r08Var7, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), emailState, j5f.i(qc5Var, R.string.stytch_label_email), os6Var2, function2, qc5Var, ((i6 << 3) & 112) | 6 | (i14 & 7168) | (i14 & 57344), 0);
            os6 os6Var10 = os6Var2;
            qc5Var = qc5Var;
            Modifier modifierF7 = m8b.f(r08Var7, 45.0f);
            String strI7 = j5f.i(qc5Var, R.string.stytch_button_continue);
            if (emailState.getShouldValidateEmail()) {
                z = true;
            } else {
                z = true;
            }
            StytchButtonKt.StytchButton(modifierF7, strI7, z, ma5Var2, qc5Var, (i6 & 7168) | 6, 0);
            os6Var3 = os6Var10;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ph((Object) emailState, (Object) os6Var3, (Object) function1, ma5Var, i, i2, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic EmailEntry$lambda$0(EmailState emailState, os6 os6Var, Function1 function1, ma5 ma5Var, int i, int i2, Composer composer, int i3) {
        EmailEntry(emailState, os6Var, function1, ma5Var, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    private static final void PreviewStytchInput(Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1048363426);
        if (i == 0 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            etb.a(m8b.c, null, tcf.b(((StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme())).getBackgroundColor()), 0L, 0.0f, ComposableSingletons$EmailEntryKt.INSTANCE.m109getLambda1$sdk_release(), qc5Var, 12582918, 122);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vk4(i, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PreviewStytchInput$lambda$1(int i, Composer composer, int i2) {
        PreviewStytchInput(composer, bc3.h(i | 1));
        return iic.a;
    }
}
