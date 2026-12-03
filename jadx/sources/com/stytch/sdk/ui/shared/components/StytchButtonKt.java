package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.a2a;
import defpackage.bc3;
import defpackage.c5c;
import defpackage.gq8;
import defpackage.iic;
import defpackage.m31;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mze;
import defpackage.n31;
import defpackage.q1a;
import defpackage.qc5;
import defpackage.r08;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tcf;
import defpackage.um2;
import defpackage.xpb;
import defpackage.xse;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchButtonKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void StytchButton(Modifier modifier, String str, final boolean z, ma5 ma5Var, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        int i4;
        int i5;
        ma5 ma5Var2;
        int i6;
        Modifier modifier3;
        final String str3;
        ma5 ma5Var3;
        ma5 ma5Var4;
        String str4;
        Object objS;
        sm9 sm9VarU;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-422673901);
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
        int i8 = i2 & 2;
        int i9 = 16;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= qc5Var.g(str2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (qc5Var.h(z)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    ma5Var2 = ma5Var;
                    if (qc5Var.i(ma5Var2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i3 & 1171) == 1170 || !qc5Var.G()) {
                    if (i7 != 0) {
                        modifier3 = r08.b;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i8 != 0) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    if (i5 != 0) {
                        qc5Var.e0(2115184683);
                        objS = qc5Var.S();
                        if (objS == s43.a) {
                            objS = new xpb(i9);
                            qc5Var.o0(objS);
                        }
                        ma5Var3 = (ma5) objS;
                        qc5Var.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    final StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    final StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    Modifier modifierD = m8b.d(modifier3, 1.0f);
                    gq8 gq8Var = n31.a;
                    m31 m31VarA = n31.a(tcf.b(stytchTheme.getButtonBackgroundColor()), tcf.b(stytchTheme.getButtonTextColor()), tcf.b(stytchTheme.getDisabledButtonBackgroundColor()), tcf.b(stytchTheme.getDisabledButtonTextColor()), qc5Var, 0);
                    Modifier modifier4 = modifier3;
                    ma5 ma5Var5 = ma5Var3;
                    String str5 = str3;
                    mze.a(ma5Var5, modifierD, z, q1a.a(stytchTheme.getButtonBorderRadius()), m31VarA, null, null, null, xse.k(1692173347, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchButtonKt.StytchButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i10) {
                            a2aVar.getClass();
                            if ((i10 & 17) == 16) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            String str6 = str3;
                            boolean z2 = z;
                            StytchTheme stytchTheme2 = stytchTheme;
                            c5c.b(str6, null, tcf.b(z2 ? stytchTheme2.getButtonTextColor() : stytchTheme2.getDisabledButtonTextColor()), 0L, null, 0L, null, 0L, 0, false, 0, 0, stytchTypography.getButtonLabel(), composer2, 0, 0, 65530);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, (i3 & 896) | ((i3 >> 9) & 14) | 805306368, 480);
                    ma5Var4 = ma5Var5;
                    modifier2 = modifier4;
                    str4 = str5;
                } else {
                    qc5Var.Y();
                    str4 = str2;
                    ma5Var4 = ma5Var2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new um2(modifier2, str4, z, ma5Var4, i, i2);
                }
            }
            i3 |= 3072;
            ma5Var2 = ma5Var;
            if ((i3 & 1171) == 1170) {
                if (i7 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i5 != 0) {
                    qc5Var.e0(2115184683);
                    objS = qc5Var.S();
                    if (objS == s43.a) {
                        objS = new xpb(i9);
                        qc5Var.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                final StytchTheme stytchTheme2 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography2 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD2 = m8b.d(modifier3, 1.0f);
                gq8 gq8Var2 = n31.a;
                m31 m31VarA2 = n31.a(tcf.b(stytchTheme2.getButtonBackgroundColor()), tcf.b(stytchTheme2.getButtonTextColor()), tcf.b(stytchTheme2.getDisabledButtonBackgroundColor()), tcf.b(stytchTheme2.getDisabledButtonTextColor()), qc5Var, 0);
                Modifier modifier5 = modifier3;
                ma5 ma5Var6 = ma5Var3;
                String str6 = str3;
                mze.a(ma5Var6, modifierD2, z, q1a.a(stytchTheme2.getButtonBorderRadius()), m31VarA2, null, null, null, xse.k(1692173347, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchButtonKt.StytchButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i10) {
                        a2aVar.getClass();
                        if ((i10 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        String str7 = str3;
                        boolean z2 = z;
                        StytchTheme stytchTheme3 = stytchTheme2;
                        c5c.b(str7, null, tcf.b(z2 ? stytchTheme3.getButtonTextColor() : stytchTheme3.getDisabledButtonTextColor()), 0L, null, 0L, null, 0L, 0, false, 0, 0, stytchTypography2.getButtonLabel(), composer2, 0, 0, 65530);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 896) | ((i3 >> 9) & 14) | 805306368, 480);
                ma5Var4 = ma5Var6;
                modifier2 = modifier5;
                str4 = str6;
            } else {
                if (i7 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i5 != 0) {
                    qc5Var.e0(2115184683);
                    objS = qc5Var.S();
                    if (objS == s43.a) {
                        objS = new xpb(i9);
                        qc5Var.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                final StytchTheme stytchTheme3 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography3 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD3 = m8b.d(modifier3, 1.0f);
                gq8 gq8Var3 = n31.a;
                m31 m31VarA3 = n31.a(tcf.b(stytchTheme3.getButtonBackgroundColor()), tcf.b(stytchTheme3.getButtonTextColor()), tcf.b(stytchTheme3.getDisabledButtonBackgroundColor()), tcf.b(stytchTheme3.getDisabledButtonTextColor()), qc5Var, 0);
                Modifier modifier6 = modifier3;
                ma5 ma5Var7 = ma5Var3;
                String str7 = str3;
                mze.a(ma5Var7, modifierD3, z, q1a.a(stytchTheme3.getButtonBorderRadius()), m31VarA3, null, null, null, xse.k(1692173347, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchButtonKt.StytchButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i10) {
                        a2aVar.getClass();
                        if ((i10 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        String str8 = str3;
                        boolean z2 = z;
                        StytchTheme stytchTheme4 = stytchTheme3;
                        c5c.b(str8, null, tcf.b(z2 ? stytchTheme4.getButtonTextColor() : stytchTheme4.getDisabledButtonTextColor()), 0L, null, 0L, null, 0L, 0, false, 0, 0, stytchTypography3.getButtonLabel(), composer2, 0, 0, 65530);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 896) | ((i3 >> 9) & 14) | 805306368, 480);
                ma5Var4 = ma5Var7;
                modifier2 = modifier6;
                str4 = str7;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new um2(modifier2, str4, z, ma5Var4, i, i2);
            }
        }
        i3 |= 48;
        str2 = str;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (qc5Var.h(z)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        i5 = i2 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                ma5Var2 = ma5Var;
                if (qc5Var.i(ma5Var2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i3 & 1171) == 1170) {
                if (i7 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i5 != 0) {
                    qc5Var.e0(2115184683);
                    objS = qc5Var.S();
                    if (objS == s43.a) {
                        objS = new xpb(i9);
                        qc5Var.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                final StytchTheme stytchTheme4 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography4 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD4 = m8b.d(modifier3, 1.0f);
                gq8 gq8Var4 = n31.a;
                m31 m31VarA4 = n31.a(tcf.b(stytchTheme4.getButtonBackgroundColor()), tcf.b(stytchTheme4.getButtonTextColor()), tcf.b(stytchTheme4.getDisabledButtonBackgroundColor()), tcf.b(stytchTheme4.getDisabledButtonTextColor()), qc5Var, 0);
                Modifier modifier7 = modifier3;
                ma5 ma5Var8 = ma5Var3;
                String str8 = str3;
                mze.a(ma5Var8, modifierD4, z, q1a.a(stytchTheme4.getButtonBorderRadius()), m31VarA4, null, null, null, xse.k(1692173347, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchButtonKt.StytchButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i10) {
                        a2aVar.getClass();
                        if ((i10 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        String str9 = str3;
                        boolean z2 = z;
                        StytchTheme stytchTheme5 = stytchTheme4;
                        c5c.b(str9, null, tcf.b(z2 ? stytchTheme5.getButtonTextColor() : stytchTheme5.getDisabledButtonTextColor()), 0L, null, 0L, null, 0L, 0, false, 0, 0, stytchTypography4.getButtonLabel(), composer2, 0, 0, 65530);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 896) | ((i3 >> 9) & 14) | 805306368, 480);
                ma5Var4 = ma5Var8;
                modifier2 = modifier7;
                str4 = str8;
            } else {
                if (i7 != 0) {
                    modifier3 = r08.b;
                } else {
                    modifier3 = modifier2;
                }
                if (i8 != 0) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                if (i5 != 0) {
                    qc5Var.e0(2115184683);
                    objS = qc5Var.S();
                    if (objS == s43.a) {
                        objS = new xpb(i9);
                        qc5Var.o0(objS);
                    }
                    ma5Var3 = (ma5) objS;
                    qc5Var.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                final StytchTheme stytchTheme5 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                final StytchTypography stytchTypography5 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                Modifier modifierD5 = m8b.d(modifier3, 1.0f);
                gq8 gq8Var5 = n31.a;
                m31 m31VarA5 = n31.a(tcf.b(stytchTheme5.getButtonBackgroundColor()), tcf.b(stytchTheme5.getButtonTextColor()), tcf.b(stytchTheme5.getDisabledButtonBackgroundColor()), tcf.b(stytchTheme5.getDisabledButtonTextColor()), qc5Var, 0);
                Modifier modifier8 = modifier3;
                ma5 ma5Var9 = ma5Var3;
                String str9 = str3;
                mze.a(ma5Var9, modifierD5, z, q1a.a(stytchTheme5.getButtonBorderRadius()), m31VarA5, null, null, null, xse.k(1692173347, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchButtonKt.StytchButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i10) {
                        a2aVar.getClass();
                        if ((i10 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        String str10 = str3;
                        boolean z2 = z;
                        StytchTheme stytchTheme6 = stytchTheme5;
                        c5c.b(str10, null, tcf.b(z2 ? stytchTheme6.getButtonTextColor() : stytchTheme6.getDisabledButtonTextColor()), 0L, null, 0L, null, 0L, 0, false, 0, 0, stytchTypography5.getButtonLabel(), composer2, 0, 0, 65530);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, (i3 & 896) | ((i3 >> 9) & 14) | 805306368, 480);
                ma5Var4 = ma5Var9;
                modifier2 = modifier8;
                str4 = str9;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new um2(modifier2, str4, z, ma5Var4, i, i2);
            }
        }
        i3 |= 3072;
        ma5Var2 = ma5Var;
        if ((i3 & 1171) == 1170) {
            if (i7 != 0) {
                modifier3 = r08.b;
            } else {
                modifier3 = modifier2;
            }
            if (i8 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (i5 != 0) {
                qc5Var.e0(2115184683);
                objS = qc5Var.S();
                if (objS == s43.a) {
                    objS = new xpb(i9);
                    qc5Var.o0(objS);
                }
                ma5Var3 = (ma5) objS;
                qc5Var.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            final StytchTheme stytchTheme6 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            final StytchTypography stytchTypography6 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            Modifier modifierD6 = m8b.d(modifier3, 1.0f);
            gq8 gq8Var6 = n31.a;
            m31 m31VarA6 = n31.a(tcf.b(stytchTheme6.getButtonBackgroundColor()), tcf.b(stytchTheme6.getButtonTextColor()), tcf.b(stytchTheme6.getDisabledButtonBackgroundColor()), tcf.b(stytchTheme6.getDisabledButtonTextColor()), qc5Var, 0);
            Modifier modifier9 = modifier3;
            ma5 ma5Var10 = ma5Var3;
            String str10 = str3;
            mze.a(ma5Var10, modifierD6, z, q1a.a(stytchTheme6.getButtonBorderRadius()), m31VarA6, null, null, null, xse.k(1692173347, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchButtonKt.StytchButton.2
                public final void invoke(a2a a2aVar, Composer composer2, int i10) {
                    a2aVar.getClass();
                    if ((i10 & 17) == 16) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    String str11 = str3;
                    boolean z2 = z;
                    StytchTheme stytchTheme7 = stytchTheme6;
                    c5c.b(str11, null, tcf.b(z2 ? stytchTheme7.getButtonTextColor() : stytchTheme7.getDisabledButtonTextColor()), 0L, null, 0L, null, 0L, 0, false, 0, 0, stytchTypography6.getButtonLabel(), composer2, 0, 0, 65530);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, (i3 & 896) | ((i3 >> 9) & 14) | 805306368, 480);
            ma5Var4 = ma5Var10;
            modifier2 = modifier9;
            str4 = str10;
        } else {
            if (i7 != 0) {
                modifier3 = r08.b;
            } else {
                modifier3 = modifier2;
            }
            if (i8 != 0) {
                str3 = "";
            } else {
                str3 = str2;
            }
            if (i5 != 0) {
                qc5Var.e0(2115184683);
                objS = qc5Var.S();
                if (objS == s43.a) {
                    objS = new xpb(i9);
                    qc5Var.o0(objS);
                }
                ma5Var3 = (ma5) objS;
                qc5Var.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            final StytchTheme stytchTheme7 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            final StytchTypography stytchTypography7 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            Modifier modifierD7 = m8b.d(modifier3, 1.0f);
            gq8 gq8Var7 = n31.a;
            m31 m31VarA7 = n31.a(tcf.b(stytchTheme7.getButtonBackgroundColor()), tcf.b(stytchTheme7.getButtonTextColor()), tcf.b(stytchTheme7.getDisabledButtonBackgroundColor()), tcf.b(stytchTheme7.getDisabledButtonTextColor()), qc5Var, 0);
            Modifier modifier10 = modifier3;
            ma5 ma5Var11 = ma5Var3;
            String str11 = str3;
            mze.a(ma5Var11, modifierD7, z, q1a.a(stytchTheme7.getButtonBorderRadius()), m31VarA7, null, null, null, xse.k(1692173347, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchButtonKt.StytchButton.2
                public final void invoke(a2a a2aVar, Composer composer2, int i10) {
                    a2aVar.getClass();
                    if ((i10 & 17) == 16) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    String str12 = str3;
                    boolean z2 = z;
                    StytchTheme stytchTheme8 = stytchTheme7;
                    c5c.b(str12, null, tcf.b(z2 ? stytchTheme8.getButtonTextColor() : stytchTheme8.getDisabledButtonTextColor()), 0L, null, 0L, null, 0L, 0, false, 0, 0, stytchTypography7.getButtonLabel(), composer2, 0, 0, 65530);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, (i3 & 896) | ((i3 >> 9) & 14) | 805306368, 480);
            ma5Var4 = ma5Var11;
            modifier2 = modifier10;
            str4 = str11;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new um2(modifier2, str4, z, ma5Var4, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchButton$lambda$2(Modifier modifier, String str, boolean z, ma5 ma5Var, int i, int i2, Composer composer, int i3) {
        StytchButton(modifier, str, z, ma5Var, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
