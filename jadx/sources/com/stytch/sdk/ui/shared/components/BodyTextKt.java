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
import defpackage.su;
import defpackage.tcf;
import defpackage.vw0;
import defpackage.xbf;
import defpackage.xw0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BodyTextKt {
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x013a  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: BodyText-Y15OHEs, reason: not valid java name */
    public static final void m108BodyTextY15OHEs(Modifier modifier, su suVar, int i, qv2 qv2Var, Composer composer, int i2, int i3) {
        Modifier modifier2;
        int i4;
        su suVar2;
        int i5;
        qv2 qv2Var2;
        Modifier modifier3;
        int i6;
        int i7;
        qv2 qv2Var3;
        StytchTheme stytchTheme;
        long jB;
        qc5 qc5Var;
        int i8;
        sm9 sm9VarU;
        suVar.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-640780174);
        int i9 = i3 & 1;
        if (i9 != 0) {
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
            suVar2 = suVar;
        } else {
            suVar2 = suVar;
            if ((i2 & 48) == 0) {
                i4 |= qc5Var2.g(suVar2) ? 32 : 16;
            }
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                i5 = i;
                int i10 = qc5Var2.e(i5) ? 256 : 128;
                i4 |= i10;
            } else {
                i5 = i;
            }
            i4 |= i10;
        } else {
            i5 = i;
        }
        int i11 = i3 & 8;
        if (i11 == 0) {
            if ((i2 & 3072) == 0) {
                qv2Var2 = qv2Var;
                i4 |= qc5Var2.g(qv2Var2) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !qc5Var2.G()) {
                qc5Var2.a0();
                if ((i2 & 1) != 0 || qc5Var2.D()) {
                    if (i9 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        i6 = 5;
                    } else {
                        i6 = i5;
                    }
                    if (i11 != 0) {
                        qv2Var3 = null;
                        i7 = i6;
                    } else {
                        i7 = i6;
                    }
                    qc5Var2.r();
                    stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    i6c body = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getBody();
                    if (qv2Var3 != null) {
                        jB = qv2Var3.a;
                    } else {
                        jB = tcf.b(stytchTheme.getPrimaryTextColor());
                    }
                    qc5Var = qc5Var2;
                    c5c.c(suVar2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(body, jB, 0L, null, null, null, 0L, i7, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 131068);
                    i8 = i7;
                } else {
                    qc5Var2.Y();
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    modifier3 = modifier2;
                    i7 = i5;
                }
                qv2Var3 = qv2Var2;
                qc5Var2.r();
                stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                i6c body2 = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getBody();
                if (qv2Var3 != null) {
                    jB = qv2Var3.a;
                } else {
                    jB = tcf.b(stytchTheme.getPrimaryTextColor());
                }
                qc5Var = qc5Var2;
                c5c.c(suVar2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(body2, jB, 0L, null, null, null, 0L, i7, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 131068);
                i8 = i7;
            } else {
                qc5Var2.Y();
                qc5Var = qc5Var2;
                modifier3 = modifier2;
                i8 = i5;
                qv2Var3 = qv2Var2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new vw0(modifier3, suVar, i8, qv2Var3, i2, i3, 1);
            }
        }
        i4 |= 3072;
        qv2Var2 = qv2Var;
        if ((i4 & 1171) == 1170) {
            qc5Var2.a0();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i6 = 5;
                } else {
                    i6 = i5;
                }
                if (i11 != 0) {
                    qv2Var3 = null;
                    i7 = i6;
                } else {
                    i7 = i6;
                    qv2Var3 = qv2Var2;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i6 = 5;
                } else {
                    i6 = i5;
                }
                if (i11 != 0) {
                    qv2Var3 = null;
                    i7 = i6;
                } else {
                    i7 = i6;
                    qv2Var3 = qv2Var2;
                }
            }
            qc5Var2.r();
            stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            i6c body3 = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getBody();
            if (qv2Var3 != null) {
                jB = qv2Var3.a;
            } else {
                jB = tcf.b(stytchTheme.getPrimaryTextColor());
            }
            qc5Var = qc5Var2;
            c5c.c(suVar2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(body3, jB, 0L, null, null, null, 0L, i7, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 131068);
            i8 = i7;
        } else {
            qc5Var2.a0();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i6 = 5;
                } else {
                    i6 = i5;
                }
                if (i11 != 0) {
                    qv2Var3 = null;
                    i7 = i6;
                } else {
                    i7 = i6;
                    qv2Var3 = qv2Var2;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i6 = 5;
                } else {
                    i6 = i5;
                }
                if (i11 != 0) {
                    qv2Var3 = null;
                    i7 = i6;
                } else {
                    i7 = i6;
                    qv2Var3 = qv2Var2;
                }
            }
            qc5Var2.r();
            stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            i6c body4 = ((StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography())).getBody();
            if (qv2Var3 != null) {
                jB = qv2Var3.a;
            } else {
                jB = tcf.b(stytchTheme.getPrimaryTextColor());
            }
            qc5Var = qc5Var2;
            c5c.c(suVar2, xbf.l(m8b.d(modifier3, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(body4, jB, 0L, null, null, null, 0L, i7, 0L, null, null, 16744446), qc5Var, (i4 >> 3) & 14, 131068);
            i8 = i7;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new vw0(modifier3, suVar, i8, qv2Var3, i2, i3, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic BodyText_Y15OHEs$lambda$0(Modifier modifier, su suVar, int i, qv2 qv2Var, int i2, int i3, Composer composer, int i4) {
        m108BodyTextY15OHEs(modifier, suVar, i, qv2Var, composer, bc3.h(i2 | 1), i3);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic BodyText_Y15OHEs$lambda$1(Modifier modifier, String str, int i, qv2 qv2Var, int i2, int i3, Composer composer, int i4) {
        m107BodyTextY15OHEs(modifier, str, i, qv2Var, composer, bc3.h(i2 | 1), i3);
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098 A[PHI: r1 r13 r15
      0x0098: PHI (r1v17 int) = (r1v13 int), (r1v12 int), (r1v18 int) binds: [B:63:0x00a6, B:55:0x0094, B:56:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r13v4 androidx.compose.ui.Modifier) = (r13v1 androidx.compose.ui.Modifier), (r13v0 androidx.compose.ui.Modifier), (r13v0 androidx.compose.ui.Modifier) binds: [B:63:0x00a6, B:55:0x0094, B:56:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r15v4 int) = (r15v1 int), (r15v0 int), (r15v0 int) binds: [B:63:0x00a6, B:55:0x0094, B:56:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: BodyText-Y15OHEs, reason: not valid java name */
    public static final void m107BodyTextY15OHEs(Modifier modifier, String str, int i, qv2 qv2Var, Composer composer, int i2, int i3) {
        int i4;
        qv2 qv2Var2;
        int i5;
        qv2 qv2Var3;
        Modifier modifier2;
        int i6;
        qv2 qv2Var4;
        sm9 sm9VarU;
        str.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(50201934);
        int i7 = i3 & 1;
        if (i7 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (qc5Var.g(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= qc5Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ((i3 & 4) == 0 && qc5Var.e(i)) ? 256 : 128;
        }
        int i8 = i3 & 8;
        if (i8 == 0) {
            if ((i2 & 3072) == 0) {
                qv2Var2 = qv2Var;
                i4 |= qc5Var.g(qv2Var2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170 && qc5Var.G()) {
                qc5Var.Y();
                modifier2 = modifier;
                qv2Var4 = qv2Var2;
                i6 = i;
            } else {
                qc5Var.a0();
                if ((i2 & 1) == 0 && !qc5Var.D()) {
                    qc5Var.Y();
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                } else {
                    if (i7 != 0) {
                        modifier = r08.b;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        i = 5;
                    }
                    if (i8 != 0) {
                        i5 = i;
                        qv2Var3 = null;
                    }
                    qc5Var.r();
                    Modifier modifier3 = modifier;
                    m108BodyTextY15OHEs(modifier3, new su(6, str, (ArrayList) null), i5, qv2Var3, qc5Var, i4 & 8078, 0);
                    modifier2 = modifier3;
                    i6 = i5;
                    qv2Var4 = qv2Var3;
                }
                i5 = i;
                qv2Var3 = qv2Var2;
                qc5Var.r();
                Modifier modifier4 = modifier;
                m108BodyTextY15OHEs(modifier4, new su(6, str, (ArrayList) null), i5, qv2Var3, qc5Var, i4 & 8078, 0);
                modifier2 = modifier4;
                i6 = i5;
                qv2Var4 = qv2Var3;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new xw0(modifier2, str, i6, qv2Var4, i2, i3, 0);
            }
        }
        i4 |= 3072;
        qv2Var2 = qv2Var;
        if ((i4 & 1171) != 1170) {
            qc5Var.a0();
            if ((i2 & 1) == 0) {
                if (i7 != 0) {
                    modifier = r08.b;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i = 5;
                }
                if (i8 != 0) {
                    i5 = i;
                    qv2Var3 = null;
                } else {
                    i5 = i;
                    qv2Var3 = qv2Var2;
                }
            } else {
                if (i7 != 0) {
                    modifier = r08.b;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i = 5;
                }
                if (i8 != 0) {
                    i5 = i;
                    qv2Var3 = null;
                } else {
                    i5 = i;
                    qv2Var3 = qv2Var2;
                }
            }
            qc5Var.r();
            Modifier modifier5 = modifier;
            m108BodyTextY15OHEs(modifier5, new su(6, str, (ArrayList) null), i5, qv2Var3, qc5Var, i4 & 8078, 0);
            modifier2 = modifier5;
            i6 = i5;
            qv2Var4 = qv2Var3;
        } else {
            qc5Var.a0();
            if ((i2 & 1) == 0) {
                if (i7 != 0) {
                    modifier = r08.b;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i = 5;
                }
                if (i8 != 0) {
                    i5 = i;
                    qv2Var3 = null;
                } else {
                    i5 = i;
                    qv2Var3 = qv2Var2;
                }
            } else {
                if (i7 != 0) {
                    modifier = r08.b;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    i = 5;
                }
                if (i8 != 0) {
                    i5 = i;
                    qv2Var3 = null;
                } else {
                    i5 = i;
                    qv2Var3 = qv2Var2;
                }
            }
            qc5Var.r();
            Modifier modifier6 = modifier;
            m108BodyTextY15OHEs(modifier6, new su(6, str, (ArrayList) null), i5, qv2Var3, qc5Var, i4 & 8078, 0);
            modifier2 = modifier6;
            i6 = i5;
            qv2Var4 = qv2Var3;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xw0(modifier2, str, i6, qv2Var4, i2, i3, 0);
        }
    }
}
