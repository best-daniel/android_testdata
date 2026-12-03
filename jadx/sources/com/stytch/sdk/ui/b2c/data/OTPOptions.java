package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.otp.OTP;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.in6;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class OTPOptions implements Parcelable {
    private final int expirationMinutes;
    private final String loginTemplateId;
    private final List<OTPMethods> methods;
    private final String signupTemplateId;
    public static final Parcelable.Creator<OTPOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ OTPOptions(List list, int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? bn4.a : list, (i2 & 2) != 0 ? 10 : i, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OTPOptions copy$default(OTPOptions oTPOptions, List list, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = oTPOptions.methods;
        }
        if ((i2 & 2) != 0) {
            i = oTPOptions.expirationMinutes;
        }
        if ((i2 & 4) != 0) {
            str = oTPOptions.loginTemplateId;
        }
        if ((i2 & 8) != 0) {
            str2 = oTPOptions.signupTemplateId;
        }
        return oTPOptions.copy(list, i, str, str2);
    }

    public final List<OTPMethods> component1() {
        return this.methods;
    }

    public final int component2() {
        return this.expirationMinutes;
    }

    public final String component3() {
        return this.loginTemplateId;
    }

    public final String component4() {
        return this.signupTemplateId;
    }

    public final OTPOptions copy(List<? extends OTPMethods> list, int i, String str, String str2) {
        list.getClass();
        return new OTPOptions(list, i, str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OTPOptions)) {
            return false;
        }
        OTPOptions oTPOptions = (OTPOptions) obj;
        return rg6.d(this.methods, oTPOptions.methods) && this.expirationMinutes == oTPOptions.expirationMinutes && rg6.d(this.loginTemplateId, oTPOptions.loginTemplateId) && rg6.d(this.signupTemplateId, oTPOptions.signupTemplateId);
    }

    public final int getExpirationMinutes() {
        return this.expirationMinutes;
    }

    public final String getLoginTemplateId() {
        return this.loginTemplateId;
    }

    public final List<OTPMethods> getMethods() {
        return this.methods;
    }

    public final String getSignupTemplateId() {
        return this.signupTemplateId;
    }

    public int hashCode() {
        int iC = px3.c(this.expirationMinutes, this.methods.hashCode() * 31, 31);
        String str = this.loginTemplateId;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.signupTemplateId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final OTP.EmailOTP.Parameters toEmailOtpParameters$sdk_release(String str, Locale locale) {
        str.getClass();
        locale.getClass();
        return new OTP.EmailOTP.Parameters(str, this.expirationMinutes, this.loginTemplateId, this.signupTemplateId, locale);
    }

    public final OTP.SmsOTP.Parameters toSMSOtpParameters$sdk_release(String str, Locale locale) {
        str.getClass();
        locale.getClass();
        return new OTP.SmsOTP.Parameters(str, this.expirationMinutes, true, 0, locale, 8, null);
    }

    public String toString() {
        List<OTPMethods> list = this.methods;
        int i = this.expirationMinutes;
        String str = this.loginTemplateId;
        String str2 = this.signupTemplateId;
        StringBuilder sb = new StringBuilder("OTPOptions(methods=");
        sb.append(list);
        sb.append(", expirationMinutes=");
        sb.append(i);
        sb.append(", loginTemplateId=");
        return qq6.j(sb, str, ", signupTemplateId=", str2, ")");
    }

    public final OTP.WhatsAppOTP.Parameters toWhatsAppOtpParameters$sdk_release(String str, Locale locale) {
        str.getClass();
        locale.getClass();
        return new OTP.WhatsAppOTP.Parameters(str, this.expirationMinutes, locale);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.methods, parcel);
        while (itQ.hasNext()) {
            parcel.writeString(((OTPMethods) itQ.next()).name());
        }
        parcel.writeInt(this.expirationMinutes);
        parcel.writeString(this.loginTemplateId);
        parcel.writeString(this.signupTemplateId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OTPOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OTPMethods.valueOf(parcel.readString()));
            }
            return new OTPOptions(arrayList, parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OTPOptions[] newArray(int i) {
            return new OTPOptions[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OTPOptions(List<? extends OTPMethods> list) {
        this(list, 0, null, null, 14, null);
        list.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OTPOptions(List<? extends OTPMethods> list, int i) {
        this(list, i, null, null, 12, null);
        list.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OTPOptions(List<? extends OTPMethods> list, int i, String str) {
        this(list, i, str, null, 8, null);
        list.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OTPOptions(List<? extends OTPMethods> list, int i, String str, String str2) {
        list.getClass();
        this.methods = list;
        this.expirationMinutes = i;
        this.loginTemplateId = str;
        this.signupTemplateId = str2;
    }

    public OTPOptions() {
        this(null, 0, null, null, 15, null);
    }
}
