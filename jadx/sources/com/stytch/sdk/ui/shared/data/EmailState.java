package com.stytch.sdk.ui.shared.data;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hh3;
import defpackage.ksb;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EmailState implements Parcelable {
    private final String emailAddress;
    private final Boolean emailVerified;
    private final String errorMessage;
    private final Integer errorMessageId;
    private final boolean readOnly;
    private final boolean shouldValidateEmail;
    private final Boolean validEmail;
    public static final Parcelable.Creator<EmailState> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ EmailState(String str, Boolean bool, Boolean bool2, String str2, Integer num, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : bool2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : num, (i & 32) != 0 ? false : z, (i & 64) != 0 ? true : z2);
    }

    public static /* synthetic */ EmailState copy$default(EmailState emailState, String str, Boolean bool, Boolean bool2, String str2, Integer num, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emailState.emailAddress;
        }
        if ((i & 2) != 0) {
            bool = emailState.emailVerified;
        }
        if ((i & 4) != 0) {
            bool2 = emailState.validEmail;
        }
        if ((i & 8) != 0) {
            str2 = emailState.errorMessage;
        }
        if ((i & 16) != 0) {
            num = emailState.errorMessageId;
        }
        if ((i & 32) != 0) {
            z = emailState.readOnly;
        }
        if ((i & 64) != 0) {
            z2 = emailState.shouldValidateEmail;
        }
        boolean z3 = z;
        boolean z4 = z2;
        Integer num2 = num;
        Boolean bool3 = bool2;
        return emailState.copy(str, bool, bool3, str2, num2, z3, z4);
    }

    public final String component1() {
        return this.emailAddress;
    }

    public final Boolean component2() {
        return this.emailVerified;
    }

    public final Boolean component3() {
        return this.validEmail;
    }

    public final String component4() {
        return this.errorMessage;
    }

    public final Integer component5() {
        return this.errorMessageId;
    }

    public final boolean component6() {
        return this.readOnly;
    }

    public final boolean component7() {
        return this.shouldValidateEmail;
    }

    public final EmailState copy(String str, Boolean bool, Boolean bool2, String str2, Integer num, boolean z, boolean z2) {
        str.getClass();
        return new EmailState(str, bool, bool2, str2, num, z, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmailState)) {
            return false;
        }
        EmailState emailState = (EmailState) obj;
        return rg6.d(this.emailAddress, emailState.emailAddress) && rg6.d(this.emailVerified, emailState.emailVerified) && rg6.d(this.validEmail, emailState.validEmail) && rg6.d(this.errorMessage, emailState.errorMessage) && rg6.d(this.errorMessageId, emailState.errorMessageId) && this.readOnly == emailState.readOnly && this.shouldValidateEmail == emailState.shouldValidateEmail;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final Boolean getEmailVerified() {
        return this.emailVerified;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Integer getErrorMessageId() {
        return this.errorMessageId;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public final boolean getShouldValidateEmail() {
        return this.shouldValidateEmail;
    }

    public final Boolean getValidEmail() {
        return this.validEmail;
    }

    public int hashCode() {
        int iHashCode = this.emailAddress.hashCode() * 31;
        Boolean bool = this.emailVerified;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.validEmail;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.errorMessage;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.errorMessageId;
        return Boolean.hashCode(this.shouldValidateEmail) + ksb.i((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31, 31, this.readOnly);
    }

    public String toString() {
        String str = this.emailAddress;
        Boolean bool = this.emailVerified;
        Boolean bool2 = this.validEmail;
        String str2 = this.errorMessage;
        Integer num = this.errorMessageId;
        boolean z = this.readOnly;
        boolean z2 = this.shouldValidateEmail;
        StringBuilder sb = new StringBuilder("EmailState(emailAddress=");
        sb.append(str);
        sb.append(", emailVerified=");
        sb.append(bool);
        sb.append(", validEmail=");
        sb.append(bool2);
        sb.append(", errorMessage=");
        sb.append(str2);
        sb.append(", errorMessageId=");
        sb.append(num);
        sb.append(", readOnly=");
        sb.append(z);
        sb.append(", shouldValidateEmail=");
        return hh3.m(sb, z2, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.emailAddress);
        Boolean bool = this.emailVerified;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.validEmail;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.errorMessage);
        Integer num = this.errorMessageId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeInt(this.readOnly ? 1 : 0);
        parcel.writeInt(this.shouldValidateEmail ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<EmailState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmailState createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            parcel.getClass();
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            boolean z = true;
            String string2 = parcel.readString();
            Integer numValueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            if (parcel.readInt() == 0) {
                z = false;
            }
            if (parcel.readInt() == 0) {
                z = false;
            }
            return new EmailState(string, boolValueOf, boolValueOf2, string2, numValueOf, z, z);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmailState[] newArray(int i) {
            return new EmailState[i];
        }
    }

    public EmailState(String str, Boolean bool, Boolean bool2, String str2, Integer num, boolean z, boolean z2) {
        str.getClass();
        this.emailAddress = str;
        this.emailVerified = bool;
        this.validEmail = bool2;
        this.errorMessage = str2;
        this.errorMessageId = num;
        this.readOnly = z;
        this.shouldValidateEmail = z2;
    }

    public EmailState() {
        this(null, null, null, null, null, false, false, 127, null);
    }
}
