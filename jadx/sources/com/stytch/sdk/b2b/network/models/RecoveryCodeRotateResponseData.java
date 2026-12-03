package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.hh3;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class RecoveryCodeRotateResponseData implements Parcelable {
    private final List<String> recoveryCodes;
    private final String requestId;
    private final int statusCode;
    public static final Parcelable.Creator<RecoveryCodeRotateResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public RecoveryCodeRotateResponseData(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        list.getClass();
        this.statusCode = i;
        this.requestId = str;
        this.recoveryCodes = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecoveryCodeRotateResponseData copy$default(RecoveryCodeRotateResponseData recoveryCodeRotateResponseData, int i, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = recoveryCodeRotateResponseData.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = recoveryCodeRotateResponseData.requestId;
        }
        if ((i2 & 4) != 0) {
            list = recoveryCodeRotateResponseData.recoveryCodes;
        }
        return recoveryCodeRotateResponseData.copy(i, str, list);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.requestId;
    }

    public final List<String> component3() {
        return this.recoveryCodes;
    }

    public final RecoveryCodeRotateResponseData copy(@zm6(name = "status_code") int i, @zm6(name = "request_id") String str, @zm6(name = "recovery_codes") List<String> list) {
        str.getClass();
        list.getClass();
        return new RecoveryCodeRotateResponseData(i, str, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecoveryCodeRotateResponseData)) {
            return false;
        }
        RecoveryCodeRotateResponseData recoveryCodeRotateResponseData = (RecoveryCodeRotateResponseData) obj;
        return this.statusCode == recoveryCodeRotateResponseData.statusCode && rg6.d(this.requestId, recoveryCodeRotateResponseData.requestId) && rg6.d(this.recoveryCodes, recoveryCodeRotateResponseData.recoveryCodes);
    }

    public final List<String> getRecoveryCodes() {
        return this.recoveryCodes;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.recoveryCodes.hashCode() + ksb.h(Integer.hashCode(this.statusCode) * 31, 31, this.requestId);
    }

    public String toString() {
        int i = this.statusCode;
        String str = this.requestId;
        return ih1.k(hh3.q(i, "RecoveryCodeRotateResponseData(statusCode=", ", requestId=", str, ", recoveryCodes="), this.recoveryCodes, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.statusCode);
        parcel.writeString(this.requestId);
        parcel.writeStringList(this.recoveryCodes);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<RecoveryCodeRotateResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RecoveryCodeRotateResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new RecoveryCodeRotateResponseData(parcel.readInt(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RecoveryCodeRotateResponseData[] newArray(int i) {
            return new RecoveryCodeRotateResponseData[i];
        }
    }
}
