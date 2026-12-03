package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.in6;
import defpackage.px3;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class B2BEmailMagicLinkOptions implements Parcelable {
    private final String loginTemplateId;
    private final String signupTemplateId;
    public static final Parcelable.Creator<B2BEmailMagicLinkOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ B2BEmailMagicLinkOptions(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ B2BEmailMagicLinkOptions copy$default(B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b2BEmailMagicLinkOptions.loginTemplateId;
        }
        if ((i & 2) != 0) {
            str2 = b2BEmailMagicLinkOptions.signupTemplateId;
        }
        return b2BEmailMagicLinkOptions.copy(str, str2);
    }

    public final String component1() {
        return this.loginTemplateId;
    }

    public final String component2() {
        return this.signupTemplateId;
    }

    public final B2BEmailMagicLinkOptions copy(String str, String str2) {
        return new B2BEmailMagicLinkOptions(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BEmailMagicLinkOptions)) {
            return false;
        }
        B2BEmailMagicLinkOptions b2BEmailMagicLinkOptions = (B2BEmailMagicLinkOptions) obj;
        return rg6.d(this.loginTemplateId, b2BEmailMagicLinkOptions.loginTemplateId) && rg6.d(this.signupTemplateId, b2BEmailMagicLinkOptions.signupTemplateId);
    }

    public final String getLoginTemplateId() {
        return this.loginTemplateId;
    }

    public final String getSignupTemplateId() {
        return this.signupTemplateId;
    }

    public int hashCode() {
        String str = this.loginTemplateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.signupTemplateId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return px3.j("B2BEmailMagicLinkOptions(loginTemplateId=", this.loginTemplateId, ", signupTemplateId=", this.signupTemplateId, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.loginTemplateId);
        parcel.writeString(this.signupTemplateId);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BEmailMagicLinkOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BEmailMagicLinkOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new B2BEmailMagicLinkOptions(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BEmailMagicLinkOptions[] newArray(int i) {
            return new B2BEmailMagicLinkOptions[i];
        }
    }

    public B2BEmailMagicLinkOptions(String str, String str2) {
        this.loginTemplateId = str;
        this.signupTemplateId = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B2BEmailMagicLinkOptions() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
