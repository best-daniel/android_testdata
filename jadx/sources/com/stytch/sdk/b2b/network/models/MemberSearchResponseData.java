package com.stytch.sdk.b2b.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.ch0;
import defpackage.dwd;
import defpackage.in6;
import defpackage.ksb;
import defpackage.rg6;
import defpackage.zm6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@in6(generateAdapter = true)
public final class MemberSearchResponseData implements Parcelable {
    private final List<MemberData> members;
    private final Map<String, OrganizationData> organizations;
    private final ResultsMetadata resultsMetadata;
    public static final Parcelable.Creator<MemberSearchResponseData> CREATOR = new Creator();
    public static final int $stable = 8;

    public MemberSearchResponseData(List<MemberData> list, Map<String, OrganizationData> map, @zm6(name = "results_metadata") ResultsMetadata resultsMetadata) {
        list.getClass();
        map.getClass();
        resultsMetadata.getClass();
        this.members = list;
        this.organizations = map;
        this.resultsMetadata = resultsMetadata;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MemberSearchResponseData copy$default(MemberSearchResponseData memberSearchResponseData, List list, Map map, ResultsMetadata resultsMetadata, int i, Object obj) {
        if ((i & 1) != 0) {
            list = memberSearchResponseData.members;
        }
        if ((i & 2) != 0) {
            map = memberSearchResponseData.organizations;
        }
        if ((i & 4) != 0) {
            resultsMetadata = memberSearchResponseData.resultsMetadata;
        }
        return memberSearchResponseData.copy(list, map, resultsMetadata);
    }

    public final List<MemberData> component1() {
        return this.members;
    }

    public final Map<String, OrganizationData> component2() {
        return this.organizations;
    }

    public final ResultsMetadata component3() {
        return this.resultsMetadata;
    }

    public final MemberSearchResponseData copy(List<MemberData> list, Map<String, OrganizationData> map, @zm6(name = "results_metadata") ResultsMetadata resultsMetadata) {
        list.getClass();
        map.getClass();
        resultsMetadata.getClass();
        return new MemberSearchResponseData(list, map, resultsMetadata);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberSearchResponseData)) {
            return false;
        }
        MemberSearchResponseData memberSearchResponseData = (MemberSearchResponseData) obj;
        return rg6.d(this.members, memberSearchResponseData.members) && rg6.d(this.organizations, memberSearchResponseData.organizations) && rg6.d(this.resultsMetadata, memberSearchResponseData.resultsMetadata);
    }

    public final List<MemberData> getMembers() {
        return this.members;
    }

    public final Map<String, OrganizationData> getOrganizations() {
        return this.organizations;
    }

    public final ResultsMetadata getResultsMetadata() {
        return this.resultsMetadata;
    }

    public int hashCode() {
        return this.resultsMetadata.hashCode() + ksb.j(this.organizations, this.members.hashCode() * 31, 31);
    }

    public String toString() {
        return "MemberSearchResponseData(members=" + this.members + ", organizations=" + this.organizations + ", resultsMetadata=" + this.resultsMetadata + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.members, parcel);
        while (itQ.hasNext()) {
            ((MemberData) itQ.next()).writeToParcel(parcel, i);
        }
        Map<String, OrganizationData> map = this.organizations;
        parcel.writeInt(map.size());
        for (Map.Entry<String, OrganizationData> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            entry.getValue().writeToParcel(parcel, i);
        }
        this.resultsMetadata.writeToParcel(parcel, i);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MemberSearchResponseData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberSearchResponseData createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            int iG = 0;
            while (iG != i) {
                iG = dwd.g(MemberData.CREATOR, parcel, arrayList, iG, 1);
            }
            int i2 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                linkedHashMap.put(parcel.readString(), OrganizationData.CREATOR.createFromParcel(parcel));
            }
            return new MemberSearchResponseData(arrayList, linkedHashMap, ResultsMetadata.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MemberSearchResponseData[] newArray(int i) {
            return new MemberSearchResponseData[i];
        }
    }
}
