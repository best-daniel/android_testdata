package com.stytch.sdk.ui.b2b.screens.passwordForgot;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PasswordForgotAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class ResetEverything extends PasswordForgotAction {
        public static final int $stable = 0;
        public static final ResetEverything INSTANCE = new ResetEverything();

        private ResetEverything() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ResetEverything);
        }

        public int hashCode() {
            return -1200086065;
        }

        public String toString() {
            return "ResetEverything";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SetEmailAddressShouldBeValidated extends PasswordForgotAction {
        public static final int $stable = 0;
        public static final SetEmailAddressShouldBeValidated INSTANCE = new SetEmailAddressShouldBeValidated();

        private SetEmailAddressShouldBeValidated() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SetEmailAddressShouldBeValidated);
        }

        public int hashCode() {
            return -1302877327;
        }

        public String toString() {
            return "SetEmailAddressShouldBeValidated";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Submit extends PasswordForgotAction {
        public static final int $stable = 0;
        public static final Submit INSTANCE = new Submit();

        private Submit() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Submit);
        }

        public int hashCode() {
            return -667653365;
        }

        public String toString() {
            return "Submit";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateMemberEmailAddress extends PasswordForgotAction {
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

    public /* synthetic */ PasswordForgotAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private PasswordForgotAction() {
    }
}
