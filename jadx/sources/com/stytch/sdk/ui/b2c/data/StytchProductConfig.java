package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.ui.shared.data.SessionOptions;
import defpackage.ch0;
import defpackage.in6;
import defpackage.kv2;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class StytchProductConfig implements Parcelable {
    private final BiometricsOptions biometricsOptions;
    private final EmailMagicLinksOptions emailMagicLinksOptions;
    private final GoogleOAuthOptions googleOauthOptions;
    private final Locale locale;
    private final OAuthOptions oAuthOptions;
    private final OTPOptions otpOptions;
    private final PasswordOptions passwordOptions;
    private final List<StytchProduct> products;
    private final SessionOptions sessionOptions;
    public static final Parcelable.Creator<StytchProductConfig> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StytchProductConfig(List list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions, PasswordOptions passwordOptions, GoogleOAuthOptions googleOAuthOptions, BiometricsOptions biometricsOptions, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
        int i2 = 1;
        this((i & 1) != 0 ? kv2.n(StytchProduct.EMAIL_MAGIC_LINKS, StytchProduct.PASSWORDS, StytchProduct.OTP) : list, (i & 2) != 0 ? new EmailMagicLinksOptions(null, null, null, null, 15, null) : emailMagicLinksOptions, (i & 4) != 0 ? new OAuthOptions(null, null, null, 7, null) : oAuthOptions, (i & 8) != 0 ? new OTPOptions(null, 0, null, null, 15, null) : oTPOptions, (i & 16) != 0 ? new SessionOptions(0, i2, null) : sessionOptions, (i & 32) != 0 ? new PasswordOptions(null, null, null, 7, null) : passwordOptions, (i & 64) != 0 ? new GoogleOAuthOptions(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0) : googleOAuthOptions, (i & 128) != 0 ? new BiometricsOptions(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0) : biometricsOptions, (i & 256) != 0 ? Locale.EN : locale);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StytchProductConfig copy$default(StytchProductConfig stytchProductConfig, List list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions, PasswordOptions passwordOptions, GoogleOAuthOptions googleOAuthOptions, BiometricsOptions biometricsOptions, Locale locale, int i, Object obj) {
        if ((i & 1) != 0) {
            list = stytchProductConfig.products;
        }
        if ((i & 2) != 0) {
            emailMagicLinksOptions = stytchProductConfig.emailMagicLinksOptions;
        }
        if ((i & 4) != 0) {
            oAuthOptions = stytchProductConfig.oAuthOptions;
        }
        if ((i & 8) != 0) {
            oTPOptions = stytchProductConfig.otpOptions;
        }
        if ((i & 16) != 0) {
            sessionOptions = stytchProductConfig.sessionOptions;
        }
        if ((i & 32) != 0) {
            passwordOptions = stytchProductConfig.passwordOptions;
        }
        if ((i & 64) != 0) {
            googleOAuthOptions = stytchProductConfig.googleOauthOptions;
        }
        if ((i & 128) != 0) {
            biometricsOptions = stytchProductConfig.biometricsOptions;
        }
        if ((i & 256) != 0) {
            locale = stytchProductConfig.locale;
        }
        BiometricsOptions biometricsOptions2 = biometricsOptions;
        Locale locale2 = locale;
        PasswordOptions passwordOptions2 = passwordOptions;
        GoogleOAuthOptions googleOAuthOptions2 = googleOAuthOptions;
        SessionOptions sessionOptions2 = sessionOptions;
        OAuthOptions oAuthOptions2 = oAuthOptions;
        return stytchProductConfig.copy(list, emailMagicLinksOptions, oAuthOptions2, oTPOptions, sessionOptions2, passwordOptions2, googleOAuthOptions2, biometricsOptions2, locale2);
    }

    public final List<StytchProduct> component1() {
        return this.products;
    }

    public final EmailMagicLinksOptions component2() {
        return this.emailMagicLinksOptions;
    }

    public final OAuthOptions component3() {
        return this.oAuthOptions;
    }

    public final OTPOptions component4() {
        return this.otpOptions;
    }

    public final SessionOptions component5() {
        return this.sessionOptions;
    }

    public final PasswordOptions component6() {
        return this.passwordOptions;
    }

    public final GoogleOAuthOptions component7() {
        return this.googleOauthOptions;
    }

    public final BiometricsOptions component8() {
        return this.biometricsOptions;
    }

    public final Locale component9() {
        return this.locale;
    }

    public final StytchProductConfig copy(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions, PasswordOptions passwordOptions, GoogleOAuthOptions googleOAuthOptions, BiometricsOptions biometricsOptions, Locale locale) {
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
        oTPOptions.getClass();
        sessionOptions.getClass();
        passwordOptions.getClass();
        googleOAuthOptions.getClass();
        biometricsOptions.getClass();
        locale.getClass();
        return new StytchProductConfig(list, emailMagicLinksOptions, oAuthOptions, oTPOptions, sessionOptions, passwordOptions, googleOAuthOptions, biometricsOptions, locale);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchProductConfig)) {
            return false;
        }
        StytchProductConfig stytchProductConfig = (StytchProductConfig) obj;
        return rg6.d(this.products, stytchProductConfig.products) && rg6.d(this.emailMagicLinksOptions, stytchProductConfig.emailMagicLinksOptions) && rg6.d(this.oAuthOptions, stytchProductConfig.oAuthOptions) && rg6.d(this.otpOptions, stytchProductConfig.otpOptions) && rg6.d(this.sessionOptions, stytchProductConfig.sessionOptions) && rg6.d(this.passwordOptions, stytchProductConfig.passwordOptions) && rg6.d(this.googleOauthOptions, stytchProductConfig.googleOauthOptions) && rg6.d(this.biometricsOptions, stytchProductConfig.biometricsOptions) && this.locale == stytchProductConfig.locale;
    }

    public final BiometricsOptions getBiometricsOptions() {
        return this.biometricsOptions;
    }

    public final EmailMagicLinksOptions getEmailMagicLinksOptions() {
        return this.emailMagicLinksOptions;
    }

    public final GoogleOAuthOptions getGoogleOauthOptions() {
        return this.googleOauthOptions;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final OAuthOptions getOAuthOptions() {
        return this.oAuthOptions;
    }

    public final OTPOptions getOtpOptions() {
        return this.otpOptions;
    }

    public final PasswordOptions getPasswordOptions() {
        return this.passwordOptions;
    }

    public final List<StytchProduct> getProducts() {
        return this.products;
    }

    public final SessionOptions getSessionOptions() {
        return this.sessionOptions;
    }

    public int hashCode() {
        return this.locale.hashCode() + ((this.biometricsOptions.hashCode() + ((this.googleOauthOptions.hashCode() + ((this.passwordOptions.hashCode() + ((this.sessionOptions.hashCode() + ((this.otpOptions.hashCode() + ((this.oAuthOptions.hashCode() + ((this.emailMagicLinksOptions.hashCode() + (this.products.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        List<StytchProduct> list = this.products;
        EmailMagicLinksOptions emailMagicLinksOptions = this.emailMagicLinksOptions;
        OAuthOptions oAuthOptions = this.oAuthOptions;
        OTPOptions oTPOptions = this.otpOptions;
        SessionOptions sessionOptions = this.sessionOptions;
        PasswordOptions passwordOptions = this.passwordOptions;
        GoogleOAuthOptions googleOAuthOptions = this.googleOauthOptions;
        BiometricsOptions biometricsOptions = this.biometricsOptions;
        Locale locale = this.locale;
        StringBuilder sb = new StringBuilder("StytchProductConfig(products=");
        sb.append(list);
        sb.append(", emailMagicLinksOptions=");
        sb.append(emailMagicLinksOptions);
        sb.append(", oAuthOptions=");
        sb.append(oAuthOptions);
        sb.append(", otpOptions=");
        sb.append(oTPOptions);
        sb.append(", sessionOptions=");
        sb.append(sessionOptions);
        sb.append(", passwordOptions=");
        sb.append(passwordOptions);
        sb.append(", googleOauthOptions=");
        sb.append(googleOAuthOptions);
        sb.append(", biometricsOptions=");
        sb.append(biometricsOptions);
        sb.append(", locale=");
        return ch0.k(sb, locale, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.products, parcel);
        while (itQ.hasNext()) {
            parcel.writeString(((StytchProduct) itQ.next()).name());
        }
        this.emailMagicLinksOptions.writeToParcel(parcel, i);
        this.oAuthOptions.writeToParcel(parcel, i);
        this.otpOptions.writeToParcel(parcel, i);
        this.sessionOptions.writeToParcel(parcel, i);
        this.passwordOptions.writeToParcel(parcel, i);
        this.googleOauthOptions.writeToParcel(parcel, i);
        this.biometricsOptions.writeToParcel(parcel, i);
        parcel.writeString(this.locale.name());
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchProductConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchProductConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(StytchProduct.valueOf(parcel.readString()));
            }
            return new StytchProductConfig(arrayList, EmailMagicLinksOptions.CREATOR.createFromParcel(parcel), OAuthOptions.CREATOR.createFromParcel(parcel), OTPOptions.CREATOR.createFromParcel(parcel), SessionOptions.CREATOR.createFromParcel(parcel), PasswordOptions.CREATOR.createFromParcel(parcel), GoogleOAuthOptions.CREATOR.createFromParcel(parcel), BiometricsOptions.CREATOR.createFromParcel(parcel), Locale.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchProductConfig[] newArray(int i) {
            return new StytchProductConfig[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list) {
        this(list, null, null, null, null, null, null, null, null, 510, null);
        list.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions) {
        this(list, emailMagicLinksOptions, null, null, null, null, null, null, null, 508, null);
        list.getClass();
        emailMagicLinksOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions) {
        this(list, emailMagicLinksOptions, oAuthOptions, null, null, null, null, null, null, 504, null);
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions) {
        this(list, emailMagicLinksOptions, oAuthOptions, oTPOptions, null, null, null, null, null, 496, null);
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
        oTPOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions) {
        this(list, emailMagicLinksOptions, oAuthOptions, oTPOptions, sessionOptions, null, null, null, null, 480, null);
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
        oTPOptions.getClass();
        sessionOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions, PasswordOptions passwordOptions) {
        this(list, emailMagicLinksOptions, oAuthOptions, oTPOptions, sessionOptions, passwordOptions, null, null, null, 448, null);
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
        oTPOptions.getClass();
        sessionOptions.getClass();
        passwordOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions, PasswordOptions passwordOptions, GoogleOAuthOptions googleOAuthOptions) {
        this(list, emailMagicLinksOptions, oAuthOptions, oTPOptions, sessionOptions, passwordOptions, googleOAuthOptions, null, null, 384, null);
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
        oTPOptions.getClass();
        sessionOptions.getClass();
        passwordOptions.getClass();
        googleOAuthOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions, PasswordOptions passwordOptions, GoogleOAuthOptions googleOAuthOptions, BiometricsOptions biometricsOptions) {
        this(list, emailMagicLinksOptions, oAuthOptions, oTPOptions, sessionOptions, passwordOptions, googleOAuthOptions, biometricsOptions, null, 256, null);
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
        oTPOptions.getClass();
        sessionOptions.getClass();
        passwordOptions.getClass();
        googleOAuthOptions.getClass();
        biometricsOptions.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StytchProductConfig(List<? extends StytchProduct> list, EmailMagicLinksOptions emailMagicLinksOptions, OAuthOptions oAuthOptions, OTPOptions oTPOptions, SessionOptions sessionOptions, PasswordOptions passwordOptions, GoogleOAuthOptions googleOAuthOptions, BiometricsOptions biometricsOptions, Locale locale) {
        list.getClass();
        emailMagicLinksOptions.getClass();
        oAuthOptions.getClass();
        oTPOptions.getClass();
        sessionOptions.getClass();
        passwordOptions.getClass();
        googleOAuthOptions.getClass();
        biometricsOptions.getClass();
        locale.getClass();
        this.products = list;
        this.emailMagicLinksOptions = emailMagicLinksOptions;
        this.oAuthOptions = oAuthOptions;
        this.otpOptions = oTPOptions;
        this.sessionOptions = sessionOptions;
        this.passwordOptions = passwordOptions;
        this.googleOauthOptions = googleOAuthOptions;
        this.biometricsOptions = biometricsOptions;
        this.locale = locale;
    }

    public StytchProductConfig() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
