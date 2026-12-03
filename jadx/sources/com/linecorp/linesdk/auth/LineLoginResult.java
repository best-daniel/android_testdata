package com.linecorp.linesdk.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineCredential;
import com.linecorp.linesdk.LineIdToken;
import com.linecorp.linesdk.LineProfile;
import defpackage.aof;
import defpackage.v37;
import defpackage.x23;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class LineLoginResult implements Parcelable {
    public static final Parcelable.Creator<LineLoginResult> CREATOR = new aof(24);
    public final v37 a;
    public final String b;
    public final LineProfile c;
    public final LineIdToken d;
    public final Boolean e;
    public final LineCredential f;
    public final LineApiError g;

    public LineLoginResult(Parcel parcel) {
        String string = parcel.readString();
        this.a = (v37) (string != null ? Enum.valueOf(v37.class, string) : null);
        this.b = parcel.readString();
        this.c = (LineProfile) parcel.readParcelable(LineProfile.class.getClassLoader());
        this.d = (LineIdToken) parcel.readParcelable(LineIdToken.class.getClassLoader());
        this.e = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f = (LineCredential) parcel.readParcelable(LineCredential.class.getClassLoader());
        this.g = (LineApiError) parcel.readParcelable(LineApiError.class.getClassLoader());
    }

    public static LineLoginResult a(v37 v37Var, LineApiError lineApiError) {
        x23 x23Var = new x23();
        x23Var.a = v37Var;
        x23Var.g = lineApiError;
        return new LineLoginResult(x23Var);
    }

    public static LineLoginResult b(String str) {
        return a(v37.f, new LineApiError(str));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LineLoginResult)) {
            return false;
        }
        LineLoginResult lineLoginResult = (LineLoginResult) obj;
        if (this.a != lineLoginResult.a || !Objects.equals(this.b, lineLoginResult.b) || !Objects.equals(this.c, lineLoginResult.c) || !Objects.equals(this.d, lineLoginResult.d)) {
            return false;
        }
        Boolean bool = this.e;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        Boolean bool2 = lineLoginResult.e;
        if (bool2 == null) {
            bool2 = Boolean.FALSE;
        }
        return bool.equals(bool2) && Objects.equals(this.f, lineLoginResult.f) && this.g.equals(lineLoginResult.g);
    }

    public final int hashCode() {
        Boolean bool = this.e;
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        LineCredential lineCredential = this.f;
        LineApiError lineApiError = this.g;
        return Objects.hash(this.a, this.b, this.c, this.d, bool, lineCredential, lineApiError);
    }

    public final String toString() {
        return "LineLoginResult{responseCode=" + this.a + ", nonce='" + this.b + "', lineProfile=" + this.c + ", lineIdToken=" + this.d + ", friendshipStatusChanged=" + this.e + ", lineCredential=" + this.f + ", errorData=" + this.g + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        v37 v37Var = this.a;
        parcel.writeString(v37Var != null ? v37Var.name() : null);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeParcelable(this.d, i);
        parcel.writeValue(this.e);
        parcel.writeParcelable(this.f, i);
        parcel.writeParcelable(this.g, i);
    }

    public LineLoginResult(x23 x23Var) {
        this.a = (v37) x23Var.a;
        this.b = (String) x23Var.b;
        this.c = (LineProfile) x23Var.c;
        this.d = (LineIdToken) x23Var.d;
        this.e = (Boolean) x23Var.e;
        this.f = (LineCredential) x23Var.f;
        this.g = (LineApiError) x23Var.g;
    }
}
