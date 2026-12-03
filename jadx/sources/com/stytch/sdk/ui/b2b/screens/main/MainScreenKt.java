package com.stytch.sdk.ui.b2b.screens.main;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.SSOActiveConnection;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviderConfig;
import com.stytch.sdk.ui.b2b.data.ProductComponent;
import com.stytch.sdk.ui.b2b.extensions.B2BOAuthProvidersExtKt;
import com.stytch.sdk.ui.b2b.extensions.GenerateProductComponentsOrderingKt;
import com.stytch.sdk.ui.b2b.extensions.SSOActiveConnectionExtKt;
import com.stytch.sdk.ui.b2b.screens.main.MainScreenKt;
import com.stytch.sdk.ui.b2b.screens.main.MainScreenState;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.DividerWithTextKt;
import com.stytch.sdk.ui.shared.components.EmailAndPasswordEntryKt;
import com.stytch.sdk.ui.shared.components.EmailEntryKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.SocialLoginButtonKt;
import com.stytch.sdk.ui.shared.components.StytchTextButtonKt;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.utils.StringResourceStylerKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.cjf;
import defpackage.f63;
import defpackage.g18;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i1f;
import defpackage.ih1;
import defpackage.iic;
import defpackage.ir8;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.jl2;
import defpackage.jz;
import defpackage.kjd;
import defpackage.kv2;
import defpackage.l43;
import defpackage.ln7;
import defpackage.m0f;
import defpackage.m43;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.n5e;
import defpackage.nr;
import defpackage.ns6;
import defpackage.os6;
import defpackage.pof;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.se7;
import defpackage.sm9;
import defpackage.su;
import defpackage.xbf;
import defpackage.xp6;
import defpackage.xu1;
import defpackage.xye;
import defpackage.y1a;
import defpackage.z1a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MainScreenKt {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AuthFlowType.values().length];
            try {
                iArr[AuthFlowType.DISCOVERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AuthFlowType.ORGANIZATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProductComponent.values().length];
            try {
                iArr2[ProductComponent.EmailForm.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[ProductComponent.EmailDiscoveryForm.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ProductComponent.OAuthButtons.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProductComponent.SSOButtons.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProductComponent.PasswordsEmailForm.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ProductComponent.PasswordEMLCombined.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[ProductComponent.Divider.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final void MainScreen(MainScreenViewModel mainScreenViewModel, Composer composer, int i) {
        int i2;
        mainScreenViewModel.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1263276225);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(mainScreenViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            MainScreenState mainScreenState = (MainScreenState) m0f.b(mainScreenViewModel.getMainScreenState(), qc5Var, 0).getValue();
            qc5Var.e0(-1276154366);
            boolean zI = qc5Var.i(mainScreenViewModel);
            Object objS = qc5Var.S();
            if (zI || objS == s43.a) {
                objS = new MainScreenKt$MainScreen$1$1(mainScreenViewModel);
                qc5Var.o0(objS);
            }
            qc5Var.q(false);
            MainScreenComposable(mainScreenState, (Function1) ((xp6) objS), qc5Var, 0);
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(mainScreenViewModel, i, 13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreen$lambda$1(MainScreenViewModel mainScreenViewModel, int i, Composer composer, int i2) {
        MainScreen(mainScreenViewModel, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:102:0x0316  */
    /* JADX WARN: Code duplicated, block: B:103:0x0318  */
    /* JADX WARN: Code duplicated, block: B:107:0x0321  */
    /* JADX WARN: Code duplicated, block: B:110:0x0340  */
    /* JADX WARN: Code duplicated, block: B:111:0x0342  */
    /* JADX WARN: Code duplicated, block: B:115:0x034b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0366  */
    /* JADX WARN: Code duplicated, block: B:119:0x0368  */
    /* JADX WARN: Code duplicated, block: B:123:0x0371  */
    /* JADX WARN: Code duplicated, block: B:126:0x0399  */
    /* JADX WARN: Code duplicated, block: B:127:0x039c  */
    /* JADX WARN: Code duplicated, block: B:131:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:133:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:136:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:142:0x0400  */
    /* JADX WARN: Code duplicated, block: B:145:0x041a  */
    /* JADX WARN: Code duplicated, block: B:146:0x041d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0426  */
    /* JADX WARN: Code duplicated, block: B:153:0x043f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0442  */
    /* JADX WARN: Code duplicated, block: B:158:0x044b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0465  */
    /* JADX WARN: Code duplicated, block: B:163:0x046a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0474  */
    /* JADX WARN: Code duplicated, block: B:170:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:171:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:176:0x04da  */
    /* JADX WARN: Code duplicated, block: B:179:0x0507  */
    /* JADX WARN: Code duplicated, block: B:181:0x051f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0555  */
    /* JADX WARN: Code duplicated, block: B:184:0x0557  */
    /* JADX WARN: Code duplicated, block: B:188:0x0560  */
    /* JADX WARN: Code duplicated, block: B:190:0x0586  */
    /* JADX WARN: Code duplicated, block: B:192:0x058e  */
    /* JADX WARN: Code duplicated, block: B:193:0x0593  */
    /* JADX WARN: Code duplicated, block: B:195:0x0597  */
    /* JADX WARN: Code duplicated, block: B:197:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:200:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:202:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:204:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:210:0x060a  */
    /* JADX WARN: Code duplicated, block: B:215:0x0656  */
    /* JADX WARN: Code duplicated, block: B:218:0x0683  */
    /* JADX WARN: Code duplicated, block: B:220:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:221:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:224:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:227:0x06de  */
    /* JADX WARN: Code duplicated, block: B:231:0x0733  */
    /* JADX WARN: Code duplicated, block: B:233:0x0758  */
    /* JADX WARN: Code duplicated, block: B:234:0x075a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0767  */
    /* JADX WARN: Code duplicated, block: B:243:0x0786  */
    /* JADX WARN: Code duplicated, block: B:244:0x0788  */
    /* JADX WARN: Code duplicated, block: B:248:0x0791  */
    /* JADX WARN: Code duplicated, block: B:251:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:252:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:256:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:258:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:260:0x0800  */
    /* JADX WARN: Code duplicated, block: B:261:0x0802  */
    /* JADX WARN: Code duplicated, block: B:265:0x080b  */
    /* JADX WARN: Code duplicated, block: B:268:0x0828  */
    /* JADX WARN: Code duplicated, block: B:269:0x082a  */
    /* JADX WARN: Code duplicated, block: B:273:0x0833  */
    /* JADX WARN: Code duplicated, block: B:276:0x084d  */
    /* JADX WARN: Code duplicated, block: B:277:0x084f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0858  */
    /* JADX WARN: Code duplicated, block: B:290:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x06ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0184  */
    /* JADX WARN: Code duplicated, block: B:64:0x0188  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0200  */
    /* JADX WARN: Code duplicated, block: B:79:0x0223  */
    /* JADX WARN: Code duplicated, block: B:80:0x0229  */
    /* JADX WARN: Code duplicated, block: B:87:0x024a  */
    /* JADX WARN: Code duplicated, block: B:89:0x027c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0292  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.lang.Iterable] */
    private static final void MainScreenComposable(final MainScreenState mainScreenState, final Function1 function1, Composer composer, final int i) {
        String strI;
        List<ProductComponent> list;
        nr nrVar;
        int iB;
        Context context;
        Activity activity;
        String organizationLogoUrl;
        Modifier modifier;
        boolean z;
        ArrayList arrayList;
        Iterator it;
        final int i2;
        int i3;
        int i4;
        int i5;
        Object obj;
        j48 j48Var;
        Modifier modifier2;
        int i6;
        char c;
        boolean z2;
        int i7;
        boolean z3;
        Object objS;
        boolean z4;
        Object objS2;
        boolean z5;
        Object objS3;
        int i8;
        boolean z6;
        Object objS4;
        boolean z7;
        Object objS5;
        boolean z8;
        Object objS6;
        ArrayList arrayList2;
        j48 j48Var2;
        Activity activity2;
        ArrayList arrayList3;
        char c2;
        Iterator it2;
        boolean z9;
        boolean zI;
        Object objS7;
        j48 j48Var3;
        j48 j48Var4;
        Context context2;
        boolean z10;
        ?? r3;
        ArrayList arrayList4;
        Object obj2;
        boolean z11;
        Activity activity3;
        boolean z12;
        Object objS8;
        boolean z13;
        boolean z14;
        Activity activity4;
        Object obj3;
        List<SSOActiveConnection> ssoActiveConnections;
        boolean z15;
        Object objS9;
        int i9;
        boolean z16;
        Object objS10;
        boolean z17;
        Object objS11;
        boolean z18;
        Object objS12;
        boolean z19;
        Object objS13;
        boolean z20;
        Object objS14;
        int i10;
        boolean z21;
        Object objS15;
        boolean z22;
        Object objS16;
        boolean z23;
        Object objS17;
        boolean z24;
        Object objS18;
        int iB2;
        String organizationName;
        final MainScreenState mainScreenState2 = mainScreenState;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1125863206);
        int i11 = (i & 6) == 0 ? (qc5Var.i(mainScreenState2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i11 |= qc5Var.i(function1) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && qc5Var.G()) {
            qc5Var.Y();
            i2 = 1;
        } else {
            List<AllowedAuthMethods> primaryAuthMethods = mainScreenState2.getPrimaryAuthMethods();
            String emailAddress = mainScreenState2.getEmailState().getEmailAddress();
            Boolean emailVerified = mainScreenState2.getEmailState().getEmailVerified();
            AuthFlowType authFlowType = mainScreenState2.getAuthFlowType();
            InternalOrganizationData organizationData = mainScreenState2.getOrganizationData();
            List<ProductComponent> listGenerateProductComponentsOrdering = GenerateProductComponentsOrderingKt.generateProductComponentsOrdering(mainScreenState2.getProducts(), authFlowType, organizationData);
            int i13 = WhenMappings.$EnumSwitchMapping$0[authFlowType.ordinal()];
            AuthFlowType authFlowType2 = authFlowType;
            final int i14 = 0;
            if (i13 == 1) {
                qc5Var.e0(-1117231818);
                strI = j5f.i(qc5Var, R.string.stytch_b2b_discovery_flow_title);
                qc5Var.q(false);
            } else {
                if (i13 != 2) {
                    throw ih1.n(qc5Var, -1117233451, false);
                }
                qc5Var.e0(-1117228067);
                int i15 = R.string.stytch_b2b_organization_flow_title;
                if (organizationData == null || (organizationName = organizationData.getOrganizationName()) == null) {
                    organizationName = "...";
                }
                strI = j5f.h(i15, new Object[]{organizationName}, qc5Var);
                qc5Var.q(false);
            }
            String str = strI;
            boolean z25 = emailAddress.length() > 0 && rg6.d(emailVerified, Boolean.FALSE) && !primaryAuthMethods.isEmpty();
            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            Object objK = qc5Var.k(se7.a);
            objK.getClass();
            Activity activity5 = (Activity) objK;
            Context context3 = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            if (mainScreenState2.getProducts().isEmpty()) {
                function1.invoke(new MainScreenAction.SetB2BError(B2BErrorType.NoAuthenticationMethodsFound));
                sm9 sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: kn7
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj4, Object obj5) {
                            int i16 = i14;
                            int i17 = i;
                            Function1 function2 = function1;
                            MainScreenState mainScreenState3 = mainScreenState2;
                            Composer composer2 = (Composer) obj4;
                            int iIntValue = ((Integer) obj5).intValue();
                            switch (i16) {
                                case 0:
                                    return MainScreenKt.MainScreenComposable$lambda$2(mainScreenState3, function2, i17, composer2, iIntValue);
                                default:
                                    return MainScreenKt.MainScreenComposable$lambda$45(mainScreenState3, function2, i17, composer2, iIntValue);
                            }
                        }
                    };
                    return;
                }
                return;
            }
            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, qc5Var, 0);
            int iB3 = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            r08 r08Var = r08.b;
            Modifier modifierF = gjf.f(qc5Var, r08Var);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            nr nrVar2 = l43.f;
            bjf.j(nrVar2, qc5Var, iw2VarA);
            nr nrVar3 = l43.e;
            bjf.j(nrVar3, qc5Var, gx8VarM);
            nr nrVar4 = l43.g;
            if (qc5Var.S) {
                list = listGenerateProductComponentsOrdering;
            } else {
                list = listGenerateProductComponentsOrdering;
                if (!rg6.d(qc5Var.S(), Integer.valueOf(iB3))) {
                }
                nrVar = l43.d;
                bjf.j(nrVar, qc5Var, modifierF);
                z1a z1aVarA = y1a.a(kjd.a, mm5.Z, qc5Var, 0);
                iB = cjf.b(qc5Var);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, r08Var);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar2, qc5Var, z1aVarA);
                bjf.j(nrVar3, qc5Var, gx8VarM2);
                if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                    hh3.v(iB, qc5Var, iB, nrVar4);
                }
                bjf.j(nrVar, qc5Var, modifierF2);
                context = context3;
                activity = activity5;
                List<ProductComponent> list2 = list;
                xye.a(stytchTheme.getLogoUrl(), null, m8b.n(r08Var, 0.0f, 0.0f, 100.0f, 50.0f), qc5Var, 48, 2040);
                if (organizationData != null) {
                    organizationLogoUrl = organizationData.getOrganizationLogoUrl();
                } else {
                    organizationLogoUrl = null;
                }
                modifier = null;
                xye.a(organizationLogoUrl, null, m8b.n(r08Var, 0.0f, 0.0f, 100.0f, 50.0f), qc5Var, 48, 2040);
                qc5Var = qc5Var;
                qc5Var.q(true);
                qc5Var.e0(1590359348);
                if (!stytchTheme.getHideHeaderText()) {
                    z = false;
                } else if (z25) {
                    qc5Var.e0(2056560759);
                    iw2 iw2VarA2 = hw2.a(kjd.e, mm5.B1, qc5Var, 54);
                    iB2 = cjf.b(qc5Var);
                    gx8 gx8VarM3 = qc5Var.m();
                    Modifier modifierF3 = gjf.f(qc5Var, r08Var);
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(f63Var);
                    } else {
                        qc5Var.r0();
                    }
                    bjf.j(nrVar2, qc5Var, iw2VarA2);
                    bjf.j(nrVar3, qc5Var, gx8VarM3);
                    if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB2))) {
                        hh3.v(iB2, qc5Var, iB2, nrVar4);
                    }
                    bjf.j(nrVar, qc5Var, modifierF3);
                    PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_email_verification_flow_title), 0, null, qc5Var, 0, 13);
                    i1f.a(qc5Var, m8b.f(r08Var, 24.0f));
                    BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_email_verification_flow_body), 0, (qv2) null, qc5Var, 0, 13);
                    qc5Var.q(true);
                    z = false;
                    qc5Var.q(false);
                } else {
                    z = false;
                    qc5Var.e0(2057104654);
                    PageTitleKt.m114PageTitleY15OHEs(null, str, 0, null, qc5Var, 0, 13);
                    qc5Var.q(false);
                }
                qc5Var.q(z);
                qc5Var.e0(1590388449);
                arrayList = new ArrayList(kv2.d(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    i3 = WhenMappings.$EnumSwitchMapping$1[((ProductComponent) it.next()).ordinal()];
                    i4 = 14;
                    i5 = 17;
                    obj = iic.a;
                    j48Var = s43.a;
                    switch (i3) {
                        case 1:
                            modifier2 = modifier;
                            i6 = i12;
                            c = '\n';
                            z2 = false;
                            qc5Var.e0(1056376565);
                            EmailState emailState = mainScreenState.getEmailState();
                            qc5Var.e0(1835204029);
                            i7 = i6 & 112;
                            if (i7 == 32) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            objS = qc5Var.S();
                            if (z3 || objS == j48Var) {
                                objS = new jz(i4, function1);
                                qc5Var.o0(objS);
                            }
                            qc5Var.q(false);
                            os6 os6Var = new os6(62, (Function1) objS);
                            qc5Var.e0(1835195799);
                            if (i7 == 32) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            objS2 = qc5Var.S();
                            if (z4 || objS2 == j48Var) {
                                objS2 = new jz(15, function1);
                                qc5Var.o0(objS2);
                            }
                            Function1 function2 = (Function1) objS2;
                            qc5Var.q(false);
                            qc5Var.e0(1835199244);
                            if (i7 == 32) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objS3 = qc5Var.S();
                            if (z5 || objS3 == j48Var) {
                                objS3 = new xu1(11, function1);
                                qc5Var.o0(objS3);
                            }
                            qc5Var.q(false);
                            EmailEntryKt.EmailEntry(emailState, os6Var, function2, (ma5) objS3, qc5Var, 0, 0);
                            qc5Var.q(false);
                            arrayList2 = arrayList;
                            arrayList2.add(obj);
                            arrayList = arrayList2;
                            authFlowType2 = authFlowType2;
                            modifier = modifier2;
                            i12 = i6;
                            mainScreenState2 = mainScreenState;
                            break;
                        case 2:
                            ArrayList arrayList5 = arrayList;
                            modifier2 = modifier;
                            i6 = i12;
                            authFlowType2 = authFlowType2;
                            c = '\n';
                            z2 = false;
                            qc5Var.e0(1057052117);
                            EmailState emailState2 = mainScreenState.getEmailState();
                            qc5Var.e0(1835225821);
                            i8 = i6 & 112;
                            if (i8 == 32) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS4 = qc5Var.S();
                            if (z6 || objS4 == j48Var) {
                                objS4 = new jz(16, function1);
                                qc5Var.o0(objS4);
                            }
                            qc5Var.q(false);
                            os6 os6Var2 = new os6(62, (Function1) objS4);
                            qc5Var.e0(1835217591);
                            if (i8 == 32) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            objS5 = qc5Var.S();
                            if (z7 || objS5 == j48Var) {
                                objS5 = new jz(i5, function1);
                                qc5Var.o0(objS5);
                            }
                            Function1 function3 = (Function1) objS5;
                            qc5Var.q(false);
                            qc5Var.e0(1835221036);
                            if (i8 == 32) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            objS6 = qc5Var.S();
                            if (z8 || objS6 == j48Var) {
                                objS6 = new xu1(12, function1);
                                qc5Var.o0(objS6);
                            }
                            qc5Var.q(false);
                            EmailEntryKt.EmailEntry(emailState2, os6Var2, function3, (ma5) objS6, qc5Var, 0, 0);
                            qc5Var.q(false);
                            arrayList2 = arrayList5;
                            arrayList2.add(obj);
                            arrayList = arrayList2;
                            authFlowType2 = authFlowType2;
                            modifier = modifier2;
                            i12 = i6;
                            mainScreenState2 = mainScreenState;
                            break;
                        case 3:
                            ArrayList arrayList6 = arrayList;
                            modifier2 = modifier;
                            j48Var2 = j48Var;
                            i6 = i12;
                            authFlowType2 = authFlowType2;
                            activity2 = activity;
                            qc5Var.e0(1057725034);
                            List<B2BOAuthProviderConfig> oauthProviderSettings = mainScreenState.getOauthProviderSettings();
                            c2 = '\n';
                            arrayList3 = new ArrayList(kv2.d(oauthProviderSettings, 10));
                            it2 = oauthProviderSettings.iterator();
                            while (it2.hasNext()) {
                                B2BOAuthProviderConfig b2BOAuthProviderConfig = (B2BOAuthProviderConfig) it2.next();
                                Modifier modifierJ = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 8.0f, 1);
                                ir8 painterResource = B2BOAuthProvidersExtKt.toPainterResource(b2BOAuthProviderConfig.getType(), qc5Var, 0);
                                String strName = b2BOAuthProviderConfig.getType().name();
                                String strH = j5f.h(R.string.stytch_provider_continue_with, new Object[]{B2BOAuthProvidersExtKt.toTitle(b2BOAuthProviderConfig.getType())}, qc5Var);
                                qc5Var.e0(-247043720);
                                if ((i6 & 112) == 32) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                zI = z9 | qc5Var.i(activity2) | qc5Var.i(b2BOAuthProviderConfig);
                                objS7 = qc5Var.S();
                                if (zI) {
                                    j48Var3 = j48Var2;
                                } else {
                                    j48Var3 = j48Var2;
                                    if (objS7 == j48Var3) {
                                    }
                                    qc5Var.q(false);
                                    qc5 qc5Var2 = qc5Var;
                                    SocialLoginButtonKt.SocialLoginButton(modifierJ, (ma5) objS7, painterResource, strName, null, strH, qc5Var2, 6, 16);
                                    qc5Var = qc5Var2;
                                    arrayList3.add(obj);
                                    j48Var2 = j48Var3;
                                    it2 = it2;
                                    c2 = '\n';
                                    activity2 = activity2;
                                }
                                objS7 = new jl2(22, function1, activity2, b2BOAuthProviderConfig);
                                qc5Var.o0(objS7);
                                qc5Var.q(false);
                                qc5 qc5Var3 = qc5Var;
                                SocialLoginButtonKt.SocialLoginButton(modifierJ, (ma5) objS7, painterResource, strName, null, strH, qc5Var3, 6, 16);
                                qc5Var = qc5Var3;
                                arrayList3.add(obj);
                                j48Var2 = j48Var3;
                                it2 = it2;
                                c2 = '\n';
                                activity2 = activity2;
                            }
                            activity = activity2;
                            c = c2;
                            z2 = false;
                            qc5Var.q(false);
                            obj = arrayList3;
                            arrayList2 = arrayList6;
                            arrayList2.add(obj);
                            arrayList = arrayList2;
                            authFlowType2 = authFlowType2;
                            modifier = modifier2;
                            i12 = i6;
                            mainScreenState2 = mainScreenState;
                            break;
                        case 4:
                            ArrayList arrayList7 = arrayList;
                            modifier2 = modifier;
                            j48Var4 = j48Var;
                            i6 = i12;
                            authFlowType2 = authFlowType2;
                            context2 = context;
                            z10 = false;
                            z10 = false;
                            qc5Var.e0(1058536552);
                            if (authFlowType2 == AuthFlowType.DISCOVERY) {
                                qc5Var.e0(1058565909);
                                Modifier modifierJ2 = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 8.0f, 1);
                                String strH2 = j5f.h(R.string.stytch_provider_continue_with, new Object[]{j5f.i(qc5Var, R.string.stytch_provider_name_sso)}, qc5Var);
                                ir8 ir8VarD = pof.d(qc5Var, R.drawable.sso);
                                qc5Var.e0(1835283884);
                                if ((i6 & 112) == 32) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                objS9 = qc5Var.S();
                                if (z15 || objS9 == j48Var4) {
                                    objS9 = new xu1(13, function1);
                                    qc5Var.o0(objS9);
                                }
                                qc5Var.q(false);
                                qc5 qc5Var4 = qc5Var;
                                SocialLoginButtonKt.SocialLoginButton(modifierJ2, (ma5) objS9, ir8VarD, "SSO", null, strH2, qc5Var4, 3078, 16);
                                qc5Var = qc5Var4;
                                qc5Var.q(false);
                                context = context2;
                                z14 = false;
                                activity4 = activity;
                                obj3 = obj;
                            } else {
                                qc5Var.e0(1059359571);
                                if (organizationData != null) {
                                    ssoActiveConnections = organizationData.getSsoActiveConnections();
                                } else {
                                    r3 = modifier2;
                                }
                                if (r3 == 0) {
                                    r3 = ssoActiveConnections;
                                    obj2 = modifier2;
                                } else {
                                    r3 = ssoActiveConnections;
                                    arrayList4 = new ArrayList(kv2.d(r3, 10));
                                    for (SSOActiveConnection sSOActiveConnection : r3) {
                                        Modifier modifierJ3 = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 8.0f, 1);
                                        String strH3 = j5f.h(R.string.stytch_provider_continue_with, new Object[]{sSOActiveConnection.getDisplayName()}, qc5Var);
                                        ir8 painterResource2 = SSOActiveConnectionExtKt.toPainterResource(sSOActiveConnection, qc5Var, z10 ? 1 : 0);
                                        String displayName = sSOActiveConnection.getDisplayName();
                                        qc5Var.e0(-246989703);
                                        if ((i6 & 112) == 32) {
                                            z11 = true;
                                        } else {
                                            z11 = z10 ? 1 : 0;
                                        }
                                        activity3 = activity;
                                        z12 = (z11 | (qc5Var.i(activity3) ? 1 : 0) ? 1 : 0) | (qc5Var.i(sSOActiveConnection) ? 1 : 0);
                                        objS8 = qc5Var.S();
                                        if (!z12 || objS8 == j48Var4) {
                                            z13 = false;
                                            objS8 = new ln7(function1, activity3, sSOActiveConnection, false ? 1 : 0);
                                            qc5Var.o0(objS8);
                                        } else {
                                            z13 = false;
                                        }
                                        qc5Var.q(z13);
                                        qc5 qc5Var5 = qc5Var;
                                        SocialLoginButtonKt.SocialLoginButton(modifierJ3, (ma5) objS8, painterResource2, displayName, null, strH3, qc5Var5, 6, 16);
                                        qc5Var = qc5Var5;
                                        arrayList4.add(obj);
                                        activity = activity3;
                                        z10 = z13;
                                        context2 = context2;
                                        j48Var4 = j48Var4;
                                    }
                                    obj2 = arrayList4;
                                }
                                context = context2;
                                z14 = z10;
                                activity4 = activity;
                                qc5Var.q(z14);
                                obj3 = obj2;
                            }
                            qc5Var.q(z14);
                            activity = activity4;
                            arrayList2 = arrayList7;
                            c = '\n';
                            obj = obj3;
                            z2 = false;
                            arrayList2.add(obj);
                            arrayList = arrayList2;
                            authFlowType2 = authFlowType2;
                            modifier = modifier2;
                            i12 = i6;
                            mainScreenState2 = mainScreenState;
                            break;
                        case 5:
                            qc5Var.e0(1060501301);
                            EmailState emailState3 = mainScreenState2.getEmailState();
                            PasswordState passwordState = mainScreenState2.getPasswordState();
                            qc5Var.e0(1835328695);
                            i9 = i12 & 112;
                            if (i9 == 32) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            objS10 = qc5Var.S();
                            if (z16 || objS10 == j48Var) {
                                objS10 = new jz(18, function1);
                                qc5Var.o0(objS10);
                            }
                            Function1 function4 = (Function1) objS10;
                            qc5Var.q(false);
                            qc5Var.e0(1835340084);
                            if (i9 == 32) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            objS11 = qc5Var.S();
                            if (z17 || objS11 == j48Var) {
                                objS11 = new xu1(i4, function1);
                                qc5Var.o0(objS11);
                            }
                            ma5 ma5Var = (ma5) objS11;
                            qc5Var.q(false);
                            qc5Var.e0(1835334003);
                            if (i9 == 32) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            objS12 = qc5Var.S();
                            if (z18 || objS12 == j48Var) {
                                objS12 = new jz(19, function1);
                                qc5Var.o0(objS12);
                            }
                            Function1 function5 = (Function1) objS12;
                            qc5Var.q(false);
                            qc5Var.e0(1835336943);
                            if (i9 == 32) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            objS13 = qc5Var.S();
                            if (z19 || objS13 == j48Var) {
                                objS13 = new xu1(15, function1);
                                qc5Var.o0(objS13);
                            }
                            qc5Var.q(false);
                            qc5 qc5Var6 = qc5Var;
                            i6 = i12;
                            modifier2 = null;
                            EmailAndPasswordEntryKt.EmailAndPasswordEntry(emailState3, function4, ma5Var, passwordState, function5, null, (ma5) objS13, qc5Var6, 0, 32);
                            qc5Var = qc5Var6;
                            Context context4 = context;
                            su styledText = StringResourceStylerKt.getStyledText(context4, R.string.stytch_b2b_trouble_signing_in, new Object[0]);
                            Modifier modifierL = xbf.l(m8b.d(r08Var, 1.0f), 0.0f, 32.0f, 0.0f, 0.0f, 13);
                            qc5Var.e0(1835355345);
                            if (i9 == 32) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            objS14 = qc5Var.S();
                            if (z20 || objS14 == j48Var) {
                                objS14 = new xu1(16, function1);
                                qc5Var.o0(objS14);
                            }
                            qc5Var.q(false);
                            BodyTextKt.m108BodyTextY15OHEs(n5e.d(modifierL, (ma5) objS14), styledText, 3, (qv2) null, qc5Var, 0, 8);
                            qc5Var.q(false);
                            context = context4;
                            c = '\n';
                            z2 = false;
                            arrayList2 = arrayList;
                            arrayList2.add(obj);
                            arrayList = arrayList2;
                            authFlowType2 = authFlowType2;
                            modifier = modifier2;
                            i12 = i6;
                            mainScreenState2 = mainScreenState;
                            break;
                        case 6:
                            qc5Var.e0(1061676170);
                            EmailState emailState4 = mainScreenState2.getEmailState();
                            qc5Var.e0(1835374781);
                            i10 = i12 & 112;
                            if (i10 == 32) {
                                z21 = true;
                            } else {
                                z21 = false;
                            }
                            objS15 = qc5Var.S();
                            if (z21 || objS15 == j48Var) {
                                objS15 = new jz(20, function1);
                                qc5Var.o0(objS15);
                            }
                            qc5Var.q(false);
                            os6 os6Var3 = new os6(62, (Function1) objS15);
                            qc5Var.e0(1835366551);
                            if (i10 == 32) {
                                z22 = true;
                            } else {
                                z22 = false;
                            }
                            objS16 = qc5Var.S();
                            if (z22 || objS16 == j48Var) {
                                objS16 = new jz(21, function1);
                                qc5Var.o0(objS16);
                            }
                            Function1 function6 = (Function1) objS16;
                            qc5Var.q(false);
                            qc5Var.e0(1835369996);
                            if (i10 == 32) {
                                z23 = true;
                            } else {
                                z23 = false;
                            }
                            objS17 = qc5Var.S();
                            if (z23 || objS17 == j48Var) {
                                objS17 = new xu1(i5, function1);
                                qc5Var.o0(objS17);
                            }
                            qc5Var.q(false);
                            EmailEntryKt.EmailEntry(emailState4, os6Var3, function6, (ma5) objS17, qc5Var, 0, 0);
                            String strI2 = j5f.i(qc5Var, R.string.stytch_b2b_button_use_a_password);
                            qc5Var.e0(1835384959);
                            if (i10 == 32) {
                                z24 = true;
                            } else {
                                z24 = false;
                            }
                            objS18 = qc5Var.S();
                            if (z24 || objS18 == j48Var) {
                                objS18 = new xu1(18, function1);
                                qc5Var.o0(objS18);
                            }
                            qc5Var.q(false);
                            StytchTextButtonKt.StytchTextButton((Modifier) null, strI2, (Integer) null, (ma5) objS18, qc5Var, 0, 5);
                            qc5Var.q(false);
                            arrayList2 = arrayList;
                            i6 = i12;
                            authFlowType2 = authFlowType2;
                            c = '\n';
                            z2 = false;
                            modifier2 = null;
                            arrayList2.add(obj);
                            arrayList = arrayList2;
                            authFlowType2 = authFlowType2;
                            modifier = modifier2;
                            i12 = i6;
                            mainScreenState2 = mainScreenState;
                            break;
                        case 7:
                            qc5Var.e0(1835390119);
                            DividerWithTextKt.DividerWithText(modifier, j5f.i(qc5Var, R.string.stytch_method_divider_text), qc5Var, 0, 1);
                            qc5Var.q(false);
                            arrayList2 = arrayList;
                            modifier2 = modifier;
                            i6 = i12;
                            authFlowType2 = authFlowType2;
                            c = '\n';
                            obj = obj;
                            z2 = false;
                            arrayList2.add(obj);
                            arrayList = arrayList2;
                            authFlowType2 = authFlowType2;
                            modifier = modifier2;
                            i12 = i6;
                            mainScreenState2 = mainScreenState;
                            break;
                        default:
                            throw ih1.n(qc5Var, 1835195422, false);
                    }
                }
                qc5Var.q(false);
                i2 = 1;
                qc5Var.q(true);
            }
            hh3.v(iB3, qc5Var, iB3, nrVar4);
            nrVar = l43.d;
            bjf.j(nrVar, qc5Var, modifierF);
            z1a z1aVarA2 = y1a.a(kjd.a, mm5.Z, qc5Var, 0);
            iB = cjf.b(qc5Var);
            gx8 gx8VarM4 = qc5Var.m();
            Modifier modifierF4 = gjf.f(qc5Var, r08Var);
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(nrVar2, qc5Var, z1aVarA2);
            bjf.j(nrVar3, qc5Var, gx8VarM4);
            if (qc5Var.S) {
                hh3.v(iB, qc5Var, iB, nrVar4);
            } else {
                hh3.v(iB, qc5Var, iB, nrVar4);
            }
            bjf.j(nrVar, qc5Var, modifierF4);
            context = context3;
            activity = activity5;
            List<ProductComponent> list3 = list;
            xye.a(stytchTheme.getLogoUrl(), null, m8b.n(r08Var, 0.0f, 0.0f, 100.0f, 50.0f), qc5Var, 48, 2040);
            if (organizationData != null) {
                organizationLogoUrl = organizationData.getOrganizationLogoUrl();
            } else {
                organizationLogoUrl = null;
            }
            modifier = null;
            xye.a(organizationLogoUrl, null, m8b.n(r08Var, 0.0f, 0.0f, 100.0f, 50.0f), qc5Var, 48, 2040);
            qc5Var = qc5Var;
            qc5Var.q(true);
            qc5Var.e0(1590359348);
            if (!stytchTheme.getHideHeaderText()) {
                z = false;
            } else if (z25) {
                qc5Var.e0(2056560759);
                iw2 iw2VarA3 = hw2.a(kjd.e, mm5.B1, qc5Var, 54);
                iB2 = cjf.b(qc5Var);
                gx8 gx8VarM5 = qc5Var.m();
                Modifier modifierF5 = gjf.f(qc5Var, r08Var);
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(nrVar2, qc5Var, iw2VarA3);
                bjf.j(nrVar3, qc5Var, gx8VarM5);
                if (qc5Var.S) {
                    hh3.v(iB2, qc5Var, iB2, nrVar4);
                } else {
                    hh3.v(iB2, qc5Var, iB2, nrVar4);
                }
                bjf.j(nrVar, qc5Var, modifierF5);
                PageTitleKt.m114PageTitleY15OHEs(null, j5f.i(qc5Var, R.string.stytch_b2b_email_verification_flow_title), 0, null, qc5Var, 0, 13);
                i1f.a(qc5Var, m8b.f(r08Var, 24.0f));
                BodyTextKt.m107BodyTextY15OHEs((Modifier) null, j5f.i(qc5Var, R.string.stytch_b2b_email_verification_flow_body), 0, (qv2) null, qc5Var, 0, 13);
                qc5Var.q(true);
                z = false;
                qc5Var.q(false);
            } else {
                z = false;
                qc5Var.e0(2057104654);
                PageTitleKt.m114PageTitleY15OHEs(null, str, 0, null, qc5Var, 0, 13);
                qc5Var.q(false);
            }
            qc5Var.q(z);
            qc5Var.e0(1590388449);
            arrayList = new ArrayList(kv2.d(list3, 10));
            it = list3.iterator();
            while (it.hasNext()) {
                i3 = WhenMappings.$EnumSwitchMapping$1[((ProductComponent) it.next()).ordinal()];
                i4 = 14;
                i5 = 17;
                obj = iic.a;
                j48Var = s43.a;
                switch (i3) {
                    case 1:
                        modifier2 = modifier;
                        i6 = i12;
                        c = '\n';
                        z2 = false;
                        qc5Var.e0(1056376565);
                        EmailState emailState5 = mainScreenState.getEmailState();
                        qc5Var.e0(1835204029);
                        i7 = i6 & 112;
                        if (i7 == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        objS = qc5Var.S();
                        if (z3) {
                            objS = new jz(i4, function1);
                            qc5Var.o0(objS);
                        } else {
                            objS = new jz(i4, function1);
                            qc5Var.o0(objS);
                        }
                        qc5Var.q(false);
                        os6 os6Var4 = new os6(62, (Function1) objS);
                        qc5Var.e0(1835195799);
                        if (i7 == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        objS2 = qc5Var.S();
                        if (z4) {
                            objS2 = new jz(15, function1);
                            qc5Var.o0(objS2);
                        } else {
                            objS2 = new jz(15, function1);
                            qc5Var.o0(objS2);
                        }
                        Function1 function7 = (Function1) objS2;
                        qc5Var.q(false);
                        qc5Var.e0(1835199244);
                        if (i7 == 32) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objS3 = qc5Var.S();
                        if (z5) {
                            objS3 = new xu1(11, function1);
                            qc5Var.o0(objS3);
                        } else {
                            objS3 = new xu1(11, function1);
                            qc5Var.o0(objS3);
                        }
                        qc5Var.q(false);
                        EmailEntryKt.EmailEntry(emailState5, os6Var4, function7, (ma5) objS3, qc5Var, 0, 0);
                        qc5Var.q(false);
                        arrayList2 = arrayList;
                        arrayList2.add(obj);
                        arrayList = arrayList2;
                        authFlowType2 = authFlowType2;
                        modifier = modifier2;
                        i12 = i6;
                        mainScreenState2 = mainScreenState;
                        break;
                    case 2:
                        ArrayList arrayList8 = arrayList;
                        modifier2 = modifier;
                        i6 = i12;
                        authFlowType2 = authFlowType2;
                        c = '\n';
                        z2 = false;
                        qc5Var.e0(1057052117);
                        EmailState emailState6 = mainScreenState.getEmailState();
                        qc5Var.e0(1835225821);
                        i8 = i6 & 112;
                        if (i8 == 32) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS4 = qc5Var.S();
                        if (z6) {
                            objS4 = new jz(16, function1);
                            qc5Var.o0(objS4);
                        } else {
                            objS4 = new jz(16, function1);
                            qc5Var.o0(objS4);
                        }
                        qc5Var.q(false);
                        os6 os6Var5 = new os6(62, (Function1) objS4);
                        qc5Var.e0(1835217591);
                        if (i8 == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        objS5 = qc5Var.S();
                        if (z7) {
                            objS5 = new jz(i5, function1);
                            qc5Var.o0(objS5);
                        } else {
                            objS5 = new jz(i5, function1);
                            qc5Var.o0(objS5);
                        }
                        Function1 function8 = (Function1) objS5;
                        qc5Var.q(false);
                        qc5Var.e0(1835221036);
                        if (i8 == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        objS6 = qc5Var.S();
                        if (z8) {
                            objS6 = new xu1(12, function1);
                            qc5Var.o0(objS6);
                        } else {
                            objS6 = new xu1(12, function1);
                            qc5Var.o0(objS6);
                        }
                        qc5Var.q(false);
                        EmailEntryKt.EmailEntry(emailState6, os6Var5, function8, (ma5) objS6, qc5Var, 0, 0);
                        qc5Var.q(false);
                        arrayList2 = arrayList8;
                        arrayList2.add(obj);
                        arrayList = arrayList2;
                        authFlowType2 = authFlowType2;
                        modifier = modifier2;
                        i12 = i6;
                        mainScreenState2 = mainScreenState;
                        break;
                    case 3:
                        ArrayList arrayList9 = arrayList;
                        modifier2 = modifier;
                        j48Var2 = j48Var;
                        i6 = i12;
                        authFlowType2 = authFlowType2;
                        activity2 = activity;
                        qc5Var.e0(1057725034);
                        List<B2BOAuthProviderConfig> oauthProviderSettings2 = mainScreenState.getOauthProviderSettings();
                        c2 = '\n';
                        arrayList3 = new ArrayList(kv2.d(oauthProviderSettings2, 10));
                        it2 = oauthProviderSettings2.iterator();
                        while (it2.hasNext()) {
                            B2BOAuthProviderConfig b2BOAuthProviderConfig2 = (B2BOAuthProviderConfig) it2.next();
                            Modifier modifierJ4 = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 8.0f, 1);
                            ir8 painterResource3 = B2BOAuthProvidersExtKt.toPainterResource(b2BOAuthProviderConfig2.getType(), qc5Var, 0);
                            String strName2 = b2BOAuthProviderConfig2.getType().name();
                            String strH4 = j5f.h(R.string.stytch_provider_continue_with, new Object[]{B2BOAuthProvidersExtKt.toTitle(b2BOAuthProviderConfig2.getType())}, qc5Var);
                            qc5Var.e0(-247043720);
                            if ((i6 & 112) == 32) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            zI = z9 | qc5Var.i(activity2) | qc5Var.i(b2BOAuthProviderConfig2);
                            objS7 = qc5Var.S();
                            if (zI) {
                                j48Var3 = j48Var2;
                                if (objS7 == j48Var3) {
                                }
                                qc5Var.q(false);
                                qc5 qc5Var7 = qc5Var;
                                SocialLoginButtonKt.SocialLoginButton(modifierJ4, (ma5) objS7, painterResource3, strName2, null, strH4, qc5Var7, 6, 16);
                                qc5Var = qc5Var7;
                                arrayList3.add(obj);
                                j48Var2 = j48Var3;
                                it2 = it2;
                                c2 = '\n';
                                activity2 = activity2;
                            } else {
                                j48Var3 = j48Var2;
                            }
                            objS7 = new jl2(22, function1, activity2, b2BOAuthProviderConfig2);
                            qc5Var.o0(objS7);
                            qc5Var.q(false);
                            qc5 qc5Var8 = qc5Var;
                            SocialLoginButtonKt.SocialLoginButton(modifierJ4, (ma5) objS7, painterResource3, strName2, null, strH4, qc5Var8, 6, 16);
                            qc5Var = qc5Var8;
                            arrayList3.add(obj);
                            j48Var2 = j48Var3;
                            it2 = it2;
                            c2 = '\n';
                            activity2 = activity2;
                        }
                        activity = activity2;
                        c = c2;
                        z2 = false;
                        qc5Var.q(false);
                        obj = arrayList3;
                        arrayList2 = arrayList9;
                        arrayList2.add(obj);
                        arrayList = arrayList2;
                        authFlowType2 = authFlowType2;
                        modifier = modifier2;
                        i12 = i6;
                        mainScreenState2 = mainScreenState;
                        break;
                    case 4:
                        ArrayList arrayList10 = arrayList;
                        modifier2 = modifier;
                        j48Var4 = j48Var;
                        i6 = i12;
                        authFlowType2 = authFlowType2;
                        context2 = context;
                        z10 = false;
                        z10 = false;
                        qc5Var.e0(1058536552);
                        if (authFlowType2 == AuthFlowType.DISCOVERY) {
                            qc5Var.e0(1058565909);
                            Modifier modifierJ5 = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 8.0f, 1);
                            String strH5 = j5f.h(R.string.stytch_provider_continue_with, new Object[]{j5f.i(qc5Var, R.string.stytch_provider_name_sso)}, qc5Var);
                            ir8 ir8VarD2 = pof.d(qc5Var, R.drawable.sso);
                            qc5Var.e0(1835283884);
                            if ((i6 & 112) == 32) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objS9 = qc5Var.S();
                            if (z15) {
                                objS9 = new xu1(13, function1);
                                qc5Var.o0(objS9);
                            } else {
                                objS9 = new xu1(13, function1);
                                qc5Var.o0(objS9);
                            }
                            qc5Var.q(false);
                            qc5 qc5Var9 = qc5Var;
                            SocialLoginButtonKt.SocialLoginButton(modifierJ5, (ma5) objS9, ir8VarD2, "SSO", null, strH5, qc5Var9, 3078, 16);
                            qc5Var = qc5Var9;
                            qc5Var.q(false);
                            context = context2;
                            z14 = false;
                            activity4 = activity;
                            obj3 = obj;
                        } else {
                            qc5Var.e0(1059359571);
                            if (organizationData != null) {
                                ssoActiveConnections = organizationData.getSsoActiveConnections();
                            } else {
                                r3 = modifier2;
                            }
                            if (r3 == 0) {
                                r3 = ssoActiveConnections;
                                obj2 = modifier2;
                            } else {
                                r3 = ssoActiveConnections;
                                arrayList4 = new ArrayList(kv2.d(r3, 10));
                                while (r16.hasNext()) {
                                    Modifier modifierJ6 = xbf.j(m8b.d(r08Var, 1.0f), 0.0f, 8.0f, 1);
                                    String strH6 = j5f.h(R.string.stytch_provider_continue_with, new Object[]{sSOActiveConnection.getDisplayName()}, qc5Var);
                                    ir8 painterResource4 = SSOActiveConnectionExtKt.toPainterResource(sSOActiveConnection, qc5Var, z10 ? 1 : 0);
                                    String displayName2 = sSOActiveConnection.getDisplayName();
                                    qc5Var.e0(-246989703);
                                    if ((i6 & 112) == 32) {
                                        z11 = true;
                                    } else {
                                        z11 = z10 ? 1 : 0;
                                    }
                                    activity3 = activity;
                                    z12 = (z11 | (qc5Var.i(activity3) ? 1 : 0) ? 1 : 0) | (qc5Var.i(sSOActiveConnection) ? 1 : 0);
                                    objS8 = qc5Var.S();
                                    if (z12) {
                                        z13 = false;
                                        objS8 = new ln7(function1, activity3, sSOActiveConnection, false ? 1 : 0);
                                        qc5Var.o0(objS8);
                                    } else {
                                        z13 = false;
                                        objS8 = new ln7(function1, activity3, sSOActiveConnection, false ? 1 : 0);
                                        qc5Var.o0(objS8);
                                    }
                                    qc5Var.q(z13);
                                    qc5 qc5Var10 = qc5Var;
                                    SocialLoginButtonKt.SocialLoginButton(modifierJ6, (ma5) objS8, painterResource4, displayName2, null, strH6, qc5Var10, 6, 16);
                                    qc5Var = qc5Var10;
                                    arrayList4.add(obj);
                                    activity = activity3;
                                    z10 = z13;
                                    context2 = context2;
                                    j48Var4 = j48Var4;
                                }
                                obj2 = arrayList4;
                            }
                            context = context2;
                            z14 = z10;
                            activity4 = activity;
                            qc5Var.q(z14);
                            obj3 = obj2;
                        }
                        qc5Var.q(z14);
                        activity = activity4;
                        arrayList2 = arrayList10;
                        c = '\n';
                        obj = obj3;
                        z2 = false;
                        arrayList2.add(obj);
                        arrayList = arrayList2;
                        authFlowType2 = authFlowType2;
                        modifier = modifier2;
                        i12 = i6;
                        mainScreenState2 = mainScreenState;
                        break;
                    case 5:
                        qc5Var.e0(1060501301);
                        EmailState emailState7 = mainScreenState2.getEmailState();
                        PasswordState passwordState2 = mainScreenState2.getPasswordState();
                        qc5Var.e0(1835328695);
                        i9 = i12 & 112;
                        if (i9 == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        objS10 = qc5Var.S();
                        if (z16) {
                            objS10 = new jz(18, function1);
                            qc5Var.o0(objS10);
                        } else {
                            objS10 = new jz(18, function1);
                            qc5Var.o0(objS10);
                        }
                        Function1 function9 = (Function1) objS10;
                        qc5Var.q(false);
                        qc5Var.e0(1835340084);
                        if (i9 == 32) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        objS11 = qc5Var.S();
                        if (z17) {
                            objS11 = new xu1(i4, function1);
                            qc5Var.o0(objS11);
                        } else {
                            objS11 = new xu1(i4, function1);
                            qc5Var.o0(objS11);
                        }
                        ma5 ma5Var2 = (ma5) objS11;
                        qc5Var.q(false);
                        qc5Var.e0(1835334003);
                        if (i9 == 32) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        objS12 = qc5Var.S();
                        if (z18) {
                            objS12 = new jz(19, function1);
                            qc5Var.o0(objS12);
                        } else {
                            objS12 = new jz(19, function1);
                            qc5Var.o0(objS12);
                        }
                        Function1 function10 = (Function1) objS12;
                        qc5Var.q(false);
                        qc5Var.e0(1835336943);
                        if (i9 == 32) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        objS13 = qc5Var.S();
                        if (z19) {
                            objS13 = new xu1(15, function1);
                            qc5Var.o0(objS13);
                        } else {
                            objS13 = new xu1(15, function1);
                            qc5Var.o0(objS13);
                        }
                        qc5Var.q(false);
                        qc5 qc5Var11 = qc5Var;
                        i6 = i12;
                        modifier2 = null;
                        EmailAndPasswordEntryKt.EmailAndPasswordEntry(emailState7, function9, ma5Var2, passwordState2, function10, null, (ma5) objS13, qc5Var11, 0, 32);
                        qc5Var = qc5Var11;
                        Context context5 = context;
                        su styledText2 = StringResourceStylerKt.getStyledText(context5, R.string.stytch_b2b_trouble_signing_in, new Object[0]);
                        Modifier modifierL2 = xbf.l(m8b.d(r08Var, 1.0f), 0.0f, 32.0f, 0.0f, 0.0f, 13);
                        qc5Var.e0(1835355345);
                        if (i9 == 32) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        objS14 = qc5Var.S();
                        if (z20) {
                            objS14 = new xu1(16, function1);
                            qc5Var.o0(objS14);
                        } else {
                            objS14 = new xu1(16, function1);
                            qc5Var.o0(objS14);
                        }
                        qc5Var.q(false);
                        BodyTextKt.m108BodyTextY15OHEs(n5e.d(modifierL2, (ma5) objS14), styledText2, 3, (qv2) null, qc5Var, 0, 8);
                        qc5Var.q(false);
                        context = context5;
                        c = '\n';
                        z2 = false;
                        arrayList2 = arrayList;
                        arrayList2.add(obj);
                        arrayList = arrayList2;
                        authFlowType2 = authFlowType2;
                        modifier = modifier2;
                        i12 = i6;
                        mainScreenState2 = mainScreenState;
                        break;
                    case 6:
                        qc5Var.e0(1061676170);
                        EmailState emailState8 = mainScreenState2.getEmailState();
                        qc5Var.e0(1835374781);
                        i10 = i12 & 112;
                        if (i10 == 32) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        objS15 = qc5Var.S();
                        if (z21) {
                            objS15 = new jz(20, function1);
                            qc5Var.o0(objS15);
                        } else {
                            objS15 = new jz(20, function1);
                            qc5Var.o0(objS15);
                        }
                        qc5Var.q(false);
                        os6 os6Var6 = new os6(62, (Function1) objS15);
                        qc5Var.e0(1835366551);
                        if (i10 == 32) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        objS16 = qc5Var.S();
                        if (z22) {
                            objS16 = new jz(21, function1);
                            qc5Var.o0(objS16);
                        } else {
                            objS16 = new jz(21, function1);
                            qc5Var.o0(objS16);
                        }
                        Function1 function11 = (Function1) objS16;
                        qc5Var.q(false);
                        qc5Var.e0(1835369996);
                        if (i10 == 32) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                        objS17 = qc5Var.S();
                        if (z23) {
                            objS17 = new xu1(i5, function1);
                            qc5Var.o0(objS17);
                        } else {
                            objS17 = new xu1(i5, function1);
                            qc5Var.o0(objS17);
                        }
                        qc5Var.q(false);
                        EmailEntryKt.EmailEntry(emailState8, os6Var6, function11, (ma5) objS17, qc5Var, 0, 0);
                        String strI3 = j5f.i(qc5Var, R.string.stytch_b2b_button_use_a_password);
                        qc5Var.e0(1835384959);
                        if (i10 == 32) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        objS18 = qc5Var.S();
                        if (z24) {
                            objS18 = new xu1(18, function1);
                            qc5Var.o0(objS18);
                        } else {
                            objS18 = new xu1(18, function1);
                            qc5Var.o0(objS18);
                        }
                        qc5Var.q(false);
                        StytchTextButtonKt.StytchTextButton((Modifier) null, strI3, (Integer) null, (ma5) objS18, qc5Var, 0, 5);
                        qc5Var.q(false);
                        arrayList2 = arrayList;
                        i6 = i12;
                        authFlowType2 = authFlowType2;
                        c = '\n';
                        z2 = false;
                        modifier2 = null;
                        arrayList2.add(obj);
                        arrayList = arrayList2;
                        authFlowType2 = authFlowType2;
                        modifier = modifier2;
                        i12 = i6;
                        mainScreenState2 = mainScreenState;
                        break;
                    case 7:
                        qc5Var.e0(1835390119);
                        DividerWithTextKt.DividerWithText(modifier, j5f.i(qc5Var, R.string.stytch_method_divider_text), qc5Var, 0, 1);
                        qc5Var.q(false);
                        arrayList2 = arrayList;
                        modifier2 = modifier;
                        i6 = i12;
                        authFlowType2 = authFlowType2;
                        c = '\n';
                        obj = obj;
                        z2 = false;
                        arrayList2.add(obj);
                        arrayList = arrayList2;
                        authFlowType2 = authFlowType2;
                        modifier = modifier2;
                        i12 = i6;
                        mainScreenState2 = mainScreenState;
                        break;
                    default:
                        throw ih1.n(qc5Var, 1835195422, false);
                }
            }
            qc5Var.q(false);
            i2 = 1;
            qc5Var.q(true);
        }
        sm9 sm9VarU2 = qc5Var.u();
        if (sm9VarU2 != null) {
            sm9VarU2.d = new bb5() { // from class: kn7
                @Override // defpackage.bb5
                public final Object invoke(Object obj4, Object obj5) {
                    int i16 = i2;
                    int i17 = i;
                    Function1 function12 = function1;
                    MainScreenState mainScreenState3 = mainScreenState;
                    Composer composer2 = (Composer) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    switch (i16) {
                        case 0:
                            return MainScreenKt.MainScreenComposable$lambda$2(mainScreenState3, function12, i17, composer2, iIntValue);
                        default:
                            return MainScreenKt.MainScreenComposable$lambda$45(mainScreenState3, function12, i17, composer2, iIntValue);
                    }
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$2(MainScreenState mainScreenState, Function1 function1, int i, Composer composer, int i2) {
        MainScreenComposable(mainScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$10$lambda$9(Function1 function1) {
        function1.invoke(MainScreenAction.HandleEmailSubmit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$12$lambda$11(Function1 function1, ns6 ns6Var) {
        ns6Var.getClass();
        function1.invoke(MainScreenAction.SetEmailShouldBeValidated.INSTANCE);
        function1.invoke(MainScreenAction.HandleEmailSubmit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$14$lambda$13(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new MainScreenAction.UpdateMemberEmailAddress(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$16$lambda$15(Function1 function1) {
        function1.invoke(MainScreenAction.HandleEmailSubmit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$19$lambda$18$lambda$17(Function1 function1, Activity activity, B2BOAuthProviderConfig b2BOAuthProviderConfig) {
        function1.invoke(new MainScreenAction.StartOAuth(activity, b2BOAuthProviderConfig));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$21$lambda$20(Function1 function1) {
        function1.invoke(MainScreenAction.StartSSODiscovery.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$24$lambda$23$lambda$22(Function1 function1, Activity activity, SSOActiveConnection sSOActiveConnection) {
        function1.invoke(new MainScreenAction.StartSSO(activity, sSOActiveConnection.getConnectionId()));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$26$lambda$25(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new MainScreenAction.UpdateMemberEmailAddress(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$28$lambda$27(Function1 function1) {
        function1.invoke(MainScreenAction.SetEmailShouldBeValidated.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$30$lambda$29(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new MainScreenAction.UpdateMemberPassword(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$32$lambda$31(Function1 function1) {
        function1.invoke(MainScreenAction.HandlePasswordSubmit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$34$lambda$33(Function1 function1) {
        function1.invoke(MainScreenAction.GoToPasswordForgot.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$36$lambda$35(Function1 function1, ns6 ns6Var) {
        ns6Var.getClass();
        function1.invoke(MainScreenAction.SetEmailShouldBeValidated.INSTANCE);
        function1.invoke(MainScreenAction.HandleEmailSubmit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$38$lambda$37(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new MainScreenAction.UpdateMemberEmailAddress(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$40$lambda$39(Function1 function1) {
        function1.invoke(MainScreenAction.HandleEmailSubmit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$42$lambda$41(Function1 function1) {
        function1.invoke(MainScreenAction.GoToPasswordAuthenticate.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$6$lambda$5(Function1 function1, ns6 ns6Var) {
        ns6Var.getClass();
        function1.invoke(MainScreenAction.SetEmailShouldBeValidated.INSTANCE);
        function1.invoke(MainScreenAction.HandleEmailSubmit.INSTANCE);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$44$lambda$43$lambda$8$lambda$7(Function1 function1, String str) {
        str.getClass();
        function1.invoke(new MainScreenAction.UpdateMemberEmailAddress(str));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$45(MainScreenState mainScreenState, Function1 function1, int i, Composer composer, int i2) {
        MainScreenComposable(mainScreenState, function1, composer, bc3.h(i | 1));
        return iic.a;
    }
}
