package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class LUDSRequirements implements Parcelable {
    private final boolean hasDigit;
    private final boolean hasLowerCase;
    private final boolean hasSymbol;
    private final boolean hasUpperCase;
    private final int missingCharacters;
    private final int missingComplexity;
    public static final Parcelable.Creator<LUDSRequirements> CREATOR = new Creator();
    public static final int $stable = 8;

    public LUDSRequirements(@zm6(name = "has_lower_case") boolean z, @zm6(name = "has_upper_case") boolean z2, @zm6(name = "has_digit") boolean z3, @zm6(name = "has_symbol") boolean z4, @zm6(name = "missing_complexity") int i, @zm6(name = "missing_characters") int i2) {
        this.hasLowerCase = z;
        this.hasUpperCase = z2;
        this.hasDigit = z3;
        this.hasSymbol = z4;
        this.missingComplexity = i;
        this.missingCharacters = i2;
    }

    public static /* synthetic */ LUDSRequirements copy$default(LUDSRequirements lUDSRequirements, boolean z, boolean z2, boolean z3, boolean z4, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = lUDSRequirements.hasLowerCase;
        }
        if ((i3 & 2) != 0) {
            z2 = lUDSRequirements.hasUpperCase;
        }
        if ((i3 & 4) != 0) {
            z3 = lUDSRequirements.hasDigit;
        }
        if ((i3 & 8) != 0) {
            z4 = lUDSRequirements.hasSymbol;
        }
        if ((i3 & 16) != 0) {
            i = lUDSRequirements.missingComplexity;
        }
        if ((i3 & 32) != 0) {
            i2 = lUDSRequirements.missingCharacters;
        }
        int i4 = i;
        int i5 = i2;
        return lUDSRequirements.copy(z, z2, z3, z4, i4, i5);
    }

    public final boolean component1() {
        return this.hasLowerCase;
    }

    public final boolean component2() {
        return this.hasUpperCase;
    }

    public final boolean component3() {
        return this.hasDigit;
    }

    public final boolean component4() {
        return this.hasSymbol;
    }

    public final int component5() {
        return this.missingComplexity;
    }

    public final int component6() {
        return this.missingCharacters;
    }

    public final LUDSRequirements copy(@zm6(name = "has_lower_case") boolean z, @zm6(name = "has_upper_case") boolean z2, @zm6(name = "has_digit") boolean z3, @zm6(name = "has_symbol") boolean z4, @zm6(name = "missing_complexity") int i, @zm6(name = "missing_characters") int i2) {
        return new LUDSRequirements(z, z2, z3, z4, i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LUDSRequirements)) {
            return false;
        }
        LUDSRequirements lUDSRequirements = (LUDSRequirements) obj;
        return this.hasLowerCase == lUDSRequirements.hasLowerCase && this.hasUpperCase == lUDSRequirements.hasUpperCase && this.hasDigit == lUDSRequirements.hasDigit && this.hasSymbol == lUDSRequirements.hasSymbol && this.missingComplexity == lUDSRequirements.missingComplexity && this.missingCharacters == lUDSRequirements.missingCharacters;
    }

    public final boolean getHasDigit() {
        return this.hasDigit;
    }

    public final boolean getHasLowerCase() {
        return this.hasLowerCase;
    }

    public final boolean getHasSymbol() {
        return this.hasSymbol;
    }

    public final boolean getHasUpperCase() {
        return this.hasUpperCase;
    }

    public final int getMissingCharacters() {
        return this.missingCharacters;
    }

    public final int getMissingComplexity() {
        return this.missingComplexity;
    }

    public int hashCode() {
        return Integer.hashCode(this.missingCharacters) + px3.c(this.missingComplexity, ksb.i(ksb.i(ksb.i(Boolean.hashCode(this.hasLowerCase) * 31, 31, this.hasUpperCase), 31, this.hasDigit), 31, this.hasSymbol), 31);
    }

    public String toString() {
        boolean z = this.hasLowerCase;
        boolean z2 = this.hasUpperCase;
        boolean z3 = this.hasDigit;
        boolean z4 = this.hasSymbol;
        int i = this.missingComplexity;
        int i2 = this.missingCharacters;
        StringBuilder sb = new StringBuilder("LUDSRequirements(hasLowerCase=");
        sb.append(z);
        sb.append(", hasUpperCase=");
        sb.append(z2);
        sb.append(", hasDigit=");
        oe9.s(sb, z3, ", hasSymbol=", z4, ", missingComplexity=");
        sb.append(i);
        sb.append(", missingCharacters=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.hasLowerCase ? 1 : 0);
        parcel.writeInt(this.hasUpperCase ? 1 : 0);
        parcel.writeInt(this.hasDigit ? 1 : 0);
        parcel.writeInt(this.hasSymbol ? 1 : 0);
        parcel.writeInt(this.missingComplexity);
        parcel.writeInt(this.missingCharacters);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<LUDSRequirements> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LUDSRequirements createFromParcel(Parcel parcel) {
            parcel.getClass();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            return new LUDSRequirements(z, z2, z2, parcel.readInt() != 0, parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final LUDSRequirements[] newArray(int i) {
            return new LUDSRequirements[i];
        }
    }
}
