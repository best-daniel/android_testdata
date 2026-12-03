package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.passwords.Passwords;
import defpackage.ch0;
import defpackage.in6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class PasswordOptions implements Parcelable {
    private final Integer loginExpirationMinutes;
    private final Integer resetPasswordExpirationMinutes;
    private final String resetPasswordTemplateId;
    public static final Parcelable.Creator<PasswordOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ PasswordOptions(Integer num, Integer num2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str);
    }

    public static /* synthetic */ PasswordOptions copy$default(PasswordOptions passwordOptions, Integer num, Integer num2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = passwordOptions.loginExpirationMinutes;
        }
        if ((i & 2) != 0) {
            num2 = passwordOptions.resetPasswordExpirationMinutes;
        }
        if ((i & 4) != 0) {
            str = passwordOptions.resetPasswordTemplateId;
        }
        return passwordOptions.copy(num, num2, str);
    }

    public final Integer component1() {
        return this.loginExpirationMinutes;
    }

    public final Integer component2() {
        return this.resetPasswordExpirationMinutes;
    }

    public final String component3() {
        return this.resetPasswordTemplateId;
    }

    public final PasswordOptions copy(Integer num, Integer num2, String str) {
        return new PasswordOptions(num, num2, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordOptions)) {
            return false;
        }
        PasswordOptions passwordOptions = (PasswordOptions) obj;
        return rg6.d(this.loginExpirationMinutes, passwordOptions.loginExpirationMinutes) && rg6.d(this.resetPasswordExpirationMinutes, passwordOptions.resetPasswordExpirationMinutes) && rg6.d(this.resetPasswordTemplateId, passwordOptions.resetPasswordTemplateId);
    }

    public final Integer getLoginExpirationMinutes() {
        return this.loginExpirationMinutes;
    }

    public final Integer getResetPasswordExpirationMinutes() {
        return this.resetPasswordExpirationMinutes;
    }

    public final String getResetPasswordTemplateId() {
        return this.resetPasswordTemplateId;
    }

    public int hashCode() {
        Integer num = this.loginExpirationMinutes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.resetPasswordExpirationMinutes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.resetPasswordTemplateId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final Passwords.ResetByEmailStartParameters toResetByEmailStartParameters$sdk_release(String str, String str2, Locale locale) {
        str.getClass();
        str2.getClass();
        locale.getClass();
        return new Passwords.ResetByEmailStartParameters(str, str2.concat("://b2c-ui"), this.loginExpirationMinutes, str2.concat("://b2c-ui"), this.resetPasswordExpirationMinutes, this.resetPasswordTemplateId, locale);
    }

    public String toString() {
        Integer num = this.loginExpirationMinutes;
        Integer num2 = this.resetPasswordExpirationMinutes;
        String str = this.resetPasswordTemplateId;
        StringBuilder sb = new StringBuilder("PasswordOptions(loginExpirationMinutes=");
        sb.append(num);
        sb.append(", resetPasswordExpirationMinutes=");
        sb.append(num2);
        sb.append(", resetPasswordTemplateId=");
        return ch0.l(sb, str, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Integer num = this.loginExpirationMinutes;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Integer num2 = this.resetPasswordExpirationMinutes;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.resetPasswordTemplateId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PasswordOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PasswordOptions(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordOptions[] newArray(int i) {
            return new PasswordOptions[i];
        }
    }

    public PasswordOptions(Integer num) {
        this(num, null, null, 6, null);
    }

    public PasswordOptions(Integer num, Integer num2) {
        this(num, num2, null, 4, null);
    }

    public PasswordOptions(Integer num, Integer num2, String str) {
        this.loginExpirationMinutes = num;
        this.resetPasswordExpirationMinutes = num2;
        this.resetPasswordTemplateId = str;
    }

    public PasswordOptions() {
        this(null, null, null, 7, null);
    }
}
