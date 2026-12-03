package com.stytch.sdk.ui.b2b.screens.smsOTPEnrollment;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ih1;
import defpackage.oe9;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SMSOTPEnrollmentAction {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class GoToMFAEnrollment extends SMSOTPEnrollmentAction {
        public static final int $stable = 0;
        public static final GoToMFAEnrollment INSTANCE = new GoToMFAEnrollment();

        private GoToMFAEnrollment() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof GoToMFAEnrollment);
        }

        public int hashCode() {
            return 687408374;
        }

        public String toString() {
            return "GoToMFAEnrollment";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class Send extends SMSOTPEnrollmentAction {
        public static final int $stable = 0;
        private final boolean isEnrolling;

        public Send(boolean z) {
            super(null);
            this.isEnrolling = z;
        }

        public static /* synthetic */ Send copy$default(Send send, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = send.isEnrolling;
            }
            return send.copy(z);
        }

        public final boolean component1() {
            return this.isEnrolling;
        }

        public final Send copy(boolean z) {
            return new Send(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Send) && this.isEnrolling == ((Send) obj).isEnrolling;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isEnrolling);
        }

        public final boolean isEnrolling() {
            return this.isEnrolling;
        }

        public String toString() {
            return ih1.j("Send(isEnrolling=", ")", this.isEnrolling);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateMemberCountryCode extends SMSOTPEnrollmentAction {
        public static final int $stable = 0;
        private final String countryCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateMemberCountryCode(String str) {
            super(null);
            str.getClass();
            this.countryCode = str;
        }

        public static /* synthetic */ UpdateMemberCountryCode copy$default(UpdateMemberCountryCode updateMemberCountryCode, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateMemberCountryCode.countryCode;
            }
            return updateMemberCountryCode.copy(str);
        }

        public final String component1() {
            return this.countryCode;
        }

        public final UpdateMemberCountryCode copy(String str) {
            str.getClass();
            return new UpdateMemberCountryCode(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdateMemberCountryCode) && rg6.d(this.countryCode, ((UpdateMemberCountryCode) obj).countryCode);
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public int hashCode() {
            return this.countryCode.hashCode();
        }

        public String toString() {
            return oe9.m("UpdateMemberCountryCode(countryCode=", this.countryCode, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateMemberPhoneNumber extends SMSOTPEnrollmentAction {
        public static final int $stable = 0;
        private final String phoneNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateMemberPhoneNumber(String str) {
            super(null);
            str.getClass();
            this.phoneNumber = str;
        }

        public static /* synthetic */ UpdateMemberPhoneNumber copy$default(UpdateMemberPhoneNumber updateMemberPhoneNumber, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateMemberPhoneNumber.phoneNumber;
            }
            return updateMemberPhoneNumber.copy(str);
        }

        public final String component1() {
            return this.phoneNumber;
        }

        public final UpdateMemberPhoneNumber copy(String str) {
            str.getClass();
            return new UpdateMemberPhoneNumber(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdateMemberPhoneNumber) && rg6.d(this.phoneNumber, ((UpdateMemberPhoneNumber) obj).phoneNumber);
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public int hashCode() {
            return this.phoneNumber.hashCode();
        }

        public String toString() {
            return oe9.m("UpdateMemberPhoneNumber(phoneNumber=", this.phoneNumber, ")");
        }
    }

    public /* synthetic */ SMSOTPEnrollmentAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SMSOTPEnrollmentAction() {
    }
}
