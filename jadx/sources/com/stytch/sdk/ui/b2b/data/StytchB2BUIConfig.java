package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.shared.data.StytchStyles;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchB2BUIConfig implements Parcelable {
    private final BootstrapData bootstrapData;
    private final StytchB2BProductConfig productConfig;
    private final StytchStyles styles;
    public static final Parcelable.Creator<StytchB2BUIConfig> CREATOR = new Creator();
    public static final int $stable = 8;

    public StytchB2BUIConfig(StytchB2BProductConfig stytchB2BProductConfig, StytchStyles stytchStyles, BootstrapData bootstrapData) {
        stytchB2BProductConfig.getClass();
        stytchStyles.getClass();
        bootstrapData.getClass();
        this.productConfig = stytchB2BProductConfig;
        this.styles = stytchStyles;
        this.bootstrapData = bootstrapData;
    }

    public static /* synthetic */ StytchB2BUIConfig copy$default(StytchB2BUIConfig stytchB2BUIConfig, StytchB2BProductConfig stytchB2BProductConfig, StytchStyles stytchStyles, BootstrapData bootstrapData, int i, Object obj) {
        if ((i & 1) != 0) {
            stytchB2BProductConfig = stytchB2BUIConfig.productConfig;
        }
        if ((i & 2) != 0) {
            stytchStyles = stytchB2BUIConfig.styles;
        }
        if ((i & 4) != 0) {
            bootstrapData = stytchB2BUIConfig.bootstrapData;
        }
        return stytchB2BUIConfig.copy(stytchB2BProductConfig, stytchStyles, bootstrapData);
    }

    public final StytchB2BProductConfig component1() {
        return this.productConfig;
    }

    public final StytchStyles component2() {
        return this.styles;
    }

    public final BootstrapData component3() {
        return this.bootstrapData;
    }

    public final StytchB2BUIConfig copy(StytchB2BProductConfig stytchB2BProductConfig, StytchStyles stytchStyles, BootstrapData bootstrapData) {
        stytchB2BProductConfig.getClass();
        stytchStyles.getClass();
        bootstrapData.getClass();
        return new StytchB2BUIConfig(stytchB2BProductConfig, stytchStyles, bootstrapData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchB2BUIConfig)) {
            return false;
        }
        StytchB2BUIConfig stytchB2BUIConfig = (StytchB2BUIConfig) obj;
        return rg6.d(this.productConfig, stytchB2BUIConfig.productConfig) && rg6.d(this.styles, stytchB2BUIConfig.styles) && rg6.d(this.bootstrapData, stytchB2BUIConfig.bootstrapData);
    }

    public final BootstrapData getBootstrapData() {
        return this.bootstrapData;
    }

    public final StytchB2BProductConfig getProductConfig() {
        return this.productConfig;
    }

    public final StytchStyles getStyles() {
        return this.styles;
    }

    public int hashCode() {
        return this.bootstrapData.hashCode() + ((this.styles.hashCode() + (this.productConfig.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "StytchB2BUIConfig(productConfig=" + this.productConfig + ", styles=" + this.styles + ", bootstrapData=" + this.bootstrapData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.productConfig.writeToParcel(parcel, i);
        this.styles.writeToParcel(parcel, i);
        this.bootstrapData.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchB2BUIConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchB2BUIConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StytchB2BUIConfig(StytchB2BProductConfig.CREATOR.createFromParcel(parcel), StytchStyles.CREATOR.createFromParcel(parcel), BootstrapData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchB2BUIConfig[] newArray(int i) {
            return new StytchB2BUIConfig[i];
        }
    }
}
