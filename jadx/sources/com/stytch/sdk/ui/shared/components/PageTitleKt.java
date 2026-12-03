package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.bc3;
import defpackage.c5c;
import defpackage.i6c;
import defpackage.iic;
import defpackage.m8b;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.xbf;
import defpackage.xw0;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PageTitleKt {
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ae A[PHI: r1 r3 r4
      0x00ae: PHI (r1v6 androidx.compose.ui.Modifier) = (r1v3 androidx.compose.ui.Modifier), (r1v8 androidx.compose.ui.Modifier) binds: [B:67:0x00bf, B:59:0x00ad] A[DONT_GENERATE, DONT_INLINE]
      0x00ae: PHI (r3v17 int) = (r3v12 int), (r3v18 int) binds: [B:67:0x00bf, B:59:0x00ad] A[DONT_GENERATE, DONT_INLINE]
      0x00ae: PHI (r4v17 int) = (r4v9 int), (r4v8 int) binds: [B:67:0x00bf, B:59:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: PageTitle-Y15OHEs, reason: not valid java name */
    public static final void m114PageTitleY15OHEs(Modifier modifier, String str, int i, qv2 qv2Var, Composer composer, int i2, int i3) {
        Modifier modifier2;
        int i4;
        String str2;
        int i5;
        qv2 qv2Var2;
        Modifier modifier3;
        qv2 qv2Var3;
        int i6;
        StytchTheme stytchTheme;
        long jB;
        qc5 qc5Var;
        int i7;
        qv2 qv2Var4;
        sm9 sm9VarU;
        str.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(840095338);
        int i8 = i3 & 1;
        if (i8 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (qc5Var2.g(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i2 & 48) == 0) {
                i4 |= qc5Var2.g(str2) ? 32 : 16;
            }
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                i5 = i;
                int i9 = qc5Var2.e(i5) ? 256 : 128;
                i4 |= i9;
            } else {
                i5 = i;
            }
            i4 |= i9;
        } else {
            i5 = i;
        }
        int i10 = i3 & 8;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                qv2Var2 = qv2Var;
                i4 |= qc5Var2.g(qv2Var2) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !qc5Var2.G()) {
                qc5Var2.a0();
                if ((i2 & 1) != 0 || qc5Var2.D()) {
                    if (i8 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        i5 = 3;
                    }
                    if (i10 != 0) {
                        qv2Var3 = null;
                        i6 = i5;
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    i6c title = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getTitle();
                    if (qv2Var3 != null) {
                        jB = qv2Var3.a;
                    } else {
                        jB = tcf.b(stytchTheme.getPrimaryTextColor());
                    }
                    qc5Var = qc5Var2;
                    c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(title, jB, 0L, null, null, null, 0L, i6, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 0, 65532);
                    i7 = i6;
                    qv2Var4 = qv2Var3;
                } else {
                    qc5Var2.Y();
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    modifier3 = modifier2;
                }
                i6 = i5;
                qv2Var3 = qv2Var2;
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                i6c title2 = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getTitle();
                if (qv2Var3 != null) {
                    jB = qv2Var3.a;
                } else {
                    jB = tcf.b(stytchTheme.getPrimaryTextColor());
                }
                qc5Var = qc5Var2;
                c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(title2, jB, 0L, null, null, null, 0L, i6, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 0, 65532);
                i7 = i6;
                qv2Var4 = qv2Var3;
            } else {
                qc5Var2.Y();
                qc5Var = qc5Var2;
                modifier3 = modifier2;
                i7 = i5;
                qv2Var4 = qv2Var2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new xw0(modifier3, str, i7, qv2Var4, i2, i3, 1);
            }
        }
        i4 |= 3072;
        qv2Var2 = qv2Var;
        if ((i4 & 1171) == 1170) {
            qc5Var2.a0();
            if ((i2 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i5 = 3;
                }
                if (i10 != 0) {
                    qv2Var3 = null;
                    i6 = i5;
                } else {
                    i6 = i5;
                    qv2Var3 = qv2Var2;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i5 = 3;
                }
                if (i10 != 0) {
                    qv2Var3 = null;
                    i6 = i5;
                } else {
                    i6 = i5;
                    qv2Var3 = qv2Var2;
                }
            }
            qc5Var2.r();
            stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            i6c title3 = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getTitle();
            if (qv2Var3 != null) {
                jB = qv2Var3.a;
            } else {
                jB = tcf.b(stytchTheme.getPrimaryTextColor());
            }
            qc5Var = qc5Var2;
            c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(title3, jB, 0L, null, null, null, 0L, i6, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 0, 65532);
            i7 = i6;
            qv2Var4 = qv2Var3;
        } else {
            qc5Var2.a0();
            if ((i2 & 1) != 0) {
                if (i8 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i5 = 3;
                }
                if (i10 != 0) {
                    qv2Var3 = null;
                    i6 = i5;
                } else {
                    i6 = i5;
                    qv2Var3 = qv2Var2;
                }
            } else {
                if (i8 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i5 = 3;
                }
                if (i10 != 0) {
                    qv2Var3 = null;
                    i6 = i5;
                } else {
                    i6 = i5;
                    qv2Var3 = qv2Var2;
                }
            }
            qc5Var2.r();
            stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            i6c title4 = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getTitle();
            if (qv2Var3 != null) {
                jB = qv2Var3.a;
            } else {
                jB = tcf.b(stytchTheme.getPrimaryTextColor());
            }
            qc5Var = qc5Var2;
            c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(title4, jB, 0L, null, null, null, 0L, i6, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 0, 65532);
            i7 = i6;
            qv2Var4 = qv2Var3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xw0(modifier3, str, i7, qv2Var4, i2, i3, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic PageTitle_Y15OHEs$lambda$0(Modifier modifier, String str, int i, qv2 qv2Var, int i2, int i3, Composer composer, int i4) {
        m114PageTitleY15OHEs(modifier, str, i, qv2Var, composer, bc3.h(i2 | 1), i3);
        return iic.a;
    }
}
