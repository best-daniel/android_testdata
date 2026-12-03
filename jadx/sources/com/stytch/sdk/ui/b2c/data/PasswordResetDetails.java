package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.consumer.passwords.Passwords;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordResetDetails implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<PasswordResetDetails> CREATOR = new Creator();
    private final Passwords.ResetByEmailStartParameters parameters;
    private final PasswordResetType resetType;

    public PasswordResetDetails(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, PasswordResetType passwordResetType) {
        resetByEmailStartParameters.getClass();
        passwordResetType.getClass();
        this.parameters = resetByEmailStartParameters;
        this.resetType = passwordResetType;
    }

    public static /* synthetic */ PasswordResetDetails copy$default(PasswordResetDetails passwordResetDetails, Passwords.ResetByEmailStartParameters resetByEmailStartParameters, PasswordResetType passwordResetType, int i, Object obj) {
        if ((i & 1) != 0) {
            resetByEmailStartParameters = passwordResetDetails.parameters;
        }
        if ((i & 2) != 0) {
            passwordResetType = passwordResetDetails.resetType;
        }
        return passwordResetDetails.copy(resetByEmailStartParameters, passwordResetType);
    }

    public final Passwords.ResetByEmailStartParameters component1() {
        return this.parameters;
    }

    public final PasswordResetType component2() {
        return this.resetType;
    }

    public final PasswordResetDetails copy(Passwords.ResetByEmailStartParameters resetByEmailStartParameters, PasswordResetType passwordResetType) {
        resetByEmailStartParameters.getClass();
        passwordResetType.getClass();
        return new PasswordResetDetails(resetByEmailStartParameters, passwordResetType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordResetDetails)) {
            return false;
        }
        PasswordResetDetails passwordResetDetails = (PasswordResetDetails) obj;
        return rg6.d(this.parameters, passwordResetDetails.parameters) && this.resetType == passwordResetDetails.resetType;
    }

    public final Passwords.ResetByEmailStartParameters getParameters() {
        return this.parameters;
    }

    public final PasswordResetType getResetType() {
        return this.resetType;
    }

    public int hashCode() {
        return this.resetType.hashCode() + (this.parameters.hashCode() * 31);
    }

    public String toString() {
        return "PasswordResetDetails(parameters=" + this.parameters + ", resetType=" + this.resetType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.parameters.writeToParcel(parcel, i);
        this.resetType.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PasswordResetDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new PasswordResetDetails(Passwords.ResetByEmailStartParameters.CREATOR.createFromParcel(parcel), PasswordResetType.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordResetDetails[] newArray(int i) {
            return new PasswordResetDetails[i];
        }
    }
}
