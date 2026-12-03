package com.stytch.sdk.ui.b2b.domain;

import com.stytch.sdk.ui.b2b.data.B2BUIAction;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.SetActiveOrganization;
import com.stytch.sdk.ui.b2b.data.SetAuthFlowType;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.data.SetDeeplinkTokenPair;
import com.stytch.sdk.ui.b2b.data.SetDiscoveredOrganizations;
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
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ B2BUIAction b;

    public /* synthetic */ a(B2BUIAction b2BUIAction, int i) {
        this.a = i;
        this.b = b2BUIAction;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        B2BUIAction b2BUIAction = this.b;
        switch (i) {
            case 0:
                return B2BUIStateMachine$1$1$1.invokeSuspend$lambda$0((UpdateEmailState) b2BUIAction, (B2BUIState) obj);
            case 1:
                return B2BUIStateMachine$1$1$10.invokeSuspend$lambda$0((SetPostAuthScreen) b2BUIAction, (B2BUIState) obj);
            case 2:
                return B2BUIStateMachine$1$1$11.invokeSuspend$lambda$0((SetLoading) b2BUIAction, (B2BUIState) obj);
            case 3:
                return B2BUIStateMachine$1$1$12.invokeSuspend$lambda$0((SetGenericError) b2BUIAction, (B2BUIState) obj);
            case 4:
                return B2BUIStateMachine$1$1$13.invokeSuspend$lambda$0((SetB2BError) b2BUIAction, (B2BUIState) obj);
            case 5:
                return B2BUIStateMachine$1$1$14.invokeSuspend$lambda$0((SetDeeplinkTokenPair) b2BUIAction, (B2BUIState) obj);
            case 6:
                return B2BUIStateMachine$1$1$15.invokeSuspend$lambda$0((SetNextRoute) b2BUIAction, (B2BUIState) obj);
            case 7:
                return B2BUIStateMachine$1$1$17.invokeSuspend$lambda$0((SetIsSearchingForOrganizationBySlug) b2BUIAction, (B2BUIState) obj);
            case 8:
                return B2BUIStateMachine$1$1$2.invokeSuspend$lambda$0((UpdatePasswordState) b2BUIAction, (B2BUIState) obj);
            case 9:
                return B2BUIStateMachine$1$1$3.invokeSuspend$lambda$0((UpdatePhoneNumberState) b2BUIAction, (B2BUIState) obj);
            case 10:
                return B2BUIStateMachine$1$1$4.invokeSuspend$lambda$0((SetAuthFlowType) b2BUIAction, (B2BUIState) obj);
            case 11:
                return B2BUIStateMachine$1$1$5.invokeSuspend$lambda$0((SetActiveOrganization) b2BUIAction, (B2BUIState) obj);
            case 12:
                return B2BUIStateMachine$1$1$6.invokeSuspend$lambda$0((SetDiscoveredOrganizations) b2BUIAction, (B2BUIState) obj);
            case 13:
                return B2BUIStateMachine$1$1$7.invokeSuspend$lambda$0((UpdateMfaPrimaryInfoState) b2BUIAction, (B2BUIState) obj);
            case 14:
                return B2BUIStateMachine$1$1$8.invokeSuspend$lambda$0((UpdateMfaSmsState) b2BUIAction, (B2BUIState) obj);
            default:
                return B2BUIStateMachine$1$1$9.invokeSuspend$lambda$0((UpdateMfaTotpState) b2BUIAction, (B2BUIState) obj);
        }
    }
}
