package com.stytch.sdk.ui.b2c.theme;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.b2c.data.StytchUIConfig;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.iic;
import defpackage.j48;
import defpackage.jjf;
import defpackage.ma5;
import defpackage.o0d;
import defpackage.q0d;
import defpackage.qc5;
import defpackage.qo1;
import defpackage.s43;
import defpackage.sm9;
import defpackage.we9;
import defpackage.xse;
import defpackage.xze;
import defpackage.ypb;
import defpackage.z86;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchThemeProviderKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x010d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0125  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:82:0x0167 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0169  */
    /* JADX WARN: Code duplicated, block: B:85:0x017c  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void StytchThemeProvider(boolean z, StytchUIConfig stytchUIConfig, final bb5 bb5Var, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        StytchUIConfig stytchUIConfig2;
        int i4;
        StytchTheme lightTheme;
        View view;
        Object objS;
        j48 j48Var;
        Object objS2;
        Object objS3;
        Object objS4;
        boolean z3;
        boolean zI;
        Object objS5;
        sm9 sm9VarU;
        stytchUIConfig.getClass();
        bb5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(845587854);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                z2 = z;
                int i5 = qc5Var.h(z2) ? 4 : 2;
                i3 = i5 | i;
            } else {
                z2 = z;
            }
            i3 = i5 | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                stytchUIConfig2 = stytchUIConfig;
                i3 |= qc5Var.i(stytchUIConfig2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (qc5Var.i(bb5Var)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & 147) == 146 || !qc5Var.G()) {
                qc5Var.a0();
                if ((i & 1) == 0 && !qc5Var.D()) {
                    qc5Var.Y();
                    if ((i2 & 1) != 0) {
                        i3 &= -15;
                    }
                } else if ((i2 & 1) != 0) {
                    if ((((Configuration) qc5Var.k(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i3 &= -15;
                }
                qc5Var.r();
                if (z2) {
                    lightTheme = stytchUIConfig2.getStyles().getDarkTheme();
                } else {
                    lightTheme = stytchUIConfig2.getStyles().getLightTheme();
                }
                view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
                qc5Var.e0(562492171);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    qc5Var.o0(lightTheme);
                    objS = lightTheme;
                }
                StytchTheme stytchTheme = (StytchTheme) objS;
                qc5Var.q(false);
                qc5Var.e0(562494162);
                objS2 = qc5Var.S();
                if (objS2 == j48Var) {
                    StytchTypography stytchTypography = new StytchTypography(null, null, null, null, null, null, 63, null);
                    qc5Var.o0(stytchTypography);
                    objS2 = stytchTypography;
                }
                StytchTypography stytchTypography2 = (StytchTypography) objS2;
                qc5Var.q(false);
                qc5Var.e0(562496468);
                objS3 = qc5Var.S();
                if (objS3 == j48Var) {
                    objS3 = stytchUIConfig2.getProductConfig();
                    qc5Var.o0(objS3);
                }
                StytchProductConfig stytchProductConfig = (StytchProductConfig) objS3;
                qc5Var.q(false);
                qc5Var.e0(562498836);
                objS4 = qc5Var.S();
                if (objS4 == j48Var) {
                    objS4 = stytchUIConfig2.getBootstrapData();
                    qc5Var.o0(objS4);
                }
                BootstrapData bootstrapData = (BootstrapData) objS4;
                qc5Var.q(false);
                qc5Var.e0(562500335);
                if (view.isInEditMode()) {
                    z3 = false;
                } else {
                    qc5Var.e0(562501724);
                    zI = ((((i3 & 14) ^ 6) <= 4 && qc5Var.h(z2)) || (i3 & 6) == 4) | qc5Var.i(view) | qc5Var.i(lightTheme);
                    objS5 = qc5Var.S();
                    if (zI || objS5 == j48Var) {
                        objS5 = new ypb(view, lightTheme, z2, 1);
                        qc5Var.o0(objS5);
                    }
                    z3 = false;
                    qc5Var.q(false);
                    xze.j((ma5) objS5, qc5Var);
                }
                qc5Var.q(z3);
                jjf.b(new we9[]{CompositionLocalProvidersKt.getLocalStytchTheme().a(stytchTheme), CompositionLocalProvidersKt.getLocalStytchTypography().a(stytchTypography2), CompositionLocalProvidersKt.getLocalStytchProductConfig().a(stytchProductConfig), CompositionLocalProvidersKt.getLocalStytchBootstrapData().a(bootstrapData)}, xse.k(964471374, new bb5() { // from class: com.stytch.sdk.ui.b2c.theme.StytchThemeProviderKt.StytchThemeProvider.2
                    public final void invoke(Composer composer2, int i6) {
                        if ((i6 & 3) == 2) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        bb5Var.invoke(composer2, 0);
                    }

                    @Override // defpackage.bb5
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, 56);
            } else {
                qc5Var.Y();
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new qo1(z2, stytchUIConfig, bb5Var, i, i2, 3);
            }
        }
        i3 |= 48;
        stytchUIConfig2 = stytchUIConfig;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (qc5Var.i(bb5Var)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & 147) == 146) {
            qc5Var.a0();
            if ((i & 1) == 0) {
                if ((i2 & 1) != 0) {
                    if ((((Configuration) qc5Var.k(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                if ((((Configuration) qc5Var.k(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i3 &= -15;
            }
            qc5Var.r();
            if (z2) {
                lightTheme = stytchUIConfig2.getStyles().getDarkTheme();
            } else {
                lightTheme = stytchUIConfig2.getStyles().getLightTheme();
            }
            view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
            qc5Var.e0(562492171);
            objS = qc5Var.S();
            j48Var = s43.a;
            if (objS == j48Var) {
                qc5Var.o0(lightTheme);
                objS = lightTheme;
            }
            StytchTheme stytchTheme2 = (StytchTheme) objS;
            qc5Var.q(false);
            qc5Var.e0(562494162);
            objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                StytchTypography stytchTypography3 = new StytchTypography(null, null, null, null, null, null, 63, null);
                qc5Var.o0(stytchTypography3);
                objS2 = stytchTypography3;
            }
            StytchTypography stytchTypography4 = (StytchTypography) objS2;
            qc5Var.q(false);
            qc5Var.e0(562496468);
            objS3 = qc5Var.S();
            if (objS3 == j48Var) {
                objS3 = stytchUIConfig2.getProductConfig();
                qc5Var.o0(objS3);
            }
            StytchProductConfig stytchProductConfig2 = (StytchProductConfig) objS3;
            qc5Var.q(false);
            qc5Var.e0(562498836);
            objS4 = qc5Var.S();
            if (objS4 == j48Var) {
                objS4 = stytchUIConfig2.getBootstrapData();
                qc5Var.o0(objS4);
            }
            BootstrapData bootstrapData2 = (BootstrapData) objS4;
            qc5Var.q(false);
            qc5Var.e0(562500335);
            if (view.isInEditMode()) {
                qc5Var.e0(562501724);
                zI = ((((i3 & 14) ^ 6) <= 4 && qc5Var.h(z2)) || (i3 & 6) == 4) | qc5Var.i(view) | qc5Var.i(lightTheme);
                objS5 = qc5Var.S();
                if (zI) {
                    objS5 = new ypb(view, lightTheme, z2, 1);
                    qc5Var.o0(objS5);
                } else {
                    objS5 = new ypb(view, lightTheme, z2, 1);
                    qc5Var.o0(objS5);
                }
                z3 = false;
                qc5Var.q(false);
                xze.j((ma5) objS5, qc5Var);
            } else {
                z3 = false;
            }
            qc5Var.q(z3);
            jjf.b(new we9[]{CompositionLocalProvidersKt.getLocalStytchTheme().a(stytchTheme2), CompositionLocalProvidersKt.getLocalStytchTypography().a(stytchTypography4), CompositionLocalProvidersKt.getLocalStytchProductConfig().a(stytchProductConfig2), CompositionLocalProvidersKt.getLocalStytchBootstrapData().a(bootstrapData2)}, xse.k(964471374, new bb5() { // from class: com.stytch.sdk.ui.b2c.theme.StytchThemeProviderKt.StytchThemeProvider.2
                public final void invoke(Composer composer2, int i6) {
                    if ((i6 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    bb5Var.invoke(composer2, 0);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, 56);
        } else {
            qc5Var.a0();
            if ((i & 1) == 0) {
                if ((i2 & 1) != 0) {
                    if ((((Configuration) qc5Var.k(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                if ((((Configuration) qc5Var.k(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i3 &= -15;
            }
            qc5Var.r();
            if (z2) {
                lightTheme = stytchUIConfig2.getStyles().getDarkTheme();
            } else {
                lightTheme = stytchUIConfig2.getStyles().getLightTheme();
            }
            view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
            qc5Var.e0(562492171);
            objS = qc5Var.S();
            j48Var = s43.a;
            if (objS == j48Var) {
                qc5Var.o0(lightTheme);
                objS = lightTheme;
            }
            StytchTheme stytchTheme3 = (StytchTheme) objS;
            qc5Var.q(false);
            qc5Var.e0(562494162);
            objS2 = qc5Var.S();
            if (objS2 == j48Var) {
                StytchTypography stytchTypography5 = new StytchTypography(null, null, null, null, null, null, 63, null);
                qc5Var.o0(stytchTypography5);
                objS2 = stytchTypography5;
            }
            StytchTypography stytchTypography6 = (StytchTypography) objS2;
            qc5Var.q(false);
            qc5Var.e0(562496468);
            objS3 = qc5Var.S();
            if (objS3 == j48Var) {
                objS3 = stytchUIConfig2.getProductConfig();
                qc5Var.o0(objS3);
            }
            StytchProductConfig stytchProductConfig3 = (StytchProductConfig) objS3;
            qc5Var.q(false);
            qc5Var.e0(562498836);
            objS4 = qc5Var.S();
            if (objS4 == j48Var) {
                objS4 = stytchUIConfig2.getBootstrapData();
                qc5Var.o0(objS4);
            }
            BootstrapData bootstrapData3 = (BootstrapData) objS4;
            qc5Var.q(false);
            qc5Var.e0(562500335);
            if (view.isInEditMode()) {
                qc5Var.e0(562501724);
                zI = ((((i3 & 14) ^ 6) <= 4 && qc5Var.h(z2)) || (i3 & 6) == 4) | qc5Var.i(view) | qc5Var.i(lightTheme);
                objS5 = qc5Var.S();
                if (zI) {
                    objS5 = new ypb(view, lightTheme, z2, 1);
                    qc5Var.o0(objS5);
                } else {
                    objS5 = new ypb(view, lightTheme, z2, 1);
                    qc5Var.o0(objS5);
                }
                z3 = false;
                qc5Var.q(false);
                xze.j((ma5) objS5, qc5Var);
            } else {
                z3 = false;
            }
            qc5Var.q(z3);
            jjf.b(new we9[]{CompositionLocalProvidersKt.getLocalStytchTheme().a(stytchTheme3), CompositionLocalProvidersKt.getLocalStytchTypography().a(stytchTypography6), CompositionLocalProvidersKt.getLocalStytchProductConfig().a(stytchProductConfig3), CompositionLocalProvidersKt.getLocalStytchBootstrapData().a(bootstrapData3)}, xse.k(964471374, new bb5() { // from class: com.stytch.sdk.ui.b2c.theme.StytchThemeProviderKt.StytchThemeProvider.2
                public final void invoke(Composer composer2, int i6) {
                    if ((i6 & 3) == 2) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    bb5Var.invoke(composer2, 0);
                }

                @Override // defpackage.bb5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, 56);
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new qo1(z2, stytchUIConfig, bb5Var, i, i2, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchThemeProvider$lambda$5$lambda$4(View view, StytchTheme stytchTheme, boolean z) {
        o0d o0dVar;
        Context context = view.getContext();
        context.getClass();
        Window window = ((Activity) context).getWindow();
        window.setStatusBarColor(stytchTheme.getBackgroundColor());
        z86 z86Var = new z86(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            o0dVar = new q0d(window, z86Var, 1);
        } else {
            o0dVar = i >= 30 ? new o0d(window, z86Var, 1) : new o0d(window, z86Var, 0);
        }
        o0dVar.j(z);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchThemeProvider$lambda$6(boolean z, StytchUIConfig stytchUIConfig, bb5 bb5Var, int i, int i2, Composer composer, int i3) {
        StytchThemeProvider(z, stytchUIConfig, bb5Var, composer, bc3.h(i | 1), i2);
        return iic.a;
    }
}
