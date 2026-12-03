package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class CaptchaSettings implements Parcelable {
    private final boolean enabled;
    private final String siteKey;
    public static final Parcelable.Creator<CaptchaSettings> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ CaptchaSettings(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ CaptchaSettings copy$default(CaptchaSettings captchaSettings, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = captchaSettings.enabled;
        }
        if ((i & 2) != 0) {
            str = captchaSettings.siteKey;
        }
        return captchaSettings.copy(z, str);
    }

    public final boolean component1() {
        return this.enabled;
    }

    public final String component2() {
        return this.siteKey;
    }

    public final CaptchaSettings copy(boolean z, String str) {
        return new CaptchaSettings(z, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CaptchaSettings)) {
            return false;
        }
        CaptchaSettings captchaSettings = (CaptchaSettings) obj;
        return this.enabled == captchaSettings.enabled && rg6.d(this.siteKey, captchaSettings.siteKey);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getSiteKey() {
        return this.siteKey;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        String str = this.siteKey;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CaptchaSettings(enabled=" + this.enabled + ", siteKey=" + this.siteKey + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.enabled ? 1 : 0);
        parcel.writeString(this.siteKey);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<CaptchaSettings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CaptchaSettings createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CaptchaSettings(parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CaptchaSettings[] newArray(int i) {
            return new CaptchaSettings[i];
        }
    }

    public CaptchaSettings(boolean z, String str) {
        this.enabled = z;
        this.siteKey = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CaptchaSettings() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }
}
