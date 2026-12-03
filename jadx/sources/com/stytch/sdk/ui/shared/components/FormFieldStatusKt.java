package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.components.FormFieldStatusKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.c5c;
import defpackage.i6c;
import defpackage.iic;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.qc5;
import defpackage.r08;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.xbf;
import defpackage.xze;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class FormFieldStatusKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0190  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[PHI: r1 r3 r5 r25
      0x00ce: PHI (r1v6 androidx.compose.ui.Modifier) = (r1v3 androidx.compose.ui.Modifier), (r1v8 androidx.compose.ui.Modifier) binds: [B:82:0x00e3, B:71:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r3v18 int) = (r3v14 int), (r3v19 int) binds: [B:82:0x00e3, B:71:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r5v7 boolean) = (r5v3 boolean), (r5v2 boolean) binds: [B:82:0x00e3, B:71:0x00cb] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r25v3 int) = (r25v0 int), (r25v4 int) binds: [B:82:0x00e3, B:71:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:86:0x0109  */
    /* JADX WARN: Code duplicated, block: B:87:0x010b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0112  */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x012e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0133  */
    /* JADX INFO: renamed from: FormFieldStatus-UvT535Q, reason: not valid java name */
    public static final void m112FormFieldStatusUvT535Q(Modifier modifier, boolean z, final String str, int i, ma5 ma5Var, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        boolean z2;
        String str2;
        int i5;
        int i6;
        int i7;
        ma5 ma5Var2;
        int i8;
        final Modifier modifier3;
        int i9;
        ma5 ma5Var3;
        StytchTheme stytchTheme;
        boolean z3;
        Object objS;
        int successColor;
        final int i10;
        qc5 qc5Var;
        final ma5 ma5Var4;
        final boolean z4;
        sm9 sm9VarU;
        str.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1860192717);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (qc5Var2.g(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                z2 = z;
                i4 |= qc5Var2.h(z2) ? 32 : 16;
            }
            if ((i3 & 4) != 0) {
                if ((i2 & 384) == 0) {
                    str2 = str;
                    if (qc5Var2.g(str2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i4 |= i5;
                }
                if ((i2 & 3072) == 0) {
                    if ((i3 & 8) == 0) {
                        i6 = i;
                        int i13 = qc5Var2.e(i6) ? 2048 : 1024;
                        i4 |= i13;
                    } else {
                        i6 = i;
                    }
                    i4 |= i13;
                } else {
                    i6 = i;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        ma5Var2 = ma5Var;
                        if (qc5Var2.i(ma5Var2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i4 & 9363) == 9362 || !qc5Var2.G()) {
                        qc5Var2.a0();
                        if ((i2 & 1) != 0 || qc5Var2.D()) {
                            if (i11 != 0) {
                                modifier3 = r08.b;
                            } else {
                                modifier3 = modifier2;
                            }
                            if (i12 != 0) {
                                z2 = false;
                            }
                            if ((i3 & 8) != 0) {
                                i4 &= -7169;
                                i6 = 5;
                            }
                            i9 = i6;
                            if (i7 != 0) {
                                ma5Var3 = null;
                            }
                            qc5Var2.r();
                            stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            StytchTypography stytchTypography = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            qc5Var2.e0(1187587713);
                            if ((57344 & i4) == 16384) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objS = qc5Var2.S();
                            if (z3 || objS == s43.a) {
                                objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                                qc5Var2.o0(objS);
                            }
                            qc5Var2.q(false);
                            xze.f((bb5) objS, qc5Var2, iic.a);
                            i6c caption = stytchTypography.getCaption();
                            if (z2) {
                                successColor = stytchTheme.getErrorColor();
                            } else {
                                successColor = stytchTheme.getSuccessColor();
                            }
                            i6c i6cVarA = i6c.a(caption, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                            i10 = i9;
                            qc5Var = qc5Var2;
                            c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA, qc5Var, (i4 >> 6) & 14, 0, 65532);
                            boolean z5 = z2;
                            ma5Var4 = ma5Var3;
                            z4 = z5;
                        } else {
                            qc5Var2.Y();
                            if ((i3 & 8) != 0) {
                                i4 &= -7169;
                            }
                            modifier3 = modifier2;
                            i9 = i6;
                        }
                        ma5Var3 = ma5Var2;
                        qc5Var2.r();
                        stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography2 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var2.e0(1187587713);
                        if ((57344 & i4) == 16384) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objS = qc5Var2.S();
                        if (z3) {
                            objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                            qc5Var2.o0(objS);
                        } else {
                            objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                            qc5Var2.o0(objS);
                        }
                        qc5Var2.q(false);
                        xze.f((bb5) objS, qc5Var2, iic.a);
                        i6c caption2 = stytchTypography2.getCaption();
                        if (z2) {
                            successColor = stytchTheme.getErrorColor();
                        } else {
                            successColor = stytchTheme.getSuccessColor();
                        }
                        i6c i6cVarA2 = i6c.a(caption2, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                        i10 = i9;
                        qc5Var = qc5Var2;
                        c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA2, qc5Var, (i4 >> 6) & 14, 0, 65532);
                        boolean z6 = z2;
                        ma5Var4 = ma5Var3;
                        z4 = z6;
                    } else {
                        qc5Var2.Y();
                        qc5Var = qc5Var2;
                        modifier3 = modifier2;
                        z4 = z2;
                        i10 = i6;
                        ma5Var4 = ma5Var2;
                    }
                    sm9VarU = qc5Var.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new bb5() { // from class: c75
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                            }
                        };
                    }
                }
                i4 |= 24576;
                ma5Var2 = ma5Var;
                if ((i4 & 9363) == 9362) {
                    qc5Var2.a0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography3 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var2.e0(1187587713);
                    if ((57344 & i4) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objS = qc5Var2.S();
                    if (z3) {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    } else {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    }
                    qc5Var2.q(false);
                    xze.f((bb5) objS, qc5Var2, iic.a);
                    i6c caption3 = stytchTypography3.getCaption();
                    if (z2) {
                        successColor = stytchTheme.getErrorColor();
                    } else {
                        successColor = stytchTheme.getSuccessColor();
                    }
                    i6c i6cVarA3 = i6c.a(caption3, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                    i10 = i9;
                    qc5Var = qc5Var2;
                    c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA3, qc5Var, (i4 >> 6) & 14, 0, 65532);
                    boolean z7 = z2;
                    ma5Var4 = ma5Var3;
                    z4 = z7;
                } else {
                    qc5Var2.a0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography4 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var2.e0(1187587713);
                    if ((57344 & i4) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objS = qc5Var2.S();
                    if (z3) {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    } else {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    }
                    qc5Var2.q(false);
                    xze.f((bb5) objS, qc5Var2, iic.a);
                    i6c caption4 = stytchTypography4.getCaption();
                    if (z2) {
                        successColor = stytchTheme.getErrorColor();
                    } else {
                        successColor = stytchTheme.getSuccessColor();
                    }
                    i6c i6cVarA4 = i6c.a(caption4, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                    i10 = i9;
                    qc5Var = qc5Var2;
                    c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA4, qc5Var, (i4 >> 6) & 14, 0, 65532);
                    boolean z8 = z2;
                    ma5Var4 = ma5Var3;
                    z4 = z8;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: c75
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 384;
            str2 = str;
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    i6 = i;
                    if (qc5Var2.e(i6)) {
                    }
                    i4 |= i13;
                } else {
                    i6 = i;
                }
                i4 |= i13;
            } else {
                i6 = i;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    ma5Var2 = ma5Var;
                    if (qc5Var2.i(ma5Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) == 9362) {
                    qc5Var2.a0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography5 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var2.e0(1187587713);
                    if ((57344 & i4) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objS = qc5Var2.S();
                    if (z3) {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    } else {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    }
                    qc5Var2.q(false);
                    xze.f((bb5) objS, qc5Var2, iic.a);
                    i6c caption5 = stytchTypography5.getCaption();
                    if (z2) {
                        successColor = stytchTheme.getErrorColor();
                    } else {
                        successColor = stytchTheme.getSuccessColor();
                    }
                    i6c i6cVarA5 = i6c.a(caption5, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                    i10 = i9;
                    qc5Var = qc5Var2;
                    c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA5, qc5Var, (i4 >> 6) & 14, 0, 65532);
                    boolean z9 = z2;
                    ma5Var4 = ma5Var3;
                    z4 = z9;
                } else {
                    qc5Var2.a0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography6 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var2.e0(1187587713);
                    if ((57344 & i4) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objS = qc5Var2.S();
                    if (z3) {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    } else {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    }
                    qc5Var2.q(false);
                    xze.f((bb5) objS, qc5Var2, iic.a);
                    i6c caption6 = stytchTypography6.getCaption();
                    if (z2) {
                        successColor = stytchTheme.getErrorColor();
                    } else {
                        successColor = stytchTheme.getSuccessColor();
                    }
                    i6c i6cVarA6 = i6c.a(caption6, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                    i10 = i9;
                    qc5Var = qc5Var2;
                    c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA6, qc5Var, (i4 >> 6) & 14, 0, 65532);
                    boolean z10 = z2;
                    ma5Var4 = ma5Var3;
                    z4 = z10;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: c75
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 24576;
            ma5Var2 = ma5Var;
            if ((i4 & 9363) == 9362) {
                qc5Var2.a0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                }
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography7 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var2.e0(1187587713);
                if ((57344 & i4) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objS = qc5Var2.S();
                if (z3) {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                } else {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                }
                qc5Var2.q(false);
                xze.f((bb5) objS, qc5Var2, iic.a);
                i6c caption7 = stytchTypography7.getCaption();
                if (z2) {
                    successColor = stytchTheme.getErrorColor();
                } else {
                    successColor = stytchTheme.getSuccessColor();
                }
                i6c i6cVarA7 = i6c.a(caption7, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                i10 = i9;
                qc5Var = qc5Var2;
                c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA7, qc5Var, (i4 >> 6) & 14, 0, 65532);
                boolean z11 = z2;
                ma5Var4 = ma5Var3;
                z4 = z11;
            } else {
                qc5Var2.a0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                }
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography8 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var2.e0(1187587713);
                if ((57344 & i4) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objS = qc5Var2.S();
                if (z3) {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                } else {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                }
                qc5Var2.q(false);
                xze.f((bb5) objS, qc5Var2, iic.a);
                i6c caption8 = stytchTypography8.getCaption();
                if (z2) {
                    successColor = stytchTheme.getErrorColor();
                } else {
                    successColor = stytchTheme.getSuccessColor();
                }
                i6c i6cVarA8 = i6c.a(caption8, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                i10 = i9;
                qc5Var = qc5Var2;
                c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA8, qc5Var, (i4 >> 6) & 14, 0, 65532);
                boolean z12 = z2;
                ma5Var4 = ma5Var3;
                z4 = z12;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: c75
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                    }
                };
            }
        }
        i4 |= 48;
        z2 = z;
        if ((i3 & 4) != 0) {
            if ((i2 & 384) == 0) {
                str2 = str;
                if (qc5Var2.g(str2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    i6 = i;
                    if (qc5Var2.e(i6)) {
                    }
                    i4 |= i13;
                } else {
                    i6 = i;
                }
                i4 |= i13;
            } else {
                i6 = i;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    ma5Var2 = ma5Var;
                    if (qc5Var2.i(ma5Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) == 9362) {
                    qc5Var2.a0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography9 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var2.e0(1187587713);
                    if ((57344 & i4) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objS = qc5Var2.S();
                    if (z3) {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    } else {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    }
                    qc5Var2.q(false);
                    xze.f((bb5) objS, qc5Var2, iic.a);
                    i6c caption9 = stytchTypography9.getCaption();
                    if (z2) {
                        successColor = stytchTheme.getErrorColor();
                    } else {
                        successColor = stytchTheme.getSuccessColor();
                    }
                    i6c i6cVarA9 = i6c.a(caption9, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                    i10 = i9;
                    qc5Var = qc5Var2;
                    c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA9, qc5Var, (i4 >> 6) & 14, 0, 65532);
                    boolean z13 = z2;
                    ma5Var4 = ma5Var3;
                    z4 = z13;
                } else {
                    qc5Var2.a0();
                    if ((i2 & 1) != 0) {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier3 = r08.b;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (i12 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            i6 = 5;
                        }
                        i9 = i6;
                        if (i7 != 0) {
                            ma5Var3 = null;
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography10 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var2.e0(1187587713);
                    if ((57344 & i4) == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objS = qc5Var2.S();
                    if (z3) {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    } else {
                        objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                        qc5Var2.o0(objS);
                    }
                    qc5Var2.q(false);
                    xze.f((bb5) objS, qc5Var2, iic.a);
                    i6c caption10 = stytchTypography10.getCaption();
                    if (z2) {
                        successColor = stytchTheme.getErrorColor();
                    } else {
                        successColor = stytchTheme.getSuccessColor();
                    }
                    i6c i6cVarA10 = i6c.a(caption10, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                    i10 = i9;
                    qc5Var = qc5Var2;
                    c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA10, qc5Var, (i4 >> 6) & 14, 0, 65532);
                    boolean z14 = z2;
                    ma5Var4 = ma5Var3;
                    z4 = z14;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: c75
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 24576;
            ma5Var2 = ma5Var;
            if ((i4 & 9363) == 9362) {
                qc5Var2.a0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                }
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography11 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var2.e0(1187587713);
                if ((57344 & i4) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objS = qc5Var2.S();
                if (z3) {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                } else {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                }
                qc5Var2.q(false);
                xze.f((bb5) objS, qc5Var2, iic.a);
                i6c caption11 = stytchTypography11.getCaption();
                if (z2) {
                    successColor = stytchTheme.getErrorColor();
                } else {
                    successColor = stytchTheme.getSuccessColor();
                }
                i6c i6cVarA11 = i6c.a(caption11, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                i10 = i9;
                qc5Var = qc5Var2;
                c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA11, qc5Var, (i4 >> 6) & 14, 0, 65532);
                boolean z15 = z2;
                ma5Var4 = ma5Var3;
                z4 = z15;
            } else {
                qc5Var2.a0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                }
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography12 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var2.e0(1187587713);
                if ((57344 & i4) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objS = qc5Var2.S();
                if (z3) {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                } else {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                }
                qc5Var2.q(false);
                xze.f((bb5) objS, qc5Var2, iic.a);
                i6c caption12 = stytchTypography12.getCaption();
                if (z2) {
                    successColor = stytchTheme.getErrorColor();
                } else {
                    successColor = stytchTheme.getSuccessColor();
                }
                i6c i6cVarA12 = i6c.a(caption12, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                i10 = i9;
                qc5Var = qc5Var2;
                c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA12, qc5Var, (i4 >> 6) & 14, 0, 65532);
                boolean z16 = z2;
                ma5Var4 = ma5Var3;
                z4 = z16;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: c75
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                    }
                };
            }
        }
        i4 |= 384;
        str2 = str;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                i6 = i;
                if (qc5Var2.e(i6)) {
                }
                i4 |= i13;
            } else {
                i6 = i;
            }
            i4 |= i13;
        } else {
            i6 = i;
        }
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                ma5Var2 = ma5Var;
                if (qc5Var2.i(ma5Var2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i4 & 9363) == 9362) {
                qc5Var2.a0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                }
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography13 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var2.e0(1187587713);
                if ((57344 & i4) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objS = qc5Var2.S();
                if (z3) {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                } else {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                }
                qc5Var2.q(false);
                xze.f((bb5) objS, qc5Var2, iic.a);
                i6c caption13 = stytchTypography13.getCaption();
                if (z2) {
                    successColor = stytchTheme.getErrorColor();
                } else {
                    successColor = stytchTheme.getSuccessColor();
                }
                i6c i6cVarA13 = i6c.a(caption13, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                i10 = i9;
                qc5Var = qc5Var2;
                c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA13, qc5Var, (i4 >> 6) & 14, 0, 65532);
                boolean z17 = z2;
                ma5Var4 = ma5Var3;
                z4 = z17;
            } else {
                qc5Var2.a0();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i12 != 0) {
                        z2 = false;
                    }
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                        i6 = 5;
                    }
                    i9 = i6;
                    if (i7 != 0) {
                        ma5Var3 = null;
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                }
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography14 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var2.e0(1187587713);
                if ((57344 & i4) == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objS = qc5Var2.S();
                if (z3) {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                } else {
                    objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                    qc5Var2.o0(objS);
                }
                qc5Var2.q(false);
                xze.f((bb5) objS, qc5Var2, iic.a);
                i6c caption14 = stytchTypography14.getCaption();
                if (z2) {
                    successColor = stytchTheme.getErrorColor();
                } else {
                    successColor = stytchTheme.getSuccessColor();
                }
                i6c i6cVarA14 = i6c.a(caption14, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
                i10 = i9;
                qc5Var = qc5Var2;
                c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA14, qc5Var, (i4 >> 6) & 14, 0, 65532);
                boolean z18 = z2;
                ma5Var4 = ma5Var3;
                z4 = z18;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: c75
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                    }
                };
            }
        }
        i4 |= 24576;
        ma5Var2 = ma5Var;
        if ((i4 & 9363) == 9362) {
            qc5Var2.a0();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z2 = false;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i6 = 5;
                }
                i9 = i6;
                if (i7 != 0) {
                    ma5Var3 = null;
                } else {
                    ma5Var3 = ma5Var2;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z2 = false;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i6 = 5;
                }
                i9 = i6;
                if (i7 != 0) {
                    ma5Var3 = null;
                } else {
                    ma5Var3 = ma5Var2;
                }
            }
            qc5Var2.r();
            stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography15 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            qc5Var2.e0(1187587713);
            if ((57344 & i4) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            objS = qc5Var2.S();
            if (z3) {
                objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                qc5Var2.o0(objS);
            } else {
                objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                qc5Var2.o0(objS);
            }
            qc5Var2.q(false);
            xze.f((bb5) objS, qc5Var2, iic.a);
            i6c caption15 = stytchTypography15.getCaption();
            if (z2) {
                successColor = stytchTheme.getErrorColor();
            } else {
                successColor = stytchTheme.getSuccessColor();
            }
            i6c i6cVarA15 = i6c.a(caption15, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
            i10 = i9;
            qc5Var = qc5Var2;
            c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA15, qc5Var, (i4 >> 6) & 14, 0, 65532);
            boolean z19 = z2;
            ma5Var4 = ma5Var3;
            z4 = z19;
        } else {
            qc5Var2.a0();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z2 = false;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i6 = 5;
                }
                i9 = i6;
                if (i7 != 0) {
                    ma5Var3 = null;
                } else {
                    ma5Var3 = ma5Var2;
                }
            } else {
                if (i11 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i12 != 0) {
                    z2 = false;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    i6 = 5;
                }
                i9 = i6;
                if (i7 != 0) {
                    ma5Var3 = null;
                } else {
                    ma5Var3 = ma5Var2;
                }
            }
            qc5Var2.r();
            stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography16 = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            qc5Var2.e0(1187587713);
            if ((57344 & i4) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            objS = qc5Var2.S();
            if (z3) {
                objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                qc5Var2.o0(objS);
            } else {
                objS = new FormFieldStatusKt$FormFieldStatus$1$1(ma5Var3, null);
                qc5Var2.o0(objS);
            }
            qc5Var2.q(false);
            xze.f((bb5) objS, qc5Var2, iic.a);
            i6c caption16 = stytchTypography16.getCaption();
            if (z2) {
                successColor = stytchTheme.getErrorColor();
            } else {
                successColor = stytchTheme.getSuccessColor();
            }
            i6c i6cVarA16 = i6c.a(caption16, tcf.b(successColor), 0L, null, null, null, 0L, i9, 0L, null, null, 16744446);
            i10 = i9;
            qc5Var = qc5Var2;
            c5c.b(str2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 24.0f, 7), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6cVarA16, qc5Var, (i4 >> 6) & 14, 0, 65532);
            boolean z110 = z2;
            ma5Var4 = ma5Var3;
            z4 = z110;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: c75
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return FormFieldStatusKt.FormFieldStatus_UvT535Q$lambda$1(modifier3, z4, str, i10, ma5Var4, i2, i3, (Composer) obj, iIntValue);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic FormFieldStatus_UvT535Q$lambda$1(Modifier modifier, boolean z, String str, int i, ma5 ma5Var, int i2, int i3, Composer composer, int i4) {
        m112FormFieldStatusUvT535Q(modifier, z, str, i, ma5Var, composer, bc3.h(i2 | 1), i3);
        return iic.a;
    }
}
