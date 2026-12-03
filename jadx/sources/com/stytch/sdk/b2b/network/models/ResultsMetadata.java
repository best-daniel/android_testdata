package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class ResultsMetadata implements Parcelable {
    private final String nextCursor;
    private final int total;
    public static final Parcelable.Creator<ResultsMetadata> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ ResultsMetadata(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ResultsMetadata copy$default(ResultsMetadata resultsMetadata, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = resultsMetadata.total;
        }
        if ((i2 & 2) != 0) {
            str = resultsMetadata.nextCursor;
        }
        return resultsMetadata.copy(i, str);
    }

    public final int component1() {
        return this.total;
    }

    public final String component2() {
        return this.nextCursor;
    }

    public final ResultsMetadata copy(int i, @zm6(name = "next_cursor") String str) {
        return new ResultsMetadata(i, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultsMetadata)) {
            return false;
        }
        ResultsMetadata resultsMetadata = (ResultsMetadata) obj;
        return this.total == resultsMetadata.total && rg6.d(this.nextCursor, resultsMetadata.nextCursor);
    }

    public final String getNextCursor() {
        return this.nextCursor;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.total) * 31;
        String str = this.nextCursor;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ResultsMetadata(total=" + this.total + ", nextCursor=" + this.nextCursor + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.total);
        parcel.writeString(this.nextCursor);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<ResultsMetadata> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ResultsMetadata createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ResultsMetadata(parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ResultsMetadata[] newArray(int i) {
            return new ResultsMetadata[i];
        }
    }

    public ResultsMetadata(int i, @zm6(name = "next_cursor") String str) {
        this.total = i;
        this.nextCursor = str;
    }
}
