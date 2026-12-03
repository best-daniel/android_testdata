package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class OAuthOptions implements Parcelable {
    private final String loginRedirectURL;
    private final List<OAuthProvider> providers;
    private final String signupRedirectURL;
    public static final Parcelable.Creator<OAuthOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ OAuthOptions(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OAuthOptions copy$default(OAuthOptions oAuthOptions, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oAuthOptions.loginRedirectURL;
        }
        if ((i & 2) != 0) {
            str2 = oAuthOptions.signupRedirectURL;
        }
        if ((i & 4) != 0) {
            list = oAuthOptions.providers;
        }
        return oAuthOptions.copy(str, str2, list);
    }

    public final String component1() {
        return this.loginRedirectURL;
    }

    public final String component2() {
        return this.signupRedirectURL;
    }

    public final List<OAuthProvider> component3() {
        return this.providers;
    }

    public final OAuthOptions copy(String str, String str2, List<? extends OAuthProvider> list) {
        list.getClass();
        return new OAuthOptions(str, str2, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OAuthOptions)) {
            return false;
        }
        OAuthOptions oAuthOptions = (OAuthOptions) obj;
        return rg6.d(this.loginRedirectURL, oAuthOptions.loginRedirectURL) && rg6.d(this.signupRedirectURL, oAuthOptions.signupRedirectURL) && rg6.d(this.providers, oAuthOptions.providers);
    }

    public final String getLoginRedirectURL() {
        return this.loginRedirectURL;
    }

    public final List<OAuthProvider> getProviders() {
        return this.providers;
    }

    public final String getSignupRedirectURL() {
        return this.signupRedirectURL;
    }

    public int hashCode() {
        String str = this.loginRedirectURL;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.signupRedirectURL;
        return this.providers.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.loginRedirectURL;
        String str2 = this.signupRedirectURL;
        return ih1.k(ch0.o("OAuthOptions(loginRedirectURL=", str, ", signupRedirectURL=", str2, ", providers="), this.providers, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.loginRedirectURL);
        parcel.writeString(this.signupRedirectURL);
        Iterator itQ = ch0.q(this.providers, parcel);
        while (itQ.hasNext()) {
            parcel.writeString(((OAuthProvider) itQ.next()).name());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<OAuthOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OAuthProvider.valueOf(parcel.readString()));
            }
            return new OAuthOptions(string, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OAuthOptions[] newArray(int i) {
            return new OAuthOptions[i];
        }
    }

    public OAuthOptions(String str) {
        this(str, null, null, 6, null);
    }

    public OAuthOptions(String str, String str2) {
        this(str, str2, null, 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OAuthOptions(String str, String str2, List<? extends OAuthProvider> list) {
        list.getClass();
        this.loginRedirectURL = str;
        this.signupRedirectURL = str2;
        this.providers = list;
    }

    public OAuthOptions() {
        this(null, null, null, 7, null);
    }
}
