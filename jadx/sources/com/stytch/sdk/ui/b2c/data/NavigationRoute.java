package com.stytch.sdk.ui.b2c.data;

import com.stytch.sdk.ui.b2c.screens.EMLConfirmationScreen;
import com.stytch.sdk.ui.b2c.screens.NewUserScreen;
import com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreen;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreen;
import com.stytch.sdk.ui.b2c.screens.ReturningUserScreen;
import com.stytch.sdk.ui.b2c.screens.SetPasswordScreen;
import defpackage.ch0;
import defpackage.hp;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NavigationRoute {
    public static final int $stable = 0;

    public /* synthetic */ NavigationRoute(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract hp getScreen();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class EMLConfirmation extends NavigationRoute {
        public static final int $stable = 0;
        private final EMLDetails details;
        private final boolean isReturningUser;
        private final EMLConfirmationScreen screen;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EMLConfirmation(EMLDetails eMLDetails, boolean z) {
            super(null);
            eMLDetails.getClass();
            this.details = eMLDetails;
            this.isReturningUser = z;
            this.screen = new EMLConfirmationScreen(eMLDetails, z);
        }

        public static /* synthetic */ EMLConfirmation copy$default(EMLConfirmation eMLConfirmation, EMLDetails eMLDetails, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                eMLDetails = eMLConfirmation.details;
            }
            if ((i & 2) != 0) {
                z = eMLConfirmation.isReturningUser;
            }
            return eMLConfirmation.copy(eMLDetails, z);
        }

        public final EMLDetails component1() {
            return this.details;
        }

        public final boolean component2() {
            return this.isReturningUser;
        }

        public final EMLConfirmation copy(EMLDetails eMLDetails, boolean z) {
            eMLDetails.getClass();
            return new EMLConfirmation(eMLDetails, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EMLConfirmation)) {
                return false;
            }
            EMLConfirmation eMLConfirmation = (EMLConfirmation) obj;
            return rg6.d(this.details, eMLConfirmation.details) && this.isReturningUser == eMLConfirmation.isReturningUser;
        }

        public final EMLDetails getDetails() {
            return this.details;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isReturningUser) + (this.details.hashCode() * 31);
        }

        public final boolean isReturningUser() {
            return this.isReturningUser;
        }

        public String toString() {
            return "EMLConfirmation(details=" + this.details + ", isReturningUser=" + this.isReturningUser + ")";
        }

        @Override // com.stytch.sdk.ui.b2c.data.NavigationRoute
        public EMLConfirmationScreen getScreen() {
            return this.screen;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class NewUser extends NavigationRoute {
        public static final NewUser INSTANCE = new NewUser();
        private static final NewUserScreen screen = NewUserScreen.INSTANCE;
        public static final int $stable = 8;

        private NewUser() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NewUser);
        }

        public int hashCode() {
            return 700805775;
        }

        public String toString() {
            return "NewUser";
        }

        @Override // com.stytch.sdk.ui.b2c.data.NavigationRoute
        public NewUserScreen getScreen() {
            return screen;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OTPConfirmation extends NavigationRoute {
        public static final int $stable = 8;
        private final OTPDetails details;
        private final String emailAddress;
        private final boolean isReturningUser;
        private final OTPConfirmationScreen screen;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OTPConfirmation(OTPDetails oTPDetails, boolean z, String str) {
            super(null);
            oTPDetails.getClass();
            this.details = oTPDetails;
            this.isReturningUser = z;
            this.emailAddress = str;
            this.screen = new OTPConfirmationScreen(oTPDetails, z, str);
        }

        public static /* synthetic */ OTPConfirmation copy$default(OTPConfirmation oTPConfirmation, OTPDetails oTPDetails, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                oTPDetails = oTPConfirmation.details;
            }
            if ((i & 2) != 0) {
                z = oTPConfirmation.isReturningUser;
            }
            if ((i & 4) != 0) {
                str = oTPConfirmation.emailAddress;
            }
            return oTPConfirmation.copy(oTPDetails, z, str);
        }

        public final OTPDetails component1() {
            return this.details;
        }

        public final boolean component2() {
            return this.isReturningUser;
        }

        public final String component3() {
            return this.emailAddress;
        }

        public final OTPConfirmation copy(OTPDetails oTPDetails, boolean z, String str) {
            oTPDetails.getClass();
            return new OTPConfirmation(oTPDetails, z, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OTPConfirmation)) {
                return false;
            }
            OTPConfirmation oTPConfirmation = (OTPConfirmation) obj;
            return rg6.d(this.details, oTPConfirmation.details) && this.isReturningUser == oTPConfirmation.isReturningUser && rg6.d(this.emailAddress, oTPConfirmation.emailAddress);
        }

        public final OTPDetails getDetails() {
            return this.details;
        }

        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public int hashCode() {
            int i = ksb.i(this.details.hashCode() * 31, 31, this.isReturningUser);
            String str = this.emailAddress;
            return i + (str == null ? 0 : str.hashCode());
        }

        public final boolean isReturningUser() {
            return this.isReturningUser;
        }

        public String toString() {
            OTPDetails oTPDetails = this.details;
            boolean z = this.isReturningUser;
            String str = this.emailAddress;
            StringBuilder sb = new StringBuilder("OTPConfirmation(details=");
            sb.append(oTPDetails);
            sb.append(", isReturningUser=");
            sb.append(z);
            sb.append(", emailAddress=");
            return ch0.l(sb, str, ")");
        }

        @Override // com.stytch.sdk.ui.b2c.data.NavigationRoute
        public OTPConfirmationScreen getScreen() {
            return this.screen;
        }

        public /* synthetic */ OTPConfirmation(OTPDetails oTPDetails, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(oTPDetails, z, (i & 4) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class PasswordResetSent extends NavigationRoute {
        public static final int $stable = 0;
        private final PasswordResetDetails details;
        private final PasswordResetSentScreen screen;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PasswordResetSent(PasswordResetDetails passwordResetDetails) {
            super(null);
            passwordResetDetails.getClass();
            this.details = passwordResetDetails;
            this.screen = new PasswordResetSentScreen(passwordResetDetails);
        }

        public static /* synthetic */ PasswordResetSent copy$default(PasswordResetSent passwordResetSent, PasswordResetDetails passwordResetDetails, int i, Object obj) {
            if ((i & 1) != 0) {
                passwordResetDetails = passwordResetSent.details;
            }
            return passwordResetSent.copy(passwordResetDetails);
        }

        public final PasswordResetDetails component1() {
            return this.details;
        }

        public final PasswordResetSent copy(PasswordResetDetails passwordResetDetails) {
            passwordResetDetails.getClass();
            return new PasswordResetSent(passwordResetDetails);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PasswordResetSent) && rg6.d(this.details, ((PasswordResetSent) obj).details);
        }

        public final PasswordResetDetails getDetails() {
            return this.details;
        }

        public int hashCode() {
            return this.details.hashCode();
        }

        public String toString() {
            return "PasswordResetSent(details=" + this.details + ")";
        }

        @Override // com.stytch.sdk.ui.b2c.data.NavigationRoute
        public PasswordResetSentScreen getScreen() {
            return this.screen;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ReturningUser extends NavigationRoute {
        public static final ReturningUser INSTANCE = new ReturningUser();
        private static final ReturningUserScreen screen = ReturningUserScreen.INSTANCE;
        public static final int $stable = 8;

        private ReturningUser() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ReturningUser);
        }

        public int hashCode() {
            return -1851381343;
        }

        public String toString() {
            return "ReturningUser";
        }

        @Override // com.stytch.sdk.ui.b2c.data.NavigationRoute
        public ReturningUserScreen getScreen() {
            return screen;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SetNewPassword extends NavigationRoute {
        public static final int $stable = 8;
        private final SetPasswordScreen screen;
        private final String token;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetNewPassword(String str) {
            super(null);
            str.getClass();
            this.token = str;
            this.screen = new SetPasswordScreen(str);
        }

        public static /* synthetic */ SetNewPassword copy$default(SetNewPassword setNewPassword, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = setNewPassword.token;
            }
            return setNewPassword.copy(str);
        }

        public final String component1() {
            return this.token;
        }

        public final SetNewPassword copy(String str) {
            str.getClass();
            return new SetNewPassword(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SetNewPassword) && rg6.d(this.token, ((SetNewPassword) obj).token);
        }

        public final String getToken() {
            return this.token;
        }

        public int hashCode() {
            return this.token.hashCode();
        }

        public String toString() {
            return oe9.m("SetNewPassword(token=", this.token, ")");
        }

        @Override // com.stytch.sdk.ui.b2c.data.NavigationRoute
        public SetPasswordScreen getScreen() {
            return this.screen;
        }
    }

    private NavigationRoute() {
    }
}
