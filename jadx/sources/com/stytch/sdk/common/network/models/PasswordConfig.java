package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.ksb;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class PasswordConfig implements Parcelable {
    private final int ludsComplexity;
    private final int ludsMinimumCount;
    public static final Parcelable.Creator<PasswordConfig> CREATOR = new Creator();
    public static final int $stable = 8;

    public PasswordConfig(@zm6(name = "luds_complexity") int i, @zm6(name = "luds_minimum_count") int i2) {
        this.ludsComplexity = i;
        this.ludsMinimumCount = i2;
    }

    public static /* synthetic */ PasswordConfig copy$default(PasswordConfig passwordConfig, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = passwordConfig.ludsComplexity;
        }
        if ((i3 & 2) != 0) {
            i2 = passwordConfig.ludsMinimumCount;
        }
        return passwordConfig.copy(i, i2);
    }

    public final int component1() {
        return this.ludsComplexity;
    }

    public final int component2() {
        return this.ludsMinimumCount;
    }

    public final PasswordConfig copy(@zm6(name = "luds_complexity") int i, @zm6(name = "luds_minimum_count") int i2) {
        return new PasswordConfig(i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordConfig)) {
            return false;
        }
        PasswordConfig passwordConfig = (PasswordConfig) obj;
        return this.ludsComplexity == passwordConfig.ludsComplexity && this.ludsMinimumCount == passwordConfig.ludsMinimumCount;
    }

    public final int getLudsComplexity() {
        return this.ludsComplexity;
    }

    public final int getLudsMinimumCount() {
        return this.ludsMinimumCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.ludsMinimumCount) + (Integer.hashCode(this.ludsComplexity) * 31);
    }

    public String toString() {
        return ksb.o("PasswordConfig(ludsComplexity=", this.ludsComplexity, ", ludsMinimumCount=", this.ludsMinimumCount, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.ludsComplexity);
        parcel.writeInt(this.ludsMinimumCount);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PasswordConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PasswordConfig(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordConfig[] newArray(int i) {
            return new PasswordConfig[i];
        }
    }
}
