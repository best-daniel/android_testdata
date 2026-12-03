package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class TOTPRecovery implements Parcelable {
    private final List<String> recoveryCodes;
    private final String totpId;
    private final boolean verified;
    public static final Parcelable.Creator<TOTPRecovery> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTPRecovery(@zm6(name = "totp_id") String str, boolean z, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        list.getClass();
        this.totpId = str;
        this.verified = z;
        this.recoveryCodes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TOTPRecovery copy$default(TOTPRecovery tOTPRecovery, String str, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tOTPRecovery.totpId;
        }
        if ((i & 2) != 0) {
            z = tOTPRecovery.verified;
        }
        if ((i & 4) != 0) {
            list = tOTPRecovery.recoveryCodes;
        }
        return tOTPRecovery.copy(str, z, list);
    }

    public final String component1() {
        return this.totpId;
    }

    public final boolean component2() {
        return this.verified;
    }

    public final List<String> component3() {
        return this.recoveryCodes;
    }

    public final TOTPRecovery copy(@zm6(name = "totp_id") String str, boolean z, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        list.getClass();
        return new TOTPRecovery(str, z, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTPRecovery)) {
            return false;
        }
        TOTPRecovery tOTPRecovery = (TOTPRecovery) obj;
        return rg6.d(this.totpId, tOTPRecovery.totpId) && this.verified == tOTPRecovery.verified && rg6.d(this.recoveryCodes, tOTPRecovery.recoveryCodes);
    }

    public final List<String> getRecoveryCodes() {
        return this.recoveryCodes;
    }

    public final String getTotpId() {
        return this.totpId;
    }

    public final boolean getVerified() {
        return this.verified;
    }

    public int hashCode() {
        return this.recoveryCodes.hashCode() + ksb.i(this.totpId.hashCode() * 31, 31, this.verified);
    }

    public String toString() {
        String str = this.totpId;
        boolean z = this.verified;
        List<String> list = this.recoveryCodes;
        StringBuilder sb = new StringBuilder("TOTPRecovery(totpId=");
        sb.append(str);
        sb.append(", verified=");
        sb.append(z);
        sb.append(", recoveryCodes=");
        return ih1.k(sb, list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.totpId);
        parcel.writeInt(this.verified ? 1 : 0);
        parcel.writeStringList(this.recoveryCodes);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<TOTPRecovery> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPRecovery createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new TOTPRecovery(parcel.readString(), parcel.readInt() != 0, parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPRecovery[] newArray(int i) {
            return new TOTPRecovery[i];
        }
    }
}
