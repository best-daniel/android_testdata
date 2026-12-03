package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kzd;
import defpackage.nqe;
import defpackage.oq3;
import defpackage.rg6;
import defpackage.tmd;
import defpackage.tqe;
import defpackage.uqe;
import defpackage.zob;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzd> CREATOR = new kzd(22);
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final tqe e;
    public final zzd f;

    static {
        Process.myUid();
        Process.myPid();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, uqe] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public zzd(int i, String str, String str2, String str3, ArrayList arrayList, zzd zzdVar) {
        str.getClass();
        if (zzdVar != null && zzdVar.f != null) {
            oq3.n("Failed requirement.");
            throw null;
        }
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3 == null ? zzdVar != null ? zzdVar.d : null : str3;
        if (arrayList == 0) {
            arrayList = zzdVar != null ? zzdVar.e : 0;
            if (arrayList == 0) {
                nqe nqeVar = tqe.b;
                arrayList = uqe.e;
                arrayList.getClass();
            }
        }
        tqe tqeVarL = tqe.l(arrayList);
        tqeVarL.getClass();
        this.e = tqeVarL;
        this.f = zzdVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzd)) {
            return false;
        }
        zzd zzdVar = (zzd) obj;
        return this.a == zzdVar.a && rg6.d(this.b, zzdVar.b) && rg6.d(this.c, zzdVar.c) && rg6.d(this.d, zzdVar.d) && rg6.d(this.f, zzdVar.f) && this.e.equals(zzdVar.e);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, this.f);
    }

    public final String toString() {
        String str = this.b;
        int length = str.length() + 18;
        String str2 = this.c;
        StringBuilder sb = new StringBuilder(length + (str2 != null ? str2.length() : 0));
        sb.append(this.a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (zob.t(str2, str, false)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.d;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.l(parcel, 3, this.b, false);
        tmd.l(parcel, 4, this.c, false);
        tmd.l(parcel, 6, this.d, false);
        tmd.k(parcel, 7, this.f, i, false);
        tmd.p(parcel, 8, this.e, false);
        tmd.t(parcel, iS);
    }
}
