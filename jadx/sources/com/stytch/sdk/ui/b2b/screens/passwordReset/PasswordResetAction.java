package com.stytch.sdk.ui.b2b.screens.passwordReset;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PasswordResetAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class CallStrengthCheck extends PasswordResetAction {
        public static final int $stable = 0;
        public static final CallStrengthCheck INSTANCE = new CallStrengthCheck();

        private CallStrengthCheck() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof CallStrengthCheck);
        }

        public int hashCode() {
            return 1064512194;
        }

        public String toString() {
            return "CallStrengthCheck";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetEverything extends PasswordResetAction {
        public static final int $stable = 0;
        public static final ResetEverything INSTANCE = new ResetEverything();

        private ResetEverything() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetEverything);
        }

        public int hashCode() {
            return -1461145893;
        }

        public String toString() {
            return "ResetEverything";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Submit extends PasswordResetAction {
        public static final int $stable = 0;
        public static final Submit INSTANCE = new Submit();

        private Submit() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Submit);
        }

        public int hashCode() {
            return 214237823;
        }

        public String toString() {
            return "Submit";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateMemberPassword extends PasswordResetAction {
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

    public /* synthetic */ PasswordResetAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PasswordResetAction() {
    }
}
