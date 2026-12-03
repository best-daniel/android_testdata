package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.eqd;
import defpackage.gof;
import defpackage.kzd;
import defpackage.lmf;
import defpackage.tmd;
import defpackage.yaa;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class ErrorResponseData extends ResponseData {
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = new kzd(21);
    public final ErrorCode a;
    public final String b;

    public ErrorResponseData(int i, String str) {
        for (ErrorCode errorCode : ErrorCode.values()) {
            if (i == errorCode.a) {
                this.a = errorCode;
                this.b = str;
            }
        }
        errorCode = ErrorCode.OTHER_ERROR;
        this.a = errorCode;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ErrorResponseData)) {
            return false;
        }
        ErrorResponseData errorResponseData = (ErrorResponseData) obj;
        return lmf.a(this.a, errorResponseData.a) && lmf.a(this.b, errorResponseData.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        yaa yaaVarF = gof.f(this);
        String strValueOf = String.valueOf(this.a.a);
        eqd eqdVar = new eqd(27);
        ((yaa) yaaVarF.d).d = eqdVar;
        yaaVarF.d = eqdVar;
        eqdVar.c = strValueOf;
        eqdVar.b = "errorCode";
        String str = this.b;
        if (str != null) {
            yaaVarF.K(str, "errorMessage");
        }
        return yaaVarF.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        int i2 = this.a.a;
        tmd.r(parcel, 2, 4);
        parcel.writeInt(i2);
        tmd.l(parcel, 3, this.b, false);
        tmd.t(parcel, iS);
    }
}
