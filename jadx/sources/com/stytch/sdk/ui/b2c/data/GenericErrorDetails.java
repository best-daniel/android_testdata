package com.stytch.sdk.ui.b2c.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.shared.components.FormFieldStatusKt;
import defpackage.bc3;
import defpackage.bn4;
import defpackage.g18;
import defpackage.ih1;
import defpackage.iic;
import defpackage.j5f;
import defpackage.qc5;
import defpackage.rg6;
import defpackage.sm9;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class GenericErrorDetails implements Parcelable {
    private final List<String> arguments;
    private final Integer errorMessageId;
    private final String errorText;
    public static final Parcelable.Creator<GenericErrorDetails> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ GenericErrorDetails(String str, Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenericErrorDetails copy$default(GenericErrorDetails genericErrorDetails, String str, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genericErrorDetails.errorText;
        }
        if ((i & 2) != 0) {
            num = genericErrorDetails.errorMessageId;
        }
        if ((i & 4) != 0) {
            list = genericErrorDetails.arguments;
        }
        return genericErrorDetails.copy(str, num, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic display$lambda$2(GenericErrorDetails genericErrorDetails, int i, Composer composer, int i2) {
        genericErrorDetails.display(composer, bc3.h(i | 1));
        return iic.a;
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

    public final GenericErrorDetails copy(String str, Integer num, List<String> list) {
        list.getClass();
        return new GenericErrorDetails(str, num, list);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void display(Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1756701923);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && qc5Var.G()) {
            qc5Var.Y();
        } else {
            String text = getText(qc5Var, i2 & 14);
            if (text != null) {
                FormFieldStatusKt.m112FormFieldStatusUvT535Q(null, true, text, 0, null, qc5Var, 48, 25);
            }
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new g18(this, i, 9);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericErrorDetails)) {
            return false;
        }
        GenericErrorDetails genericErrorDetails = (GenericErrorDetails) obj;
        return rg6.d(this.errorText, genericErrorDetails.errorText) && rg6.d(this.errorMessageId, genericErrorDetails.errorMessageId) && rg6.d(this.arguments, genericErrorDetails.arguments);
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

    public final String getText(Composer composer, int i) {
        String strH;
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-1307411793);
        Integer num = this.errorMessageId;
        if (num == null) {
            strH = null;
        } else {
            int iIntValue = num.intValue();
            String[] strArr = (String[]) this.arguments.toArray(new String[0]);
            strH = j5f.h(iIntValue, Arrays.copyOf(strArr, strArr.length), qc5Var);
        }
        if (strH == null) {
            strH = this.errorText;
        }
        qc5Var.q(false);
        return strH;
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
        StringBuilder sb = new StringBuilder("GenericErrorDetails(errorText=");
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
    public static final class Creator implements Parcelable.Creator<GenericErrorDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GenericErrorDetails createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GenericErrorDetails(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GenericErrorDetails[] newArray(int i) {
            return new GenericErrorDetails[i];
        }
    }

    public GenericErrorDetails(String str, Integer num, List<String> list) {
        list.getClass();
        this.errorText = str;
        this.errorMessageId = num;
        this.arguments = list;
    }

    public GenericErrorDetails() {
        this(null, null, null, 7, null);
    }
}
