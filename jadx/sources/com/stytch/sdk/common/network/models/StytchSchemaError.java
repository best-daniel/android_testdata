package com.stytch.sdk.common.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.in6;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class StytchSchemaError implements Parcelable {
    private final Object body;
    private final Object params;
    private final Object query;
    public static final Parcelable.Creator<StytchSchemaError> CREATOR = new Creator();
    public static final int $stable = 8;

    public StytchSchemaError(Object obj, Object obj2, Object obj3) {
        this.body = obj;
        this.params = obj2;
        this.query = obj3;
    }

    public static /* synthetic */ StytchSchemaError copy$default(StytchSchemaError stytchSchemaError, Object obj, Object obj2, Object obj3, int i, Object obj4) {
        if ((i & 1) != 0) {
            obj = stytchSchemaError.body;
        }
        if ((i & 2) != 0) {
            obj2 = stytchSchemaError.params;
        }
        if ((i & 4) != 0) {
            obj3 = stytchSchemaError.query;
        }
        return stytchSchemaError.copy(obj, obj2, obj3);
    }

    public final Object component1() {
        return this.body;
    }

    public final Object component2() {
        return this.params;
    }

    public final Object component3() {
        return this.query;
    }

    public final StytchSchemaError copy(Object obj, Object obj2, Object obj3) {
        return new StytchSchemaError(obj, obj2, obj3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchSchemaError)) {
            return false;
        }
        StytchSchemaError stytchSchemaError = (StytchSchemaError) obj;
        return rg6.d(this.body, stytchSchemaError.body) && rg6.d(this.params, stytchSchemaError.params) && rg6.d(this.query, stytchSchemaError.query);
    }

    public final Object getBody() {
        return this.body;
    }

    public final Object getParams() {
        return this.params;
    }

    public final Object getQuery() {
        return this.query;
    }

    public int hashCode() {
        Object obj = this.body;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.params;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.query;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        return "StytchSchemaError(body=" + this.body + ", params=" + this.params + ", query=" + this.query + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeValue(this.body);
        parcel.writeValue(this.params);
        parcel.writeValue(this.query);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchSchemaError> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchSchemaError createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StytchSchemaError(parcel.readValue(StytchSchemaError.class.getClassLoader()), parcel.readValue(StytchSchemaError.class.getClassLoader()), parcel.readValue(StytchSchemaError.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchSchemaError[] newArray(int i) {
            return new StytchSchemaError[i];
        }
    }
}
