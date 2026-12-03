package com.stytch.sdk.ui.b2b.data;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.bn4;
import defpackage.ih1;
import defpackage.rg6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorDetails implements Parcelable {
    private final List<String> arguments;
    private final Integer errorMessageId;
    private final String errorText;
    public static final Parcelable.Creator<ErrorDetails> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ ErrorDetails(String str, Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ErrorDetails copy$default(ErrorDetails errorDetails, String str, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = errorDetails.errorText;
        }
        if ((i & 2) != 0) {
            num = errorDetails.errorMessageId;
        }
        if ((i & 4) != 0) {
            list = errorDetails.arguments;
        }
        return errorDetails.copy(str, num, list);
    }

    public final String component1() {
        return this.errorText;
    }

    public final Integer component2() {
        return this.errorMessageId;
    }

    public final List<String> component3() {
        return this.arguments;
    }

    public final ErrorDetails copy(String str, Integer num, List<String> list) {
        list.getClass();
        return new ErrorDetails(str, num, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorDetails)) {
            return false;
        }
        ErrorDetails errorDetails = (ErrorDetails) obj;
        return rg6.d(this.errorText, errorDetails.errorText) && rg6.d(this.errorMessageId, errorDetails.errorMessageId) && rg6.d(this.arguments, errorDetails.arguments);
    }

    public final List<String> getArguments() {
        return this.arguments;
    }

    public final Integer getErrorMessageId() {
        return this.errorMessageId;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public int hashCode() {
        String str = this.errorText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.errorMessageId;
        return this.arguments.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.errorText;
        Integer num = this.errorMessageId;
        List<String> list = this.arguments;
        StringBuilder sb = new StringBuilder("ErrorDetails(errorText=");
        sb.append(str);
        sb.append(", errorMessageId=");
        sb.append(num);
        sb.append(", arguments=");
        return ih1.k(sb, list, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        parcel.getClass();
        parcel.writeString(this.errorText);
        Integer num = this.errorMessageId;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeStringList(this.arguments);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<ErrorDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ErrorDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ErrorDetails(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ErrorDetails[] newArray(int i) {
            return new ErrorDetails[i];
        }
    }

    public ErrorDetails(String str, Integer num, List<String> list) {
        list.getClass();
        this.errorText = str;
        this.errorMessageId = num;
        this.arguments = list;
    }

    public ErrorDetails() {
        this(null, null, null, 7, null);
    }
}
