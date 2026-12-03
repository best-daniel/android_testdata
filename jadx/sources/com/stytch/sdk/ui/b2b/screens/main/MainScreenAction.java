package com.stytch.sdk.ui.b2b.screens.main;

import android.app.Activity;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviderConfig;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MainScreenAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToPasswordAuthenticate extends MainScreenAction {
        public static final int $stable = 0;
        public static final GoToPasswordAuthenticate INSTANCE = new GoToPasswordAuthenticate();

        private GoToPasswordAuthenticate() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToPasswordAuthenticate);
        }

        public int hashCode() {
            return 261368506;
        }

        public String toString() {
            return "GoToPasswordAuthenticate";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToPasswordForgot extends MainScreenAction {
        public static final int $stable = 0;
        public static final GoToPasswordForgot INSTANCE = new GoToPasswordForgot();

        private GoToPasswordForgot() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToPasswordForgot);
        }

        public int hashCode() {
            return -443287864;
        }

        public String toString() {
            return "GoToPasswordForgot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class HandleEmailSubmit extends MainScreenAction {
        public static final int $stable = 0;
        public static final HandleEmailSubmit INSTANCE = new HandleEmailSubmit();

        private HandleEmailSubmit() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HandleEmailSubmit);
        }

        public int hashCode() {
            return -1419425307;
        }

        public String toString() {
            return "HandleEmailSubmit";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class HandlePasswordSubmit extends MainScreenAction {
        public static final int $stable = 0;
        public static final HandlePasswordSubmit INSTANCE = new HandlePasswordSubmit();

        private HandlePasswordSubmit() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof HandlePasswordSubmit);
        }

        public int hashCode() {
            return 519285218;
        }

        public String toString() {
            return "HandlePasswordSubmit";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class SetB2BError extends MainScreenAction {
        public static final int $stable = 0;
        private final B2BErrorType error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetB2BError(B2BErrorType b2BErrorType) {
            super(null);
            b2BErrorType.getClass();
            this.error = b2BErrorType;
        }

        public static /* synthetic */ SetB2BError copy$default(SetB2BError setB2BError, B2BErrorType b2BErrorType, int i, Object obj) {
            if ((i & 1) != 0) {
                b2BErrorType = setB2BError.error;
            }
            return setB2BError.copy(b2BErrorType);
        }

        public final B2BErrorType component1() {
            return this.error;
        }

        public final SetB2BError copy(B2BErrorType b2BErrorType) {
            b2BErrorType.getClass();
            return new SetB2BError(b2BErrorType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetB2BError) && this.error == ((SetB2BError) obj).error;
        }

        public final B2BErrorType getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "SetB2BError(error=" + this.error + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SetEmailShouldBeValidated extends MainScreenAction {
        public static final int $stable = 0;
        public static final SetEmailShouldBeValidated INSTANCE = new SetEmailShouldBeValidated();

        private SetEmailShouldBeValidated() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SetEmailShouldBeValidated);
        }

        public int hashCode() {
            return -478691977;
        }

        public String toString() {
            return "SetEmailShouldBeValidated";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class StartOAuth extends MainScreenAction {
        public static final int $stable = 8;
        private final Activity context;
        private final B2BOAuthProviderConfig providerConfig;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartOAuth(Activity activity, B2BOAuthProviderConfig b2BOAuthProviderConfig) {
            super(null);
            activity.getClass();
            b2BOAuthProviderConfig.getClass();
            this.context = activity;
            this.providerConfig = b2BOAuthProviderConfig;
        }

        public static /* synthetic */ StartOAuth copy$default(StartOAuth startOAuth, Activity activity, B2BOAuthProviderConfig b2BOAuthProviderConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                activity = startOAuth.context;
            }
            if ((i & 2) != 0) {
                b2BOAuthProviderConfig = startOAuth.providerConfig;
            }
            return startOAuth.copy(activity, b2BOAuthProviderConfig);
        }

        public final Activity component1() {
            return this.context;
        }

        public final B2BOAuthProviderConfig component2() {
            return this.providerConfig;
        }

        public final StartOAuth copy(Activity activity, B2BOAuthProviderConfig b2BOAuthProviderConfig) {
            activity.getClass();
            b2BOAuthProviderConfig.getClass();
            return new StartOAuth(activity, b2BOAuthProviderConfig);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartOAuth)) {
                return false;
            }
            StartOAuth startOAuth = (StartOAuth) obj;
            return rg6.d(this.context, startOAuth.context) && rg6.d(this.providerConfig, startOAuth.providerConfig);
        }

        public final Activity getContext() {
            return this.context;
        }

        public final B2BOAuthProviderConfig getProviderConfig() {
            return this.providerConfig;
        }

        public int hashCode() {
            return this.providerConfig.hashCode() + (this.context.hashCode() * 31);
        }

        public String toString() {
            return "StartOAuth(context=" + this.context + ", providerConfig=" + this.providerConfig + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class StartSSO extends MainScreenAction {
        public static final int $stable = 8;
        private final String connectionId;
        private final Activity context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StartSSO(Activity activity, String str) {
            super(null);
            activity.getClass();
            str.getClass();
            this.context = activity;
            this.connectionId = str;
        }

        public static /* synthetic */ StartSSO copy$default(StartSSO startSSO, Activity activity, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                activity = startSSO.context;
            }
            if ((i & 2) != 0) {
                str = startSSO.connectionId;
            }
            return startSSO.copy(activity, str);
        }

        public final Activity component1() {
            return this.context;
        }

        public final String component2() {
            return this.connectionId;
        }

        public final StartSSO copy(Activity activity, String str) {
            activity.getClass();
            str.getClass();
            return new StartSSO(activity, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartSSO)) {
                return false;
            }
            StartSSO startSSO = (StartSSO) obj;
            return rg6.d(this.context, startSSO.context) && rg6.d(this.connectionId, startSSO.connectionId);
        }

        public final String getConnectionId() {
            return this.connectionId;
        }

        public final Activity getContext() {
            return this.context;
        }

        public int hashCode() {
            return this.connectionId.hashCode() + (this.context.hashCode() * 31);
        }

        public String toString() {
            return "StartSSO(context=" + this.context + ", connectionId=" + this.connectionId + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class StartSSODiscovery extends MainScreenAction {
        public static final int $stable = 0;
        public static final StartSSODiscovery INSTANCE = new StartSSODiscovery();

        private StartSSODiscovery() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof StartSSODiscovery);
        }

        public int hashCode() {
            return -644872132;
        }

        public String toString() {
            return "StartSSODiscovery";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateMemberEmailAddress extends MainScreenAction {
        public static final int $stable = 0;
        private final String emailAddress;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateMemberEmailAddress(String str) {
            super(null);
            str.getClass();
            this.emailAddress = str;
        }

        public static /* synthetic */ UpdateMemberEmailAddress copy$default(UpdateMemberEmailAddress updateMemberEmailAddress, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateMemberEmailAddress.emailAddress;
            }
            return updateMemberEmailAddress.copy(str);
        }

        public final String component1() {
            return this.emailAddress;
        }

        public final UpdateMemberEmailAddress copy(String str) {
            str.getClass();
            return new UpdateMemberEmailAddress(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdateMemberEmailAddress) && rg6.d(this.emailAddress, ((UpdateMemberEmailAddress) obj).emailAddress);
        }

        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public int hashCode() {
            return this.emailAddress.hashCode();
        }

        public String toString() {
            return oe9.m("UpdateMemberEmailAddress(emailAddress=", this.emailAddress, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateMemberPassword extends MainScreenAction {
        public static final int $stable = 0;
        private final String password;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateMemberPassword(String str) {
            super(null);
            str.getClass();
            this.password = str;
        }

        public static /* synthetic */ UpdateMemberPassword copy$default(UpdateMemberPassword updateMemberPassword, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateMemberPassword.password;
            }
            return updateMemberPassword.copy(str);
        }

        public final String component1() {
            return this.password;
        }

        public final UpdateMemberPassword copy(String str) {
            str.getClass();
            return new UpdateMemberPassword(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdateMemberPassword) && rg6.d(this.password, ((UpdateMemberPassword) obj).password);
        }

        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            return this.password.hashCode();
        }

        public String toString() {
            return oe9.m("UpdateMemberPassword(password=", this.password, ")");
        }
    }

    public /* synthetic */ MainScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MainScreenAction() {
    }
}
