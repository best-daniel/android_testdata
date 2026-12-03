package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.magicLinks.MagicLinks;
import defpackage.in6;
import defpackage.qq6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class EmailMagicLinksOptions implements Parcelable {
    private final Integer loginExpirationMinutes;
    private final String loginTemplateId;
    private final Integer signupExpirationMinutes;
    private final String signupTemplateId;
    public static final Parcelable.Creator<EmailMagicLinksOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ EmailMagicLinksOptions(Integer num, Integer num2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ EmailMagicLinksOptions copy$default(EmailMagicLinksOptions emailMagicLinksOptions, Integer num, Integer num2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = emailMagicLinksOptions.loginExpirationMinutes;
        }
        if ((i & 2) != 0) {
            num2 = emailMagicLinksOptions.signupExpirationMinutes;
        }
        if ((i & 4) != 0) {
            str = emailMagicLinksOptions.loginTemplateId;
        }
        if ((i & 8) != 0) {
            str2 = emailMagicLinksOptions.signupTemplateId;
        }
        return emailMagicLinksOptions.copy(num, num2, str, str2);
    }

    public final Integer component1() {
        return this.loginExpirationMinutes;
    }

    public final Integer component2() {
        return this.signupExpirationMinutes;
    }

    public final String component3() {
        return this.loginTemplateId;
    }

    public final String component4() {
        return this.signupTemplateId;
    }

    public final EmailMagicLinksOptions copy(Integer num, Integer num2, String str, String str2) {
        return new EmailMagicLinksOptions(num, num2, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmailMagicLinksOptions)) {
            return false;
        }
        EmailMagicLinksOptions emailMagicLinksOptions = (EmailMagicLinksOptions) obj;
        return rg6.d(this.loginExpirationMinutes, emailMagicLinksOptions.loginExpirationMinutes) && rg6.d(this.signupExpirationMinutes, emailMagicLinksOptions.signupExpirationMinutes) && rg6.d(this.loginTemplateId, emailMagicLinksOptions.loginTemplateId) && rg6.d(this.signupTemplateId, emailMagicLinksOptions.signupTemplateId);
    }

    public final Integer getLoginExpirationMinutes() {
        return this.loginExpirationMinutes;
    }

    public final String getLoginTemplateId() {
        return this.loginTemplateId;
    }

    public final Integer getSignupExpirationMinutes() {
        return this.signupExpirationMinutes;
    }

    public final String getSignupTemplateId() {
        return this.signupTemplateId;
    }

    public int hashCode() {
        Integer num = this.loginExpirationMinutes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.signupExpirationMinutes;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.loginTemplateId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.signupTemplateId;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final MagicLinks.EmailMagicLinks.Parameters toParameters$sdk_release(String str, String str2, Locale locale) {
        str.getClass();
        str2.getClass();
        locale.getClass();
        return new MagicLinks.EmailMagicLinks.Parameters(str, str2.concat("://b2c-ui"), str2.concat("://b2c-ui"), this.loginExpirationMinutes, this.signupExpirationMinutes, this.loginTemplateId, this.signupTemplateId, locale);
    }

    public String toString() {
        Integer num = this.loginExpirationMinutes;
        Integer num2 = this.signupExpirationMinutes;
        String str = this.loginTemplateId;
        String str2 = this.signupTemplateId;
        StringBuilder sb = new StringBuilder("EmailMagicLinksOptions(loginExpirationMinutes=");
        sb.append(num);
        sb.append(", signupExpirationMinutes=");
        sb.append(num2);
        sb.append(", loginTemplateId=");
        return qq6.j(sb, str, ", signupTemplateId=", str2, ")");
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
        Integer num2 = this.signupExpirationMinutes;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        parcel.writeString(this.loginTemplateId);
        parcel.writeString(this.signupTemplateId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<EmailMagicLinksOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmailMagicLinksOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new EmailMagicLinksOptions(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EmailMagicLinksOptions[] newArray(int i) {
            return new EmailMagicLinksOptions[i];
        }
    }

    public EmailMagicLinksOptions(Integer num) {
        this(num, null, null, null, 14, null);
    }

    public EmailMagicLinksOptions(Integer num, Integer num2) {
        this(num, num2, null, null, 12, null);
    }

    public EmailMagicLinksOptions(Integer num, Integer num2, String str) {
        this(num, num2, str, null, 8, null);
    }

    public EmailMagicLinksOptions(Integer num, Integer num2, String str, String str2) {
        this.loginExpirationMinutes = num;
        this.signupExpirationMinutes = num2;
        this.loginTemplateId = str;
        this.signupTemplateId = str2;
    }

    public EmailMagicLinksOptions() {
        this(null, null, null, null, 15, null);
    }
}
