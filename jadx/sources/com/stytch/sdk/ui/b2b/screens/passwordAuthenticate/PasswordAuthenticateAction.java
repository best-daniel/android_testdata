package com.stytch.sdk.ui.b2b.screens.passwordAuthenticate;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PasswordAuthenticateAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Authenticate extends PasswordAuthenticateAction {
        public static final int $stable = 0;
        public static final Authenticate INSTANCE = new Authenticate();

        private Authenticate() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Authenticate);
        }

        public int hashCode() {
            return -225314104;
        }

        public String toString() {
            return "Authenticate";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToPasswordForgot extends PasswordAuthenticateAction {
        public static final int $stable = 0;
        public static final GoToPasswordForgot INSTANCE = new GoToPasswordForgot();

        private GoToPasswordForgot() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToPasswordForgot);
        }

        public int hashCode() {
            return -172186700;
        }

        public String toString() {
            return "GoToPasswordForgot";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetEverything extends PasswordAuthenticateAction {
        public static final int $stable = 0;
        public static final ResetEverything INSTANCE = new ResetEverything();

        private ResetEverything() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetEverything);
        }

        public int hashCode() {
            return 1661497487;
        }

        public String toString() {
            return "ResetEverything";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateMemberEmailAddress extends PasswordAuthenticateAction {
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
    public static final class UpdateMemberPassword extends PasswordAuthenticateAction {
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

    public /* synthetic */ PasswordAuthenticateAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PasswordAuthenticateAction() {
    }
}
