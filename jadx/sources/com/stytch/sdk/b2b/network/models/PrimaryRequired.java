package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ih1;
import defpackage.in6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class PrimaryRequired implements Parcelable {
    private final List<AllowedAuthMethods> allowedAuthMethods;
    public static final Parcelable.Creator<PrimaryRequired> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public PrimaryRequired(@zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list) {
        this.allowedAuthMethods = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PrimaryRequired copy$default(PrimaryRequired primaryRequired, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = primaryRequired.allowedAuthMethods;
        }
        return primaryRequired.copy(list);
    }

    public final List<AllowedAuthMethods> component1() {
        return this.allowedAuthMethods;
    }

    public final PrimaryRequired copy(@zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list) {
        return new PrimaryRequired(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PrimaryRequired) && rg6.d(this.allowedAuthMethods, ((PrimaryRequired) obj).allowedAuthMethods);
    }

    public final List<AllowedAuthMethods> getAllowedAuthMethods() {
        return this.allowedAuthMethods;
    }

    public int hashCode() {
        List<AllowedAuthMethods> list = this.allowedAuthMethods;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        return ih1.i("PrimaryRequired(allowedAuthMethods=", ")", this.allowedAuthMethods);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        List<AllowedAuthMethods> list = this.allowedAuthMethods;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        Iterator<AllowedAuthMethods> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeString(it.next().name());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<PrimaryRequired> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrimaryRequired createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(AllowedAuthMethods.valueOf(parcel.readString()));
                }
                arrayList = arrayList2;
            }
            return new PrimaryRequired(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PrimaryRequired[] newArray(int i) {
            return new PrimaryRequired[i];
        }
    }
}
