package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.shared.data.StytchStyles;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchUIConfig implements Parcelable {
    private final BootstrapData bootstrapData;
    private final StytchProductConfig productConfig;
    private final StytchStyles styles;
    public static final Parcelable.Creator<StytchUIConfig> CREATOR = new Creator();
    public static final int $stable = 8;

    public StytchUIConfig(StytchProductConfig stytchProductConfig, StytchStyles stytchStyles, BootstrapData bootstrapData) {
        stytchProductConfig.getClass();
        stytchStyles.getClass();
        bootstrapData.getClass();
        this.productConfig = stytchProductConfig;
        this.styles = stytchStyles;
        this.bootstrapData = bootstrapData;
    }

    public static /* synthetic */ StytchUIConfig copy$default(StytchUIConfig stytchUIConfig, StytchProductConfig stytchProductConfig, StytchStyles stytchStyles, BootstrapData bootstrapData, int i, Object obj) {
        if ((i & 1) != 0) {
            stytchProductConfig = stytchUIConfig.productConfig;
        }
        if ((i & 2) != 0) {
            stytchStyles = stytchUIConfig.styles;
        }
        if ((i & 4) != 0) {
            bootstrapData = stytchUIConfig.bootstrapData;
        }
        return stytchUIConfig.copy(stytchProductConfig, stytchStyles, bootstrapData);
    }

    public final StytchProductConfig component1() {
        return this.productConfig;
    }

    public final StytchStyles component2() {
        return this.styles;
    }

    public final BootstrapData component3() {
        return this.bootstrapData;
    }

    public final StytchUIConfig copy(StytchProductConfig stytchProductConfig, StytchStyles stytchStyles, BootstrapData bootstrapData) {
        stytchProductConfig.getClass();
        stytchStyles.getClass();
        bootstrapData.getClass();
        return new StytchUIConfig(stytchProductConfig, stytchStyles, bootstrapData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchUIConfig)) {
            return false;
        }
        StytchUIConfig stytchUIConfig = (StytchUIConfig) obj;
        return rg6.d(this.productConfig, stytchUIConfig.productConfig) && rg6.d(this.styles, stytchUIConfig.styles) && rg6.d(this.bootstrapData, stytchUIConfig.bootstrapData);
    }

    public final BootstrapData getBootstrapData() {
        return this.bootstrapData;
    }

    public final StytchProductConfig getProductConfig() {
        return this.productConfig;
    }

    public final StytchStyles getStyles() {
        return this.styles;
    }

    public int hashCode() {
        return this.bootstrapData.hashCode() + ((this.styles.hashCode() + (this.productConfig.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "StytchUIConfig(productConfig=" + this.productConfig + ", styles=" + this.styles + ", bootstrapData=" + this.bootstrapData + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.productConfig.writeToParcel(parcel, i);
        this.styles.writeToParcel(parcel, i);
        this.bootstrapData.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchUIConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchUIConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StytchUIConfig(StytchProductConfig.CREATOR.createFromParcel(parcel), StytchStyles.CREATOR.createFromParcel(parcel), BootstrapData.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchUIConfig[] newArray(int i) {
            return new StytchUIConfig[i];
        }
    }
}
