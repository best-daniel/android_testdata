package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.ih1;
import defpackage.in6;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class B2BOAuthOptions implements Parcelable {
    private final List<B2BOAuthProviderConfig> providers;
    public static final Parcelable.Creator<B2BOAuthOptions> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ B2BOAuthOptions(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BOAuthOptions copy$default(B2BOAuthOptions b2BOAuthOptions, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = b2BOAuthOptions.providers;
        }
        return b2BOAuthOptions.copy(list);
    }

    public final List<B2BOAuthProviderConfig> component1() {
        return this.providers;
    }

    public final B2BOAuthOptions copy(List<B2BOAuthProviderConfig> list) {
        list.getClass();
        return new B2BOAuthOptions(list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof B2BOAuthOptions) && rg6.d(this.providers, ((B2BOAuthOptions) obj).providers);
    }

    public final List<B2BOAuthProviderConfig> getProviders() {
        return this.providers;
    }

    public int hashCode() {
        return this.providers.hashCode();
    }

    public String toString() {
        return ih1.i("B2BOAuthOptions(providers=", ")", this.providers);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.providers, parcel);
        while (itQ.hasNext()) {
            ((B2BOAuthProviderConfig) itQ.next()).writeToParcel(parcel, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BOAuthOptions> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BOAuthOptions createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(B2BOAuthProviderConfig.CREATOR, parcel, arrayList, iG, 1);
            }
            return new B2BOAuthOptions(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BOAuthOptions[] newArray(int i) {
            return new B2BOAuthOptions[i];
        }
    }

    public B2BOAuthOptions(List<B2BOAuthProviderConfig> list) {
        list.getClass();
        this.providers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public B2BOAuthOptions() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
