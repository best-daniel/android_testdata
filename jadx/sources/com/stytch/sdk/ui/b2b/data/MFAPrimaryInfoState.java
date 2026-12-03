package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import defpackage.ch0;
import defpackage.ksb;
import defpackage.qq6;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MFAPrimaryInfoState implements Parcelable {
    private final List<MfaMethod> enrolledMfaMethods;
    private final String memberId;
    private final String memberPhoneNumber;
    private final String organizationId;
    private final List<MfaMethod> organizationMfaOptionsSupported;
    private final boolean smsImplicitlySent;
    public static final Parcelable.Creator<MFAPrimaryInfoState> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public MFAPrimaryInfoState(List<? extends MfaMethod> list, String str, String str2, String str3, List<? extends MfaMethod> list2, boolean z) {
        list.getClass();
        str.getClass();
        str3.getClass();
        list2.getClass();
        this.enrolledMfaMethods = list;
        this.memberId = str;
        this.memberPhoneNumber = str2;
        this.organizationId = str3;
        this.organizationMfaOptionsSupported = list2;
        this.smsImplicitlySent = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MFAPrimaryInfoState copy$default(MFAPrimaryInfoState mFAPrimaryInfoState, List list, String str, String str2, String str3, List list2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mFAPrimaryInfoState.enrolledMfaMethods;
        }
        if ((i & 2) != 0) {
            str = mFAPrimaryInfoState.memberId;
        }
        if ((i & 4) != 0) {
            str2 = mFAPrimaryInfoState.memberPhoneNumber;
        }
        if ((i & 8) != 0) {
            str3 = mFAPrimaryInfoState.organizationId;
        }
        if ((i & 16) != 0) {
            list2 = mFAPrimaryInfoState.organizationMfaOptionsSupported;
        }
        if ((i & 32) != 0) {
            z = mFAPrimaryInfoState.smsImplicitlySent;
        }
        List list3 = list2;
        boolean z2 = z;
        return mFAPrimaryInfoState.copy(list, str, str2, str3, list3, z2);
    }

    public final List<MfaMethod> component1() {
        return this.enrolledMfaMethods;
    }

    public final String component2() {
        return this.memberId;
    }

    public final String component3() {
        return this.memberPhoneNumber;
    }

    public final String component4() {
        return this.organizationId;
    }

    public final List<MfaMethod> component5() {
        return this.organizationMfaOptionsSupported;
    }

    public final boolean component6() {
        return this.smsImplicitlySent;
    }

    public final MFAPrimaryInfoState copy(List<? extends MfaMethod> list, String str, String str2, String str3, List<? extends MfaMethod> list2, boolean z) {
        list.getClass();
        str.getClass();
        str3.getClass();
        list2.getClass();
        return new MFAPrimaryInfoState(list, str, str2, str3, list2, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MFAPrimaryInfoState)) {
            return false;
        }
        MFAPrimaryInfoState mFAPrimaryInfoState = (MFAPrimaryInfoState) obj;
        return rg6.d(this.enrolledMfaMethods, mFAPrimaryInfoState.enrolledMfaMethods) && rg6.d(this.memberId, mFAPrimaryInfoState.memberId) && rg6.d(this.memberPhoneNumber, mFAPrimaryInfoState.memberPhoneNumber) && rg6.d(this.organizationId, mFAPrimaryInfoState.organizationId) && rg6.d(this.organizationMfaOptionsSupported, mFAPrimaryInfoState.organizationMfaOptionsSupported) && this.smsImplicitlySent == mFAPrimaryInfoState.smsImplicitlySent;
    }

    public final List<MfaMethod> getEnrolledMfaMethods() {
        return this.enrolledMfaMethods;
    }

    public final String getMemberId() {
        return this.memberId;
    }

    public final String getMemberPhoneNumber() {
        return this.memberPhoneNumber;
    }

    public final String getOrganizationId() {
        return this.organizationId;
    }

    public final List<MfaMethod> getOrganizationMfaOptionsSupported() {
        return this.organizationMfaOptionsSupported;
    }

    public final boolean getSmsImplicitlySent() {
        return this.smsImplicitlySent;
    }

    public int hashCode() {
        int iH = ksb.h(this.enrolledMfaMethods.hashCode() * 31, 31, this.memberId);
        String str = this.memberPhoneNumber;
        return Boolean.hashCode(this.smsImplicitlySent) + ch0.b(ksb.h((iH + (str == null ? 0 : str.hashCode())) * 31, 31, this.organizationId), 31, this.organizationMfaOptionsSupported);
    }

    public String toString() {
        List<MfaMethod> list = this.enrolledMfaMethods;
        String str = this.memberId;
        String str2 = this.memberPhoneNumber;
        String str3 = this.organizationId;
        List<MfaMethod> list2 = this.organizationMfaOptionsSupported;
        boolean z = this.smsImplicitlySent;
        StringBuilder sb = new StringBuilder("MFAPrimaryInfoState(enrolledMfaMethods=");
        sb.append(list);
        sb.append(", memberId=");
        sb.append(str);
        sb.append(", memberPhoneNumber=");
        qq6.o(sb, str2, ", organizationId=", str3, ", organizationMfaOptionsSupported=");
        sb.append(list2);
        sb.append(", smsImplicitlySent=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Iterator itQ = ch0.q(this.enrolledMfaMethods, parcel);
        while (itQ.hasNext()) {
            parcel.writeString(((MfaMethod) itQ.next()).name());
        }
        parcel.writeString(this.memberId);
        parcel.writeString(this.memberPhoneNumber);
        parcel.writeString(this.organizationId);
        Iterator itQ2 = ch0.q(this.organizationMfaOptionsSupported, parcel);
        while (itQ2.hasNext()) {
            parcel.writeString(((MfaMethod) itQ2.next()).name());
        }
        parcel.writeInt(this.smsImplicitlySent ? 1 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<MFAPrimaryInfoState> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFAPrimaryInfoState createFromParcel(Parcel parcel) {
            parcel.getClass();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(MfaMethod.valueOf(parcel.readString()));
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(MfaMethod.valueOf(parcel.readString()));
            }
            return new MFAPrimaryInfoState(arrayList, string, string2, string3, arrayList2, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MFAPrimaryInfoState[] newArray(int i) {
            return new MFAPrimaryInfoState[i];
        }
    }

    public /* synthetic */ MFAPrimaryInfoState(List list, String str, String str2, String str3, List list2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, (i & 4) != 0 ? null : str2, str3, list2, z);
    }
}
