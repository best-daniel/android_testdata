package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class Feedback implements Parcelable {
    private final LUDSRequirements ludsRequirements;
    private final List<String> suggestions;
    private final String warning;
    public static final Parcelable.Creator<Feedback> CREATOR = new Creator();
    public static final int $stable = 8;

    public Feedback(List<String> list, String str, @zm6(name = "luds_requirements") LUDSRequirements lUDSRequirements) {
        list.getClass();
        str.getClass();
        this.suggestions = list;
        this.warning = str;
        this.ludsRequirements = lUDSRequirements;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Feedback copy$default(Feedback feedback, List list, String str, LUDSRequirements lUDSRequirements, int i, Object obj) {
        if ((i & 1) != 0) {
            list = feedback.suggestions;
        }
        if ((i & 2) != 0) {
            str = feedback.warning;
        }
        if ((i & 4) != 0) {
            lUDSRequirements = feedback.ludsRequirements;
        }
        return feedback.copy(list, str, lUDSRequirements);
    }

    public final List<String> component1() {
        return this.suggestions;
    }

    public final String component2() {
        return this.warning;
    }

    public final LUDSRequirements component3() {
        return this.ludsRequirements;
    }

    public final Feedback copy(List<String> list, String str, @zm6(name = "luds_requirements") LUDSRequirements lUDSRequirements) {
        list.getClass();
        str.getClass();
        return new Feedback(list, str, lUDSRequirements);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Feedback)) {
            return false;
        }
        Feedback feedback = (Feedback) obj;
        return rg6.d(this.suggestions, feedback.suggestions) && rg6.d(this.warning, feedback.warning) && rg6.d(this.ludsRequirements, feedback.ludsRequirements);
    }

    public final LUDSRequirements getLudsRequirements() {
        return this.ludsRequirements;
    }

    public final List<String> getSuggestions() {
        return this.suggestions;
    }

    public final String getWarning() {
        return this.warning;
    }

    public int hashCode() {
        int iH = ksb.h(this.suggestions.hashCode() * 31, 31, this.warning);
        LUDSRequirements lUDSRequirements = this.ludsRequirements;
        return iH + (lUDSRequirements == null ? 0 : lUDSRequirements.hashCode());
    }

    public String toString() {
        return "Feedback(suggestions=" + this.suggestions + ", warning=" + this.warning + ", ludsRequirements=" + this.ludsRequirements + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeStringList(this.suggestions);
        parcel.writeString(this.warning);
        LUDSRequirements lUDSRequirements = this.ludsRequirements;
        if (lUDSRequirements == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lUDSRequirements.writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<Feedback> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Feedback createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new Feedback(parcel.createStringArrayList(), parcel.readString(), parcel.readInt() == 0 ? null : LUDSRequirements.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Feedback[] newArray(int i) {
            return new Feedback[i];
        }
    }

    public /* synthetic */ Feedback(List list, String str, LUDSRequirements lUDSRequirements, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i & 4) != 0 ? null : lUDSRequirements);
    }
}
