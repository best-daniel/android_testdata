package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.consumer.otp.OTP;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class OTPDetails implements Parcelable {
    public static final int $stable = 0;

    public /* synthetic */ OTPDetails(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class EmailOTP extends OTPDetails {
        public static final int $stable = 0;
        public static final Parcelable.Creator<EmailOTP> CREATOR = new Creator();
        private final String methodId;
        private final OTP.EmailOTP.Parameters parameters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmailOTP(OTP.EmailOTP.Parameters parameters, String str) {
            super(null);
            parameters.getClass();
            str.getClass();
            this.parameters = parameters;
            this.methodId = str;
        }

        public static /* synthetic */ EmailOTP copy$default(EmailOTP emailOTP, OTP.EmailOTP.Parameters parameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                parameters = emailOTP.parameters;
            }
            if ((i & 2) != 0) {
                str = emailOTP.methodId;
            }
            return emailOTP.copy(parameters, str);
        }

        public final OTP.EmailOTP.Parameters component1() {
            return this.parameters;
        }

        public final String component2() {
            return this.methodId;
        }

        public final EmailOTP copy(OTP.EmailOTP.Parameters parameters, String str) {
            parameters.getClass();
            str.getClass();
            return new EmailOTP(parameters, str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmailOTP)) {
                return false;
            }
            EmailOTP emailOTP = (EmailOTP) obj;
            return rg6.d(this.parameters, emailOTP.parameters) && rg6.d(this.methodId, emailOTP.methodId);
        }

        public final String getMethodId() {
            return this.methodId;
        }

        public final OTP.EmailOTP.Parameters getParameters() {
            return this.parameters;
        }

        public int hashCode() {
            return this.methodId.hashCode() + (this.parameters.hashCode() * 31);
        }

        public String toString() {
            return "EmailOTP(parameters=" + this.parameters + ", methodId=" + this.methodId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            this.parameters.writeToParcel(parcel, i);
            parcel.writeString(this.methodId);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<EmailOTP> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailOTP createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new EmailOTP(OTP.EmailOTP.Parameters.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailOTP[] newArray(int i) {
                return new EmailOTP[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SmsOTP extends OTPDetails {
        public static final int $stable = 0;
        public static final Parcelable.Creator<SmsOTP> CREATOR = new Creator();
        private final String methodId;
        private final OTP.SmsOTP.Parameters parameters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmsOTP(OTP.SmsOTP.Parameters parameters, String str) {
            super(null);
            parameters.getClass();
            str.getClass();
            this.parameters = parameters;
            this.methodId = str;
        }

        public static /* synthetic */ SmsOTP copy$default(SmsOTP smsOTP, OTP.SmsOTP.Parameters parameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                parameters = smsOTP.parameters;
            }
            if ((i & 2) != 0) {
                str = smsOTP.methodId;
            }
            return smsOTP.copy(parameters, str);
        }

        public final OTP.SmsOTP.Parameters component1() {
            return this.parameters;
        }

        public final String component2() {
            return this.methodId;
        }

        public final SmsOTP copy(OTP.SmsOTP.Parameters parameters, String str) {
            parameters.getClass();
            str.getClass();
            return new SmsOTP(parameters, str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SmsOTP)) {
                return false;
            }
            SmsOTP smsOTP = (SmsOTP) obj;
            return rg6.d(this.parameters, smsOTP.parameters) && rg6.d(this.methodId, smsOTP.methodId);
        }

        public final String getMethodId() {
            return this.methodId;
        }

        public final OTP.SmsOTP.Parameters getParameters() {
            return this.parameters;
        }

        public int hashCode() {
            return this.methodId.hashCode() + (this.parameters.hashCode() * 31);
        }

        public String toString() {
            return "SmsOTP(parameters=" + this.parameters + ", methodId=" + this.methodId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            this.parameters.writeToParcel(parcel, i);
            parcel.writeString(this.methodId);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<SmsOTP> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SmsOTP createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new SmsOTP(OTP.SmsOTP.Parameters.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SmsOTP[] newArray(int i) {
                return new SmsOTP[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class WhatsAppOTP extends OTPDetails {
        public static final int $stable = 0;
        public static final Parcelable.Creator<WhatsAppOTP> CREATOR = new Creator();
        private final String methodId;
        private final OTP.WhatsAppOTP.Parameters parameters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WhatsAppOTP(OTP.WhatsAppOTP.Parameters parameters, String str) {
            super(null);
            parameters.getClass();
            str.getClass();
            this.parameters = parameters;
            this.methodId = str;
        }

        public static /* synthetic */ WhatsAppOTP copy$default(WhatsAppOTP whatsAppOTP, OTP.WhatsAppOTP.Parameters parameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                parameters = whatsAppOTP.parameters;
            }
            if ((i & 2) != 0) {
                str = whatsAppOTP.methodId;
            }
            return whatsAppOTP.copy(parameters, str);
        }

        public final OTP.WhatsAppOTP.Parameters component1() {
            return this.parameters;
        }

        public final String component2() {
            return this.methodId;
        }

        public final WhatsAppOTP copy(OTP.WhatsAppOTP.Parameters parameters, String str) {
            parameters.getClass();
            str.getClass();
            return new WhatsAppOTP(parameters, str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WhatsAppOTP)) {
                return false;
            }
            WhatsAppOTP whatsAppOTP = (WhatsAppOTP) obj;
            return rg6.d(this.parameters, whatsAppOTP.parameters) && rg6.d(this.methodId, whatsAppOTP.methodId);
        }

        public final String getMethodId() {
            return this.methodId;
        }

        public final OTP.WhatsAppOTP.Parameters getParameters() {
            return this.parameters;
        }

        public int hashCode() {
            return this.methodId.hashCode() + (this.parameters.hashCode() * 31);
        }

        public String toString() {
            return "WhatsAppOTP(parameters=" + this.parameters + ", methodId=" + this.methodId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            this.parameters.writeToParcel(parcel, i);
            parcel.writeString(this.methodId);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<WhatsAppOTP> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WhatsAppOTP createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new WhatsAppOTP(OTP.WhatsAppOTP.Parameters.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final WhatsAppOTP[] newArray(int i) {
                return new WhatsAppOTP[i];
            }
        }
    }

    private OTPDetails() {
    }
}
