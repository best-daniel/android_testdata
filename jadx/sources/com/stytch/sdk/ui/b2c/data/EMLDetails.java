package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.consumer.magicLinks.MagicLinks;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class EMLDetails implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<EMLDetails> CREATOR = new Creator();
    private final MagicLinks.EmailMagicLinks.Parameters parameters;

    public EMLDetails(MagicLinks.EmailMagicLinks.Parameters parameters) {
        parameters.getClass();
        this.parameters = parameters;
    }

    public static /* synthetic */ EMLDetails copy$default(EMLDetails eMLDetails, MagicLinks.EmailMagicLinks.Parameters parameters, int i, Object obj) {
        if ((i & 1) != 0) {
            parameters = eMLDetails.parameters;
        }
        return eMLDetails.copy(parameters);
    }

    public final MagicLinks.EmailMagicLinks.Parameters component1() {
        return this.parameters;
    }

    public final EMLDetails copy(MagicLinks.EmailMagicLinks.Parameters parameters) {
        parameters.getClass();
        return new EMLDetails(parameters);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EMLDetails) && rg6.d(this.parameters, ((EMLDetails) obj).parameters);
    }

    public final MagicLinks.EmailMagicLinks.Parameters getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        return this.parameters.hashCode();
    }

    public String toString() {
        return "EMLDetails(parameters=" + this.parameters + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.parameters.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<EMLDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EMLDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new EMLDetails(MagicLinks.EmailMagicLinks.Parameters.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EMLDetails[] newArray(int i) {
            return new EMLDetails[i];
        }
    }
}
