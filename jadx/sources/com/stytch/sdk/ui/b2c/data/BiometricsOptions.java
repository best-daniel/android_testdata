package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ih1;
import defpackage.in6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class BiometricsOptions implements Parcelable {
    private final boolean showBiometricRegistrationOnLogin;
    public static final Parcelable.Creator<BiometricsOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ BiometricsOptions(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public static /* synthetic */ BiometricsOptions copy$default(BiometricsOptions biometricsOptions, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = biometricsOptions.showBiometricRegistrationOnLogin;
        }
        return biometricsOptions.copy(z);
    }

    public final boolean component1() {
        return this.showBiometricRegistrationOnLogin;
    }

    public final BiometricsOptions copy(boolean z) {
        return new BiometricsOptions(z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BiometricsOptions) && this.showBiometricRegistrationOnLogin == ((BiometricsOptions) obj).showBiometricRegistrationOnLogin;
    }

    public final boolean getShowBiometricRegistrationOnLogin() {
        return this.showBiometricRegistrationOnLogin;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showBiometricRegistrationOnLogin);
    }

    public String toString() {
        return ih1.j("BiometricsOptions(showBiometricRegistrationOnLogin=", ")", this.showBiometricRegistrationOnLogin);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.showBiometricRegistrationOnLogin ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<BiometricsOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricsOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new BiometricsOptions(parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BiometricsOptions[] newArray(int i) {
            return new BiometricsOptions[i];
        }
    }

    public BiometricsOptions(boolean z) {
        this.showBiometricRegistrationOnLogin = z;
    }

    public BiometricsOptions() {
        this(false, 1, null);
    }
}
