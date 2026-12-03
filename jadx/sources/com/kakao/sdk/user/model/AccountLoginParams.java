package com.kakao.sdk.user.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.kakao.sdk.auth.model.Prompt;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AccountLoginParams implements Parcelable {
    public static final Parcelable.Creator<AccountLoginParams> CREATOR = new Creator();
    private final String loginHint;
    private final List<Prompt> prompts;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<AccountLoginParams> {
        @Override // android.os.Parcelable.Creator
        public final AccountLoginParams createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            parcel.getClass();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(Prompt.valueOf(parcel.readString()));
                }
                arrayList = arrayList2;
            }
            return new AccountLoginParams(parcel.readString(), arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final AccountLoginParams[] newArray(int i) {
            return new AccountLoginParams[i];
        }
    }

    public AccountLoginParams(String str, ArrayList arrayList) {
        this.prompts = arrayList;
        this.loginHint = str;
    }

    public final String a() {
        return this.loginHint;
    }

    public final List b() {
        return this.prompts;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountLoginParams)) {
            return false;
        }
        AccountLoginParams accountLoginParams = (AccountLoginParams) obj;
        return rg6.d(this.prompts, accountLoginParams.prompts) && rg6.d(this.loginHint, accountLoginParams.loginHint);
    }

    public final int hashCode() {
        List<Prompt> list = this.prompts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.loginHint;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AccountLoginParams(prompts=" + this.prompts + ", loginHint=" + this.loginHint + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        List<Prompt> list = this.prompts;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<Prompt> it = list.iterator();
            while (it.hasNext()) {
                parcel.writeString(it.next().name());
            }
        }
        parcel.writeString(this.loginHint);
    }
}
