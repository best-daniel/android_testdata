package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.cn4;
import defpackage.in6;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
@in6(generateAdapter = true)
public final class B2BOAuthProviderConfig implements Parcelable {
    private final List<String> customScopes;
    private final Map<String, String> providerParams;
    private final B2BOAuthProviders type;
    public static final Parcelable.Creator<B2BOAuthProviderConfig> CREATOR = new Creator();
    public static final int $stable = 8;

    public B2BOAuthProviderConfig(B2BOAuthProviders b2BOAuthProviders, List<String> list, Map<String, String> map) {
        b2BOAuthProviders.getClass();
        list.getClass();
        map.getClass();
        this.type = b2BOAuthProviders;
        this.customScopes = list;
        this.providerParams = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ B2BOAuthProviderConfig copy$default(B2BOAuthProviderConfig b2BOAuthProviderConfig, B2BOAuthProviders b2BOAuthProviders, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            b2BOAuthProviders = b2BOAuthProviderConfig.type;
        }
        if ((i & 2) != 0) {
            list = b2BOAuthProviderConfig.customScopes;
        }
        if ((i & 4) != 0) {
            map = b2BOAuthProviderConfig.providerParams;
        }
        return b2BOAuthProviderConfig.copy(b2BOAuthProviders, list, map);
    }

    public final B2BOAuthProviders component1() {
        return this.type;
    }

    public final List<String> component2() {
        return this.customScopes;
    }

    public final Map<String, String> component3() {
        return this.providerParams;
    }

    public final B2BOAuthProviderConfig copy(B2BOAuthProviders b2BOAuthProviders, List<String> list, Map<String, String> map) {
        b2BOAuthProviders.getClass();
        list.getClass();
        map.getClass();
        return new B2BOAuthProviderConfig(b2BOAuthProviders, list, map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B2BOAuthProviderConfig)) {
            return false;
        }
        B2BOAuthProviderConfig b2BOAuthProviderConfig = (B2BOAuthProviderConfig) obj;
        return this.type == b2BOAuthProviderConfig.type && rg6.d(this.customScopes, b2BOAuthProviderConfig.customScopes) && rg6.d(this.providerParams, b2BOAuthProviderConfig.providerParams);
    }

    public final List<String> getCustomScopes() {
        return this.customScopes;
    }

    public final Map<String, String> getProviderParams() {
        return this.providerParams;
    }

    public final B2BOAuthProviders getType() {
        return this.type;
    }

    public int hashCode() {
        return this.providerParams.hashCode() + ch0.b(this.type.hashCode() * 31, 31, this.customScopes);
    }

    public String toString() {
        return "B2BOAuthProviderConfig(type=" + this.type + ", customScopes=" + this.customScopes + ", providerParams=" + this.providerParams + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.type.name());
        parcel.writeStringList(this.customScopes);
        Map<String, String> map = this.providerParams;
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<B2BOAuthProviderConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BOAuthProviderConfig createFromParcel(Parcel parcel) {
            parcel.getClass();
            B2BOAuthProviders b2BOAuthProvidersValueOf = B2BOAuthProviders.valueOf(parcel.readString());
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new B2BOAuthProviderConfig(b2BOAuthProvidersValueOf, arrayListCreateStringArrayList, linkedHashMap);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final B2BOAuthProviderConfig[] newArray(int i) {
            return new B2BOAuthProviderConfig[i];
        }
    }

    public /* synthetic */ B2BOAuthProviderConfig(B2BOAuthProviders b2BOAuthProviders, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(b2BOAuthProviders, (i & 2) != 0 ? bn4.a : list, (i & 4) != 0 ? cn4.a : map);
    }
}
