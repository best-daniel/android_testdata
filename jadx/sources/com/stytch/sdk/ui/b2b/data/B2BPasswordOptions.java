package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.in6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class B2BPasswordOptions implements Parcelable {
    private final Integer resetPasswordExpirationMinutes;
    private final String resetPasswordTemplateId;
    private final String verifyEmailTemplateId;
    public static final Parcelable.Creator<B2BPasswordOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ B2BPasswordOptions(String str, String str2, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num);
    }

    public static /* synthetic */ B2BPasswordOptions copy$default(B2BPasswordOptions b2BPasswordOptions, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b2BPasswordOptions.resetPasswordTemplateId;
        }
        if ((i & 2) != 0) {
            str2 = b2BPasswordOptions.verifyEmailTemplateId;
        }
        if ((i & 4) != 0) {
            num = b2BPasswordOptions.resetPasswordExpirationMinutes;
        }
        return b2BPasswordOptions.copy(str, str2, num);
    }

    public final String component1() {
        return this.resetPasswordTemplateId;
    }

    public final String component2() {
        return this.verifyEmailTemplateId;
    }

    public final Integer component3() {
        return this.resetPasswordExpirationMinutes;
    }

    public final B2BPasswordOptions copy(String str, String str2, Integer num) {
        return new B2BPasswordOptions(str, str2, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BPasswordOptions)) {
            return false;
        }
        B2BPasswordOptions b2BPasswordOptions = (B2BPasswordOptions) obj;
        return rg6.d(this.resetPasswordTemplateId, b2BPasswordOptions.resetPasswordTemplateId) && rg6.d(this.verifyEmailTemplateId, b2BPasswordOptions.verifyEmailTemplateId) && rg6.d(this.resetPasswordExpirationMinutes, b2BPasswordOptions.resetPasswordExpirationMinutes);
    }

    public final Integer getResetPasswordExpirationMinutes() {
        return this.resetPasswordExpirationMinutes;
    }

    public final String getResetPasswordTemplateId() {
        return this.resetPasswordTemplateId;
    }

    public final String getVerifyEmailTemplateId() {
        return this.verifyEmailTemplateId;
    }

    public int hashCode() {
        String str = this.resetPasswordTemplateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.verifyEmailTemplateId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.resetPasswordExpirationMinutes;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.resetPasswordTemplateId;
        String str2 = this.verifyEmailTemplateId;
        Integer num = this.resetPasswordExpirationMinutes;
        StringBuilder sbO = ch0.o("B2BPasswordOptions(resetPasswordTemplateId=", str, ", verifyEmailTemplateId=", str2, ", resetPasswordExpirationMinutes=");
        sbO.append(num);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.resetPasswordTemplateId);
        parcel.writeString(this.verifyEmailTemplateId);
        Integer num = this.resetPasswordExpirationMinutes;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BPasswordOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BPasswordOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BPasswordOptions(parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BPasswordOptions[] newArray(int i) {
            return new B2BPasswordOptions[i];
        }
    }

    public B2BPasswordOptions(String str, String str2, Integer num) {
        this.resetPasswordTemplateId = str;
        this.verifyEmailTemplateId = str2;
        this.resetPasswordExpirationMinutes = num;
    }

    public B2BPasswordOptions() {
        this(null, null, null, 7, null);
    }
}
