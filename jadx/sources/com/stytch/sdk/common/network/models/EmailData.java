package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.hh3;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class EmailData implements Parcelable {
    private final String email;
    private final String emailId;
    private final boolean verified;
    public static final Parcelable.Creator<EmailData> CREATOR = new Creator();
    public static final int $stable = 8;

    public EmailData(String str, @zm6(name = "email_id") String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.email = str;
        this.emailId = str2;
        this.verified = z;
    }

    public static /* synthetic */ EmailData copy$default(EmailData emailData, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emailData.email;
        }
        if ((i & 2) != 0) {
            str2 = emailData.emailId;
        }
        if ((i & 4) != 0) {
            z = emailData.verified;
        }
        return emailData.copy(str, str2, z);
    }

    public final String component1() {
        return this.email;
    }

    public final String component2() {
        return this.emailId;
    }

    public final boolean component3() {
        return this.verified;
    }

    public final EmailData copy(String str, @zm6(name = "email_id") String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return new EmailData(str, str2, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmailData)) {
            return false;
        }
        EmailData emailData = (EmailData) obj;
        return rg6.d(this.email, emailData.email) && rg6.d(this.emailId, emailData.emailId) && this.verified == emailData.verified;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getEmailId() {
        return this.emailId;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public int hashCode() {
        return Boolean.hashCode(this.verified) + ksb.h(this.email.hashCode() * 31, 31, this.emailId);
    }

    public String toString() {
        String str = this.email;
        String str2 = this.emailId;
        return hh3.m(ch0.o("EmailData(email=", str, ", emailId=", str2, ", verified="), this.verified, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.email);
        parcel.writeString(this.emailId);
        parcel.writeInt(this.verified ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<EmailData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmailData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new EmailData(parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmailData[] newArray(int i) {
            return new EmailData[i];
        }
    }
}
