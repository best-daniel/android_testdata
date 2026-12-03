package com.stytch.sdk.ui.b2b.domain;

import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.HandleStepUpAuthentication;
import com.stytch.sdk.ui.b2b.data.ResetEverything;
import com.stytch.sdk.ui.b2b.data.SetActiveOrganization;
import com.stytch.sdk.ui.b2b.data.SetAuthFlowType;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.data.SetDeeplinkTokenPair;
import com.stytch.sdk.ui.b2b.data.SetDiscoveredOrganizations;
import com.stytch.sdk.ui.b2b.data.SetDiscoveredSSOConnections;
import com.stytch.sdk.ui.b2b.data.SetGenericError;
import com.stytch.sdk.ui.b2b.data.SetIsSearchingForOrganizationBySlug;
import com.stytch.sdk.ui.b2b.data.SetLoading;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.SetPostAuthScreen;
import com.stytch.sdk.ui.b2b.data.UpdateEmailState;
import com.stytch.sdk.ui.b2b.data.UpdateMfaPrimaryInfoState;
import com.stytch.sdk.ui.b2b.data.UpdateMfaSmsState;
import com.stytch.sdk.ui.b2b.data.UpdateMfaTotpState;
import com.stytch.sdk.ui.b2b.data.UpdatePasswordState;
import com.stytch.sdk.ui.b2b.data.UpdatePhoneNumberState;
import defpackage.b45;
import defpackage.c45;
import defpackage.gh3;
import defpackage.iic;
import defpackage.kz;
import defpackage.ms2;
import defpackage.ov2;
import defpackage.q66;
import defpackage.yo9;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BUIStateMachine extends b45 {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BUIStateMachine(B2BUIState b2BUIState) {
        super(b2BUIState);
        b2BUIState.getClass();
        spec(new kz(28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic _init_$lambda$1(c45 c45Var) {
        c45Var.getClass();
        ms2 ms2VarA = yo9.a(B2BUIState.class);
        ArrayList arrayList = c45Var.a;
        q66 q66Var = new q66(new gh3(ms2VarA, 27));
        lambda$1$lambda$0(q66Var);
        ov2.A(arrayList, q66Var.a);
        return iic.a;
    }

    private static final iic lambda$1$lambda$0(q66 q66Var) {
        q66Var.getClass();
        q66Var.a(yo9.a(UpdateEmailState.class), new B2BUIStateMachine$1$1$1(null));
        q66Var.a(yo9.a(UpdatePasswordState.class), new B2BUIStateMachine$1$1$2(null));
        q66Var.a(yo9.a(UpdatePhoneNumberState.class), new B2BUIStateMachine$1$1$3(null));
        q66Var.a(yo9.a(SetAuthFlowType.class), new B2BUIStateMachine$1$1$4(null));
        q66Var.a(yo9.a(SetActiveOrganization.class), new B2BUIStateMachine$1$1$5(null));
        q66Var.a(yo9.a(SetDiscoveredOrganizations.class), new B2BUIStateMachine$1$1$6(null));
        q66Var.a(yo9.a(UpdateMfaPrimaryInfoState.class), new B2BUIStateMachine$1$1$7(null));
        q66Var.a(yo9.a(UpdateMfaSmsState.class), new B2BUIStateMachine$1$1$8(null));
        q66Var.a(yo9.a(UpdateMfaTotpState.class), new B2BUIStateMachine$1$1$9(null));
        q66Var.a(yo9.a(SetPostAuthScreen.class), new B2BUIStateMachine$1$1$10(null));
        q66Var.a(yo9.a(SetLoading.class), new B2BUIStateMachine$1$1$11(null));
        q66Var.a(yo9.a(SetGenericError.class), new B2BUIStateMachine$1$1$12(null));
        q66Var.a(yo9.a(SetB2BError.class), new B2BUIStateMachine$1$1$13(null));
        q66Var.a(yo9.a(SetDeeplinkTokenPair.class), new B2BUIStateMachine$1$1$14(null));
        q66Var.a(yo9.a(SetNextRoute.class), new B2BUIStateMachine$1$1$15(null));
        q66Var.a(yo9.a(HandleStepUpAuthentication.class), new B2BUIStateMachine$1$1$16(null));
        q66Var.a(yo9.a(SetIsSearchingForOrganizationBySlug.class), new B2BUIStateMachine$1$1$17(null));
        q66Var.a(yo9.a(ResetEverything.class), new B2BUIStateMachine$1$1$18(null));
        q66Var.a(yo9.a(SetDiscoveredSSOConnections.class), new B2BUIStateMachine$1$1$19(null));
        return iic.a;
    }
}
