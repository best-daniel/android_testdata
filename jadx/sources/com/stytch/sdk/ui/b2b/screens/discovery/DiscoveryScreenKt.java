package com.stytch.sdk.ui.b2b.screens.discovery;

import android.app.Activity;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import com.stytch.sdk.b2b.network.models.OrganizationData;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.b2b.components.LoadingViewKt;
import com.stytch.sdk.ui.b2b.data.DirectLoginForSingleMembershipOptions;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.data.SetActiveOrganization;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.extensions.DiscoveredOrganizationExtKt;
import com.stytch.sdk.ui.b2b.extensions.OrganizationDataExtKt;
import com.stytch.sdk.ui.b2b.screens.discovery.DiscoveryScreenKt;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchButtonKt;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bg3;
import defpackage.bjf;
import defpackage.bn4;
import defpackage.bx6;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.dmd;
import defpackage.ds0;
import defpackage.e50;
import defpackage.es0;
import defpackage.f63;
import defpackage.fte;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.hx0;
import defpackage.i1f;
import defpackage.i6c;
import defpackage.iic;
import defpackage.iof;
import defpackage.iw2;
import defpackage.ix0;
import defpackage.j48;
import defpackage.j5f;
import defpackage.js7;
import defpackage.jv2;
import defpackage.kjd;
import defpackage.kv2;
import defpackage.l43;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.my0;
import defpackage.n16;
import defpackage.n5e;
import defpackage.nr;
import defpackage.p2f;
import defpackage.paf;
import defpackage.pxe;
import defpackage.q1a;
import defpackage.q2b;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.se7;
import defpackage.sm9;
import defpackage.tc9;
import defpackage.tcf;
import defpackage.vo2;
import defpackage.w65;
import defpackage.wi2;
import defpackage.x30;
import defpackage.xbf;
import defpackage.xp6;
import defpackage.xu1;
import defpackage.xye;
import defpackage.xze;
import defpackage.y1a;
import defpackage.y53;
import defpackage.y68;
import defpackage.yg;
import defpackage.ykb;
import defpackage.z1a;
import defpackage.z74;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DiscoveryScreenKt {
    private static final void ArrowText(String str, Composer composer, int i) {
        int i2;
        String strI;
        qc5 qc5Var;
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(1788792656);
        if ((i & 6) == 0) {
            i2 = (qc5Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var2.G()) {
            qc5Var2.Y();
            qc5Var = qc5Var2;
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography = (StytchTypography) qc5Var2.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            if (DiscoveredOrganizationExtKt.getJitEligible().contains(str) || rg6.d(str, "pending_member")) {
                qc5Var2.e0(-2048406026);
                strI = j5f.i(qc5Var2, R.string.stytch_b2b_discovery_organization_arrow_join);
                qc5Var2.q(false);
            } else if (rg6.d(str, "invited_member")) {
                qc5Var2.e0(-2048277996);
                strI = j5f.i(qc5Var2, R.string.stytch_b2b_discovery_organization_arrow_invite);
                qc5Var2.q(false);
            } else {
                qc5Var2.e0(-2048179943);
                qc5Var2.q(false);
                strI = "";
            }
            qc5Var = qc5Var2;
            c5c.b(strI, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, i6c.a(stytchTypography.getBody(), tcf.b(stytchTheme.getPrimaryTextColor()), 0L, w65.X, null, null, 0L, 0, 0L, null, null, 16777210), qc5Var, 0, 0, 65534);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(str, i, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ArrowText$lambda$38(String str, int i, Composer composer, int i2) {
        ArrowText(str, composer, bc3.h(i | 1));
        return iic.a;
    }

    public static final void DiscoveryScreen(DiscoveryScreenViewModel discoveryScreenViewModel, Composer composer, int i) {
        int i2;
        y68 y68Var;
        discoveryScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1126482687);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(discoveryScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchB2BProductConfig stytchB2BProductConfig = (StytchB2BProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchB2BProductConfig());
            DirectLoginForSingleMembershipOptions directLoginForSingleMembership = stytchB2BProductConfig.getDirectLoginForSingleMembership();
            boolean z = directLoginForSingleMembership != null && directLoginForSingleMembership.getStatus();
            boolean createOrganizationEnabled = ((BootstrapData) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchBootstrapData())).getCreateOrganizationEnabled();
            Object objK = qc5Var.k(se7.a);
            objK.getClass();
            Activity activity = (Activity) objK;
            boolean z2 = createOrganizationEnabled && stytchB2BProductConfig.getDirectCreateOrganizationForNoMembership();
            y68 y68VarB = e50.b(discoveryScreenViewModel.getDiscoveryScreenState(), qc5Var);
            qc5Var.e0(-872045688);
            boolean zI = qc5Var.i(discoveryScreenViewModel);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (zI || objS == j48Var) {
                objS = new wi2(discoveryScreenViewModel, 15);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            fte.a(true, (ma5) objS, qc5Var, 6, 0);
            Boolean boolValueOf = Boolean.valueOf(z);
            List<DiscoveredOrganization> discoveredOrganizations = ((DiscoveryScreenState) y68VarB.getValue()).getDiscoveredOrganizations();
            qc5Var.e0(-872040354);
            boolean zG = qc5Var.g(y68VarB) | qc5Var.i(stytchB2BProductConfig) | qc5Var.h(z) | qc5Var.i(discoveryScreenViewModel) | qc5Var.i(activity);
            Object objS2 = qc5Var.S();
            if (zG || objS2 == j48Var) {
                y68Var = y68VarB;
                DiscoveryScreenKt$DiscoveryScreen$2$1 discoveryScreenKt$DiscoveryScreen$2$1 = new DiscoveryScreenKt$DiscoveryScreen$2$1(y68Var, stytchB2BProductConfig, z, discoveryScreenViewModel, activity, null);
                qc5Var.o0(discoveryScreenKt$DiscoveryScreen$2$1);
                objS2 = discoveryScreenKt$DiscoveryScreen$2$1;
            } else {
                y68Var = y68VarB;
            }
            qc5Var.q(false);
            xze.g(boolValueOf, discoveredOrganizations, (bb5) objS2, qc5Var);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            qc5Var.e0(-872026133);
            boolean zH = qc5Var.h(z2) | qc5Var.g(y68Var) | qc5Var.i(discoveryScreenViewModel);
            Object objS3 = qc5Var.S();
            if (zH || objS3 == j48Var) {
                objS3 = new DiscoveryScreenKt$DiscoveryScreen$3$1(z2, y68Var, discoveryScreenViewModel, null);
                qc5Var.o0(objS3);
            }
            qc5Var.q(false);
            xze.f((bb5) objS3, qc5Var, boolValueOf2);
            DiscoveryScreenState discoveryScreenState = (DiscoveryScreenState) y68Var.getValue();
            qc5Var.e0(-872016136);
            boolean zG2 = qc5Var.g(y68Var) | qc5Var.i(discoveryScreenViewModel);
            Object objS4 = qc5Var.S();
            if (zG2 || objS4 == j48Var) {
                objS4 = new DiscoveryScreenKt$DiscoveryScreen$4$1(y68Var, discoveryScreenViewModel);
                qc5Var.o0(objS4);
            }
            qc5Var.q(false);
            ma5 ma5Var = (ma5) ((xp6) objS4);
            qc5Var.e0(-872013577);
            boolean zI2 = qc5Var.i(discoveryScreenViewModel) | qc5Var.i(activity) | qc5Var.g(y68Var);
            Object objS5 = qc5Var.S();
            if (zI2 || objS5 == j48Var) {
                objS5 = new DiscoveryScreenKt$DiscoveryScreen$5$1(discoveryScreenViewModel, activity, y68Var);
                qc5Var.o0(objS5);
            }
            qc5Var.q(false);
            Function1 function1 = (Function1) ((xp6) objS5);
            qc5Var.e0(-872011834);
            boolean zI3 = qc5Var.i(discoveryScreenViewModel);
            Object objS6 = qc5Var.S();
            if (zI3 || objS6 == j48Var) {
                objS6 = new DiscoveryScreenKt$DiscoveryScreen$6$1(discoveryScreenViewModel);
                qc5Var.o0(objS6);
            }
            qc5Var.q(false);
            DiscoveryScreenComposable(discoveryScreenState, createOrganizationEnabled, ma5Var, function1, (Function1) ((xp6) objS6), qc5Var, 0, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(discoveryScreenViewModel, i, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DiscoveryScreen$handleDiscoveryOrganizationCreate(ykb ykbVar, DiscoveryScreenViewModel discoveryScreenViewModel) {
        if (((DiscoveryScreenState) ykbVar.getValue()).isCreating()) {
            return;
        }
        discoveryScreenViewModel.handle(DiscoveryScreenActions.CreateOrganization.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DiscoveryScreen$handleDiscoveryOrganizationStart(DiscoveryScreenViewModel discoveryScreenViewModel, Activity activity, ykb ykbVar, DiscoveredOrganization discoveredOrganization) {
        OrganizationData organization = discoveredOrganization.getOrganization();
        if (discoveredOrganization.getPrimaryRequired() == null) {
            if (((DiscoveryScreenState) ykbVar.getValue()).isExchanging()) {
                return;
            }
            discoveryScreenViewModel.handle(new DiscoveryScreenActions.ExchangeSessionForOrganization(organization.getOrganizationId()));
            return;
        }
        List<AllowedAuthMethods> allowedAuthMethods = discoveredOrganization.getPrimaryRequired().getAllowedAuthMethods();
        if (allowedAuthMethods == null) {
            allowedAuthMethods = bn4.a;
        }
        if (jv2.P(allowedAuthMethods) == AllowedAuthMethods.SSO && organization.getSsoDefaultConnectionId() != null) {
            discoveryScreenViewModel.handle(new DiscoveryScreenActions.StartSSO(activity, organization.getSsoDefaultConnectionId()));
        } else {
            discoveryScreenViewModel.dispatch$sdk_release(new SetActiveOrganization(OrganizationDataExtKt.toInternalOrganizationData(organization)));
            discoveryScreenViewModel.handle(new DiscoveryScreenActions.ExchangeSessionForOrganization(organization.getOrganizationId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreen$lambda$1$lambda$0(DiscoveryScreenViewModel discoveryScreenViewModel) {
        discoveryScreenViewModel.dispatch$sdk_release(ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreen$lambda$7(DiscoveryScreenViewModel discoveryScreenViewModel, int i, Composer composer, int i2) {
        DiscoveryScreen(discoveryScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:111:0x0209  */
    /* JADX WARN: Code duplicated, block: B:156:0x039f  */
    /* JADX WARN: Code duplicated, block: B:157:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:162:0x03be  */
    /* JADX WARN: Code duplicated, block: B:165:0x0471  */
    /* JADX WARN: Code duplicated, block: B:167:0x0479  */
    /* JADX WARN: Code duplicated, block: B:172:0x0497  */
    /* JADX WARN: Code duplicated, block: B:191:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:195:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:196:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:199:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:202:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:203:0x05da  */
    /* JADX WARN: Code duplicated, block: B:208:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:211:0x05fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:215:0x0622  */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00de  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:83:0x010c  */
    /* JADX WARN: Code duplicated, block: B:85:0x011c  */
    /* JADX WARN: Code duplicated, block: B:88:0x014d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:92:0x0166  */
    /* JADX WARN: Code duplicated, block: B:95:0x0177  */
    /* JADX WARN: Code duplicated, block: B:99:0x0193  */
    private static final void DiscoveryScreenComposable(final DiscoveryScreenState discoveryScreenState, final boolean z, ma5 ma5Var, Function1 function1, Function1 function2, Composer composer, final int i, final int i2) {
        int i3;
        ma5 ma5Var2;
        int i4;
        Function1 function3;
        int i5;
        int i6;
        Function1 function4;
        int i7;
        j48 j48Var;
        ma5 ma5Var3;
        Function1 function5;
        Function1 function6;
        StytchTheme stytchTheme;
        int iB;
        f63 f63Var;
        nr nrVar;
        nr nrVar2;
        int i8;
        final ma5 ma5Var4;
        final Function1 function7;
        final Function1 function8;
        Function1 function9;
        List<DiscoveredOrganization> discoveredOrganizations;
        int i9;
        int i10;
        boolean z2;
        Object objS;
        j48 j48Var2;
        Function1 function10;
        Object objS2;
        sm9 sm9VarU;
        qc5 qc5Var;
        final Function1 function11;
        final ma5 ma5Var5;
        final Function1 function12;
        ArrayList arrayList;
        int iB2;
        qc5 qc5Var2;
        int iB3;
        sm9 sm9VarU2;
        sm9 sm9VarU3;
        Object objS3;
        Object objS4;
        Object objS5;
        sm9 sm9VarU4;
        ds0 ds0Var = mm5.A1;
        qc5 qc5Var3 = (qc5) composer;
        qc5Var3.g0(-1438019715);
        int i11 = qc5Var3.S ? -qc5Var3.I.v : qc5Var3.G.i;
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (qc5Var3.i(discoveryScreenState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= qc5Var3.h(z) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 384) == 0) {
                ma5Var2 = ma5Var;
                i3 |= qc5Var3.i(ma5Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function1;
                    if (qc5Var3.i(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function2;
                        if (qc5Var3.i(function4)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 9363) == 9362 || !qc5Var3.G()) {
                        j48Var = s43.a;
                        if (i12 != 0) {
                            qc5Var3.e0(1351471524);
                            objS5 = qc5Var3.S();
                            if (objS5 == j48Var) {
                                objS5 = new vo2(25);
                                qc5Var3.o0(objS5);
                            }
                            ma5Var3 = (ma5) objS5;
                            qc5Var3.q(false);
                        } else {
                            ma5Var3 = ma5Var2;
                        }
                        if (i4 != 0) {
                            qc5Var3.e0(1351473988);
                            objS4 = qc5Var3.S();
                            if (objS4 == j48Var) {
                                objS4 = new bg3(14);
                                qc5Var3.o0(objS4);
                            }
                            function5 = (Function1) objS4;
                            qc5Var3.q(false);
                        } else {
                            function5 = function3;
                        }
                        if (i6 != 0) {
                            qc5Var3.e0(1351475684);
                            objS3 = qc5Var3.S();
                            if (objS3 == j48Var) {
                                objS3 = new bg3(13);
                                qc5Var3.o0(objS3);
                            }
                            function6 = (Function1) objS3;
                            qc5Var3.q(false);
                        } else {
                            function6 = function4;
                        }
                        stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        x30 x30Var = kjd.c;
                        iw2 iw2VarA = hw2.a(x30Var, ds0Var, qc5Var3, 0);
                        iB = cjf.b(qc5Var3);
                        gx8 gx8VarM = qc5Var3.m();
                        r08 r08Var = r08.b;
                        Modifier modifierF = gjf.f(qc5Var3, r08Var);
                        m43.r.getClass();
                        f63Var = l43.b;
                        qc5Var3.i0();
                        if (qc5Var3.S) {
                            qc5Var3.l(f63Var);
                        } else {
                            qc5Var3.r0();
                        }
                        nrVar = l43.f;
                        bjf.j(nrVar, qc5Var3, iw2VarA);
                        nr nrVar3 = l43.e;
                        bjf.j(nrVar3, qc5Var3, gx8VarM);
                        nr nrVar4 = l43.g;
                        if (qc5Var3.S) {
                            nrVar2 = nrVar;
                        } else {
                            nrVar2 = nrVar;
                            if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                            }
                            nr nrVar5 = l43.d;
                            bjf.j(nrVar5, qc5Var3, modifierF);
                            qc5Var3.e0(1630153048);
                            qc5Var3.e0(1022413369);
                            if (discoveryScreenState.isExchanging()) {
                                m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                                qc5Var3.x(i11);
                                sm9VarU3 = qc5Var3.u();
                                if (sm9VarU3 != null) {
                                    final ma5 ma5Var6 = ma5Var3;
                                    final int i13 = 0;
                                    final Function1 function13 = function5;
                                    final Function1 function14 = function6;
                                    sm9VarU3.d = new bb5() { // from class: x74
                                        @Override // defpackage.bb5
                                        public final Object invoke(Object obj, Object obj2) {
                                            switch (i13) {
                                                case 0:
                                                    int iIntValue = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var6, function13, function14, i, i2, (Composer) obj, iIntValue);
                                                case 1:
                                                    int iIntValue2 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var6, function13, function14, i, i2, (Composer) obj, iIntValue2);
                                                case 2:
                                                    int iIntValue3 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var6, function13, function14, i, i2, (Composer) obj, iIntValue3);
                                                default:
                                                    int iIntValue4 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var6, function13, function14, i, i2, (Composer) obj, iIntValue4);
                                            }
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            i8 = i3;
                            ma5Var4 = ma5Var3;
                            function7 = function5;
                            qc5Var3.q(false);
                            qc5Var3.e0(1022417525);
                            if (discoveryScreenState.isCreating()) {
                                LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                                qc5Var3.x(i11);
                                sm9VarU2 = qc5Var3.u();
                                if (sm9VarU2 != null) {
                                    final int i14 = 1;
                                    final Function1 function15 = function6;
                                    sm9VarU2.d = new bb5() { // from class: x74
                                        @Override // defpackage.bb5
                                        public final Object invoke(Object obj, Object obj2) {
                                            switch (i14) {
                                                case 0:
                                                    int iIntValue = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function15, i, i2, (Composer) obj, iIntValue);
                                                case 1:
                                                    int iIntValue2 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function15, i, i2, (Composer) obj, iIntValue2);
                                                case 2:
                                                    int iIntValue3 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function15, i, i2, (Composer) obj, iIntValue3);
                                                default:
                                                    int iIntValue4 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function15, i, i2, (Composer) obj, iIntValue4);
                                            }
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            function8 = function7;
                            function9 = function6;
                            qc5Var3.q(false);
                            qc5Var3.e0(1022421888);
                            discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                            if (discoveredOrganizations != null || discoveredOrganizations.isEmpty()) {
                                i9 = 1;
                                EmailState emailState = discoveryScreenState.getEmailState();
                                qc5Var3.e0(1022430648);
                                i10 = i8 & 57344;
                                if (i10 == 16384) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                objS = qc5Var3.S();
                                if (!z2) {
                                    j48Var2 = j48Var;
                                    if (objS == j48Var2) {
                                        function10 = function9;
                                    }
                                    ma5 ma5Var7 = (ma5) objS;
                                    qc5Var3.q(false);
                                    qc5Var3.e0(1022433333);
                                    i9 = i10 != 16384 ? 0 : 1;
                                    objS2 = qc5Var3.S();
                                    if (i9 == 0 || objS2 == j48Var2) {
                                        objS2 = new xu1(2, function10);
                                        qc5Var3.o0(objS2);
                                    }
                                    qc5Var3.q(false);
                                    NoOrganizationsDiscovered(emailState, z, ma5Var7, (ma5) objS2, qc5Var3, i8 & 112);
                                    qc5Var3.x(i11);
                                    sm9VarU = qc5Var3.u();
                                    if (sm9VarU != null) {
                                        final int i15 = 2;
                                        final Function1 function16 = function10;
                                        sm9VarU.d = new bb5() { // from class: x74
                                            @Override // defpackage.bb5
                                            public final Object invoke(Object obj, Object obj2) {
                                                switch (i15) {
                                                    case 0:
                                                        int iIntValue = ((Integer) obj2).intValue();
                                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function16, i, i2, (Composer) obj, iIntValue);
                                                    case 1:
                                                        int iIntValue2 = ((Integer) obj2).intValue();
                                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function16, i, i2, (Composer) obj, iIntValue2);
                                                    case 2:
                                                        int iIntValue3 = ((Integer) obj2).intValue();
                                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function16, i, i2, (Composer) obj, iIntValue3);
                                                    default:
                                                        int iIntValue4 = ((Integer) obj2).intValue();
                                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function16, i, i2, (Composer) obj, iIntValue4);
                                                }
                                            }
                                        };
                                        return;
                                    }
                                    return;
                                }
                                j48Var2 = j48Var;
                                function10 = function9;
                                objS = new xu1(i9, function10);
                                qc5Var3.o0(objS);
                                ma5 ma5Var8 = (ma5) objS;
                                qc5Var3.q(false);
                                qc5Var3.e0(1022433333);
                                if (i10 != 16384) {
                                }
                                objS2 = qc5Var3.S();
                                if (i9 == 0) {
                                    objS2 = new xu1(2, function10);
                                    qc5Var3.o0(objS2);
                                } else {
                                    objS2 = new xu1(2, function10);
                                    qc5Var3.o0(objS2);
                                }
                                qc5Var3.q(false);
                                NoOrganizationsDiscovered(emailState, z, ma5Var8, (ma5) objS2, qc5Var3, i8 & 112);
                                qc5Var3.x(i11);
                                sm9VarU = qc5Var3.u();
                                if (sm9VarU != null) {
                                    final int i16 = 2;
                                    final Function1 function17 = function10;
                                    sm9VarU.d = new bb5() { // from class: x74
                                        @Override // defpackage.bb5
                                        public final Object invoke(Object obj, Object obj2) {
                                            switch (i16) {
                                                case 0:
                                                    int iIntValue = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function17, i, i2, (Composer) obj, iIntValue);
                                                case 1:
                                                    int iIntValue2 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function17, i, i2, (Composer) obj, iIntValue2);
                                                case 2:
                                                    int iIntValue3 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function17, i, i2, (Composer) obj, iIntValue3);
                                                default:
                                                    int iIntValue4 = ((Integer) obj2).intValue();
                                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function17, i, i2, (Composer) obj, iIntValue4);
                                            }
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            qc5Var3.q(false);
                            qc5Var3.e0(1022436757);
                            boolean z3 = (i8 & 57344) == 16384;
                            Object objS6 = qc5Var3.S();
                            int i17 = 3;
                            if (z3 || objS6 == j48Var) {
                                objS6 = new xu1(i17, function9);
                                qc5Var3.o0(objS6);
                            }
                            qc5Var3.q(false);
                            BackButtonKt.BackButton((ma5) objS6, qc5Var3, 0);
                            nr nrVar6 = nrVar2;
                            Function1 function18 = function9;
                            int i18 = i8;
                            r08 r08Var2 = r08Var;
                            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var3, R.string.stytch_b2b_discovery_title), 1, null, qc5Var3, 0, 9);
                            float f = 1.0f;
                            Modifier modifierD = m8b.d(r08Var2, 1.0f);
                            iw2 iw2VarA2 = hw2.a(x30Var, ds0Var, qc5Var3, 0);
                            int iB4 = cjf.b(qc5Var3);
                            gx8 gx8VarM2 = qc5Var3.m();
                            Modifier modifierF2 = gjf.f(qc5Var3, modifierD);
                            qc5Var3.i0();
                            if (qc5Var3.S) {
                                qc5Var3.l(f63Var);
                            } else {
                                qc5Var3.r0();
                            }
                            bjf.j(nrVar6, qc5Var3, iw2VarA2);
                            bjf.j(nrVar3, qc5Var3, gx8VarM2);
                            if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB4))) {
                                hh3.v(iB4, qc5Var3, iB4, nrVar4);
                            }
                            bjf.j(nrVar5, qc5Var3, modifierF2);
                            qc5Var3.e0(-629495944);
                            List<DiscoveredOrganization> discoveredOrganizations2 = discoveryScreenState.getDiscoveredOrganizations();
                            ArrayList arrayList2 = new ArrayList(kv2.d(discoveredOrganizations2, 10));
                            for (DiscoveredOrganization discoveredOrganization : discoveredOrganizations2) {
                                Modifier modifierD2 = m8b.d(r08Var2, f);
                                qc5Var3.e0(-809481509);
                                boolean zI = ((i18 & 7168) == 2048) | qc5Var3.i(discoveredOrganization);
                                Object objS7 = qc5Var3.S();
                                if (zI || objS7 == j48Var) {
                                    objS7 = new y53(9, function8, discoveredOrganization);
                                    qc5Var3.o0(objS7);
                                }
                                qc5Var3.q(false);
                                Modifier modifierC = pxe.c(n5e.d(modifierD2, (ma5) objS7), f, tcf.b(stytchTheme.getInputBorderColor()), q1a.a(stytchTheme.getInputBorderRadius()));
                                es0 es0Var = mm5.y1;
                                z1a z1aVarA = y1a.a(kjd.f, es0Var, qc5Var3, 54);
                                int iB5 = cjf.b(qc5Var3);
                                gx8 gx8VarM3 = qc5Var3.m();
                                Modifier modifierF3 = gjf.f(qc5Var3, modifierC);
                                m43.r.getClass();
                                f63 f63Var2 = l43.b;
                                qc5Var3.i0();
                                if (qc5Var3.S) {
                                    qc5Var3.l(f63Var2);
                                } else {
                                    qc5Var3.r0();
                                }
                                nr nrVar7 = l43.f;
                                bjf.j(nrVar7, qc5Var3, z1aVarA);
                                nr nrVar8 = l43.e;
                                bjf.j(nrVar8, qc5Var3, gx8VarM3);
                                nr nrVar9 = l43.g;
                                if (qc5Var3.S) {
                                    arrayList = arrayList2;
                                } else {
                                    arrayList = arrayList2;
                                    if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB5))) {
                                    }
                                    nr nrVar10 = l43.d;
                                    bjf.j(nrVar10, qc5Var3, modifierF3);
                                    bx6 bx6Var = new bx6(0.9f, true);
                                    z1a z1aVarA2 = y1a.a(kjd.a, es0Var, qc5Var3, 48);
                                    iB2 = cjf.b(qc5Var3);
                                    gx8 gx8VarM4 = qc5Var3.m();
                                    Modifier modifierF4 = gjf.f(qc5Var3, bx6Var);
                                    qc5Var3.i0();
                                    Function1 function19 = function8;
                                    if (qc5Var3.S) {
                                        qc5Var3.l(f63Var2);
                                    } else {
                                        qc5Var3.r0();
                                    }
                                    bjf.j(nrVar7, qc5Var3, z1aVarA2);
                                    bjf.j(nrVar8, qc5Var3, gx8VarM4);
                                    if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB2))) {
                                        hh3.v(iB2, qc5Var3, iB2, nrVar9);
                                    }
                                    bjf.j(nrVar10, qc5Var3, modifierF4);
                                    Logo(discoveredOrganization.getOrganization().getOrganizationName(), discoveredOrganization.getOrganization().getOrganizationLogoUrl(), qc5Var3, 0);
                                    r08 r08Var3 = r08Var2;
                                    Modifier modifierL = xbf.l(r08Var3, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                                    Function1 function20 = function18;
                                    qc5Var2 = qc5Var3;
                                    int i19 = i18;
                                    j48 j48Var3 = j48Var;
                                    x30 x30Var2 = x30Var;
                                    ArrayList arrayList3 = arrayList;
                                    ds0 ds0Var2 = ds0Var;
                                    c5c.b(discoveredOrganization.getOrganization().getOrganizationName(), modifierL, tcf.b(stytchTheme.getPrimaryTextColor()), 0L, null, 0L, null, 0L, 2, false, 2, 0, null, qc5Var2, 48, 3120, 120824);
                                    qc5Var2.q(true);
                                    z1a z1aVarA3 = y1a.a(kjd.b, es0Var, qc5Var2, 54);
                                    iB3 = cjf.b(qc5Var2);
                                    gx8 gx8VarM5 = qc5Var2.m();
                                    r08Var2 = r08Var3;
                                    Modifier modifierF5 = gjf.f(qc5Var2, r08Var2);
                                    qc5Var2.i0();
                                    if (qc5Var2.S) {
                                        qc5Var2.l(f63Var2);
                                    } else {
                                        qc5Var2.r0();
                                    }
                                    bjf.j(nrVar7, qc5Var2, z1aVarA3);
                                    bjf.j(nrVar8, qc5Var2, gx8VarM5);
                                    if (qc5Var2.S || !rg6.d(qc5Var2.S(), Integer.valueOf(iB3))) {
                                        hh3.v(iB3, qc5Var2, iB3, nrVar9);
                                    }
                                    bjf.j(nrVar10, qc5Var2, modifierF5);
                                    ArrowText(discoveredOrganization.getMembership().getType(), qc5Var2, 0);
                                    n16.a(p2f.b(), null, null, tcf.b(stytchTheme.getPrimaryTextColor()), qc5Var2, 48, 4);
                                    qc5Var3 = qc5Var2;
                                    qc5Var3.q(true);
                                    qc5Var3.q(true);
                                    i1f.a(qc5Var3, m8b.f(r08Var2, 8.0f));
                                    arrayList3.add(iic.a);
                                    arrayList2 = arrayList3;
                                    ds0Var = ds0Var2;
                                    function8 = function19;
                                    i18 = i19;
                                    function18 = function20;
                                    x30Var = x30Var2;
                                    j48Var = j48Var3;
                                    f = 1.0f;
                                }
                                hh3.v(iB5, qc5Var3, iB5, nrVar9);
                                nr nrVar11 = l43.d;
                                bjf.j(nrVar11, qc5Var3, modifierF3);
                                bx6 bx6Var2 = new bx6(0.9f, true);
                                z1a z1aVarA4 = y1a.a(kjd.a, es0Var, qc5Var3, 48);
                                iB2 = cjf.b(qc5Var3);
                                gx8 gx8VarM6 = qc5Var3.m();
                                Modifier modifierF6 = gjf.f(qc5Var3, bx6Var2);
                                qc5Var3.i0();
                                Function1 function110 = function8;
                                if (qc5Var3.S) {
                                    qc5Var3.l(f63Var2);
                                } else {
                                    qc5Var3.r0();
                                }
                                bjf.j(nrVar7, qc5Var3, z1aVarA4);
                                bjf.j(nrVar8, qc5Var3, gx8VarM6);
                                if (qc5Var3.S) {
                                    hh3.v(iB2, qc5Var3, iB2, nrVar9);
                                } else {
                                    hh3.v(iB2, qc5Var3, iB2, nrVar9);
                                }
                                bjf.j(nrVar11, qc5Var3, modifierF6);
                                Logo(discoveredOrganization.getOrganization().getOrganizationName(), discoveredOrganization.getOrganization().getOrganizationLogoUrl(), qc5Var3, 0);
                                r08 r08Var4 = r08Var2;
                                Modifier modifierL2 = xbf.l(r08Var4, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                                Function1 function21 = function18;
                                qc5Var2 = qc5Var3;
                                int i110 = i18;
                                j48 j48Var4 = j48Var;
                                x30 x30Var3 = x30Var;
                                ArrayList arrayList4 = arrayList;
                                ds0 ds0Var3 = ds0Var;
                                c5c.b(discoveredOrganization.getOrganization().getOrganizationName(), modifierL2, tcf.b(stytchTheme.getPrimaryTextColor()), 0L, null, 0L, null, 0L, 2, false, 2, 0, null, qc5Var2, 48, 3120, 120824);
                                qc5Var2.q(true);
                                z1a z1aVarA5 = y1a.a(kjd.b, es0Var, qc5Var2, 54);
                                iB3 = cjf.b(qc5Var2);
                                gx8 gx8VarM7 = qc5Var2.m();
                                r08Var2 = r08Var4;
                                Modifier modifierF7 = gjf.f(qc5Var2, r08Var2);
                                qc5Var2.i0();
                                if (qc5Var2.S) {
                                    qc5Var2.l(f63Var2);
                                } else {
                                    qc5Var2.r0();
                                }
                                bjf.j(nrVar7, qc5Var2, z1aVarA5);
                                bjf.j(nrVar8, qc5Var2, gx8VarM7);
                                if (qc5Var2.S) {
                                    hh3.v(iB3, qc5Var2, iB3, nrVar9);
                                } else {
                                    hh3.v(iB3, qc5Var2, iB3, nrVar9);
                                }
                                bjf.j(nrVar11, qc5Var2, modifierF7);
                                ArrowText(discoveredOrganization.getMembership().getType(), qc5Var2, 0);
                                n16.a(p2f.b(), null, null, tcf.b(stytchTheme.getPrimaryTextColor()), qc5Var2, 48, 4);
                                qc5Var3 = qc5Var2;
                                qc5Var3.q(true);
                                qc5Var3.q(true);
                                i1f.a(qc5Var3, m8b.f(r08Var2, 8.0f));
                                arrayList4.add(iic.a);
                                arrayList2 = arrayList4;
                                ds0Var = ds0Var3;
                                function8 = function110;
                                i18 = i110;
                                function18 = function21;
                                x30Var = x30Var3;
                                j48Var = j48Var4;
                                f = 1.0f;
                            }
                            ds0 ds0Var4 = ds0Var;
                            Function1 function22 = function8;
                            int i20 = i18;
                            x30 x30Var4 = x30Var;
                            Function1 function23 = function18;
                            qc5Var3.q(false);
                            qc5Var3.q(true);
                            qc5Var3.e0(1022510837);
                            if (z) {
                                iw2 iw2VarA3 = hw2.a(x30Var4, ds0Var4, qc5Var3, 0);
                                int iB6 = cjf.b(qc5Var3);
                                gx8 gx8VarM8 = qc5Var3.m();
                                Modifier modifierF8 = gjf.f(qc5Var3, r08Var2);
                                m43.r.getClass();
                                f63 f63Var3 = l43.b;
                                qc5Var3.i0();
                                if (qc5Var3.S) {
                                    qc5Var3.l(f63Var3);
                                } else {
                                    qc5Var3.r0();
                                }
                                bjf.j(l43.f, qc5Var3, iw2VarA3);
                                bjf.j(l43.e, qc5Var3, gx8VarM8);
                                nr nrVar12 = l43.g;
                                if (qc5Var3.S || !rg6.d(qc5Var3.S(), Integer.valueOf(iB6))) {
                                    hh3.v(iB6, qc5Var3, iB6, nrVar12);
                                }
                                bjf.j(l43.d, qc5Var3, modifierF8);
                                i1f.a(qc5Var3, m8b.f(r08Var2, 8.0f));
                                iof.a(new bx6(1.0f, true), 1.0f, tcf.b(stytchTheme.getDisabledTextColor()), qc5Var3, 48, 0);
                                i1f.a(qc5Var3, m8b.f(r08Var2, 8.0f));
                                StytchButtonKt.StytchButton(null, j5f.i(qc5Var3, R.string.stytch_b2b_button_create_an_organization), true, ma5Var4, qc5Var3, ((i20 << 3) & 7168) | 384, 1);
                                qc5Var3.q(true);
                            }
                            hh3.x(qc5Var3, false, false, true);
                            qc5Var = qc5Var3;
                            function11 = function22;
                            ma5Var5 = ma5Var4;
                            function12 = function23;
                        }
                        hh3.v(iB, qc5Var3, iB, nrVar4);
                        nr nrVar13 = l43.d;
                        bjf.j(nrVar13, qc5Var3, modifierF);
                        qc5Var3.e0(1630153048);
                        qc5Var3.e0(1022413369);
                        if (discoveryScreenState.isExchanging()) {
                            m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU3 = qc5Var3.u();
                            if (sm9VarU3 != null) {
                                final ma5 ma5Var9 = ma5Var3;
                                final int i111 = 0;
                                final Function1 function111 = function5;
                                final Function1 function112 = function6;
                                sm9VarU3.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i111) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var9, function111, function112, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var9, function111, function112, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var9, function111, function112, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var9, function111, function112, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i8 = i3;
                        ma5Var4 = ma5Var3;
                        function7 = function5;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022417525);
                        if (discoveryScreenState.isCreating()) {
                            LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU2 = qc5Var3.u();
                            if (sm9VarU2 != null) {
                                final int i112 = 1;
                                final Function1 function113 = function6;
                                sm9VarU2.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i112) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function113, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function113, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function113, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function113, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        function8 = function7;
                        function9 = function6;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022421888);
                        discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                        if (discoveredOrganizations != null) {
                        }
                        i9 = 1;
                        EmailState emailState2 = discoveryScreenState.getEmailState();
                        qc5Var3.e0(1022430648);
                        i10 = i8 & 57344;
                        if (i10 == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS = qc5Var3.S();
                        if (!z2) {
                            j48Var2 = j48Var;
                            if (objS == j48Var2) {
                                function10 = function9;
                            }
                            ma5 ma5Var10 = (ma5) objS;
                            qc5Var3.q(false);
                            qc5Var3.e0(1022433333);
                            if (i10 != 16384) {
                            }
                            objS2 = qc5Var3.S();
                            if (i9 == 0) {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            } else {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            }
                            qc5Var3.q(false);
                            NoOrganizationsDiscovered(emailState2, z, ma5Var10, (ma5) objS2, qc5Var3, i8 & 112);
                            qc5Var3.x(i11);
                            sm9VarU = qc5Var3.u();
                            if (sm9VarU != null) {
                                final int i113 = 2;
                                final Function1 function114 = function10;
                                sm9VarU.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i113) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function114, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function114, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function114, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function114, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        j48Var2 = j48Var;
                        function10 = function9;
                        objS = new xu1(i9, function10);
                        qc5Var3.o0(objS);
                        ma5 ma5Var11 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState2, z, ma5Var11, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i114 = 2;
                            final Function1 function115 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i114) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function115, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function115, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function115, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function115, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    qc5Var3.Y();
                    qc5Var = qc5Var3;
                    ma5Var5 = ma5Var2;
                    function11 = function3;
                    function12 = function4;
                    sm9VarU4 = qc5Var.u();
                    if (sm9VarU4 != null) {
                        final int i21 = 3;
                        sm9VarU4.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i21) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                    }
                }
                i3 |= 24576;
                function4 = function2;
                if ((i3 & 9363) == 9362) {
                    j48Var = s43.a;
                    if (i12 != 0) {
                        qc5Var3.e0(1351471524);
                        objS5 = qc5Var3.S();
                        if (objS5 == j48Var) {
                            objS5 = new vo2(25);
                            qc5Var3.o0(objS5);
                        }
                        ma5Var3 = (ma5) objS5;
                        qc5Var3.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        qc5Var3.e0(1351473988);
                        objS4 = qc5Var3.S();
                        if (objS4 == j48Var) {
                            objS4 = new bg3(14);
                            qc5Var3.o0(objS4);
                        }
                        function5 = (Function1) objS4;
                        qc5Var3.q(false);
                    } else {
                        function5 = function3;
                    }
                    if (i6 != 0) {
                        qc5Var3.e0(1351475684);
                        objS3 = qc5Var3.S();
                        if (objS3 == j48Var) {
                            objS3 = new bg3(13);
                            qc5Var3.o0(objS3);
                        }
                        function6 = (Function1) objS3;
                        qc5Var3.q(false);
                    } else {
                        function6 = function4;
                    }
                    stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    x30 x30Var5 = kjd.c;
                    iw2 iw2VarA4 = hw2.a(x30Var5, ds0Var, qc5Var3, 0);
                    iB = cjf.b(qc5Var3);
                    gx8 gx8VarM9 = qc5Var3.m();
                    r08 r08Var5 = r08.b;
                    Modifier modifierF9 = gjf.f(qc5Var3, r08Var5);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    nrVar = l43.f;
                    bjf.j(nrVar, qc5Var3, iw2VarA4);
                    nr nrVar14 = l43.e;
                    bjf.j(nrVar14, qc5Var3, gx8VarM9);
                    nr nrVar15 = l43.g;
                    if (qc5Var3.S) {
                        nrVar2 = nrVar;
                        if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                        }
                        nr nrVar16 = l43.d;
                        bjf.j(nrVar16, qc5Var3, modifierF9);
                        qc5Var3.e0(1630153048);
                        qc5Var3.e0(1022413369);
                        if (discoveryScreenState.isExchanging()) {
                            m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU3 = qc5Var3.u();
                            if (sm9VarU3 != null) {
                                final ma5 ma5Var12 = ma5Var3;
                                final int i115 = 0;
                                final Function1 function116 = function5;
                                final Function1 function117 = function6;
                                sm9VarU3.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i115) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var12, function116, function117, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var12, function116, function117, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var12, function116, function117, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var12, function116, function117, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i8 = i3;
                        ma5Var4 = ma5Var3;
                        function7 = function5;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022417525);
                        if (discoveryScreenState.isCreating()) {
                            LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU2 = qc5Var3.u();
                            if (sm9VarU2 != null) {
                                final int i116 = 1;
                                final Function1 function118 = function6;
                                sm9VarU2.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i116) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function118, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function118, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function118, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function118, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        function8 = function7;
                        function9 = function6;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022421888);
                        discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                        if (discoveredOrganizations != null) {
                        }
                        i9 = 1;
                        EmailState emailState3 = discoveryScreenState.getEmailState();
                        qc5Var3.e0(1022430648);
                        i10 = i8 & 57344;
                        if (i10 == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS = qc5Var3.S();
                        if (!z2) {
                            j48Var2 = j48Var;
                            if (objS == j48Var2) {
                                function10 = function9;
                            }
                            ma5 ma5Var13 = (ma5) objS;
                            qc5Var3.q(false);
                            qc5Var3.e0(1022433333);
                            if (i10 != 16384) {
                            }
                            objS2 = qc5Var3.S();
                            if (i9 == 0) {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            } else {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            }
                            qc5Var3.q(false);
                            NoOrganizationsDiscovered(emailState3, z, ma5Var13, (ma5) objS2, qc5Var3, i8 & 112);
                            qc5Var3.x(i11);
                            sm9VarU = qc5Var3.u();
                            if (sm9VarU != null) {
                                final int i117 = 2;
                                final Function1 function119 = function10;
                                sm9VarU.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i117) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function119, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function119, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function119, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function119, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        j48Var2 = j48Var;
                        function10 = function9;
                        objS = new xu1(i9, function10);
                        qc5Var3.o0(objS);
                        ma5 ma5Var14 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState3, z, ma5Var14, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i118 = 2;
                            final Function1 function1110 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i118) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1110, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1110, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1110, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1110, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    nrVar2 = nrVar;
                    hh3.v(iB, qc5Var3, iB, nrVar15);
                    nr nrVar17 = l43.d;
                    bjf.j(nrVar17, qc5Var3, modifierF9);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var15 = ma5Var3;
                            final int i119 = 0;
                            final Function1 function1111 = function5;
                            final Function1 function1112 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i119) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var15, function1111, function1112, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var15, function1111, function1112, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var15, function1111, function1112, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var15, function1111, function1112, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i1110 = 1;
                            final Function1 function1113 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i1110) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1113, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1113, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1113, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1113, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState4 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var16 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState4, z, ma5Var16, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i1111 = 2;
                            final Function1 function1114 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i1111) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1114, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1114, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1114, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1114, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var17 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState4, z, ma5Var17, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1112 = 2;
                        final Function1 function1115 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1112) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1115, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1115, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1115, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1115, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var = s43.a;
                if (i12 != 0) {
                    qc5Var3.e0(1351471524);
                    objS5 = qc5Var3.S();
                    if (objS5 == j48Var) {
                        objS5 = new vo2(25);
                        qc5Var3.o0(objS5);
                    }
                    ma5Var3 = (ma5) objS5;
                    qc5Var3.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    qc5Var3.e0(1351473988);
                    objS4 = qc5Var3.S();
                    if (objS4 == j48Var) {
                        objS4 = new bg3(14);
                        qc5Var3.o0(objS4);
                    }
                    function5 = (Function1) objS4;
                    qc5Var3.q(false);
                } else {
                    function5 = function3;
                }
                if (i6 != 0) {
                    qc5Var3.e0(1351475684);
                    objS3 = qc5Var3.S();
                    if (objS3 == j48Var) {
                        objS3 = new bg3(13);
                        qc5Var3.o0(objS3);
                    }
                    function6 = (Function1) objS3;
                    qc5Var3.q(false);
                } else {
                    function6 = function4;
                }
                stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                x30 x30Var6 = kjd.c;
                iw2 iw2VarA5 = hw2.a(x30Var6, ds0Var, qc5Var3, 0);
                iB = cjf.b(qc5Var3);
                gx8 gx8VarM10 = qc5Var3.m();
                r08 r08Var6 = r08.b;
                Modifier modifierF10 = gjf.f(qc5Var3, r08Var6);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var3, iw2VarA5);
                nr nrVar18 = l43.e;
                bjf.j(nrVar18, qc5Var3, gx8VarM10);
                nr nrVar19 = l43.g;
                if (qc5Var3.S) {
                    nrVar2 = nrVar;
                    if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                    }
                    nr nrVar110 = l43.d;
                    bjf.j(nrVar110, qc5Var3, modifierF10);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var18 = ma5Var3;
                            final int i1113 = 0;
                            final Function1 function1116 = function5;
                            final Function1 function1117 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i1113) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var18, function1116, function1117, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var18, function1116, function1117, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var18, function1116, function1117, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var18, function1116, function1117, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i1114 = 1;
                            final Function1 function1118 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i1114) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1118, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1118, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1118, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1118, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState5 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var19 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState5, z, ma5Var19, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i1115 = 2;
                            final Function1 function1119 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i1115) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1119, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1119, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1119, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1119, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var110 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState5, z, ma5Var110, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1116 = 2;
                        final Function1 function11110 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1116) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11110, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11110, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11110, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11110, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                nrVar2 = nrVar;
                hh3.v(iB, qc5Var3, iB, nrVar19);
                nr nrVar111 = l43.d;
                bjf.j(nrVar111, qc5Var3, modifierF10);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var111 = ma5Var3;
                        final int i1117 = 0;
                        final Function1 function11111 = function5;
                        final Function1 function11112 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1117) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var111, function11111, function11112, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var111, function11111, function11112, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var111, function11111, function11112, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var111, function11111, function11112, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i1118 = 1;
                        final Function1 function11113 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1118) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11113, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11113, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11113, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11113, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState6 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var112 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState6, z, ma5Var112, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1119 = 2;
                        final Function1 function11114 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1119) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11114, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11114, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11114, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11114, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var113 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState6, z, ma5Var113, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i11110 = 2;
                    final Function1 function11115 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11110) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11115, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11115, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11115, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11115, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
                sm9VarU4 = qc5Var.u();
                if (sm9VarU4 != null) {
                    final int i22 = 3;
                    sm9VarU4.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i22) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                }
            }
            i3 |= 3072;
            function3 = function1;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function2;
                    if (qc5Var3.i(function4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    j48Var = s43.a;
                    if (i12 != 0) {
                        qc5Var3.e0(1351471524);
                        objS5 = qc5Var3.S();
                        if (objS5 == j48Var) {
                            objS5 = new vo2(25);
                            qc5Var3.o0(objS5);
                        }
                        ma5Var3 = (ma5) objS5;
                        qc5Var3.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        qc5Var3.e0(1351473988);
                        objS4 = qc5Var3.S();
                        if (objS4 == j48Var) {
                            objS4 = new bg3(14);
                            qc5Var3.o0(objS4);
                        }
                        function5 = (Function1) objS4;
                        qc5Var3.q(false);
                    } else {
                        function5 = function3;
                    }
                    if (i6 != 0) {
                        qc5Var3.e0(1351475684);
                        objS3 = qc5Var3.S();
                        if (objS3 == j48Var) {
                            objS3 = new bg3(13);
                            qc5Var3.o0(objS3);
                        }
                        function6 = (Function1) objS3;
                        qc5Var3.q(false);
                    } else {
                        function6 = function4;
                    }
                    stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    x30 x30Var7 = kjd.c;
                    iw2 iw2VarA6 = hw2.a(x30Var7, ds0Var, qc5Var3, 0);
                    iB = cjf.b(qc5Var3);
                    gx8 gx8VarM11 = qc5Var3.m();
                    r08 r08Var7 = r08.b;
                    Modifier modifierF11 = gjf.f(qc5Var3, r08Var7);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    nrVar = l43.f;
                    bjf.j(nrVar, qc5Var3, iw2VarA6);
                    nr nrVar112 = l43.e;
                    bjf.j(nrVar112, qc5Var3, gx8VarM11);
                    nr nrVar113 = l43.g;
                    if (qc5Var3.S) {
                        nrVar2 = nrVar;
                        if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                        }
                        nr nrVar114 = l43.d;
                        bjf.j(nrVar114, qc5Var3, modifierF11);
                        qc5Var3.e0(1630153048);
                        qc5Var3.e0(1022413369);
                        if (discoveryScreenState.isExchanging()) {
                            m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU3 = qc5Var3.u();
                            if (sm9VarU3 != null) {
                                final ma5 ma5Var114 = ma5Var3;
                                final int i11111 = 0;
                                final Function1 function11116 = function5;
                                final Function1 function11117 = function6;
                                sm9VarU3.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i11111) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var114, function11116, function11117, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var114, function11116, function11117, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var114, function11116, function11117, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var114, function11116, function11117, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i8 = i3;
                        ma5Var4 = ma5Var3;
                        function7 = function5;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022417525);
                        if (discoveryScreenState.isCreating()) {
                            LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU2 = qc5Var3.u();
                            if (sm9VarU2 != null) {
                                final int i11112 = 1;
                                final Function1 function11118 = function6;
                                sm9VarU2.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i11112) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11118, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11118, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11118, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11118, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        function8 = function7;
                        function9 = function6;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022421888);
                        discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                        if (discoveredOrganizations != null) {
                        }
                        i9 = 1;
                        EmailState emailState7 = discoveryScreenState.getEmailState();
                        qc5Var3.e0(1022430648);
                        i10 = i8 & 57344;
                        if (i10 == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS = qc5Var3.S();
                        if (!z2) {
                            j48Var2 = j48Var;
                            if (objS == j48Var2) {
                                function10 = function9;
                            }
                            ma5 ma5Var115 = (ma5) objS;
                            qc5Var3.q(false);
                            qc5Var3.e0(1022433333);
                            if (i10 != 16384) {
                            }
                            objS2 = qc5Var3.S();
                            if (i9 == 0) {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            } else {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            }
                            qc5Var3.q(false);
                            NoOrganizationsDiscovered(emailState7, z, ma5Var115, (ma5) objS2, qc5Var3, i8 & 112);
                            qc5Var3.x(i11);
                            sm9VarU = qc5Var3.u();
                            if (sm9VarU != null) {
                                final int i11113 = 2;
                                final Function1 function11119 = function10;
                                sm9VarU.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i11113) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11119, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11119, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11119, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11119, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        j48Var2 = j48Var;
                        function10 = function9;
                        objS = new xu1(i9, function10);
                        qc5Var3.o0(objS);
                        ma5 ma5Var116 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState7, z, ma5Var116, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i11114 = 2;
                            final Function1 function111110 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11114) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111110, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111110, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111110, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111110, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    nrVar2 = nrVar;
                    hh3.v(iB, qc5Var3, iB, nrVar113);
                    nr nrVar115 = l43.d;
                    bjf.j(nrVar115, qc5Var3, modifierF11);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var117 = ma5Var3;
                            final int i11115 = 0;
                            final Function1 function111111 = function5;
                            final Function1 function111112 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11115) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var117, function111111, function111112, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var117, function111111, function111112, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var117, function111111, function111112, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var117, function111111, function111112, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i11116 = 1;
                            final Function1 function111113 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11116) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111113, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111113, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111113, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111113, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState8 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var118 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState8, z, ma5Var118, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i11117 = 2;
                            final Function1 function111114 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11117) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111114, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111114, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111114, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111114, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var119 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState8, z, ma5Var119, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i11118 = 2;
                        final Function1 function111115 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i11118) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111115, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111115, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111115, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111115, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var = s43.a;
                if (i12 != 0) {
                    qc5Var3.e0(1351471524);
                    objS5 = qc5Var3.S();
                    if (objS5 == j48Var) {
                        objS5 = new vo2(25);
                        qc5Var3.o0(objS5);
                    }
                    ma5Var3 = (ma5) objS5;
                    qc5Var3.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    qc5Var3.e0(1351473988);
                    objS4 = qc5Var3.S();
                    if (objS4 == j48Var) {
                        objS4 = new bg3(14);
                        qc5Var3.o0(objS4);
                    }
                    function5 = (Function1) objS4;
                    qc5Var3.q(false);
                } else {
                    function5 = function3;
                }
                if (i6 != 0) {
                    qc5Var3.e0(1351475684);
                    objS3 = qc5Var3.S();
                    if (objS3 == j48Var) {
                        objS3 = new bg3(13);
                        qc5Var3.o0(objS3);
                    }
                    function6 = (Function1) objS3;
                    qc5Var3.q(false);
                } else {
                    function6 = function4;
                }
                stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                x30 x30Var8 = kjd.c;
                iw2 iw2VarA7 = hw2.a(x30Var8, ds0Var, qc5Var3, 0);
                iB = cjf.b(qc5Var3);
                gx8 gx8VarM12 = qc5Var3.m();
                r08 r08Var8 = r08.b;
                Modifier modifierF12 = gjf.f(qc5Var3, r08Var8);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var3, iw2VarA7);
                nr nrVar116 = l43.e;
                bjf.j(nrVar116, qc5Var3, gx8VarM12);
                nr nrVar117 = l43.g;
                if (qc5Var3.S) {
                    nrVar2 = nrVar;
                    if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                    }
                    nr nrVar118 = l43.d;
                    bjf.j(nrVar118, qc5Var3, modifierF12);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var1110 = ma5Var3;
                            final int i11119 = 0;
                            final Function1 function111116 = function5;
                            final Function1 function111117 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11119) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1110, function111116, function111117, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1110, function111116, function111117, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1110, function111116, function111117, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1110, function111116, function111117, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i111110 = 1;
                            final Function1 function111118 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111110) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111118, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111118, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111118, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111118, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState9 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var1111 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState9, z, ma5Var1111, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i111111 = 2;
                            final Function1 function111119 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111111) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111119, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111119, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111119, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111119, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var1112 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState9, z, ma5Var1112, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i111112 = 2;
                        final Function1 function1111110 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111112) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111110, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111110, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111110, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111110, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                nrVar2 = nrVar;
                hh3.v(iB, qc5Var3, iB, nrVar117);
                nr nrVar119 = l43.d;
                bjf.j(nrVar119, qc5Var3, modifierF12);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var1113 = ma5Var3;
                        final int i111113 = 0;
                        final Function1 function1111111 = function5;
                        final Function1 function1111112 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111113) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1113, function1111111, function1111112, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1113, function1111111, function1111112, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1113, function1111111, function1111112, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1113, function1111111, function1111112, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i111114 = 1;
                        final Function1 function1111113 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111114) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111113, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111113, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111113, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111113, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState10 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var1114 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState10, z, ma5Var1114, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i111115 = 2;
                        final Function1 function1111114 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111115) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111114, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111114, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111114, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111114, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var1115 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState10, z, ma5Var1115, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i111116 = 2;
                    final Function1 function1111115 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i111116) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111115, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111115, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111115, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111115, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
                sm9VarU4 = qc5Var.u();
                if (sm9VarU4 != null) {
                    final int i23 = 3;
                    sm9VarU4.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i23) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                }
            }
            i3 |= 24576;
            function4 = function2;
            if ((i3 & 9363) == 9362) {
                j48Var = s43.a;
                if (i12 != 0) {
                    qc5Var3.e0(1351471524);
                    objS5 = qc5Var3.S();
                    if (objS5 == j48Var) {
                        objS5 = new vo2(25);
                        qc5Var3.o0(objS5);
                    }
                    ma5Var3 = (ma5) objS5;
                    qc5Var3.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    qc5Var3.e0(1351473988);
                    objS4 = qc5Var3.S();
                    if (objS4 == j48Var) {
                        objS4 = new bg3(14);
                        qc5Var3.o0(objS4);
                    }
                    function5 = (Function1) objS4;
                    qc5Var3.q(false);
                } else {
                    function5 = function3;
                }
                if (i6 != 0) {
                    qc5Var3.e0(1351475684);
                    objS3 = qc5Var3.S();
                    if (objS3 == j48Var) {
                        objS3 = new bg3(13);
                        qc5Var3.o0(objS3);
                    }
                    function6 = (Function1) objS3;
                    qc5Var3.q(false);
                } else {
                    function6 = function4;
                }
                stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                x30 x30Var9 = kjd.c;
                iw2 iw2VarA8 = hw2.a(x30Var9, ds0Var, qc5Var3, 0);
                iB = cjf.b(qc5Var3);
                gx8 gx8VarM13 = qc5Var3.m();
                r08 r08Var9 = r08.b;
                Modifier modifierF13 = gjf.f(qc5Var3, r08Var9);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var3, iw2VarA8);
                nr nrVar1110 = l43.e;
                bjf.j(nrVar1110, qc5Var3, gx8VarM13);
                nr nrVar1111 = l43.g;
                if (qc5Var3.S) {
                    nrVar2 = nrVar;
                    if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                    }
                    nr nrVar1112 = l43.d;
                    bjf.j(nrVar1112, qc5Var3, modifierF13);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var1116 = ma5Var3;
                            final int i111117 = 0;
                            final Function1 function1111116 = function5;
                            final Function1 function1111117 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111117) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1116, function1111116, function1111117, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1116, function1111116, function1111117, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1116, function1111116, function1111117, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1116, function1111116, function1111117, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i111118 = 1;
                            final Function1 function1111118 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111118) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111118, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111118, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111118, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111118, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState11 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var1117 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState11, z, ma5Var1117, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i111119 = 2;
                            final Function1 function1111119 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111119) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111119, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111119, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111119, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111119, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var1118 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState11, z, ma5Var1118, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1111110 = 2;
                        final Function1 function11111110 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111110) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111110, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111110, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111110, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111110, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                nrVar2 = nrVar;
                hh3.v(iB, qc5Var3, iB, nrVar1111);
                nr nrVar1113 = l43.d;
                bjf.j(nrVar1113, qc5Var3, modifierF13);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var1119 = ma5Var3;
                        final int i1111111 = 0;
                        final Function1 function11111111 = function5;
                        final Function1 function11111112 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1119, function11111111, function11111112, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1119, function11111111, function11111112, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1119, function11111111, function11111112, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1119, function11111111, function11111112, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i1111112 = 1;
                        final Function1 function11111113 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111112) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11111113, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11111113, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11111113, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11111113, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState12 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var11110 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState12, z, ma5Var11110, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1111113 = 2;
                        final Function1 function11111114 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111113) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111114, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111114, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111114, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111114, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var11111 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState12, z, ma5Var11111, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i1111114 = 2;
                    final Function1 function11111115 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111114) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111115, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111115, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111115, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111115, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var = s43.a;
            if (i12 != 0) {
                qc5Var3.e0(1351471524);
                objS5 = qc5Var3.S();
                if (objS5 == j48Var) {
                    objS5 = new vo2(25);
                    qc5Var3.o0(objS5);
                }
                ma5Var3 = (ma5) objS5;
                qc5Var3.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            if (i4 != 0) {
                qc5Var3.e0(1351473988);
                objS4 = qc5Var3.S();
                if (objS4 == j48Var) {
                    objS4 = new bg3(14);
                    qc5Var3.o0(objS4);
                }
                function5 = (Function1) objS4;
                qc5Var3.q(false);
            } else {
                function5 = function3;
            }
            if (i6 != 0) {
                qc5Var3.e0(1351475684);
                objS3 = qc5Var3.S();
                if (objS3 == j48Var) {
                    objS3 = new bg3(13);
                    qc5Var3.o0(objS3);
                }
                function6 = (Function1) objS3;
                qc5Var3.q(false);
            } else {
                function6 = function4;
            }
            stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            x30 x30Var10 = kjd.c;
            iw2 iw2VarA9 = hw2.a(x30Var10, ds0Var, qc5Var3, 0);
            iB = cjf.b(qc5Var3);
            gx8 gx8VarM14 = qc5Var3.m();
            r08 r08Var10 = r08.b;
            Modifier modifierF14 = gjf.f(qc5Var3, r08Var10);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, iw2VarA9);
            nr nrVar1114 = l43.e;
            bjf.j(nrVar1114, qc5Var3, gx8VarM14);
            nr nrVar1115 = l43.g;
            if (qc5Var3.S) {
                nrVar2 = nrVar;
                if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                }
                nr nrVar1116 = l43.d;
                bjf.j(nrVar1116, qc5Var3, modifierF14);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var11112 = ma5Var3;
                        final int i1111115 = 0;
                        final Function1 function11111116 = function5;
                        final Function1 function11111117 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111115) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var11112, function11111116, function11111117, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var11112, function11111116, function11111117, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var11112, function11111116, function11111117, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var11112, function11111116, function11111117, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i1111116 = 1;
                        final Function1 function11111118 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111116) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11111118, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11111118, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11111118, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11111118, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState13 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var11113 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState13, z, ma5Var11113, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1111117 = 2;
                        final Function1 function11111119 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111117) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111119, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111119, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111119, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111119, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var11114 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState13, z, ma5Var11114, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i1111118 = 2;
                    final Function1 function111111110 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111118) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111110, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111110, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111110, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111110, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            nrVar2 = nrVar;
            hh3.v(iB, qc5Var3, iB, nrVar1115);
            nr nrVar1117 = l43.d;
            bjf.j(nrVar1117, qc5Var3, modifierF14);
            qc5Var3.e0(1630153048);
            qc5Var3.e0(1022413369);
            if (discoveryScreenState.isExchanging()) {
                m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU3 = qc5Var3.u();
                if (sm9VarU3 != null) {
                    final ma5 ma5Var11115 = ma5Var3;
                    final int i1111119 = 0;
                    final Function1 function111111111 = function5;
                    final Function1 function111111112 = function6;
                    sm9VarU3.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111119) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var11115, function111111111, function111111112, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var11115, function111111111, function111111112, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var11115, function111111111, function111111112, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var11115, function111111111, function111111112, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            i8 = i3;
            ma5Var4 = ma5Var3;
            function7 = function5;
            qc5Var3.q(false);
            qc5Var3.e0(1022417525);
            if (discoveryScreenState.isCreating()) {
                LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU2 = qc5Var3.u();
                if (sm9VarU2 != null) {
                    final int i11111110 = 1;
                    final Function1 function111111113 = function6;
                    sm9VarU2.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111110) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111111113, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111111113, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111111113, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111111113, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            function8 = function7;
            function9 = function6;
            qc5Var3.q(false);
            qc5Var3.e0(1022421888);
            discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
            if (discoveredOrganizations != null) {
            }
            i9 = 1;
            EmailState emailState14 = discoveryScreenState.getEmailState();
            qc5Var3.e0(1022430648);
            i10 = i8 & 57344;
            if (i10 == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS = qc5Var3.S();
            if (!z2) {
                j48Var2 = j48Var;
                if (objS == j48Var2) {
                    function10 = function9;
                }
                ma5 ma5Var11116 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState14, z, ma5Var11116, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i11111111 = 2;
                    final Function1 function111111114 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111111) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111114, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111114, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111114, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111114, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var2 = j48Var;
            function10 = function9;
            objS = new xu1(i9, function10);
            qc5Var3.o0(objS);
            ma5 ma5Var11117 = (ma5) objS;
            qc5Var3.q(false);
            qc5Var3.e0(1022433333);
            if (i10 != 16384) {
            }
            objS2 = qc5Var3.S();
            if (i9 == 0) {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            } else {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            }
            qc5Var3.q(false);
            NoOrganizationsDiscovered(emailState14, z, ma5Var11117, (ma5) objS2, qc5Var3, i8 & 112);
            qc5Var3.x(i11);
            sm9VarU = qc5Var3.u();
            if (sm9VarU != null) {
                final int i11111112 = 2;
                final Function1 function111111115 = function10;
                sm9VarU.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11111112) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111115, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111115, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111115, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111115, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
            sm9VarU4 = qc5Var.u();
            if (sm9VarU4 != null) {
                final int i24 = 3;
                sm9VarU4.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i24) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
            }
        }
        i3 |= 384;
        ma5Var2 = ma5Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function1;
                if (qc5Var3.i(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function2;
                    if (qc5Var3.i(function4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) == 9362) {
                    j48Var = s43.a;
                    if (i12 != 0) {
                        qc5Var3.e0(1351471524);
                        objS5 = qc5Var3.S();
                        if (objS5 == j48Var) {
                            objS5 = new vo2(25);
                            qc5Var3.o0(objS5);
                        }
                        ma5Var3 = (ma5) objS5;
                        qc5Var3.q(false);
                    } else {
                        ma5Var3 = ma5Var2;
                    }
                    if (i4 != 0) {
                        qc5Var3.e0(1351473988);
                        objS4 = qc5Var3.S();
                        if (objS4 == j48Var) {
                            objS4 = new bg3(14);
                            qc5Var3.o0(objS4);
                        }
                        function5 = (Function1) objS4;
                        qc5Var3.q(false);
                    } else {
                        function5 = function3;
                    }
                    if (i6 != 0) {
                        qc5Var3.e0(1351475684);
                        objS3 = qc5Var3.S();
                        if (objS3 == j48Var) {
                            objS3 = new bg3(13);
                            qc5Var3.o0(objS3);
                        }
                        function6 = (Function1) objS3;
                        qc5Var3.q(false);
                    } else {
                        function6 = function4;
                    }
                    stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    x30 x30Var11 = kjd.c;
                    iw2 iw2VarA10 = hw2.a(x30Var11, ds0Var, qc5Var3, 0);
                    iB = cjf.b(qc5Var3);
                    gx8 gx8VarM15 = qc5Var3.m();
                    r08 r08Var11 = r08.b;
                    Modifier modifierF15 = gjf.f(qc5Var3, r08Var11);
                    m43.r.getClass();
                    f63Var = l43.b;
                    qc5Var3.i0();
                    if (qc5Var3.S) {
                        qc5Var3.l(f63Var);
                    } else {
                        qc5Var3.r0();
                    }
                    nrVar = l43.f;
                    bjf.j(nrVar, qc5Var3, iw2VarA10);
                    nr nrVar1118 = l43.e;
                    bjf.j(nrVar1118, qc5Var3, gx8VarM15);
                    nr nrVar1119 = l43.g;
                    if (qc5Var3.S) {
                        nrVar2 = nrVar;
                        if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                        }
                        nr nrVar11110 = l43.d;
                        bjf.j(nrVar11110, qc5Var3, modifierF15);
                        qc5Var3.e0(1630153048);
                        qc5Var3.e0(1022413369);
                        if (discoveryScreenState.isExchanging()) {
                            m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU3 = qc5Var3.u();
                            if (sm9VarU3 != null) {
                                final ma5 ma5Var11118 = ma5Var3;
                                final int i11111113 = 0;
                                final Function1 function111111116 = function5;
                                final Function1 function111111117 = function6;
                                sm9VarU3.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i11111113) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var11118, function111111116, function111111117, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var11118, function111111116, function111111117, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var11118, function111111116, function111111117, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var11118, function111111116, function111111117, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i8 = i3;
                        ma5Var4 = ma5Var3;
                        function7 = function5;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022417525);
                        if (discoveryScreenState.isCreating()) {
                            LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                            qc5Var3.x(i11);
                            sm9VarU2 = qc5Var3.u();
                            if (sm9VarU2 != null) {
                                final int i11111114 = 1;
                                final Function1 function111111118 = function6;
                                sm9VarU2.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i11111114) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111111118, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111111118, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111111118, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111111118, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        function8 = function7;
                        function9 = function6;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022421888);
                        discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                        if (discoveredOrganizations != null) {
                        }
                        i9 = 1;
                        EmailState emailState15 = discoveryScreenState.getEmailState();
                        qc5Var3.e0(1022430648);
                        i10 = i8 & 57344;
                        if (i10 == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS = qc5Var3.S();
                        if (!z2) {
                            j48Var2 = j48Var;
                            if (objS == j48Var2) {
                                function10 = function9;
                            }
                            ma5 ma5Var11119 = (ma5) objS;
                            qc5Var3.q(false);
                            qc5Var3.e0(1022433333);
                            if (i10 != 16384) {
                            }
                            objS2 = qc5Var3.S();
                            if (i9 == 0) {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            } else {
                                objS2 = new xu1(2, function10);
                                qc5Var3.o0(objS2);
                            }
                            qc5Var3.q(false);
                            NoOrganizationsDiscovered(emailState15, z, ma5Var11119, (ma5) objS2, qc5Var3, i8 & 112);
                            qc5Var3.x(i11);
                            sm9VarU = qc5Var3.u();
                            if (sm9VarU != null) {
                                final int i11111115 = 2;
                                final Function1 function111111119 = function10;
                                sm9VarU.d = new bb5() { // from class: x74
                                    @Override // defpackage.bb5
                                    public final Object invoke(Object obj, Object obj2) {
                                        switch (i11111115) {
                                            case 0:
                                                int iIntValue = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111119, i, i2, (Composer) obj, iIntValue);
                                            case 1:
                                                int iIntValue2 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111119, i, i2, (Composer) obj, iIntValue2);
                                            case 2:
                                                int iIntValue3 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111119, i, i2, (Composer) obj, iIntValue3);
                                            default:
                                                int iIntValue4 = ((Integer) obj2).intValue();
                                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111119, i, i2, (Composer) obj, iIntValue4);
                                        }
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        j48Var2 = j48Var;
                        function10 = function9;
                        objS = new xu1(i9, function10);
                        qc5Var3.o0(objS);
                        ma5 ma5Var111110 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState15, z, ma5Var111110, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i11111116 = 2;
                            final Function1 function1111111110 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11111116) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111110, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111110, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111110, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111110, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    nrVar2 = nrVar;
                    hh3.v(iB, qc5Var3, iB, nrVar1119);
                    nr nrVar11111 = l43.d;
                    bjf.j(nrVar11111, qc5Var3, modifierF15);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var111111 = ma5Var3;
                            final int i11111117 = 0;
                            final Function1 function1111111111 = function5;
                            final Function1 function1111111112 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11111117) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var111111, function1111111111, function1111111112, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var111111, function1111111111, function1111111112, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var111111, function1111111111, function1111111112, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var111111, function1111111111, function1111111112, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i11111118 = 1;
                            final Function1 function1111111113 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11111118) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111111113, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111111113, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111111113, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111111113, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState16 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var111112 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState16, z, ma5Var111112, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i11111119 = 2;
                            final Function1 function1111111114 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11111119) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111114, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111114, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111114, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111114, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var111113 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState16, z, ma5Var111113, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i111111110 = 2;
                        final Function1 function1111111115 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111110) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111115, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111115, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111115, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111115, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var = s43.a;
                if (i12 != 0) {
                    qc5Var3.e0(1351471524);
                    objS5 = qc5Var3.S();
                    if (objS5 == j48Var) {
                        objS5 = new vo2(25);
                        qc5Var3.o0(objS5);
                    }
                    ma5Var3 = (ma5) objS5;
                    qc5Var3.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    qc5Var3.e0(1351473988);
                    objS4 = qc5Var3.S();
                    if (objS4 == j48Var) {
                        objS4 = new bg3(14);
                        qc5Var3.o0(objS4);
                    }
                    function5 = (Function1) objS4;
                    qc5Var3.q(false);
                } else {
                    function5 = function3;
                }
                if (i6 != 0) {
                    qc5Var3.e0(1351475684);
                    objS3 = qc5Var3.S();
                    if (objS3 == j48Var) {
                        objS3 = new bg3(13);
                        qc5Var3.o0(objS3);
                    }
                    function6 = (Function1) objS3;
                    qc5Var3.q(false);
                } else {
                    function6 = function4;
                }
                stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                x30 x30Var12 = kjd.c;
                iw2 iw2VarA11 = hw2.a(x30Var12, ds0Var, qc5Var3, 0);
                iB = cjf.b(qc5Var3);
                gx8 gx8VarM16 = qc5Var3.m();
                r08 r08Var12 = r08.b;
                Modifier modifierF16 = gjf.f(qc5Var3, r08Var12);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var3, iw2VarA11);
                nr nrVar11112 = l43.e;
                bjf.j(nrVar11112, qc5Var3, gx8VarM16);
                nr nrVar11113 = l43.g;
                if (qc5Var3.S) {
                    nrVar2 = nrVar;
                    if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                    }
                    nr nrVar11114 = l43.d;
                    bjf.j(nrVar11114, qc5Var3, modifierF16);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var111114 = ma5Var3;
                            final int i111111111 = 0;
                            final Function1 function1111111116 = function5;
                            final Function1 function1111111117 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111111111) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var111114, function1111111116, function1111111117, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var111114, function1111111116, function1111111117, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var111114, function1111111116, function1111111117, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var111114, function1111111116, function1111111117, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i111111112 = 1;
                            final Function1 function1111111118 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111111112) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111111118, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111111118, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111111118, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111111118, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState17 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var111115 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState17, z, ma5Var111115, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i111111113 = 2;
                            final Function1 function1111111119 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111111113) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111119, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111119, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111119, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111119, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var111116 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState17, z, ma5Var111116, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i111111114 = 2;
                        final Function1 function11111111110 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111114) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111110, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111110, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111110, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111110, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                nrVar2 = nrVar;
                hh3.v(iB, qc5Var3, iB, nrVar11113);
                nr nrVar11115 = l43.d;
                bjf.j(nrVar11115, qc5Var3, modifierF16);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var111117 = ma5Var3;
                        final int i111111115 = 0;
                        final Function1 function11111111111 = function5;
                        final Function1 function11111111112 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111115) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var111117, function11111111111, function11111111112, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var111117, function11111111111, function11111111112, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var111117, function11111111111, function11111111112, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var111117, function11111111111, function11111111112, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i111111116 = 1;
                        final Function1 function11111111113 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111116) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11111111113, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11111111113, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11111111113, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11111111113, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState18 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var111118 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState18, z, ma5Var111118, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i111111117 = 2;
                        final Function1 function11111111114 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111117) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111114, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111114, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111114, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111114, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var111119 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState18, z, ma5Var111119, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i111111118 = 2;
                    final Function1 function11111111115 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i111111118) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111115, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111115, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111115, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111115, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
                sm9VarU4 = qc5Var.u();
                if (sm9VarU4 != null) {
                    final int i25 = 3;
                    sm9VarU4.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i25) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                }
            }
            i3 |= 24576;
            function4 = function2;
            if ((i3 & 9363) == 9362) {
                j48Var = s43.a;
                if (i12 != 0) {
                    qc5Var3.e0(1351471524);
                    objS5 = qc5Var3.S();
                    if (objS5 == j48Var) {
                        objS5 = new vo2(25);
                        qc5Var3.o0(objS5);
                    }
                    ma5Var3 = (ma5) objS5;
                    qc5Var3.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    qc5Var3.e0(1351473988);
                    objS4 = qc5Var3.S();
                    if (objS4 == j48Var) {
                        objS4 = new bg3(14);
                        qc5Var3.o0(objS4);
                    }
                    function5 = (Function1) objS4;
                    qc5Var3.q(false);
                } else {
                    function5 = function3;
                }
                if (i6 != 0) {
                    qc5Var3.e0(1351475684);
                    objS3 = qc5Var3.S();
                    if (objS3 == j48Var) {
                        objS3 = new bg3(13);
                        qc5Var3.o0(objS3);
                    }
                    function6 = (Function1) objS3;
                    qc5Var3.q(false);
                } else {
                    function6 = function4;
                }
                stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                x30 x30Var13 = kjd.c;
                iw2 iw2VarA12 = hw2.a(x30Var13, ds0Var, qc5Var3, 0);
                iB = cjf.b(qc5Var3);
                gx8 gx8VarM17 = qc5Var3.m();
                r08 r08Var13 = r08.b;
                Modifier modifierF17 = gjf.f(qc5Var3, r08Var13);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var3, iw2VarA12);
                nr nrVar11116 = l43.e;
                bjf.j(nrVar11116, qc5Var3, gx8VarM17);
                nr nrVar11117 = l43.g;
                if (qc5Var3.S) {
                    nrVar2 = nrVar;
                    if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                    }
                    nr nrVar11118 = l43.d;
                    bjf.j(nrVar11118, qc5Var3, modifierF17);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var1111110 = ma5Var3;
                            final int i111111119 = 0;
                            final Function1 function11111111116 = function5;
                            final Function1 function11111111117 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i111111119) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1111110, function11111111116, function11111111117, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1111110, function11111111116, function11111111117, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1111110, function11111111116, function11111111117, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1111110, function11111111116, function11111111117, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i1111111110 = 1;
                            final Function1 function11111111118 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i1111111110) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11111111118, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11111111118, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11111111118, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11111111118, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState19 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var1111111 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState19, z, ma5Var1111111, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i1111111111 = 2;
                            final Function1 function11111111119 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i1111111111) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111119, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111119, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111119, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111119, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var1111112 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState19, z, ma5Var1111112, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1111111112 = 2;
                        final Function1 function111111111110 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111112) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111110, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111110, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111110, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111110, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                nrVar2 = nrVar;
                hh3.v(iB, qc5Var3, iB, nrVar11117);
                nr nrVar11119 = l43.d;
                bjf.j(nrVar11119, qc5Var3, modifierF17);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var1111113 = ma5Var3;
                        final int i1111111113 = 0;
                        final Function1 function111111111111 = function5;
                        final Function1 function111111111112 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111113) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1111113, function111111111111, function111111111112, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1111113, function111111111111, function111111111112, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1111113, function111111111111, function111111111112, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1111113, function111111111111, function111111111112, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i1111111114 = 1;
                        final Function1 function111111111113 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111114) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111111111113, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111111111113, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111111111113, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111111111113, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState110 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var1111114 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState110, z, ma5Var1111114, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1111111115 = 2;
                        final Function1 function111111111114 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111115) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111114, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111114, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111114, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111114, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var1111115 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState110, z, ma5Var1111115, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i1111111116 = 2;
                    final Function1 function111111111115 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111111116) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111115, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111115, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111115, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111115, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var = s43.a;
            if (i12 != 0) {
                qc5Var3.e0(1351471524);
                objS5 = qc5Var3.S();
                if (objS5 == j48Var) {
                    objS5 = new vo2(25);
                    qc5Var3.o0(objS5);
                }
                ma5Var3 = (ma5) objS5;
                qc5Var3.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            if (i4 != 0) {
                qc5Var3.e0(1351473988);
                objS4 = qc5Var3.S();
                if (objS4 == j48Var) {
                    objS4 = new bg3(14);
                    qc5Var3.o0(objS4);
                }
                function5 = (Function1) objS4;
                qc5Var3.q(false);
            } else {
                function5 = function3;
            }
            if (i6 != 0) {
                qc5Var3.e0(1351475684);
                objS3 = qc5Var3.S();
                if (objS3 == j48Var) {
                    objS3 = new bg3(13);
                    qc5Var3.o0(objS3);
                }
                function6 = (Function1) objS3;
                qc5Var3.q(false);
            } else {
                function6 = function4;
            }
            stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            x30 x30Var14 = kjd.c;
            iw2 iw2VarA13 = hw2.a(x30Var14, ds0Var, qc5Var3, 0);
            iB = cjf.b(qc5Var3);
            gx8 gx8VarM18 = qc5Var3.m();
            r08 r08Var14 = r08.b;
            Modifier modifierF18 = gjf.f(qc5Var3, r08Var14);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, iw2VarA13);
            nr nrVar111110 = l43.e;
            bjf.j(nrVar111110, qc5Var3, gx8VarM18);
            nr nrVar111111 = l43.g;
            if (qc5Var3.S) {
                nrVar2 = nrVar;
                if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                }
                nr nrVar111112 = l43.d;
                bjf.j(nrVar111112, qc5Var3, modifierF18);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var1111116 = ma5Var3;
                        final int i1111111117 = 0;
                        final Function1 function111111111116 = function5;
                        final Function1 function111111111117 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111117) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1111116, function111111111116, function111111111117, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1111116, function111111111116, function111111111117, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1111116, function111111111116, function111111111117, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1111116, function111111111116, function111111111117, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i1111111118 = 1;
                        final Function1 function111111111118 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111118) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111111111118, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111111111118, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111111111118, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111111111118, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState111 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var1111117 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState111, z, ma5Var1111117, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1111111119 = 2;
                        final Function1 function111111111119 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111119) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111119, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111119, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111119, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111119, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var1111118 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState111, z, ma5Var1111118, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i11111111110 = 2;
                    final Function1 function1111111111110 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111111110) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111110, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111110, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111110, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111110, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            nrVar2 = nrVar;
            hh3.v(iB, qc5Var3, iB, nrVar111111);
            nr nrVar111113 = l43.d;
            bjf.j(nrVar111113, qc5Var3, modifierF18);
            qc5Var3.e0(1630153048);
            qc5Var3.e0(1022413369);
            if (discoveryScreenState.isExchanging()) {
                m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU3 = qc5Var3.u();
                if (sm9VarU3 != null) {
                    final ma5 ma5Var1111119 = ma5Var3;
                    final int i11111111111 = 0;
                    final Function1 function1111111111111 = function5;
                    final Function1 function1111111111112 = function6;
                    sm9VarU3.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111111111) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1111119, function1111111111111, function1111111111112, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1111119, function1111111111111, function1111111111112, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1111119, function1111111111111, function1111111111112, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1111119, function1111111111111, function1111111111112, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            i8 = i3;
            ma5Var4 = ma5Var3;
            function7 = function5;
            qc5Var3.q(false);
            qc5Var3.e0(1022417525);
            if (discoveryScreenState.isCreating()) {
                LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU2 = qc5Var3.u();
                if (sm9VarU2 != null) {
                    final int i11111111112 = 1;
                    final Function1 function1111111111113 = function6;
                    sm9VarU2.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111111112) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111111111113, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111111111113, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111111111113, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111111111113, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            function8 = function7;
            function9 = function6;
            qc5Var3.q(false);
            qc5Var3.e0(1022421888);
            discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
            if (discoveredOrganizations != null) {
            }
            i9 = 1;
            EmailState emailState112 = discoveryScreenState.getEmailState();
            qc5Var3.e0(1022430648);
            i10 = i8 & 57344;
            if (i10 == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS = qc5Var3.S();
            if (!z2) {
                j48Var2 = j48Var;
                if (objS == j48Var2) {
                    function10 = function9;
                }
                ma5 ma5Var11111110 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState112, z, ma5Var11111110, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i11111111113 = 2;
                    final Function1 function1111111111114 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111111113) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111114, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111114, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111114, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111114, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var2 = j48Var;
            function10 = function9;
            objS = new xu1(i9, function10);
            qc5Var3.o0(objS);
            ma5 ma5Var11111111 = (ma5) objS;
            qc5Var3.q(false);
            qc5Var3.e0(1022433333);
            if (i10 != 16384) {
            }
            objS2 = qc5Var3.S();
            if (i9 == 0) {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            } else {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            }
            qc5Var3.q(false);
            NoOrganizationsDiscovered(emailState112, z, ma5Var11111111, (ma5) objS2, qc5Var3, i8 & 112);
            qc5Var3.x(i11);
            sm9VarU = qc5Var3.u();
            if (sm9VarU != null) {
                final int i11111111114 = 2;
                final Function1 function1111111111115 = function10;
                sm9VarU.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11111111114) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111115, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111115, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111115, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111115, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
            sm9VarU4 = qc5Var.u();
            if (sm9VarU4 != null) {
                final int i26 = 3;
                sm9VarU4.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i26) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
            }
        }
        i3 |= 3072;
        function3 = function1;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function4 = function2;
                if (qc5Var3.i(function4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) == 9362) {
                j48Var = s43.a;
                if (i12 != 0) {
                    qc5Var3.e0(1351471524);
                    objS5 = qc5Var3.S();
                    if (objS5 == j48Var) {
                        objS5 = new vo2(25);
                        qc5Var3.o0(objS5);
                    }
                    ma5Var3 = (ma5) objS5;
                    qc5Var3.q(false);
                } else {
                    ma5Var3 = ma5Var2;
                }
                if (i4 != 0) {
                    qc5Var3.e0(1351473988);
                    objS4 = qc5Var3.S();
                    if (objS4 == j48Var) {
                        objS4 = new bg3(14);
                        qc5Var3.o0(objS4);
                    }
                    function5 = (Function1) objS4;
                    qc5Var3.q(false);
                } else {
                    function5 = function3;
                }
                if (i6 != 0) {
                    qc5Var3.e0(1351475684);
                    objS3 = qc5Var3.S();
                    if (objS3 == j48Var) {
                        objS3 = new bg3(13);
                        qc5Var3.o0(objS3);
                    }
                    function6 = (Function1) objS3;
                    qc5Var3.q(false);
                } else {
                    function6 = function4;
                }
                stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                x30 x30Var15 = kjd.c;
                iw2 iw2VarA14 = hw2.a(x30Var15, ds0Var, qc5Var3, 0);
                iB = cjf.b(qc5Var3);
                gx8 gx8VarM19 = qc5Var3.m();
                r08 r08Var15 = r08.b;
                Modifier modifierF19 = gjf.f(qc5Var3, r08Var15);
                m43.r.getClass();
                f63Var = l43.b;
                qc5Var3.i0();
                if (qc5Var3.S) {
                    qc5Var3.l(f63Var);
                } else {
                    qc5Var3.r0();
                }
                nrVar = l43.f;
                bjf.j(nrVar, qc5Var3, iw2VarA14);
                nr nrVar111114 = l43.e;
                bjf.j(nrVar111114, qc5Var3, gx8VarM19);
                nr nrVar111115 = l43.g;
                if (qc5Var3.S) {
                    nrVar2 = nrVar;
                    if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                    }
                    nr nrVar111116 = l43.d;
                    bjf.j(nrVar111116, qc5Var3, modifierF19);
                    qc5Var3.e0(1630153048);
                    qc5Var3.e0(1022413369);
                    if (discoveryScreenState.isExchanging()) {
                        m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU3 = qc5Var3.u();
                        if (sm9VarU3 != null) {
                            final ma5 ma5Var11111112 = ma5Var3;
                            final int i11111111115 = 0;
                            final Function1 function1111111111116 = function5;
                            final Function1 function1111111111117 = function6;
                            sm9VarU3.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11111111115) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var11111112, function1111111111116, function1111111111117, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var11111112, function1111111111116, function1111111111117, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var11111112, function1111111111116, function1111111111117, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var11111112, function1111111111116, function1111111111117, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i8 = i3;
                    ma5Var4 = ma5Var3;
                    function7 = function5;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022417525);
                    if (discoveryScreenState.isCreating()) {
                        LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                        qc5Var3.x(i11);
                        sm9VarU2 = qc5Var3.u();
                        if (sm9VarU2 != null) {
                            final int i11111111116 = 1;
                            final Function1 function1111111111118 = function6;
                            sm9VarU2.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11111111116) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111111111118, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111111111118, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111111111118, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111111111118, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    function8 = function7;
                    function9 = function6;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022421888);
                    discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                    if (discoveredOrganizations != null) {
                    }
                    i9 = 1;
                    EmailState emailState113 = discoveryScreenState.getEmailState();
                    qc5Var3.e0(1022430648);
                    i10 = i8 & 57344;
                    if (i10 == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS = qc5Var3.S();
                    if (!z2) {
                        j48Var2 = j48Var;
                        if (objS == j48Var2) {
                            function10 = function9;
                        }
                        ma5 ma5Var11111113 = (ma5) objS;
                        qc5Var3.q(false);
                        qc5Var3.e0(1022433333);
                        if (i10 != 16384) {
                        }
                        objS2 = qc5Var3.S();
                        if (i9 == 0) {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        } else {
                            objS2 = new xu1(2, function10);
                            qc5Var3.o0(objS2);
                        }
                        qc5Var3.q(false);
                        NoOrganizationsDiscovered(emailState113, z, ma5Var11111113, (ma5) objS2, qc5Var3, i8 & 112);
                        qc5Var3.x(i11);
                        sm9VarU = qc5Var3.u();
                        if (sm9VarU != null) {
                            final int i11111111117 = 2;
                            final Function1 function1111111111119 = function10;
                            sm9VarU.d = new bb5() { // from class: x74
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    switch (i11111111117) {
                                        case 0:
                                            int iIntValue = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111119, i, i2, (Composer) obj, iIntValue);
                                        case 1:
                                            int iIntValue2 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111119, i, i2, (Composer) obj, iIntValue2);
                                        case 2:
                                            int iIntValue3 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111119, i, i2, (Composer) obj, iIntValue3);
                                        default:
                                            int iIntValue4 = ((Integer) obj2).intValue();
                                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111119, i, i2, (Composer) obj, iIntValue4);
                                    }
                                }
                            };
                            return;
                        }
                        return;
                    }
                    j48Var2 = j48Var;
                    function10 = function9;
                    objS = new xu1(i9, function10);
                    qc5Var3.o0(objS);
                    ma5 ma5Var11111114 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState113, z, ma5Var11111114, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i11111111118 = 2;
                        final Function1 function11111111111110 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i11111111118) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111111110, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111111110, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111111110, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111111110, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                nrVar2 = nrVar;
                hh3.v(iB, qc5Var3, iB, nrVar111115);
                nr nrVar111117 = l43.d;
                bjf.j(nrVar111117, qc5Var3, modifierF19);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var11111115 = ma5Var3;
                        final int i11111111119 = 0;
                        final Function1 function11111111111111 = function5;
                        final Function1 function11111111111112 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i11111111119) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var11111115, function11111111111111, function11111111111112, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var11111115, function11111111111111, function11111111111112, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var11111115, function11111111111111, function11111111111112, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var11111115, function11111111111111, function11111111111112, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i111111111110 = 1;
                        final Function1 function11111111111113 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111111110) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11111111111113, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11111111111113, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11111111111113, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11111111111113, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState114 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var11111116 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState114, z, ma5Var11111116, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i111111111111 = 2;
                        final Function1 function11111111111114 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111111111) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111111114, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111111114, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111111114, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111111114, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var11111117 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState114, z, ma5Var11111117, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i111111111112 = 2;
                    final Function1 function11111111111115 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i111111111112) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111111115, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111111115, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111111115, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111111115, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var = s43.a;
            if (i12 != 0) {
                qc5Var3.e0(1351471524);
                objS5 = qc5Var3.S();
                if (objS5 == j48Var) {
                    objS5 = new vo2(25);
                    qc5Var3.o0(objS5);
                }
                ma5Var3 = (ma5) objS5;
                qc5Var3.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            if (i4 != 0) {
                qc5Var3.e0(1351473988);
                objS4 = qc5Var3.S();
                if (objS4 == j48Var) {
                    objS4 = new bg3(14);
                    qc5Var3.o0(objS4);
                }
                function5 = (Function1) objS4;
                qc5Var3.q(false);
            } else {
                function5 = function3;
            }
            if (i6 != 0) {
                qc5Var3.e0(1351475684);
                objS3 = qc5Var3.S();
                if (objS3 == j48Var) {
                    objS3 = new bg3(13);
                    qc5Var3.o0(objS3);
                }
                function6 = (Function1) objS3;
                qc5Var3.q(false);
            } else {
                function6 = function4;
            }
            stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            x30 x30Var16 = kjd.c;
            iw2 iw2VarA15 = hw2.a(x30Var16, ds0Var, qc5Var3, 0);
            iB = cjf.b(qc5Var3);
            gx8 gx8VarM110 = qc5Var3.m();
            r08 r08Var16 = r08.b;
            Modifier modifierF110 = gjf.f(qc5Var3, r08Var16);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, iw2VarA15);
            nr nrVar111118 = l43.e;
            bjf.j(nrVar111118, qc5Var3, gx8VarM110);
            nr nrVar111119 = l43.g;
            if (qc5Var3.S) {
                nrVar2 = nrVar;
                if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                }
                nr nrVar1111110 = l43.d;
                bjf.j(nrVar1111110, qc5Var3, modifierF110);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var11111118 = ma5Var3;
                        final int i111111111113 = 0;
                        final Function1 function11111111111116 = function5;
                        final Function1 function11111111111117 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111111113) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var11111118, function11111111111116, function11111111111117, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var11111118, function11111111111116, function11111111111117, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var11111118, function11111111111116, function11111111111117, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var11111118, function11111111111116, function11111111111117, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i111111111114 = 1;
                        final Function1 function11111111111118 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111111114) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11111111111118, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11111111111118, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11111111111118, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11111111111118, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState115 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var11111119 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState115, z, ma5Var11111119, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i111111111115 = 2;
                        final Function1 function11111111111119 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i111111111115) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111111119, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111111119, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111111119, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111111119, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var111111110 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState115, z, ma5Var111111110, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i111111111116 = 2;
                    final Function1 function111111111111110 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i111111111116) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111111110, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111111110, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111111110, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111111110, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            nrVar2 = nrVar;
            hh3.v(iB, qc5Var3, iB, nrVar111119);
            nr nrVar1111111 = l43.d;
            bjf.j(nrVar1111111, qc5Var3, modifierF110);
            qc5Var3.e0(1630153048);
            qc5Var3.e0(1022413369);
            if (discoveryScreenState.isExchanging()) {
                m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU3 = qc5Var3.u();
                if (sm9VarU3 != null) {
                    final ma5 ma5Var111111111 = ma5Var3;
                    final int i111111111117 = 0;
                    final Function1 function111111111111111 = function5;
                    final Function1 function111111111111112 = function6;
                    sm9VarU3.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i111111111117) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var111111111, function111111111111111, function111111111111112, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var111111111, function111111111111111, function111111111111112, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var111111111, function111111111111111, function111111111111112, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var111111111, function111111111111111, function111111111111112, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            i8 = i3;
            ma5Var4 = ma5Var3;
            function7 = function5;
            qc5Var3.q(false);
            qc5Var3.e0(1022417525);
            if (discoveryScreenState.isCreating()) {
                LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU2 = qc5Var3.u();
                if (sm9VarU2 != null) {
                    final int i111111111118 = 1;
                    final Function1 function111111111111113 = function6;
                    sm9VarU2.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i111111111118) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111111111111113, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111111111111113, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111111111111113, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111111111111113, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            function8 = function7;
            function9 = function6;
            qc5Var3.q(false);
            qc5Var3.e0(1022421888);
            discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
            if (discoveredOrganizations != null) {
            }
            i9 = 1;
            EmailState emailState116 = discoveryScreenState.getEmailState();
            qc5Var3.e0(1022430648);
            i10 = i8 & 57344;
            if (i10 == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS = qc5Var3.S();
            if (!z2) {
                j48Var2 = j48Var;
                if (objS == j48Var2) {
                    function10 = function9;
                }
                ma5 ma5Var111111112 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState116, z, ma5Var111111112, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i111111111119 = 2;
                    final Function1 function111111111111114 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i111111111119) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111111114, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111111114, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111111114, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111111114, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var2 = j48Var;
            function10 = function9;
            objS = new xu1(i9, function10);
            qc5Var3.o0(objS);
            ma5 ma5Var111111113 = (ma5) objS;
            qc5Var3.q(false);
            qc5Var3.e0(1022433333);
            if (i10 != 16384) {
            }
            objS2 = qc5Var3.S();
            if (i9 == 0) {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            } else {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            }
            qc5Var3.q(false);
            NoOrganizationsDiscovered(emailState116, z, ma5Var111111113, (ma5) objS2, qc5Var3, i8 & 112);
            qc5Var3.x(i11);
            sm9VarU = qc5Var3.u();
            if (sm9VarU != null) {
                final int i1111111111110 = 2;
                final Function1 function111111111111115 = function10;
                sm9VarU.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i1111111111110) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111111115, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111111115, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111111115, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111111115, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
            sm9VarU4 = qc5Var.u();
            if (sm9VarU4 != null) {
                final int i27 = 3;
                sm9VarU4.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i27) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
            }
        }
        i3 |= 24576;
        function4 = function2;
        if ((i3 & 9363) == 9362) {
            j48Var = s43.a;
            if (i12 != 0) {
                qc5Var3.e0(1351471524);
                objS5 = qc5Var3.S();
                if (objS5 == j48Var) {
                    objS5 = new vo2(25);
                    qc5Var3.o0(objS5);
                }
                ma5Var3 = (ma5) objS5;
                qc5Var3.q(false);
            } else {
                ma5Var3 = ma5Var2;
            }
            if (i4 != 0) {
                qc5Var3.e0(1351473988);
                objS4 = qc5Var3.S();
                if (objS4 == j48Var) {
                    objS4 = new bg3(14);
                    qc5Var3.o0(objS4);
                }
                function5 = (Function1) objS4;
                qc5Var3.q(false);
            } else {
                function5 = function3;
            }
            if (i6 != 0) {
                qc5Var3.e0(1351475684);
                objS3 = qc5Var3.S();
                if (objS3 == j48Var) {
                    objS3 = new bg3(13);
                    qc5Var3.o0(objS3);
                }
                function6 = (Function1) objS3;
                qc5Var3.q(false);
            } else {
                function6 = function4;
            }
            stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            x30 x30Var17 = kjd.c;
            iw2 iw2VarA16 = hw2.a(x30Var17, ds0Var, qc5Var3, 0);
            iB = cjf.b(qc5Var3);
            gx8 gx8VarM111 = qc5Var3.m();
            r08 r08Var17 = r08.b;
            Modifier modifierF111 = gjf.f(qc5Var3, r08Var17);
            m43.r.getClass();
            f63Var = l43.b;
            qc5Var3.i0();
            if (qc5Var3.S) {
                qc5Var3.l(f63Var);
            } else {
                qc5Var3.r0();
            }
            nrVar = l43.f;
            bjf.j(nrVar, qc5Var3, iw2VarA16);
            nr nrVar1111112 = l43.e;
            bjf.j(nrVar1111112, qc5Var3, gx8VarM111);
            nr nrVar1111113 = l43.g;
            if (qc5Var3.S) {
                nrVar2 = nrVar;
                if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
                }
                nr nrVar1111114 = l43.d;
                bjf.j(nrVar1111114, qc5Var3, modifierF111);
                qc5Var3.e0(1630153048);
                qc5Var3.e0(1022413369);
                if (discoveryScreenState.isExchanging()) {
                    m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU3 = qc5Var3.u();
                    if (sm9VarU3 != null) {
                        final ma5 ma5Var111111114 = ma5Var3;
                        final int i1111111111111 = 0;
                        final Function1 function111111111111116 = function5;
                        final Function1 function111111111111117 = function6;
                        sm9VarU3.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111111111) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var111111114, function111111111111116, function111111111111117, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var111111114, function111111111111116, function111111111111117, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var111111114, function111111111111116, function111111111111117, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var111111114, function111111111111116, function111111111111117, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 = i3;
                ma5Var4 = ma5Var3;
                function7 = function5;
                qc5Var3.q(false);
                qc5Var3.e0(1022417525);
                if (discoveryScreenState.isCreating()) {
                    LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                    qc5Var3.x(i11);
                    sm9VarU2 = qc5Var3.u();
                    if (sm9VarU2 != null) {
                        final int i1111111111112 = 1;
                        final Function1 function111111111111118 = function6;
                        sm9VarU2.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111111112) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function111111111111118, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function111111111111118, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function111111111111118, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function111111111111118, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                function8 = function7;
                function9 = function6;
                qc5Var3.q(false);
                qc5Var3.e0(1022421888);
                discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
                if (discoveredOrganizations != null) {
                }
                i9 = 1;
                EmailState emailState117 = discoveryScreenState.getEmailState();
                qc5Var3.e0(1022430648);
                i10 = i8 & 57344;
                if (i10 == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS = qc5Var3.S();
                if (!z2) {
                    j48Var2 = j48Var;
                    if (objS == j48Var2) {
                        function10 = function9;
                    }
                    ma5 ma5Var111111115 = (ma5) objS;
                    qc5Var3.q(false);
                    qc5Var3.e0(1022433333);
                    if (i10 != 16384) {
                    }
                    objS2 = qc5Var3.S();
                    if (i9 == 0) {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    } else {
                        objS2 = new xu1(2, function10);
                        qc5Var3.o0(objS2);
                    }
                    qc5Var3.q(false);
                    NoOrganizationsDiscovered(emailState117, z, ma5Var111111115, (ma5) objS2, qc5Var3, i8 & 112);
                    qc5Var3.x(i11);
                    sm9VarU = qc5Var3.u();
                    if (sm9VarU != null) {
                        final int i1111111111113 = 2;
                        final Function1 function111111111111119 = function10;
                        sm9VarU.d = new bb5() { // from class: x74
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i1111111111113) {
                                    case 0:
                                        int iIntValue = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function111111111111119, i, i2, (Composer) obj, iIntValue);
                                    case 1:
                                        int iIntValue2 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function111111111111119, i, i2, (Composer) obj, iIntValue2);
                                    case 2:
                                        int iIntValue3 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function111111111111119, i, i2, (Composer) obj, iIntValue3);
                                    default:
                                        int iIntValue4 = ((Integer) obj2).intValue();
                                        return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function111111111111119, i, i2, (Composer) obj, iIntValue4);
                                }
                            }
                        };
                        return;
                    }
                    return;
                }
                j48Var2 = j48Var;
                function10 = function9;
                objS = new xu1(i9, function10);
                qc5Var3.o0(objS);
                ma5 ma5Var111111116 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState117, z, ma5Var111111116, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i1111111111114 = 2;
                    final Function1 function1111111111111110 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111111111114) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111111110, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111111110, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111111110, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111111110, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            nrVar2 = nrVar;
            hh3.v(iB, qc5Var3, iB, nrVar1111113);
            nr nrVar1111115 = l43.d;
            bjf.j(nrVar1111115, qc5Var3, modifierF111);
            qc5Var3.e0(1630153048);
            qc5Var3.e0(1022413369);
            if (discoveryScreenState.isExchanging()) {
                m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU3 = qc5Var3.u();
                if (sm9VarU3 != null) {
                    final ma5 ma5Var111111117 = ma5Var3;
                    final int i1111111111115 = 0;
                    final Function1 function1111111111111111 = function5;
                    final Function1 function1111111111111112 = function6;
                    sm9VarU3.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111111111115) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var111111117, function1111111111111111, function1111111111111112, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var111111117, function1111111111111111, function1111111111111112, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var111111117, function1111111111111111, function1111111111111112, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var111111117, function1111111111111111, function1111111111111112, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            i8 = i3;
            ma5Var4 = ma5Var3;
            function7 = function5;
            qc5Var3.q(false);
            qc5Var3.e0(1022417525);
            if (discoveryScreenState.isCreating()) {
                LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU2 = qc5Var3.u();
                if (sm9VarU2 != null) {
                    final int i1111111111116 = 1;
                    final Function1 function1111111111111113 = function6;
                    sm9VarU2.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111111111116) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111111111111113, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111111111111113, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111111111111113, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111111111111113, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            function8 = function7;
            function9 = function6;
            qc5Var3.q(false);
            qc5Var3.e0(1022421888);
            discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
            if (discoveredOrganizations != null) {
            }
            i9 = 1;
            EmailState emailState118 = discoveryScreenState.getEmailState();
            qc5Var3.e0(1022430648);
            i10 = i8 & 57344;
            if (i10 == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS = qc5Var3.S();
            if (!z2) {
                j48Var2 = j48Var;
                if (objS == j48Var2) {
                    function10 = function9;
                }
                ma5 ma5Var111111118 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState118, z, ma5Var111111118, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i1111111111117 = 2;
                    final Function1 function1111111111111114 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111111111117) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111111114, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111111114, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111111114, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111111114, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var2 = j48Var;
            function10 = function9;
            objS = new xu1(i9, function10);
            qc5Var3.o0(objS);
            ma5 ma5Var111111119 = (ma5) objS;
            qc5Var3.q(false);
            qc5Var3.e0(1022433333);
            if (i10 != 16384) {
            }
            objS2 = qc5Var3.S();
            if (i9 == 0) {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            } else {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            }
            qc5Var3.q(false);
            NoOrganizationsDiscovered(emailState118, z, ma5Var111111119, (ma5) objS2, qc5Var3, i8 & 112);
            qc5Var3.x(i11);
            sm9VarU = qc5Var3.u();
            if (sm9VarU != null) {
                final int i1111111111118 = 2;
                final Function1 function1111111111111115 = function10;
                sm9VarU.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i1111111111118) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111111115, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111111115, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111111115, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111111115, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
        }
        j48Var = s43.a;
        if (i12 != 0) {
            qc5Var3.e0(1351471524);
            objS5 = qc5Var3.S();
            if (objS5 == j48Var) {
                objS5 = new vo2(25);
                qc5Var3.o0(objS5);
            }
            ma5Var3 = (ma5) objS5;
            qc5Var3.q(false);
        } else {
            ma5Var3 = ma5Var2;
        }
        if (i4 != 0) {
            qc5Var3.e0(1351473988);
            objS4 = qc5Var3.S();
            if (objS4 == j48Var) {
                objS4 = new bg3(14);
                qc5Var3.o0(objS4);
            }
            function5 = (Function1) objS4;
            qc5Var3.q(false);
        } else {
            function5 = function3;
        }
        if (i6 != 0) {
            qc5Var3.e0(1351475684);
            objS3 = qc5Var3.S();
            if (objS3 == j48Var) {
                objS3 = new bg3(13);
                qc5Var3.o0(objS3);
            }
            function6 = (Function1) objS3;
            qc5Var3.q(false);
        } else {
            function6 = function4;
        }
        stytchTheme = (StytchTheme) qc5Var3.k(CompositionLocalProvidersKt.getLocalStytchTheme());
        x30 x30Var18 = kjd.c;
        iw2 iw2VarA17 = hw2.a(x30Var18, ds0Var, qc5Var3, 0);
        iB = cjf.b(qc5Var3);
        gx8 gx8VarM112 = qc5Var3.m();
        r08 r08Var18 = r08.b;
        Modifier modifierF112 = gjf.f(qc5Var3, r08Var18);
        m43.r.getClass();
        f63Var = l43.b;
        qc5Var3.i0();
        if (qc5Var3.S) {
            qc5Var3.l(f63Var);
        } else {
            qc5Var3.r0();
        }
        nrVar = l43.f;
        bjf.j(nrVar, qc5Var3, iw2VarA17);
        nr nrVar1111116 = l43.e;
        bjf.j(nrVar1111116, qc5Var3, gx8VarM112);
        nr nrVar1111117 = l43.g;
        if (qc5Var3.S) {
            nrVar2 = nrVar;
            if (!rg6.d(qc5Var3.S(), Integer.valueOf(iB))) {
            }
            nr nrVar1111118 = l43.d;
            bjf.j(nrVar1111118, qc5Var3, modifierF112);
            qc5Var3.e0(1630153048);
            qc5Var3.e0(1022413369);
            if (discoveryScreenState.isExchanging()) {
                m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU3 = qc5Var3.u();
                if (sm9VarU3 != null) {
                    final ma5 ma5Var1111111110 = ma5Var3;
                    final int i1111111111119 = 0;
                    final Function1 function1111111111111116 = function5;
                    final Function1 function1111111111111117 = function6;
                    sm9VarU3.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i1111111111119) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1111111110, function1111111111111116, function1111111111111117, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1111111110, function1111111111111116, function1111111111111117, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1111111110, function1111111111111116, function1111111111111117, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1111111110, function1111111111111116, function1111111111111117, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            i8 = i3;
            ma5Var4 = ma5Var3;
            function7 = function5;
            qc5Var3.q(false);
            qc5Var3.e0(1022417525);
            if (discoveryScreenState.isCreating()) {
                LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
                qc5Var3.x(i11);
                sm9VarU2 = qc5Var3.u();
                if (sm9VarU2 != null) {
                    final int i11111111111110 = 1;
                    final Function1 function1111111111111118 = function6;
                    sm9VarU2.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111111111110) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function1111111111111118, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function1111111111111118, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function1111111111111118, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function1111111111111118, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            function8 = function7;
            function9 = function6;
            qc5Var3.q(false);
            qc5Var3.e0(1022421888);
            discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
            if (discoveredOrganizations != null) {
            }
            i9 = 1;
            EmailState emailState119 = discoveryScreenState.getEmailState();
            qc5Var3.e0(1022430648);
            i10 = i8 & 57344;
            if (i10 == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS = qc5Var3.S();
            if (!z2) {
                j48Var2 = j48Var;
                if (objS == j48Var2) {
                    function10 = function9;
                }
                ma5 ma5Var1111111111 = (ma5) objS;
                qc5Var3.q(false);
                qc5Var3.e0(1022433333);
                if (i10 != 16384) {
                }
                objS2 = qc5Var3.S();
                if (i9 == 0) {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                } else {
                    objS2 = new xu1(2, function10);
                    qc5Var3.o0(objS2);
                }
                qc5Var3.q(false);
                NoOrganizationsDiscovered(emailState119, z, ma5Var1111111111, (ma5) objS2, qc5Var3, i8 & 112);
                qc5Var3.x(i11);
                sm9VarU = qc5Var3.u();
                if (sm9VarU != null) {
                    final int i11111111111111 = 2;
                    final Function1 function1111111111111119 = function10;
                    sm9VarU.d = new bb5() { // from class: x74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i11111111111111) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function1111111111111119, i, i2, (Composer) obj, iIntValue);
                                case 1:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function1111111111111119, i, i2, (Composer) obj, iIntValue2);
                                case 2:
                                    int iIntValue3 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function1111111111111119, i, i2, (Composer) obj, iIntValue3);
                                default:
                                    int iIntValue4 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function1111111111111119, i, i2, (Composer) obj, iIntValue4);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            j48Var2 = j48Var;
            function10 = function9;
            objS = new xu1(i9, function10);
            qc5Var3.o0(objS);
            ma5 ma5Var1111111112 = (ma5) objS;
            qc5Var3.q(false);
            qc5Var3.e0(1022433333);
            if (i10 != 16384) {
            }
            objS2 = qc5Var3.S();
            if (i9 == 0) {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            } else {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            }
            qc5Var3.q(false);
            NoOrganizationsDiscovered(emailState119, z, ma5Var1111111112, (ma5) objS2, qc5Var3, i8 & 112);
            qc5Var3.x(i11);
            sm9VarU = qc5Var3.u();
            if (sm9VarU != null) {
                final int i11111111111112 = 2;
                final Function1 function11111111111111110 = function10;
                sm9VarU.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11111111111112) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111111111110, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111111111110, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111111111110, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111111111110, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
        }
        nrVar2 = nrVar;
        hh3.v(iB, qc5Var3, iB, nrVar1111117);
        nr nrVar1111119 = l43.d;
        bjf.j(nrVar1111119, qc5Var3, modifierF112);
        qc5Var3.e0(1630153048);
        qc5Var3.e0(1022413369);
        if (discoveryScreenState.isExchanging()) {
            m48LoggingInViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
            qc5Var3.x(i11);
            sm9VarU3 = qc5Var3.u();
            if (sm9VarU3 != null) {
                final ma5 ma5Var1111111113 = ma5Var3;
                final int i11111111111113 = 0;
                final Function1 function11111111111111111 = function5;
                final Function1 function11111111111111112 = function6;
                sm9VarU3.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11111111111113) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var1111111113, function11111111111111111, function11111111111111112, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var1111111113, function11111111111111111, function11111111111111112, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var1111111113, function11111111111111111, function11111111111111112, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var1111111113, function11111111111111111, function11111111111111112, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
        }
        i8 = i3;
        ma5Var4 = ma5Var3;
        function7 = function5;
        qc5Var3.q(false);
        qc5Var3.e0(1022417525);
        if (discoveryScreenState.isCreating()) {
            LoadingViewKt.m42LoadingViewek8zF_U(tcf.b(stytchTheme.getInputTextColor()), qc5Var3, 0);
            qc5Var3.x(i11);
            sm9VarU2 = qc5Var3.u();
            if (sm9VarU2 != null) {
                final int i11111111111114 = 1;
                final Function1 function11111111111111113 = function6;
                sm9VarU2.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11111111111114) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function7, function11111111111111113, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function7, function11111111111111113, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function7, function11111111111111113, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function7, function11111111111111113, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
        }
        function8 = function7;
        function9 = function6;
        qc5Var3.q(false);
        qc5Var3.e0(1022421888);
        discoveredOrganizations = discoveryScreenState.getDiscoveredOrganizations();
        if (discoveredOrganizations != null) {
        }
        i9 = 1;
        EmailState emailState1110 = discoveryScreenState.getEmailState();
        qc5Var3.e0(1022430648);
        i10 = i8 & 57344;
        if (i10 == 16384) {
            z2 = true;
        } else {
            z2 = false;
        }
        objS = qc5Var3.S();
        if (!z2) {
            j48Var2 = j48Var;
            if (objS == j48Var2) {
                function10 = function9;
            }
            ma5 ma5Var1111111114 = (ma5) objS;
            qc5Var3.q(false);
            qc5Var3.e0(1022433333);
            if (i10 != 16384) {
            }
            objS2 = qc5Var3.S();
            if (i9 == 0) {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            } else {
                objS2 = new xu1(2, function10);
                qc5Var3.o0(objS2);
            }
            qc5Var3.q(false);
            NoOrganizationsDiscovered(emailState1110, z, ma5Var1111111114, (ma5) objS2, qc5Var3, i8 & 112);
            qc5Var3.x(i11);
            sm9VarU = qc5Var3.u();
            if (sm9VarU != null) {
                final int i11111111111115 = 2;
                final Function1 function11111111111111114 = function10;
                sm9VarU.d = new bb5() { // from class: x74
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11111111111115) {
                            case 0:
                                int iIntValue = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111111111114, i, i2, (Composer) obj, iIntValue);
                            case 1:
                                int iIntValue2 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111111111114, i, i2, (Composer) obj, iIntValue2);
                            case 2:
                                int iIntValue3 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111111111114, i, i2, (Composer) obj, iIntValue3);
                            default:
                                int iIntValue4 = ((Integer) obj2).intValue();
                                return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111111111114, i, i2, (Composer) obj, iIntValue4);
                        }
                    }
                };
                return;
            }
            return;
        }
        j48Var2 = j48Var;
        function10 = function9;
        objS = new xu1(i9, function10);
        qc5Var3.o0(objS);
        ma5 ma5Var1111111115 = (ma5) objS;
        qc5Var3.q(false);
        qc5Var3.e0(1022433333);
        if (i10 != 16384) {
        }
        objS2 = qc5Var3.S();
        if (i9 == 0) {
            objS2 = new xu1(2, function10);
            qc5Var3.o0(objS2);
        } else {
            objS2 = new xu1(2, function10);
            qc5Var3.o0(objS2);
        }
        qc5Var3.q(false);
        NoOrganizationsDiscovered(emailState1110, z, ma5Var1111111115, (ma5) objS2, qc5Var3, i8 & 112);
        qc5Var3.x(i11);
        sm9VarU = qc5Var3.u();
        if (sm9VarU != null) {
            final int i11111111111116 = 2;
            final Function1 function11111111111111115 = function10;
            sm9VarU.d = new bb5() { // from class: x74
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    switch (i11111111111116) {
                        case 0:
                            int iIntValue = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var4, function8, function11111111111111115, i, i2, (Composer) obj, iIntValue);
                        case 1:
                            int iIntValue2 = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var4, function8, function11111111111111115, i, i2, (Composer) obj, iIntValue2);
                        case 2:
                            int iIntValue3 = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var4, function8, function11111111111111115, i, i2, (Composer) obj, iIntValue3);
                        default:
                            int iIntValue4 = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var4, function8, function11111111111111115, i, i2, (Composer) obj, iIntValue4);
                    }
                }
            };
            return;
        }
        return;
        sm9VarU4 = qc5Var.u();
        if (sm9VarU4 != null) {
            final int i28 = 3;
            sm9VarU4.d = new bb5() { // from class: x74
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    switch (i28) {
                        case 0:
                            int iIntValue = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$14(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue);
                        case 1:
                            int iIntValue2 = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$15(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue2);
                        case 2:
                            int iIntValue3 = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$31$lambda$20(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue3);
                        default:
                            int iIntValue4 = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.DiscoveryScreenComposable$lambda$32(discoveryScreenState, z, ma5Var5, function11, function12, i, i2, (Composer) obj, iIntValue4);
                    }
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$11$lambda$10(DiscoveredOrganization discoveredOrganization) {
        discoveredOrganization.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$13$lambda$12(DiscoveryScreenActions discoveryScreenActions) {
        discoveryScreenActions.getClass();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$31$lambda$14(DiscoveryScreenState discoveryScreenState, boolean z, ma5 ma5Var, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        DiscoveryScreenComposable(discoveryScreenState, z, ma5Var, function1, function2, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$31$lambda$15(DiscoveryScreenState discoveryScreenState, boolean z, ma5 ma5Var, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        DiscoveryScreenComposable(discoveryScreenState, z, ma5Var, function1, function2, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$31$lambda$17$lambda$16(Function1 function1) {
        function1.invoke(DiscoveryScreenActions.CreateOrganization.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$31$lambda$19$lambda$18(Function1 function1) {
        function1.invoke(DiscoveryScreenActions.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$31$lambda$20(DiscoveryScreenState discoveryScreenState, boolean z, ma5 ma5Var, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        DiscoveryScreenComposable(discoveryScreenState, z, ma5Var, function1, function2, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$31$lambda$22$lambda$21(Function1 function1) {
        function1.invoke(DiscoveryScreenActions.ResetEverything.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$31$lambda$29$lambda$28$lambda$24$lambda$23(Function1 function1, DiscoveredOrganization discoveredOrganization) {
        function1.invoke(discoveredOrganization);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic DiscoveryScreenComposable$lambda$32(DiscoveryScreenState discoveryScreenState, boolean z, ma5 ma5Var, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        DiscoveryScreenComposable(discoveryScreenState, z, ma5Var, function1, function2, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    /* JADX INFO: renamed from: LoggingInView-ek8zF_U, reason: not valid java name */
    private static final void m48LoggingInViewek8zF_U(long j, Composer composer, int i) {
        int i2;
        long j2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1665946315);
        if ((i & 6) == 0) {
            i2 = (qc5Var.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
            j2 = j;
        } else {
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_logging_in_title), 1, null, qc5Var, 0, 9);
            j2 = j;
            tc9.b(null, j2, 0.0f, 0L, 0, qc5Var, (i2 << 3) & 112, 29);
            qc5Var = qc5Var;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new z74(j2, i, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic LoggingInView_ek8zF_U$lambda$33(long j, int i, Composer composer, int i2) {
        m48LoggingInViewek8zF_U(j, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void Logo(String str, String str2, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-224535612);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            r08 r08Var = r08.b;
            if (str2 == null || str2.length() == 0) {
                qc5Var.e0(65133883);
                Modifier modifierP = m8b.p(m8b.f(r08Var, 40.0f), 40.0f);
                ix0 ix0VarA = q2b.a(0.0f, tcf.b(stytchTheme.getInputBorderColor()));
                Modifier modifierB = dmd.b(modifierP.e(new hx0(ix0VarA.a, ix0VarA.b, q1a.a(stytchTheme.getButtonBorderRadius()))), tcf.b(stytchTheme.getBackgroundColor()), cjf.a);
                js7 js7VarC = my0.c(mm5.e, false);
                int iB = cjf.b(qc5Var);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF = gjf.f(qc5Var, modifierB);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, js7VarC);
                bjf.j(l43.e, qc5Var, gx8VarM);
                nr nrVar = l43.g;
                if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                    hh3.v(iB, qc5Var, iB, nrVar);
                }
                bjf.j(l43.d, qc5Var, modifierF);
                c5c.b(String.valueOf(str.charAt(0)), null, tcf.b(stytchTheme.getPrimaryTextColor()), paf.e(18), w65.b, 0L, null, paf.e(40), 0, false, 0, 0, null, qc5Var, 199680, 6, 130002);
                qc5Var.q(true);
                qc5Var.q(false);
            } else {
                qc5Var.e0(64647090);
                Modifier modifierP2 = m8b.p(m8b.f(r08Var, 40.0f), 40.0f);
                ix0 ix0VarA2 = q2b.a(0.0f, tcf.b(stytchTheme.getInputBorderColor()));
                xye.a(str2, str, modifierP2.e(new hx0(ix0VarA2.a, ix0VarA2.b, q1a.a(stytchTheme.getButtonBorderRadius()))), qc5Var, ((i2 << 3) & 112) | ((i2 >> 3) & 14) | 1572864, 1976);
                qc5Var.q(false);
            }
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new yg(str, str2, i, 12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic Logo$lambda$37(String str, String str2, int i, Composer composer, int i2) {
        Logo(str, str2, composer, bc3.h(i | 1));
        return iic.a;
    }

    private static final void NoOrganizationsDiscovered(final EmailState emailState, final boolean z, final ma5 ma5Var, final ma5 ma5Var2, Composer composer, final int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1387263671);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? qc5Var.g(emailState) : qc5Var.i(emailState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(ma5Var2) ? 2048 : 1024;
        }
        int i3 = i2;
        if ((i3 & 1171) == 1170 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            StytchB2BProductConfig stytchB2BProductConfig = (StytchB2BProductConfig) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchB2BProductConfig());
            qc5Var.e0(838596205);
            if (z && stytchB2BProductConfig.getAllowCreateOrganization()) {
                PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_discovery_no_organizations_create_one_title), 1, null, qc5Var, 0, 9);
                StytchButtonKt.StytchButton(null, j5f.i(qc5Var, R.string.stytch_b2b_button_create_an_organization), true, ma5Var, qc5Var, ((i3 << 3) & 7168) | 384, 1);
                i1f.a(qc5Var, m8b.f(r08.b, 16.0f));
                BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.h(R.string.stytch_b2b_discovery_no_organizations_create_one_body, new Object[]{emailState.getEmailAddress()}, qc5Var), 0, (qv2) null, qc5Var, 0, 13);
                StytchButtonKt.StytchButton(null, j5f.i(qc5Var, R.string.stytch_b2b_discovery_button_try_a_different_email_address), true, ma5Var2, qc5Var, (i3 & 7168) | 384, 1);
                qc5Var.q(false);
                sm9 sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    final int i4 = 0;
                    sm9VarU.d = new bb5() { // from class: y74
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i4) {
                                case 0:
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.NoOrganizationsDiscovered$lambda$34(emailState, z, ma5Var, ma5Var2, i, (Composer) obj, iIntValue);
                                default:
                                    int iIntValue2 = ((Integer) obj2).intValue();
                                    return DiscoveryScreenKt.NoOrganizationsDiscovered$lambda$35(emailState, z, ma5Var, ma5Var2, i, (Composer) obj, iIntValue2);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            qc5Var.q(false);
            PageTitleKt.m114PageTitleY15OHEs(null, j5f.h(R.string.stytch_b2b_discovery_no_organizations_title, new Object[]{emailState.getEmailAddress()}, qc5Var), 1, null, qc5Var, 0, 9);
            BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_discovery_no_organizations_body), 0, (qv2) null, qc5Var, 0, 13);
            StytchButtonKt.StytchButton(null, j5f.i(qc5Var, R.string.stytch_b2b_discovery_button_try_a_different_email_address), true, ma5Var2, qc5Var, (i3 & 7168) | 384, 1);
        }
        sm9 sm9VarU2 = qc5Var.u();
        if (sm9VarU2 != null) {
            final int i5 = 1;
            sm9VarU2.d = new bb5() { // from class: y74
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    switch (i5) {
                        case 0:
                            int iIntValue = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.NoOrganizationsDiscovered$lambda$34(emailState, z, ma5Var, ma5Var2, i, (Composer) obj, iIntValue);
                        default:
                            int iIntValue2 = ((Integer) obj2).intValue();
                            return DiscoveryScreenKt.NoOrganizationsDiscovered$lambda$35(emailState, z, ma5Var, ma5Var2, i, (Composer) obj, iIntValue2);
                    }
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic NoOrganizationsDiscovered$lambda$34(EmailState emailState, boolean z, ma5 ma5Var, ma5 ma5Var2, int i, Composer composer, int i2) {
        NoOrganizationsDiscovered(emailState, z, ma5Var, ma5Var2, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic NoOrganizationsDiscovered$lambda$35(EmailState emailState, boolean z, ma5 ma5Var, ma5 ma5Var2, int i, Composer composer, int i2) {
        NoOrganizationsDiscovered(emailState, z, ma5Var, ma5Var2, composer, bc3.h(i | 1));
        return iic.a;
    }
}
