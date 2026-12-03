package com.stytch.sdk.ui.shared.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.Feedback;
import com.stytch.sdk.common.network.models.StrengthPolicy;
import defpackage.ksb;
import defpackage.px3;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasswordState implements Parcelable {
    private final boolean breachedPassword;
    private final String errorMessage;
    private final Integer errorMessageId;
    private final Feedback feedback;
    private final String password;
    private final int score;
    private final StrengthPolicy strengthPolicy;
    private final boolean validPassword;
    public static final Parcelable.Creator<PasswordState> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ PasswordState(StrengthPolicy strengthPolicy, String str, boolean z, Feedback feedback, int i, boolean z2, String str2, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? StrengthPolicy.ZXCVBN : strengthPolicy, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : feedback, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? null : str2, (i2 & 128) != 0 ? null : num);
    }

    public static /* synthetic */ PasswordState copy$default(PasswordState passwordState, StrengthPolicy strengthPolicy, String str, boolean z, Feedback feedback, int i, boolean z2, String str2, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            strengthPolicy = passwordState.strengthPolicy;
        }
        if ((i2 & 2) != 0) {
            str = passwordState.password;
        }
        if ((i2 & 4) != 0) {
            z = passwordState.breachedPassword;
        }
        if ((i2 & 8) != 0) {
            feedback = passwordState.feedback;
        }
        if ((i2 & 16) != 0) {
            i = passwordState.score;
        }
        if ((i2 & 32) != 0) {
            z2 = passwordState.validPassword;
        }
        if ((i2 & 64) != 0) {
            str2 = passwordState.errorMessage;
        }
        if ((i2 & 128) != 0) {
            num = passwordState.errorMessageId;
        }
        String str3 = str2;
        Integer num2 = num;
        int i3 = i;
        boolean z3 = z2;
        return passwordState.copy(strengthPolicy, str, z, feedback, i3, z3, str3, num2);
    }

    public final StrengthPolicy component1() {
        return this.strengthPolicy;
    }

    public final String component2() {
        return this.password;
    }

    public final boolean component3() {
        return this.breachedPassword;
    }

    public final Feedback component4() {
        return this.feedback;
    }

    public final int component5() {
        return this.score;
    }

    public final boolean component6() {
        return this.validPassword;
    }

    public final String component7() {
        return this.errorMessage;
    }

    public final Integer component8() {
        return this.errorMessageId;
    }

    public final PasswordState copy(StrengthPolicy strengthPolicy, String str, boolean z, Feedback feedback, int i, boolean z2, String str2, Integer num) {
        strengthPolicy.getClass();
        str.getClass();
        return new PasswordState(strengthPolicy, str, z, feedback, i, z2, str2, num);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordState)) {
            return false;
        }
        PasswordState passwordState = (PasswordState) obj;
        return this.strengthPolicy == passwordState.strengthPolicy && rg6.d(this.password, passwordState.password) && this.breachedPassword == passwordState.breachedPassword && rg6.d(this.feedback, passwordState.feedback) && this.score == passwordState.score && this.validPassword == passwordState.validPassword && rg6.d(this.errorMessage, passwordState.errorMessage) && rg6.d(this.errorMessageId, passwordState.errorMessageId);
    }

    public final boolean getBreachedPassword() {
        return this.breachedPassword;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final Integer getErrorMessageId() {
        return this.errorMessageId;
    }

    public final Feedback getFeedback() {
        return this.feedback;
    }

    public final String getPassword() {
        return this.password;
    }

    public final int getScore() {
        return this.score;
    }

    public final StrengthPolicy getStrengthPolicy() {
        return this.strengthPolicy;
    }

    public final boolean getValidPassword() {
        return this.validPassword;
    }

    public int hashCode() {
        int i = ksb.i(ksb.h(this.strengthPolicy.hashCode() * 31, 31, this.password), 31, this.breachedPassword);
        Feedback feedback = this.feedback;
        int i2 = ksb.i(px3.c(this.score, (i + (feedback == null ? 0 : feedback.hashCode())) * 31, 31), 31, this.validPassword);
        String str = this.errorMessage;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.errorMessageId;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "PasswordState(strengthPolicy=" + this.strengthPolicy + ", password=" + this.password + ", breachedPassword=" + this.breachedPassword + ", feedback=" + this.feedback + ", score=" + this.score + ", validPassword=" + this.validPassword + ", errorMessage=" + this.errorMessage + ", errorMessageId=" + this.errorMessageId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.strengthPolicy.name());
        parcel.writeString(this.password);
        parcel.writeInt(this.breachedPassword ? 1 : 0);
        Feedback feedback = this.feedback;
        if (feedback == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            feedback.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.score);
        parcel.writeInt(this.validPassword ? 1 : 0);
        parcel.writeString(this.errorMessage);
        Integer num = this.errorMessageId;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PasswordState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordState createFromParcel(Parcel parcel) {
            parcel.getClass();
            StrengthPolicy strengthPolicyValueOf = StrengthPolicy.valueOf(parcel.readString());
            String string = parcel.readString();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new PasswordState(strengthPolicyValueOf, string, z, parcel.readInt() == 0 ? null : Feedback.CREATOR.createFromParcel(parcel), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PasswordState[] newArray(int i) {
            return new PasswordState[i];
        }
    }

    public PasswordState(StrengthPolicy strengthPolicy, String str, boolean z, Feedback feedback, int i, boolean z2, String str2, Integer num) {
        strengthPolicy.getClass();
        str.getClass();
        this.strengthPolicy = strengthPolicy;
        this.password = str;
        this.breachedPassword = z;
        this.feedback = feedback;
        this.score = i;
        this.validPassword = z2;
        this.errorMessage = str2;
        this.errorMessageId = num;
    }

    public PasswordState() {
        this(null, null, false, null, 0, false, null, null, 255, null);
    }
}
