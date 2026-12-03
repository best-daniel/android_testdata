package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.ui.shared.data.SessionOptions;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.in6;
import defpackage.ksb;
import defpackage.kv2;
import defpackage.oe9;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class StytchB2BProductConfig implements Parcelable {
    private final boolean allowCreateOrganization;
    private final AuthFlowType authFlowType;
    private final boolean directCreateOrganizationForNoMembership;
    private final DirectLoginForSingleMembershipOptions directLoginForSingleMembership;
    private final B2BEmailMagicLinkOptions emailMagicLinksOptions;
    private final Locale locale;
    private final List<MfaMethod> mfaProductInclude;
    private final List<MfaMethod> mfaProductOrder;
    private final B2BOAuthOptions oauthOptions;
    private final String organizationSlug;
    private final B2BPasswordOptions passwordOptions;
    private final List<StytchB2BProduct> products;
    private final SessionOptions sessionOptions;
    public static final Parcelable.Creator<StytchB2BProductConfig> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StytchB2BProductConfig(List list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2, List list2, List list3, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? kv2.n(StytchB2BProduct.EMAIL_MAGIC_LINKS, StytchB2BProduct.PASSWORDS, StytchB2BProduct.OAUTH) : list, (i & 2) != 0 ? AuthFlowType.DISCOVERY : authFlowType, (i & 4) != 0 ? null : str, (i & 8) != 0 ? new SessionOptions(0 == true ? 1 : 0, 1 == true ? 1 : 0, 0 == true ? 1 : 0) : sessionOptions, (i & 16) != 0 ? new B2BEmailMagicLinkOptions(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : b2BEmailMagicLinkOptions, (i & 32) != 0 ? new B2BPasswordOptions(null, null, null, 7, null) : b2BPasswordOptions, (i & 64) != 0 ? new B2BOAuthOptions(0 == true ? 1 : 0, 1 == true ? 1 : 0, 0 == true ? 1 : 0) : b2BOAuthOptions, (i & 128) == 0 ? directLoginForSingleMembershipOptions : null, (i & 256) == 0 ? z : true, (i & 512) == 0 ? z2 : false, (i & 1024) != 0 ? bn4.a : list2, (i & 2048) != 0 ? kv2.n(MfaMethod.SMS, MfaMethod.TOTP) : list3, (i & 4096) != 0 ? Locale.EN : locale);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StytchB2BProductConfig copy$default(StytchB2BProductConfig stytchB2BProductConfig, List list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2, List list2, List list3, Locale locale, int i, Object obj) {
        if ((i & 1) != 0) {
            list = stytchB2BProductConfig.products;
        }
        return stytchB2BProductConfig.copy(list, (i & 2) != 0 ? stytchB2BProductConfig.authFlowType : authFlowType, (i & 4) != 0 ? stytchB2BProductConfig.organizationSlug : str, (i & 8) != 0 ? stytchB2BProductConfig.sessionOptions : sessionOptions, (i & 16) != 0 ? stytchB2BProductConfig.emailMagicLinksOptions : b2BEmailMagicLinkOptions, (i & 32) != 0 ? stytchB2BProductConfig.passwordOptions : b2BPasswordOptions, (i & 64) != 0 ? stytchB2BProductConfig.oauthOptions : b2BOAuthOptions, (i & 128) != 0 ? stytchB2BProductConfig.directLoginForSingleMembership : directLoginForSingleMembershipOptions, (i & 256) != 0 ? stytchB2BProductConfig.allowCreateOrganization : z, (i & 512) != 0 ? stytchB2BProductConfig.directCreateOrganizationForNoMembership : z2, (i & 1024) != 0 ? stytchB2BProductConfig.mfaProductOrder : list2, (i & 2048) != 0 ? stytchB2BProductConfig.mfaProductInclude : list3, (i & 4096) != 0 ? stytchB2BProductConfig.locale : locale);
    }

    public final List<StytchB2BProduct> component1() {
        return this.products;
    }

    public final boolean component10() {
        return this.directCreateOrganizationForNoMembership;
    }

    public final List<MfaMethod> component11() {
        return this.mfaProductOrder;
    }

    public final List<MfaMethod> component12() {
        return this.mfaProductInclude;
    }

    public final Locale component13() {
        return this.locale;
    }

    public final AuthFlowType component2() {
        return this.authFlowType;
    }

    public final String component3() {
        return this.organizationSlug;
    }

    public final SessionOptions component4() {
        return this.sessionOptions;
    }

    public final B2BEmailMagicLinkOptions component5() {
        return this.emailMagicLinksOptions;
    }

    public final B2BPasswordOptions component6() {
        return this.passwordOptions;
    }

    public final B2BOAuthOptions component7() {
        return this.oauthOptions;
    }

    public final DirectLoginForSingleMembershipOptions component8() {
        return this.directLoginForSingleMembership;
    }

    public final boolean component9() {
        return this.allowCreateOrganization;
    }

    public final StytchB2BProductConfig copy(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2, List<? extends MfaMethod> list2, List<? extends MfaMethod> list3, Locale locale) {
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
        list2.getClass();
        list3.getClass();
        return new StytchB2BProductConfig(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, z, z2, list2, list3, locale);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchB2BProductConfig)) {
            return false;
        }
        StytchB2BProductConfig stytchB2BProductConfig = (StytchB2BProductConfig) obj;
        return rg6.d(this.products, stytchB2BProductConfig.products) && this.authFlowType == stytchB2BProductConfig.authFlowType && rg6.d(this.organizationSlug, stytchB2BProductConfig.organizationSlug) && rg6.d(this.sessionOptions, stytchB2BProductConfig.sessionOptions) && rg6.d(this.emailMagicLinksOptions, stytchB2BProductConfig.emailMagicLinksOptions) && rg6.d(this.passwordOptions, stytchB2BProductConfig.passwordOptions) && rg6.d(this.oauthOptions, stytchB2BProductConfig.oauthOptions) && rg6.d(this.directLoginForSingleMembership, stytchB2BProductConfig.directLoginForSingleMembership) && this.allowCreateOrganization == stytchB2BProductConfig.allowCreateOrganization && this.directCreateOrganizationForNoMembership == stytchB2BProductConfig.directCreateOrganizationForNoMembership && rg6.d(this.mfaProductOrder, stytchB2BProductConfig.mfaProductOrder) && rg6.d(this.mfaProductInclude, stytchB2BProductConfig.mfaProductInclude) && this.locale == stytchB2BProductConfig.locale;
    }

    public final boolean getAllowCreateOrganization() {
        return this.allowCreateOrganization;
    }

    public final AuthFlowType getAuthFlowType() {
        return this.authFlowType;
    }

    public final boolean getDirectCreateOrganizationForNoMembership() {
        return this.directCreateOrganizationForNoMembership;
    }

    public final DirectLoginForSingleMembershipOptions getDirectLoginForSingleMembership() {
        return this.directLoginForSingleMembership;
    }

    public final B2BEmailMagicLinkOptions getEmailMagicLinksOptions() {
        return this.emailMagicLinksOptions;
    }

    public final Locale getLocale() {
        return this.locale;
    }

    public final List<MfaMethod> getMfaProductInclude() {
        return this.mfaProductInclude;
    }

    public final List<MfaMethod> getMfaProductOrder() {
        return this.mfaProductOrder;
    }

    public final B2BOAuthOptions getOauthOptions() {
        return this.oauthOptions;
    }

    public final String getOrganizationSlug() {
        return this.organizationSlug;
    }

    public final B2BPasswordOptions getPasswordOptions() {
        return this.passwordOptions;
    }

    public final List<StytchB2BProduct> getProducts() {
        return this.products;
    }

    public final SessionOptions getSessionOptions() {
        return this.sessionOptions;
    }

    public int hashCode() {
        int iHashCode = (this.authFlowType.hashCode() + (this.products.hashCode() * 31)) * 31;
        String str = this.organizationSlug;
        int iHashCode2 = (this.oauthOptions.hashCode() + ((this.passwordOptions.hashCode() + ((this.emailMagicLinksOptions.hashCode() + ((this.sessionOptions.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31)) * 31;
        DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions = this.directLoginForSingleMembership;
        int iB = ch0.b(ch0.b(ksb.i(ksb.i((iHashCode2 + (directLoginForSingleMembershipOptions == null ? 0 : directLoginForSingleMembershipOptions.hashCode())) * 31, 31, this.allowCreateOrganization), 31, this.directCreateOrganizationForNoMembership), 31, this.mfaProductOrder), 31, this.mfaProductInclude);
        Locale locale = this.locale;
        return iB + (locale != null ? locale.hashCode() : 0);
    }

    public String toString() {
        List<StytchB2BProduct> list = this.products;
        AuthFlowType authFlowType = this.authFlowType;
        String str = this.organizationSlug;
        SessionOptions sessionOptions = this.sessionOptions;
        B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions = this.emailMagicLinksOptions;
        B2BPasswordOptions b2BPasswordOptions = this.passwordOptions;
        B2BOAuthOptions b2BOAuthOptions = this.oauthOptions;
        DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions = this.directLoginForSingleMembership;
        boolean z = this.allowCreateOrganization;
        boolean z2 = this.directCreateOrganizationForNoMembership;
        List<MfaMethod> list2 = this.mfaProductOrder;
        List<MfaMethod> list3 = this.mfaProductInclude;
        Locale locale = this.locale;
        StringBuilder sb = new StringBuilder("StytchB2BProductConfig(products=");
        sb.append(list);
        sb.append(", authFlowType=");
        sb.append(authFlowType);
        sb.append(", organizationSlug=");
        sb.append(str);
        sb.append(", sessionOptions=");
        sb.append(sessionOptions);
        sb.append(", emailMagicLinksOptions=");
        sb.append(b2BEmailMagicLinkOptions);
        sb.append(", passwordOptions=");
        sb.append(b2BPasswordOptions);
        sb.append(", oauthOptions=");
        sb.append(b2BOAuthOptions);
        sb.append(", directLoginForSingleMembership=");
        sb.append(directLoginForSingleMembershipOptions);
        sb.append(", allowCreateOrganization=");
        oe9.s(sb, z, ", directCreateOrganizationForNoMembership=", z2, ", mfaProductOrder=");
        sb.append(list2);
        sb.append(", mfaProductInclude=");
        sb.append(list3);
        sb.append(", locale=");
        return ch0.k(sb, locale, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.products, parcel);
        while (itQ.hasNext()) {
            parcel.writeString(((StytchB2BProduct) itQ.next()).name());
        }
        parcel.writeString(this.authFlowType.name());
        parcel.writeString(this.organizationSlug);
        this.sessionOptions.writeToParcel(parcel, i);
        this.emailMagicLinksOptions.writeToParcel(parcel, i);
        this.passwordOptions.writeToParcel(parcel, i);
        this.oauthOptions.writeToParcel(parcel, i);
        DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions = this.directLoginForSingleMembership;
        if (directLoginForSingleMembershipOptions == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            directLoginForSingleMembershipOptions.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.allowCreateOrganization ? 1 : 0);
        parcel.writeInt(this.directCreateOrganizationForNoMembership ? 1 : 0);
        Iterator itQ2 = ch0.q(this.mfaProductOrder, parcel);
        while (itQ2.hasNext()) {
            parcel.writeString(((MfaMethod) itQ2.next()).name());
        }
        Iterator itQ3 = ch0.q(this.mfaProductInclude, parcel);
        while (itQ3.hasNext()) {
            parcel.writeString(((MfaMethod) itQ3.next()).name());
        }
        Locale locale = this.locale;
        if (locale == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(locale.name());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchB2BProductConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchB2BProductConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(StytchB2BProduct.valueOf(parcel.readString()));
            }
            AuthFlowType authFlowTypeValueOf = AuthFlowType.valueOf(parcel.readString());
            String string = parcel.readString();
            SessionOptions sessionOptionsCreateFromParcel = SessionOptions.CREATOR.createFromParcel(parcel);
            B2BEmailMagicLinkOptions b2BEmailMagicLinkOptionsCreateFromParcel = B2BEmailMagicLinkOptions.CREATOR.createFromParcel(parcel);
            B2BPasswordOptions b2BPasswordOptionsCreateFromParcel = B2BPasswordOptions.CREATOR.createFromParcel(parcel);
            B2BOAuthOptions b2BOAuthOptionsCreateFromParcel = B2BOAuthOptions.CREATOR.createFromParcel(parcel);
            DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptionsCreateFromParcel = parcel.readInt() == 0 ? null : DirectLoginForSingleMembershipOptions.CREATOR.createFromParcel(parcel);
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(MfaMethod.valueOf(parcel.readString()));
            }
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(MfaMethod.valueOf(parcel.readString()));
            }
            return new StytchB2BProductConfig(arrayList, authFlowTypeValueOf, string, sessionOptionsCreateFromParcel, b2BEmailMagicLinkOptionsCreateFromParcel, b2BPasswordOptionsCreateFromParcel, b2BOAuthOptionsCreateFromParcel, directLoginForSingleMembershipOptionsCreateFromParcel, z, z2, arrayList2, arrayList3, parcel.readInt() == 0 ? null : Locale.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchB2BProductConfig[] newArray(int i) {
            return new StytchB2BProductConfig[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list) {
        this(list, null, null, null, null, null, null, null, false, false, null, null, null, 8190, null);
        list.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType) {
        this(list, authFlowType, null, null, null, null, null, null, false, false, null, null, null, 8188, null);
        list.getClass();
        authFlowType.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str) {
        this(list, authFlowType, str, null, null, null, null, null, false, false, null, null, null, 8184, null);
        list.getClass();
        authFlowType.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions) {
        this(list, authFlowType, str, sessionOptions, null, null, null, null, false, false, null, null, null, 8176, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, null, null, null, false, false, null, null, null, 8160, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, null, null, false, false, null, null, null, 8128, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, null, false, false, null, null, null, 8064, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, false, false, null, null, null, 7936, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, z, false, null, null, null, 7680, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, z, z2, null, null, null, 7168, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2, List<? extends MfaMethod> list2) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, z, z2, list2, null, null, 6144, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
        list2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2, List<? extends MfaMethod> list2, List<? extends MfaMethod> list3) {
        this(list, authFlowType, str, sessionOptions, b2BEmailMagicLinkOptions, b2BPasswordOptions, b2BOAuthOptions, directLoginForSingleMembershipOptions, z, z2, list2, list3, null, 4096, null);
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
        list2.getClass();
        list3.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StytchB2BProductConfig(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, String str, SessionOptions sessionOptions, B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, B2BPasswordOptions b2BPasswordOptions, B2BOAuthOptions b2BOAuthOptions, DirectLoginForSingleMembershipOptions directLoginForSingleMembershipOptions, boolean z, boolean z2, List<? extends MfaMethod> list2, List<? extends MfaMethod> list3, Locale locale) {
        list.getClass();
        authFlowType.getClass();
        sessionOptions.getClass();
        b2BEmailMagicLinkOptions.getClass();
        b2BPasswordOptions.getClass();
        b2BOAuthOptions.getClass();
        list2.getClass();
        list3.getClass();
        this.products = list;
        this.authFlowType = authFlowType;
        this.organizationSlug = str;
        this.sessionOptions = sessionOptions;
        this.emailMagicLinksOptions = b2BEmailMagicLinkOptions;
        this.passwordOptions = b2BPasswordOptions;
        this.oauthOptions = b2BOAuthOptions;
        this.directLoginForSingleMembership = directLoginForSingleMembershipOptions;
        this.allowCreateOrganization = z;
        this.directCreateOrganizationForNoMembership = z2;
        this.mfaProductOrder = list2;
        this.mfaProductInclude = list3;
        this.locale = locale;
    }

    public StytchB2BProductConfig() {
        this(null, null, null, null, null, null, null, null, false, false, null, null, null, 8191, null);
    }
}
