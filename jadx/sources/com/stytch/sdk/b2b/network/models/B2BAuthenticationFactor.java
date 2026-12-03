package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class B2BAuthenticationFactor implements Parcelable {
    private final String deliveryMethod;
    private final EmailFactor emailFactor;
    private final OAuthFactor githubOAuthFactor;
    private final OAuthFactor googleOAuthFactor;
    private final OAuthFactor hubspotOAuthFactor;
    private final Date lastAuthenticatedAt;
    private final OAuthFactor microsoftOAuthFactor;
    private final PhoneFactor phoneFactor;
    private final OAuthFactor slackOAuthFactor;
    private final String type;
    public static final Parcelable.Creator<B2BAuthenticationFactor> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BAuthenticationFactor(@zm6(name = "delivery_method") String str, String str2, @zm6(name = "last_authenticated_at") Date date, @zm6(name = "email_factor") EmailFactor emailFactor, @zm6(name = "phone_number_factor") PhoneFactor phoneFactor, @zm6(name = "google_oauth_factor") OAuthFactor oAuthFactor, @zm6(name = "microsoft_oauth_factor") OAuthFactor oAuthFactor2, @zm6(name = "github_oauth_factor") OAuthFactor oAuthFactor3, @zm6(name = "hubspot_oauth_factor") OAuthFactor oAuthFactor4, @zm6(name = "slack_oauth_factor") OAuthFactor oAuthFactor5) {
        str.getClass();
        str2.getClass();
        date.getClass();
        this.deliveryMethod = str;
        this.type = str2;
        this.lastAuthenticatedAt = date;
        this.emailFactor = emailFactor;
        this.phoneFactor = phoneFactor;
        this.googleOAuthFactor = oAuthFactor;
        this.microsoftOAuthFactor = oAuthFactor2;
        this.githubOAuthFactor = oAuthFactor3;
        this.hubspotOAuthFactor = oAuthFactor4;
        this.slackOAuthFactor = oAuthFactor5;
    }

    public static /* synthetic */ B2BAuthenticationFactor copy$default(B2BAuthenticationFactor b2BAuthenticationFactor, String str, String str2, Date date, EmailFactor emailFactor, PhoneFactor phoneFactor, OAuthFactor oAuthFactor, OAuthFactor oAuthFactor2, OAuthFactor oAuthFactor3, OAuthFactor oAuthFactor4, OAuthFactor oAuthFactor5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b2BAuthenticationFactor.deliveryMethod;
        }
        if ((i & 2) != 0) {
            str2 = b2BAuthenticationFactor.type;
        }
        if ((i & 4) != 0) {
            date = b2BAuthenticationFactor.lastAuthenticatedAt;
        }
        if ((i & 8) != 0) {
            emailFactor = b2BAuthenticationFactor.emailFactor;
        }
        if ((i & 16) != 0) {
            phoneFactor = b2BAuthenticationFactor.phoneFactor;
        }
        if ((i & 32) != 0) {
            oAuthFactor = b2BAuthenticationFactor.googleOAuthFactor;
        }
        if ((i & 64) != 0) {
            oAuthFactor2 = b2BAuthenticationFactor.microsoftOAuthFactor;
        }
        if ((i & 128) != 0) {
            oAuthFactor3 = b2BAuthenticationFactor.githubOAuthFactor;
        }
        if ((i & 256) != 0) {
            oAuthFactor4 = b2BAuthenticationFactor.hubspotOAuthFactor;
        }
        if ((i & 512) != 0) {
            oAuthFactor5 = b2BAuthenticationFactor.slackOAuthFactor;
        }
        OAuthFactor oAuthFactor6 = oAuthFactor4;
        OAuthFactor oAuthFactor7 = oAuthFactor5;
        OAuthFactor oAuthFactor8 = oAuthFactor2;
        OAuthFactor oAuthFactor9 = oAuthFactor3;
        PhoneFactor phoneFactor2 = phoneFactor;
        OAuthFactor oAuthFactor10 = oAuthFactor;
        return b2BAuthenticationFactor.copy(str, str2, date, emailFactor, phoneFactor2, oAuthFactor10, oAuthFactor8, oAuthFactor9, oAuthFactor6, oAuthFactor7);
    }

    public final String component1() {
        return this.deliveryMethod;
    }

    public final OAuthFactor component10() {
        return this.slackOAuthFactor;
    }

    public final String component2() {
        return this.type;
    }

    public final Date component3() {
        return this.lastAuthenticatedAt;
    }

    public final EmailFactor component4() {
        return this.emailFactor;
    }

    public final PhoneFactor component5() {
        return this.phoneFactor;
    }

    public final OAuthFactor component6() {
        return this.googleOAuthFactor;
    }

    public final OAuthFactor component7() {
        return this.microsoftOAuthFactor;
    }

    public final OAuthFactor component8() {
        return this.githubOAuthFactor;
    }

    public final OAuthFactor component9() {
        return this.hubspotOAuthFactor;
    }

    public final B2BAuthenticationFactor copy(@zm6(name = "delivery_method") String str, String str2, @zm6(name = "last_authenticated_at") Date date, @zm6(name = "email_factor") EmailFactor emailFactor, @zm6(name = "phone_number_factor") PhoneFactor phoneFactor, @zm6(name = "google_oauth_factor") OAuthFactor oAuthFactor, @zm6(name = "microsoft_oauth_factor") OAuthFactor oAuthFactor2, @zm6(name = "github_oauth_factor") OAuthFactor oAuthFactor3, @zm6(name = "hubspot_oauth_factor") OAuthFactor oAuthFactor4, @zm6(name = "slack_oauth_factor") OAuthFactor oAuthFactor5) {
        str.getClass();
        str2.getClass();
        date.getClass();
        return new B2BAuthenticationFactor(str, str2, date, emailFactor, phoneFactor, oAuthFactor, oAuthFactor2, oAuthFactor3, oAuthFactor4, oAuthFactor5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BAuthenticationFactor)) {
            return false;
        }
        B2BAuthenticationFactor b2BAuthenticationFactor = (B2BAuthenticationFactor) obj;
        return rg6.d(this.deliveryMethod, b2BAuthenticationFactor.deliveryMethod) && rg6.d(this.type, b2BAuthenticationFactor.type) && rg6.d(this.lastAuthenticatedAt, b2BAuthenticationFactor.lastAuthenticatedAt) && rg6.d(this.emailFactor, b2BAuthenticationFactor.emailFactor) && rg6.d(this.phoneFactor, b2BAuthenticationFactor.phoneFactor) && rg6.d(this.googleOAuthFactor, b2BAuthenticationFactor.googleOAuthFactor) && rg6.d(this.microsoftOAuthFactor, b2BAuthenticationFactor.microsoftOAuthFactor) && rg6.d(this.githubOAuthFactor, b2BAuthenticationFactor.githubOAuthFactor) && rg6.d(this.hubspotOAuthFactor, b2BAuthenticationFactor.hubspotOAuthFactor) && rg6.d(this.slackOAuthFactor, b2BAuthenticationFactor.slackOAuthFactor);
    }

    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    public final EmailFactor getEmailFactor() {
        return this.emailFactor;
    }

    public final OAuthFactor getGithubOAuthFactor() {
        return this.githubOAuthFactor;
    }

    public final OAuthFactor getGoogleOAuthFactor() {
        return this.googleOAuthFactor;
    }

    public final OAuthFactor getHubspotOAuthFactor() {
        return this.hubspotOAuthFactor;
    }

    public final Date getLastAuthenticatedAt() {
        return this.lastAuthenticatedAt;
    }

    public final OAuthFactor getMicrosoftOAuthFactor() {
        return this.microsoftOAuthFactor;
    }

    public final PhoneFactor getPhoneFactor() {
        return this.phoneFactor;
    }

    public final OAuthFactor getSlackOAuthFactor() {
        return this.slackOAuthFactor;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.lastAuthenticatedAt.hashCode() + ksb.h(this.deliveryMethod.hashCode() * 31, 31, this.type)) * 31;
        EmailFactor emailFactor = this.emailFactor;
        int iHashCode2 = (iHashCode + (emailFactor == null ? 0 : emailFactor.hashCode())) * 31;
        PhoneFactor phoneFactor = this.phoneFactor;
        int iHashCode3 = (iHashCode2 + (phoneFactor == null ? 0 : phoneFactor.hashCode())) * 31;
        OAuthFactor oAuthFactor = this.googleOAuthFactor;
        int iHashCode4 = (iHashCode3 + (oAuthFactor == null ? 0 : oAuthFactor.hashCode())) * 31;
        OAuthFactor oAuthFactor2 = this.microsoftOAuthFactor;
        int iHashCode5 = (iHashCode4 + (oAuthFactor2 == null ? 0 : oAuthFactor2.hashCode())) * 31;
        OAuthFactor oAuthFactor3 = this.githubOAuthFactor;
        int iHashCode6 = (iHashCode5 + (oAuthFactor3 == null ? 0 : oAuthFactor3.hashCode())) * 31;
        OAuthFactor oAuthFactor4 = this.hubspotOAuthFactor;
        int iHashCode7 = (iHashCode6 + (oAuthFactor4 == null ? 0 : oAuthFactor4.hashCode())) * 31;
        OAuthFactor oAuthFactor5 = this.slackOAuthFactor;
        return iHashCode7 + (oAuthFactor5 != null ? oAuthFactor5.hashCode() : 0);
    }

    public String toString() {
        String str = this.deliveryMethod;
        String str2 = this.type;
        Date date = this.lastAuthenticatedAt;
        EmailFactor emailFactor = this.emailFactor;
        PhoneFactor phoneFactor = this.phoneFactor;
        OAuthFactor oAuthFactor = this.googleOAuthFactor;
        OAuthFactor oAuthFactor2 = this.microsoftOAuthFactor;
        OAuthFactor oAuthFactor3 = this.githubOAuthFactor;
        OAuthFactor oAuthFactor4 = this.hubspotOAuthFactor;
        OAuthFactor oAuthFactor5 = this.slackOAuthFactor;
        StringBuilder sbO = ch0.o("B2BAuthenticationFactor(deliveryMethod=", str, ", type=", str2, ", lastAuthenticatedAt=");
        sbO.append(date);
        sbO.append(", emailFactor=");
        sbO.append(emailFactor);
        sbO.append(", phoneFactor=");
        sbO.append(phoneFactor);
        sbO.append(", googleOAuthFactor=");
        sbO.append(oAuthFactor);
        sbO.append(", microsoftOAuthFactor=");
        sbO.append(oAuthFactor2);
        sbO.append(", githubOAuthFactor=");
        sbO.append(oAuthFactor3);
        sbO.append(", hubspotOAuthFactor=");
        sbO.append(oAuthFactor4);
        sbO.append(", slackOAuthFactor=");
        sbO.append(oAuthFactor5);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.deliveryMethod);
        parcel.writeString(this.type);
        parcel.writeSerializable(this.lastAuthenticatedAt);
        EmailFactor emailFactor = this.emailFactor;
        if (emailFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            emailFactor.writeToParcel(parcel, i);
        }
        PhoneFactor phoneFactor = this.phoneFactor;
        if (phoneFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            phoneFactor.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor = this.googleOAuthFactor;
        if (oAuthFactor == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor2 = this.microsoftOAuthFactor;
        if (oAuthFactor2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor2.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor3 = this.githubOAuthFactor;
        if (oAuthFactor3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor3.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor4 = this.hubspotOAuthFactor;
        if (oAuthFactor4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor4.writeToParcel(parcel, i);
        }
        OAuthFactor oAuthFactor5 = this.slackOAuthFactor;
        if (oAuthFactor5 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            oAuthFactor5.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class EmailFactor implements Parcelable {
        private final String emailAddress;
        private final String emailId;
        public static final Parcelable.Creator<EmailFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public EmailFactor(@zm6(name = "email_id") String str, @zm6(name = "email_address") String str2) {
            str.getClass();
            str2.getClass();
            this.emailId = str;
            this.emailAddress = str2;
        }

        public static /* synthetic */ EmailFactor copy$default(EmailFactor emailFactor, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = emailFactor.emailId;
            }
            if ((i & 2) != 0) {
                str2 = emailFactor.emailAddress;
            }
            return emailFactor.copy(str, str2);
        }

        public final String component1() {
            return this.emailId;
        }

        public final String component2() {
            return this.emailAddress;
        }

        public final EmailFactor copy(@zm6(name = "email_id") String str, @zm6(name = "email_address") String str2) {
            str.getClass();
            str2.getClass();
            return new EmailFactor(str, str2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmailFactor)) {
                return false;
            }
            EmailFactor emailFactor = (EmailFactor) obj;
            return rg6.d(this.emailId, emailFactor.emailId) && rg6.d(this.emailAddress, emailFactor.emailAddress);
        }

        public final String getEmailAddress() {
            return this.emailAddress;
        }

        public final String getEmailId() {
            return this.emailId;
        }

        public int hashCode() {
            return this.emailAddress.hashCode() + (this.emailId.hashCode() * 31);
        }

        public String toString() {
            return px3.j("EmailFactor(emailId=", this.emailId, ", emailAddress=", this.emailAddress, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.emailId);
            parcel.writeString(this.emailAddress);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<EmailFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new EmailFactor(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailFactor[] newArray(int i) {
                return new EmailFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class OAuthFactor implements Parcelable {
        private final String emailId;
        private final String id;
        private final String providerSubject;
        private final String providerTenantId;
        public static final Parcelable.Creator<OAuthFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public OAuthFactor(String str, @zm6(name = "email_id") String str2, @zm6(name = "provider_subject") String str3, @zm6(name = "provider_tenant_id") String str4) {
            str.getClass();
            str3.getClass();
            this.id = str;
            this.emailId = str2;
            this.providerSubject = str3;
            this.providerTenantId = str4;
        }

        public static /* synthetic */ OAuthFactor copy$default(OAuthFactor oAuthFactor, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = oAuthFactor.id;
            }
            if ((i & 2) != 0) {
                str2 = oAuthFactor.emailId;
            }
            if ((i & 4) != 0) {
                str3 = oAuthFactor.providerSubject;
            }
            if ((i & 8) != 0) {
                str4 = oAuthFactor.providerTenantId;
            }
            return oAuthFactor.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.emailId;
        }

        public final String component3() {
            return this.providerSubject;
        }

        public final String component4() {
            return this.providerTenantId;
        }

        public final OAuthFactor copy(String str, @zm6(name = "email_id") String str2, @zm6(name = "provider_subject") String str3, @zm6(name = "provider_tenant_id") String str4) {
            str.getClass();
            str3.getClass();
            return new OAuthFactor(str, str2, str3, str4);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OAuthFactor)) {
                return false;
            }
            OAuthFactor oAuthFactor = (OAuthFactor) obj;
            return rg6.d(this.id, oAuthFactor.id) && rg6.d(this.emailId, oAuthFactor.emailId) && rg6.d(this.providerSubject, oAuthFactor.providerSubject) && rg6.d(this.providerTenantId, oAuthFactor.providerTenantId);
        }

        public final String getEmailId() {
            return this.emailId;
        }

        public final String getId() {
            return this.id;
        }

        public final String getProviderSubject() {
            return this.providerSubject;
        }

        public final String getProviderTenantId() {
            return this.providerTenantId;
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.emailId;
            int iH = ksb.h((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.providerSubject);
            String str2 = this.providerTenantId;
            return iH + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.emailId;
            return qq6.j(ch0.o("OAuthFactor(id=", str, ", emailId=", str2, ", providerSubject="), this.providerSubject, ", providerTenantId=", this.providerTenantId, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.id);
            parcel.writeString(this.emailId);
            parcel.writeString(this.providerSubject);
            parcel.writeString(this.providerTenantId);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<OAuthFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OAuthFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new OAuthFactor(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OAuthFactor[] newArray(int i) {
                return new OAuthFactor[i];
            }
        }

        public /* synthetic */ OAuthFactor(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : str4);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class PhoneFactor implements Parcelable {
        private final String phoneId;
        private final String phoneNumber;
        public static final Parcelable.Creator<PhoneFactor> CREATOR = new Creator();
        public static final int $stable = 8;

        public PhoneFactor(@zm6(name = "phone_id") String str, @zm6(name = "phone_number") String str2) {
            str.getClass();
            str2.getClass();
            this.phoneId = str;
            this.phoneNumber = str2;
        }

        public static /* synthetic */ PhoneFactor copy$default(PhoneFactor phoneFactor, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = phoneFactor.phoneId;
            }
            if ((i & 2) != 0) {
                str2 = phoneFactor.phoneNumber;
            }
            return phoneFactor.copy(str, str2);
        }

        public final String component1() {
            return this.phoneId;
        }

        public final String component2() {
            return this.phoneNumber;
        }

        public final PhoneFactor copy(@zm6(name = "phone_id") String str, @zm6(name = "phone_number") String str2) {
            str.getClass();
            str2.getClass();
            return new PhoneFactor(str, str2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PhoneFactor)) {
                return false;
            }
            PhoneFactor phoneFactor = (PhoneFactor) obj;
            return rg6.d(this.phoneId, phoneFactor.phoneId) && rg6.d(this.phoneNumber, phoneFactor.phoneNumber);
        }

        public final String getPhoneId() {
            return this.phoneId;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public int hashCode() {
            return this.phoneNumber.hashCode() + (this.phoneId.hashCode() * 31);
        }

        public String toString() {
            return px3.j("PhoneFactor(phoneId=", this.phoneId, ", phoneNumber=", this.phoneNumber, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.phoneId);
            parcel.writeString(this.phoneNumber);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PhoneFactor> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PhoneFactor createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new PhoneFactor(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PhoneFactor[] newArray(int i) {
                return new PhoneFactor[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BAuthenticationFactor> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BAuthenticationFactor createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BAuthenticationFactor(parcel.readString(), parcel.readString(), (Date) parcel.readSerializable(), parcel.readInt() == 0 ? null : EmailFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : PhoneFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OAuthFactor.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? OAuthFactor.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BAuthenticationFactor[] newArray(int i) {
            return new B2BAuthenticationFactor[i];
        }
    }
}
