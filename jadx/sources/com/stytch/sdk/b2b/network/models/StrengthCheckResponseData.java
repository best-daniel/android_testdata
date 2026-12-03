package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.Feedback;
import com.stytch.sdk.common.network.models.LUDSRequirements;
import com.stytch.sdk.common.network.models.StrengthPolicy;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class StrengthCheckResponseData implements Parcelable {
    private final boolean breachDetectionOnCreate;
    private final boolean breachedPassword;
    private final LUDSRequirements ludsFeedback;
    private final int score;
    private final StrengthPolicy strengthPolicy;
    private final boolean validPassword;
    private final Feedback zxcvbnFeedback;
    public static final Parcelable.Creator<StrengthCheckResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public StrengthCheckResponseData(@zm6(name = "valid_password") boolean z, int i, @zm6(name = "breached_password") boolean z2, @zm6(name = "strength_policy") StrengthPolicy strengthPolicy, @zm6(name = "breach_detection_on_create") boolean z3, @zm6(name = "zxcvbn_feedback") Feedback feedback, @zm6(name = "luds_feedback") LUDSRequirements lUDSRequirements) {
        strengthPolicy.getClass();
        feedback.getClass();
        lUDSRequirements.getClass();
        this.validPassword = z;
        this.score = i;
        this.breachedPassword = z2;
        this.strengthPolicy = strengthPolicy;
        this.breachDetectionOnCreate = z3;
        this.zxcvbnFeedback = feedback;
        this.ludsFeedback = lUDSRequirements;
    }

    public static /* synthetic */ StrengthCheckResponseData copy$default(StrengthCheckResponseData strengthCheckResponseData, boolean z, int i, boolean z2, StrengthPolicy strengthPolicy, boolean z3, Feedback feedback, LUDSRequirements lUDSRequirements, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = strengthCheckResponseData.validPassword;
        }
        if ((i2 & 2) != 0) {
            i = strengthCheckResponseData.score;
        }
        if ((i2 & 4) != 0) {
            z2 = strengthCheckResponseData.breachedPassword;
        }
        if ((i2 & 8) != 0) {
            strengthPolicy = strengthCheckResponseData.strengthPolicy;
        }
        if ((i2 & 16) != 0) {
            z3 = strengthCheckResponseData.breachDetectionOnCreate;
        }
        if ((i2 & 32) != 0) {
            feedback = strengthCheckResponseData.zxcvbnFeedback;
        }
        if ((i2 & 64) != 0) {
            lUDSRequirements = strengthCheckResponseData.ludsFeedback;
        }
        Feedback feedback2 = feedback;
        LUDSRequirements lUDSRequirements2 = lUDSRequirements;
        boolean z4 = z3;
        boolean z5 = z2;
        return strengthCheckResponseData.copy(z, i, z5, strengthPolicy, z4, feedback2, lUDSRequirements2);
    }

    public final boolean component1() {
        return this.validPassword;
    }

    public final int component2() {
        return this.score;
    }

    public final boolean component3() {
        return this.breachedPassword;
    }

    public final StrengthPolicy component4() {
        return this.strengthPolicy;
    }

    public final boolean component5() {
        return this.breachDetectionOnCreate;
    }

    public final Feedback component6() {
        return this.zxcvbnFeedback;
    }

    public final LUDSRequirements component7() {
        return this.ludsFeedback;
    }

    public final StrengthCheckResponseData copy(@zm6(name = "valid_password") boolean z, int i, @zm6(name = "breached_password") boolean z2, @zm6(name = "strength_policy") StrengthPolicy strengthPolicy, @zm6(name = "breach_detection_on_create") boolean z3, @zm6(name = "zxcvbn_feedback") Feedback feedback, @zm6(name = "luds_feedback") LUDSRequirements lUDSRequirements) {
        strengthPolicy.getClass();
        feedback.getClass();
        lUDSRequirements.getClass();
        return new StrengthCheckResponseData(z, i, z2, strengthPolicy, z3, feedback, lUDSRequirements);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrengthCheckResponseData)) {
            return false;
        }
        StrengthCheckResponseData strengthCheckResponseData = (StrengthCheckResponseData) obj;
        return this.validPassword == strengthCheckResponseData.validPassword && this.score == strengthCheckResponseData.score && this.breachedPassword == strengthCheckResponseData.breachedPassword && this.strengthPolicy == strengthCheckResponseData.strengthPolicy && this.breachDetectionOnCreate == strengthCheckResponseData.breachDetectionOnCreate && rg6.d(this.zxcvbnFeedback, strengthCheckResponseData.zxcvbnFeedback) && rg6.d(this.ludsFeedback, strengthCheckResponseData.ludsFeedback);
    }

    public final boolean getBreachDetectionOnCreate() {
        return this.breachDetectionOnCreate;
    }

    public final boolean getBreachedPassword() {
        return this.breachedPassword;
    }

    public final LUDSRequirements getLudsFeedback() {
        return this.ludsFeedback;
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

    public final Feedback getZxcvbnFeedback() {
        return this.zxcvbnFeedback;
    }

    public int hashCode() {
        return this.ludsFeedback.hashCode() + ((this.zxcvbnFeedback.hashCode() + ksb.i((this.strengthPolicy.hashCode() + ksb.i(px3.c(this.score, Boolean.hashCode(this.validPassword) * 31, 31), 31, this.breachedPassword)) * 31, 31, this.breachDetectionOnCreate)) * 31);
    }

    public String toString() {
        return "StrengthCheckResponseData(validPassword=" + this.validPassword + ", score=" + this.score + ", breachedPassword=" + this.breachedPassword + ", strengthPolicy=" + this.strengthPolicy + ", breachDetectionOnCreate=" + this.breachDetectionOnCreate + ", zxcvbnFeedback=" + this.zxcvbnFeedback + ", ludsFeedback=" + this.ludsFeedback + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.validPassword ? 1 : 0);
        parcel.writeInt(this.score);
        parcel.writeInt(this.breachedPassword ? 1 : 0);
        parcel.writeString(this.strengthPolicy.name());
        parcel.writeInt(this.breachDetectionOnCreate ? 1 : 0);
        this.zxcvbnFeedback.writeToParcel(parcel, i);
        this.ludsFeedback.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StrengthCheckResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthCheckResponseData createFromParcel(Parcel parcel) {
            boolean z;
            parcel.getClass();
            boolean z2 = false;
            if (parcel.readInt() != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
            }
            int i = parcel.readInt();
            if (parcel.readInt() == 0) {
                z = z2;
            }
            return new StrengthCheckResponseData(z2, i, z, StrengthPolicy.valueOf(parcel.readString()), parcel.readInt() != 0 ? z : false, Feedback.CREATOR.createFromParcel(parcel), LUDSRequirements.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthCheckResponseData[] newArray(int i) {
            return new StrengthCheckResponseData[i];
        }
    }
}
