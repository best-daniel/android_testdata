package com.stytch.sdk.ui.b2b.screens.emailConfirmation;

import com.stytch.sdk.R;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EmailConfirmationScreenRoute {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class EmailConfirmation extends EmailConfirmationScreenRoute {
        public static final int $stable = 0;
        public static final EmailConfirmation INSTANCE = new EmailConfirmation();

        private EmailConfirmation() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof EmailConfirmation);
        }

        public int hashCode() {
            return -7511691;
        }

        @Override // com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenRoute
        public EmailConfirmationScreenState.Ready toState(String str) {
            str.getClass();
            return new EmailConfirmationScreenState.Ready(R.string.stytch_b2b_check_your_email_title, R.string.stytch_b2b_email_confirmation_body, R.string.stytch_b2b_email_confirmation_try_again, str);
        }

        public String toString() {
            return "EmailConfirmation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class PasswordResetVerifyConfirmation extends EmailConfirmationScreenRoute {
        public static final int $stable = 0;
        public static final PasswordResetVerifyConfirmation INSTANCE = new PasswordResetVerifyConfirmation();

        private PasswordResetVerifyConfirmation() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordResetVerifyConfirmation);
        }

        public int hashCode() {
            return 695920230;
        }

        @Override // com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenRoute
        public EmailConfirmationScreenState.Ready toState(String str) {
            str.getClass();
            return new EmailConfirmationScreenState.Ready(R.string.stytch_b2b_email_verification_title, R.string.stytch_b2b_email_sent_body, R.string.stytch_b2b_email_confirmation_resend, str);
        }

        public String toString() {
            return "PasswordResetVerifyConfirmation";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class PasswordSetNewConfirmation extends EmailConfirmationScreenRoute {
        public static final int $stable = 0;
        public static final PasswordSetNewConfirmation INSTANCE = new PasswordSetNewConfirmation();

        private PasswordSetNewConfirmation() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordSetNewConfirmation);
        }

        public int hashCode() {
            return -61726678;
        }

        @Override // com.stytch.sdk.ui.b2b.screens.emailConfirmation.EmailConfirmationScreenRoute
        public EmailConfirmationScreenState.Ready toState(String str) {
            str.getClass();
            return new EmailConfirmationScreenState.Ready(R.string.stytch_b2b_check_your_email_title, R.string.stytch_b2b_email_sent_body, R.string.stytch_b2b_email_confirmation_resend, str);
        }

        public String toString() {
            return "PasswordSetNewConfirmation";
        }
    }

    public /* synthetic */ EmailConfirmationScreenRoute(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract EmailConfirmationScreenState.Ready toState(String str);

    private EmailConfirmationScreenRoute() {
    }
}
