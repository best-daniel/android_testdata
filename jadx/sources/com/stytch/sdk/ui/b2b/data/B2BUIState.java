package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.DiscoveredOrganization;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.common.DeeplinkTokenPair;
import com.stytch.sdk.ui.b2b.navigation.Route;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import com.stytch.sdk.ui.shared.data.PhoneNumberState;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ksb;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BUIState implements Parcelable {
    public static final String SAVED_STATE_KEY = "StytchB2BUIState";
    private final InternalOrganizationData activeOrganization;
    private final AuthFlowType authFlowType;
    private final B2BErrorType b2BErrorType;
    private final Route currentRoute;
    private final DeeplinkTokenPair deeplinkTokenPair;
    private final List<DiscoveredOrganization> discoveredOrganizations;
    private final EmailState emailState;
    private final ErrorDetails errorDetails;
    private final boolean isLoading;
    private final boolean isSearchingForOrganizationBySlug;
    private final MFAPrimaryInfoState mfaPrimaryInfoState;
    private final MFASMSState mfaSMSState;
    private final MFATOTPState mfaTOTPState;
    private final PasswordState passwordState;
    private final PhoneNumberState phoneNumberState;
    private final Route postAuthScreen;
    private final List<AllowedAuthMethods> primaryAuthMethods;
    private final SSODiscoveryState ssoDiscoveryState;
    private final List<MfaMethod> uiIncludedMfaMethods;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<B2BUIState> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ B2BUIState(Route route, boolean z, ErrorDetails errorDetails, EmailState emailState, PhoneNumberState phoneNumberState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List list, MFAPrimaryInfoState mFAPrimaryInfoState, MFASMSState mFASMSState, MFATOTPState mFATOTPState, Route route2, DeeplinkTokenPair deeplinkTokenPair, B2BErrorType b2BErrorType, List list2, List list3, boolean z2, SSODiscoveryState sSODiscoveryState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        SSODiscoveryState sSODiscoveryState2;
        Route route3;
        B2BErrorType b2BErrorType2;
        Route route4 = (i & 1) != 0 ? null : route;
        boolean z3 = (i & 2) != 0 ? false : z;
        ErrorDetails errorDetails2 = (i & 4) != 0 ? new ErrorDetails(null, null, null, 7, null) : errorDetails;
        EmailState emailState2 = (i & 8) != 0 ? new EmailState(null, null, null, null, null, false, false, 63, null) : emailState;
        PhoneNumberState phoneNumberState2 = (i & 16) != 0 ? new PhoneNumberState(null, null, null, null, 15, null) : phoneNumberState;
        PasswordState passwordState2 = (i & 32) != 0 ? new PasswordState(null, null, false, null, 0, false, null, null, 255, null) : passwordState;
        AuthFlowType authFlowType2 = (i & 64) != 0 ? AuthFlowType.ORGANIZATION : authFlowType;
        InternalOrganizationData internalOrganizationData2 = (i & 128) != 0 ? null : internalOrganizationData;
        List list4 = (i & 256) != 0 ? null : list;
        MFAPrimaryInfoState mFAPrimaryInfoState2 = (i & 512) != 0 ? null : mFAPrimaryInfoState;
        MFASMSState mFASMSState2 = (i & 1024) != 0 ? null : mFASMSState;
        MFATOTPState mFATOTPState2 = (i & 2048) != 0 ? null : mFATOTPState;
        Route route5 = (i & 4096) != 0 ? Routes.Success.INSTANCE : route2;
        DeeplinkTokenPair deeplinkTokenPair2 = (i & 8192) != 0 ? null : deeplinkTokenPair;
        B2BErrorType b2BErrorType3 = (i & 16384) != 0 ? null : b2BErrorType;
        int i2 = i & 32768;
        List list5 = bn4.a;
        List list6 = i2 != 0 ? list5 : list2;
        list5 = (i & 65536) == 0 ? list3 : list5;
        boolean z4 = (i & 131072) != 0 ? false : z2;
        if ((i & 262144) != 0) {
            b2BErrorType2 = b2BErrorType3;
            sSODiscoveryState2 = new SSODiscoveryState(null, 1, 0 == true ? 1 : 0);
            route3 = route4;
        } else {
            sSODiscoveryState2 = sSODiscoveryState;
            route3 = route4;
            b2BErrorType2 = b2BErrorType3;
        }
        this(route3, z3, errorDetails2, emailState2, phoneNumberState2, passwordState2, authFlowType2, internalOrganizationData2, list4, mFAPrimaryInfoState2, mFASMSState2, mFATOTPState2, route5, deeplinkTokenPair2, b2BErrorType2, list6, list5, z4, sSODiscoveryState2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BUIState copy$default(B2BUIState b2BUIState, Route route, boolean z, ErrorDetails errorDetails, EmailState emailState, PhoneNumberState phoneNumberState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List list, MFAPrimaryInfoState mFAPrimaryInfoState, MFASMSState mFASMSState, MFATOTPState mFATOTPState, Route route2, DeeplinkTokenPair deeplinkTokenPair, B2BErrorType b2BErrorType, List list2, List list3, boolean z2, SSODiscoveryState sSODiscoveryState, int i, Object obj) {
        SSODiscoveryState sSODiscoveryState2;
        boolean z3;
        Route route3 = (i & 1) != 0 ? b2BUIState.currentRoute : route;
        boolean z4 = (i & 2) != 0 ? b2BUIState.isLoading : z;
        ErrorDetails errorDetails2 = (i & 4) != 0 ? b2BUIState.errorDetails : errorDetails;
        EmailState emailState2 = (i & 8) != 0 ? b2BUIState.emailState : emailState;
        PhoneNumberState phoneNumberState2 = (i & 16) != 0 ? b2BUIState.phoneNumberState : phoneNumberState;
        PasswordState passwordState2 = (i & 32) != 0 ? b2BUIState.passwordState : passwordState;
        AuthFlowType authFlowType2 = (i & 64) != 0 ? b2BUIState.authFlowType : authFlowType;
        InternalOrganizationData internalOrganizationData2 = (i & 128) != 0 ? b2BUIState.activeOrganization : internalOrganizationData;
        List list4 = (i & 256) != 0 ? b2BUIState.discoveredOrganizations : list;
        MFAPrimaryInfoState mFAPrimaryInfoState2 = (i & 512) != 0 ? b2BUIState.mfaPrimaryInfoState : mFAPrimaryInfoState;
        MFASMSState mFASMSState2 = (i & 1024) != 0 ? b2BUIState.mfaSMSState : mFASMSState;
        MFATOTPState mFATOTPState2 = (i & 2048) != 0 ? b2BUIState.mfaTOTPState : mFATOTPState;
        Route route4 = (i & 4096) != 0 ? b2BUIState.postAuthScreen : route2;
        DeeplinkTokenPair deeplinkTokenPair2 = (i & 8192) != 0 ? b2BUIState.deeplinkTokenPair : deeplinkTokenPair;
        Route route5 = route3;
        B2BErrorType b2BErrorType2 = (i & 16384) != 0 ? b2BUIState.b2BErrorType : b2BErrorType;
        List list5 = (i & 32768) != 0 ? b2BUIState.uiIncludedMfaMethods : list2;
        List list6 = (i & 65536) != 0 ? b2BUIState.primaryAuthMethods : list3;
        boolean z5 = (i & 131072) != 0 ? b2BUIState.isSearchingForOrganizationBySlug : z2;
        if ((i & 262144) != 0) {
            z3 = z5;
            sSODiscoveryState2 = b2BUIState.ssoDiscoveryState;
        } else {
            sSODiscoveryState2 = sSODiscoveryState;
            z3 = z5;
        }
        return b2BUIState.copy(route5, z4, errorDetails2, emailState2, phoneNumberState2, passwordState2, authFlowType2, internalOrganizationData2, list4, mFAPrimaryInfoState2, mFASMSState2, mFATOTPState2, route4, deeplinkTokenPair2, b2BErrorType2, list5, list6, z3, sSODiscoveryState2);
    }

    public final Route component1() {
        return this.currentRoute;
    }

    public final MFAPrimaryInfoState component10() {
        return this.mfaPrimaryInfoState;
    }

    public final MFASMSState component11() {
        return this.mfaSMSState;
    }

    public final MFATOTPState component12() {
        return this.mfaTOTPState;
    }

    public final Route component13() {
        return this.postAuthScreen;
    }

    public final DeeplinkTokenPair component14() {
        return this.deeplinkTokenPair;
    }

    public final B2BErrorType component15() {
        return this.b2BErrorType;
    }

    public final List<MfaMethod> component16() {
        return this.uiIncludedMfaMethods;
    }

    public final List<AllowedAuthMethods> component17() {
        return this.primaryAuthMethods;
    }

    public final boolean component18() {
        return this.isSearchingForOrganizationBySlug;
    }

    public final SSODiscoveryState component19() {
        return this.ssoDiscoveryState;
    }

    public final boolean component2() {
        return this.isLoading;
    }

    public final ErrorDetails component3() {
        return this.errorDetails;
    }

    public final EmailState component4() {
        return this.emailState;
    }

    public final PhoneNumberState component5() {
        return this.phoneNumberState;
    }

    public final PasswordState component6() {
        return this.passwordState;
    }

    public final AuthFlowType component7() {
        return this.authFlowType;
    }

    public final InternalOrganizationData component8() {
        return this.activeOrganization;
    }

    public final List<DiscoveredOrganization> component9() {
        return this.discoveredOrganizations;
    }

    public final B2BUIState copy(Route route, boolean z, ErrorDetails errorDetails, EmailState emailState, PhoneNumberState phoneNumberState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List<DiscoveredOrganization> list, MFAPrimaryInfoState mFAPrimaryInfoState, MFASMSState mFASMSState, MFATOTPState mFATOTPState, Route route2, DeeplinkTokenPair deeplinkTokenPair, B2BErrorType b2BErrorType, List<? extends MfaMethod> list2, List<? extends AllowedAuthMethods> list3, boolean z2, SSODiscoveryState sSODiscoveryState) {
        errorDetails.getClass();
        emailState.getClass();
        phoneNumberState.getClass();
        passwordState.getClass();
        authFlowType.getClass();
        route2.getClass();
        list2.getClass();
        list3.getClass();
        sSODiscoveryState.getClass();
        return new B2BUIState(route, z, errorDetails, emailState, phoneNumberState, passwordState, authFlowType, internalOrganizationData, list, mFAPrimaryInfoState, mFASMSState, mFATOTPState, route2, deeplinkTokenPair, b2BErrorType, list2, list3, z2, sSODiscoveryState);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BUIState)) {
            return false;
        }
        B2BUIState b2BUIState = (B2BUIState) obj;
        return rg6.d(this.currentRoute, b2BUIState.currentRoute) && this.isLoading == b2BUIState.isLoading && rg6.d(this.errorDetails, b2BUIState.errorDetails) && rg6.d(this.emailState, b2BUIState.emailState) && rg6.d(this.phoneNumberState, b2BUIState.phoneNumberState) && rg6.d(this.passwordState, b2BUIState.passwordState) && this.authFlowType == b2BUIState.authFlowType && rg6.d(this.activeOrganization, b2BUIState.activeOrganization) && rg6.d(this.discoveredOrganizations, b2BUIState.discoveredOrganizations) && rg6.d(this.mfaPrimaryInfoState, b2BUIState.mfaPrimaryInfoState) && rg6.d(this.mfaSMSState, b2BUIState.mfaSMSState) && rg6.d(this.mfaTOTPState, b2BUIState.mfaTOTPState) && rg6.d(this.postAuthScreen, b2BUIState.postAuthScreen) && rg6.d(this.deeplinkTokenPair, b2BUIState.deeplinkTokenPair) && this.b2BErrorType == b2BUIState.b2BErrorType && rg6.d(this.uiIncludedMfaMethods, b2BUIState.uiIncludedMfaMethods) && rg6.d(this.primaryAuthMethods, b2BUIState.primaryAuthMethods) && this.isSearchingForOrganizationBySlug == b2BUIState.isSearchingForOrganizationBySlug && rg6.d(this.ssoDiscoveryState, b2BUIState.ssoDiscoveryState);
    }

    public final InternalOrganizationData getActiveOrganization() {
        return this.activeOrganization;
    }

    public final AuthFlowType getAuthFlowType() {
        return this.authFlowType;
    }

    public final B2BErrorType getB2BErrorType() {
        return this.b2BErrorType;
    }

    public final Route getCurrentRoute() {
        return this.currentRoute;
    }

    public final DeeplinkTokenPair getDeeplinkTokenPair() {
        return this.deeplinkTokenPair;
    }

    public final List<DiscoveredOrganization> getDiscoveredOrganizations() {
        return this.discoveredOrganizations;
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public final ErrorDetails getErrorDetails() {
        return this.errorDetails;
    }

    public final MFAPrimaryInfoState getMfaPrimaryInfoState() {
        return this.mfaPrimaryInfoState;
    }

    public final MFASMSState getMfaSMSState() {
        return this.mfaSMSState;
    }

    public final MFATOTPState getMfaTOTPState() {
        return this.mfaTOTPState;
    }

    public final PasswordState getPasswordState() {
        return this.passwordState;
    }

    public final PhoneNumberState getPhoneNumberState() {
        return this.phoneNumberState;
    }

    public final Route getPostAuthScreen() {
        return this.postAuthScreen;
    }

    public final List<AllowedAuthMethods> getPrimaryAuthMethods() {
        return this.primaryAuthMethods;
    }

    public final SSODiscoveryState getSsoDiscoveryState() {
        return this.ssoDiscoveryState;
    }

    public final List<MfaMethod> getUiIncludedMfaMethods() {
        return this.uiIncludedMfaMethods;
    }

    public int hashCode() {
        Route route = this.currentRoute;
        int iHashCode = (this.authFlowType.hashCode() + ((this.passwordState.hashCode() + ((this.phoneNumberState.hashCode() + ((this.emailState.hashCode() + ((this.errorDetails.hashCode() + ksb.i((route == null ? 0 : route.hashCode()) * 31, 31, this.isLoading)) * 31)) * 31)) * 31)) * 31)) * 31;
        InternalOrganizationData internalOrganizationData = this.activeOrganization;
        int iHashCode2 = (iHashCode + (internalOrganizationData == null ? 0 : internalOrganizationData.hashCode())) * 31;
        List<DiscoveredOrganization> list = this.discoveredOrganizations;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        MFAPrimaryInfoState mFAPrimaryInfoState = this.mfaPrimaryInfoState;
        int iHashCode4 = (iHashCode3 + (mFAPrimaryInfoState == null ? 0 : mFAPrimaryInfoState.hashCode())) * 31;
        MFASMSState mFASMSState = this.mfaSMSState;
        int iHashCode5 = (iHashCode4 + (mFASMSState == null ? 0 : mFASMSState.hashCode())) * 31;
        MFATOTPState mFATOTPState = this.mfaTOTPState;
        int iHashCode6 = (this.postAuthScreen.hashCode() + ((iHashCode5 + (mFATOTPState == null ? 0 : mFATOTPState.hashCode())) * 31)) * 31;
        DeeplinkTokenPair deeplinkTokenPair = this.deeplinkTokenPair;
        int iHashCode7 = (iHashCode6 + (deeplinkTokenPair == null ? 0 : deeplinkTokenPair.hashCode())) * 31;
        B2BErrorType b2BErrorType = this.b2BErrorType;
        return this.ssoDiscoveryState.hashCode() + ksb.i(ch0.b(ch0.b((iHashCode7 + (b2BErrorType != null ? b2BErrorType.hashCode() : 0)) * 31, 31, this.uiIncludedMfaMethods), 31, this.primaryAuthMethods), 31, this.isSearchingForOrganizationBySlug);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean isSearchingForOrganizationBySlug() {
        return this.isSearchingForOrganizationBySlug;
    }

    public String toString() {
        return "B2BUIState(currentRoute=" + this.currentRoute + ", isLoading=" + this.isLoading + ", errorDetails=" + this.errorDetails + ", emailState=" + this.emailState + ", phoneNumberState=" + this.phoneNumberState + ", passwordState=" + this.passwordState + ", authFlowType=" + this.authFlowType + ", activeOrganization=" + this.activeOrganization + ", discoveredOrganizations=" + this.discoveredOrganizations + ", mfaPrimaryInfoState=" + this.mfaPrimaryInfoState + ", mfaSMSState=" + this.mfaSMSState + ", mfaTOTPState=" + this.mfaTOTPState + ", postAuthScreen=" + this.postAuthScreen + ", deeplinkTokenPair=" + this.deeplinkTokenPair + ", b2BErrorType=" + this.b2BErrorType + ", uiIncludedMfaMethods=" + this.uiIncludedMfaMethods + ", primaryAuthMethods=" + this.primaryAuthMethods + ", isSearchingForOrganizationBySlug=" + this.isSearchingForOrganizationBySlug + ", ssoDiscoveryState=" + this.ssoDiscoveryState + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.currentRoute, i);
        parcel.writeInt(this.isLoading ? 1 : 0);
        this.errorDetails.writeToParcel(parcel, i);
        this.emailState.writeToParcel(parcel, i);
        this.phoneNumberState.writeToParcel(parcel, i);
        this.passwordState.writeToParcel(parcel, i);
        parcel.writeString(this.authFlowType.name());
        InternalOrganizationData internalOrganizationData = this.activeOrganization;
        if (internalOrganizationData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            internalOrganizationData.writeToParcel(parcel, i);
        }
        List<DiscoveredOrganization> list = this.discoveredOrganizations;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<DiscoveredOrganization> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, i);
            }
        }
        MFAPrimaryInfoState mFAPrimaryInfoState = this.mfaPrimaryInfoState;
        if (mFAPrimaryInfoState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mFAPrimaryInfoState.writeToParcel(parcel, i);
        }
        MFASMSState mFASMSState = this.mfaSMSState;
        if (mFASMSState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mFASMSState.writeToParcel(parcel, i);
        }
        MFATOTPState mFATOTPState = this.mfaTOTPState;
        if (mFATOTPState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mFATOTPState.writeToParcel(parcel, i);
        }
        parcel.writeParcelable(this.postAuthScreen, i);
        DeeplinkTokenPair deeplinkTokenPair = this.deeplinkTokenPair;
        if (deeplinkTokenPair == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            deeplinkTokenPair.writeToParcel(parcel, i);
        }
        B2BErrorType b2BErrorType = this.b2BErrorType;
        if (b2BErrorType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(b2BErrorType.name());
        }
        Iterator itQ = ch0.q(this.uiIncludedMfaMethods, parcel);
        while (itQ.hasNext()) {
            parcel.writeString(((MfaMethod) itQ.next()).name());
        }
        Iterator itQ2 = ch0.q(this.primaryAuthMethods, parcel);
        while (itQ2.hasNext()) {
            parcel.writeString(((AllowedAuthMethods) itQ2.next()).name());
        }
        parcel.writeInt(this.isSearchingForOrganizationBySlug ? 1 : 0);
        this.ssoDiscoveryState.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BUIState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BUIState createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            Route route = (Route) parcel.readParcelable(B2BUIState.class.getClassLoader());
            boolean z = parcel.readInt() != 0;
            ErrorDetails errorDetailsCreateFromParcel = ErrorDetails.CREATOR.createFromParcel(parcel);
            EmailState emailStateCreateFromParcel = EmailState.CREATOR.createFromParcel(parcel);
            PhoneNumberState phoneNumberStateCreateFromParcel = PhoneNumberState.CREATOR.createFromParcel(parcel);
            PasswordState passwordStateCreateFromParcel = PasswordState.CREATOR.createFromParcel(parcel);
            AuthFlowType authFlowTypeValueOf = AuthFlowType.valueOf(parcel.readString());
            InternalOrganizationData internalOrganizationDataCreateFromParcel = parcel.readInt() == 0 ? null : InternalOrganizationData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                int iG = 0;
                while (iG != i) {
                    iG = dwd.g(DiscoveredOrganization.CREATOR, parcel, arrayList, iG, 1);
                }
            }
            MFAPrimaryInfoState mFAPrimaryInfoStateCreateFromParcel = parcel.readInt() == 0 ? null : MFAPrimaryInfoState.CREATOR.createFromParcel(parcel);
            MFASMSState mFASMSStateCreateFromParcel = parcel.readInt() == 0 ? null : MFASMSState.CREATOR.createFromParcel(parcel);
            MFATOTPState mFATOTPStateCreateFromParcel = parcel.readInt() == 0 ? null : MFATOTPState.CREATOR.createFromParcel(parcel);
            Route route2 = (Route) parcel.readParcelable(B2BUIState.class.getClassLoader());
            DeeplinkTokenPair deeplinkTokenPairCreateFromParcel = parcel.readInt() == 0 ? null : DeeplinkTokenPair.CREATOR.createFromParcel(parcel);
            B2BErrorType b2BErrorTypeValueOf = parcel.readInt() != 0 ? B2BErrorType.valueOf(parcel.readString()) : null;
            int i2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i2);
            int i3 = 0;
            while (i3 != i2) {
                arrayList2.add(MfaMethod.valueOf(parcel.readString()));
                i3++;
                i2 = i2;
            }
            int i4 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i4);
            boolean z2 = z;
            int i5 = 0;
            while (i5 != i4) {
                arrayList3.add(AllowedAuthMethods.valueOf(parcel.readString()));
                i5++;
                i4 = i4;
            }
            return new B2BUIState(route, z2, errorDetailsCreateFromParcel, emailStateCreateFromParcel, phoneNumberStateCreateFromParcel, passwordStateCreateFromParcel, authFlowTypeValueOf, internalOrganizationDataCreateFromParcel, arrayList, mFAPrimaryInfoStateCreateFromParcel, mFASMSStateCreateFromParcel, mFATOTPStateCreateFromParcel, route2, deeplinkTokenPairCreateFromParcel, b2BErrorTypeValueOf, arrayList2, arrayList3, parcel.readInt() != 0, SSODiscoveryState.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BUIState[] newArray(int i) {
            return new B2BUIState[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B2BUIState(Route route, boolean z, ErrorDetails errorDetails, EmailState emailState, PhoneNumberState phoneNumberState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List<DiscoveredOrganization> list, MFAPrimaryInfoState mFAPrimaryInfoState, MFASMSState mFASMSState, MFATOTPState mFATOTPState, Route route2, DeeplinkTokenPair deeplinkTokenPair, B2BErrorType b2BErrorType, List<? extends MfaMethod> list2, List<? extends AllowedAuthMethods> list3, boolean z2, SSODiscoveryState sSODiscoveryState) {
        errorDetails.getClass();
        emailState.getClass();
        phoneNumberState.getClass();
        passwordState.getClass();
        authFlowType.getClass();
        route2.getClass();
        list2.getClass();
        list3.getClass();
        sSODiscoveryState.getClass();
        this.currentRoute = route;
        this.isLoading = z;
        this.errorDetails = errorDetails;
        this.emailState = emailState;
        this.phoneNumberState = phoneNumberState;
        this.passwordState = passwordState;
        this.authFlowType = authFlowType;
        this.activeOrganization = internalOrganizationData;
        this.discoveredOrganizations = list;
        this.mfaPrimaryInfoState = mFAPrimaryInfoState;
        this.mfaSMSState = mFASMSState;
        this.mfaTOTPState = mFATOTPState;
        this.postAuthScreen = route2;
        this.deeplinkTokenPair = deeplinkTokenPair;
        this.b2BErrorType = b2BErrorType;
        this.uiIncludedMfaMethods = list2;
        this.primaryAuthMethods = list3;
        this.isSearchingForOrganizationBySlug = z2;
        this.ssoDiscoveryState = sSODiscoveryState;
    }

    public B2BUIState() {
        this(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 524287, null);
    }
}
