package com.stytch.sdk.consumer.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class TOTPRecoveryCodesResponseData implements Parcelable {
    private final List<TOTPRecovery> totps;
    private final String userId;
    public static final Parcelable.Creator<TOTPRecoveryCodesResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public TOTPRecoveryCodesResponseData(@zm6(name = "user_id") String str, List<TOTPRecovery> list) {
        str.getClass();
        list.getClass();
        this.userId = str;
        this.totps = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TOTPRecoveryCodesResponseData copy$default(TOTPRecoveryCodesResponseData tOTPRecoveryCodesResponseData, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tOTPRecoveryCodesResponseData.userId;
        }
        if ((i & 2) != 0) {
            list = tOTPRecoveryCodesResponseData.totps;
        }
        return tOTPRecoveryCodesResponseData.copy(str, list);
    }

    public final String component1() {
        return this.userId;
    }

    public final List<TOTPRecovery> component2() {
        return this.totps;
    }

    public final TOTPRecoveryCodesResponseData copy(@zm6(name = "user_id") String str, List<TOTPRecovery> list) {
        str.getClass();
        list.getClass();
        return new TOTPRecoveryCodesResponseData(str, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TOTPRecoveryCodesResponseData)) {
            return false;
        }
        TOTPRecoveryCodesResponseData tOTPRecoveryCodesResponseData = (TOTPRecoveryCodesResponseData) obj;
        return rg6.d(this.userId, tOTPRecoveryCodesResponseData.userId) && rg6.d(this.totps, tOTPRecoveryCodesResponseData.totps);
    }

    public final List<TOTPRecovery> getTotps() {
        return this.totps;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return this.totps.hashCode() + (this.userId.hashCode() * 31);
    }

    public String toString() {
        return "TOTPRecoveryCodesResponseData(userId=" + this.userId + ", totps=" + this.totps + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.userId);
        Iterator itQ = ch0.q(this.totps, parcel);
        while (itQ.hasNext()) {
            ((TOTPRecovery) itQ.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<TOTPRecoveryCodesResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPRecoveryCodesResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(TOTPRecovery.CREATOR, parcel, arrayList, iG, 1);
            }
            return new TOTPRecoveryCodesResponseData(string, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TOTPRecoveryCodesResponseData[] newArray(int i) {
            return new TOTPRecoveryCodesResponseData[i];
        }
    }
}
