package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.network.models.Feedback;
import com.stytch.sdk.common.network.models.StrengthPolicy;
import defpackage.in6;
import defpackage.ksb;
import defpackage.px3;
import defpackage.rg6;
import defpackage.zm6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class StrengthCheckResponse implements Parcelable {
    private final boolean breachedPassword;
    private final Feedback feedback;
    private final String requestId;
    private final int score;
    private final int statusCode;
    private final StrengthPolicy strengthPolicy;
    private final boolean validPassword;
    public static final Parcelable.Creator<StrengthCheckResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    public StrengthCheckResponse(@zm6(name = "breached_password") boolean z, Feedback feedback, @zm6(name = "request_id") String str, int i, @zm6(name = "status_code") int i2, @zm6(name = "valid_password") boolean z2, @zm6(name = "strength_policy") StrengthPolicy strengthPolicy) {
        feedback.getClass();
        str.getClass();
        strengthPolicy.getClass();
        this.breachedPassword = z;
        this.feedback = feedback;
        this.requestId = str;
        this.score = i;
        this.statusCode = i2;
        this.validPassword = z2;
        this.strengthPolicy = strengthPolicy;
    }

    public static /* synthetic */ StrengthCheckResponse copy$default(StrengthCheckResponse strengthCheckResponse, boolean z, Feedback feedback, String str, int i, int i2, boolean z2, StrengthPolicy strengthPolicy, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = strengthCheckResponse.breachedPassword;
        }
        if ((i3 & 2) != 0) {
            feedback = strengthCheckResponse.feedback;
        }
        if ((i3 & 4) != 0) {
            str = strengthCheckResponse.requestId;
        }
        if ((i3 & 8) != 0) {
            i = strengthCheckResponse.score;
        }
        if ((i3 & 16) != 0) {
            i2 = strengthCheckResponse.statusCode;
        }
        if ((i3 & 32) != 0) {
            z2 = strengthCheckResponse.validPassword;
        }
        if ((i3 & 64) != 0) {
            strengthPolicy = strengthCheckResponse.strengthPolicy;
        }
        boolean z3 = z2;
        StrengthPolicy strengthPolicy2 = strengthPolicy;
        int i4 = i2;
        String str2 = str;
        return strengthCheckResponse.copy(z, feedback, str2, i, i4, z3, strengthPolicy2);
    }

    public final boolean component1() {
        return this.breachedPassword;
    }

    public final Feedback component2() {
        return this.feedback;
    }

    public final String component3() {
        return this.requestId;
    }

    public final int component4() {
        return this.score;
    }

    public final int component5() {
        return this.statusCode;
    }

    public final boolean component6() {
        return this.validPassword;
    }

    public final StrengthPolicy component7() {
        return this.strengthPolicy;
    }

    public final StrengthCheckResponse copy(@zm6(name = "breached_password") boolean z, Feedback feedback, @zm6(name = "request_id") String str, int i, @zm6(name = "status_code") int i2, @zm6(name = "valid_password") boolean z2, @zm6(name = "strength_policy") StrengthPolicy strengthPolicy) {
        feedback.getClass();
        str.getClass();
        strengthPolicy.getClass();
        return new StrengthCheckResponse(z, feedback, str, i, i2, z2, strengthPolicy);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StrengthCheckResponse)) {
            return false;
        }
        StrengthCheckResponse strengthCheckResponse = (StrengthCheckResponse) obj;
        return this.breachedPassword == strengthCheckResponse.breachedPassword && rg6.d(this.feedback, strengthCheckResponse.feedback) && rg6.d(this.requestId, strengthCheckResponse.requestId) && this.score == strengthCheckResponse.score && this.statusCode == strengthCheckResponse.statusCode && this.validPassword == strengthCheckResponse.validPassword && this.strengthPolicy == strengthCheckResponse.strengthPolicy;
    }

    public final boolean getBreachedPassword() {
        return this.breachedPassword;
    }

    public final Feedback getFeedback() {
        return this.feedback;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getScore() {
        return this.score;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final StrengthPolicy getStrengthPolicy() {
        return this.strengthPolicy;
    }

    public final boolean getValidPassword() {
        return this.validPassword;
    }

    public int hashCode() {
        return this.strengthPolicy.hashCode() + ksb.i(px3.c(this.statusCode, px3.c(this.score, ksb.h((this.feedback.hashCode() + (Boolean.hashCode(this.breachedPassword) * 31)) * 31, 31, this.requestId), 31), 31), 31, this.validPassword);
    }

    public String toString() {
        return "StrengthCheckResponse(breachedPassword=" + this.breachedPassword + ", feedback=" + this.feedback + ", requestId=" + this.requestId + ", score=" + this.score + ", statusCode=" + this.statusCode + ", validPassword=" + this.validPassword + ", strengthPolicy=" + this.strengthPolicy + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.breachedPassword ? 1 : 0);
        this.feedback.writeToParcel(parcel, i);
        parcel.writeString(this.requestId);
        parcel.writeInt(this.score);
        parcel.writeInt(this.statusCode);
        parcel.writeInt(this.validPassword ? 1 : 0);
        parcel.writeString(this.strengthPolicy.name());
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StrengthCheckResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthCheckResponse createFromParcel(Parcel parcel) {
            parcel.getClass();
            boolean z = false;
            if (parcel.readInt() != 0) {
                z = true;
            }
            Feedback feedbackCreateFromParcel = Feedback.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            int i = parcel.readInt();
            boolean z2 = true;
            int i2 = parcel.readInt();
            if (parcel.readInt() == 0) {
                z2 = false;
            }
            return new StrengthCheckResponse(z, feedbackCreateFromParcel, string, i, i2, z2, StrengthPolicy.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StrengthCheckResponse[] newArray(int i) {
            return new StrengthCheckResponse[i];
        }
    }
}
