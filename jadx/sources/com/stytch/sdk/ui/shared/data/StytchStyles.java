package com.stytch.sdk.ui.shared.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchStyles implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<StytchStyles> CREATOR = new Creator();
    private final StytchTheme darkTheme;
    private final StytchTheme lightTheme;

    public /* synthetic */ StytchStyles(StytchTheme stytchTheme, StytchTheme stytchTheme2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? StytchTheme.Companion.defaultDarkTheme() : stytchTheme, (i & 2) != 0 ? StytchTheme.Companion.defaultLightTheme() : stytchTheme2);
    }

    public static /* synthetic */ StytchStyles copy$default(StytchStyles stytchStyles, StytchTheme stytchTheme, StytchTheme stytchTheme2, int i, Object obj) {
        if ((i & 1) != 0) {
            stytchTheme = stytchStyles.darkTheme;
        }
        if ((i & 2) != 0) {
            stytchTheme2 = stytchStyles.lightTheme;
        }
        return stytchStyles.copy(stytchTheme, stytchTheme2);
    }

    public final StytchTheme component1() {
        return this.darkTheme;
    }

    public final StytchTheme component2() {
        return this.lightTheme;
    }

    public final StytchStyles copy(StytchTheme stytchTheme, StytchTheme stytchTheme2) {
        stytchTheme.getClass();
        stytchTheme2.getClass();
        return new StytchStyles(stytchTheme, stytchTheme2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchStyles)) {
            return false;
        }
        StytchStyles stytchStyles = (StytchStyles) obj;
        return rg6.d(this.darkTheme, stytchStyles.darkTheme) && rg6.d(this.lightTheme, stytchStyles.lightTheme);
    }

    public final StytchTheme getDarkTheme() {
        return this.darkTheme;
    }

    public final StytchTheme getLightTheme() {
        return this.lightTheme;
    }

    public int hashCode() {
        return this.lightTheme.hashCode() + (this.darkTheme.hashCode() * 31);
    }

    public String toString() {
        return "StytchStyles(darkTheme=" + this.darkTheme + ", lightTheme=" + this.lightTheme + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.darkTheme.writeToParcel(parcel, i);
        this.lightTheme.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchStyles> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchStyles createFromParcel(Parcel parcel) {
            parcel.getClass();
            Parcelable.Creator<StytchTheme> creator = StytchTheme.CREATOR;
            return new StytchStyles(creator.createFromParcel(parcel), creator.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchStyles[] newArray(int i) {
            return new StytchStyles[i];
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StytchStyles(StytchTheme stytchTheme) {
        this(stytchTheme, null, 2, 0 == true ? 1 : 0);
        stytchTheme.getClass();
    }

    public StytchStyles(StytchTheme stytchTheme, StytchTheme stytchTheme2) {
        stytchTheme.getClass();
        stytchTheme2.getClass();
        this.darkTheme = stytchTheme;
        this.lightTheme = stytchTheme2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StytchStyles() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
