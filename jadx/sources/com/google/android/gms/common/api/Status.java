package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.hc7;
import defpackage.jv9;
import defpackage.kzd;
import defpackage.lmf;
import defpackage.px3;
import defpackage.tmd;
import defpackage.u66;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements jv9, ReflectedParcelable {
    public final int a;
    public final String b;
    public final PendingIntent c;
    public final ConnectionResult d;
    public static final Status e = new Status(0, null, null, null);
    public static final Status f = new Status(14, null, null, null);
    public static final Status g = new Status(8, null, null, null);
    public static final Status X = new Status(15, null, null, null);
    public static final Status Y = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new kzd(25);

    public Status(int i, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.a = i;
        this.b = str;
        this.c = pendingIntent;
        this.d = connectionResult;
    }

    public final boolean a() {
        return this.a <= 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && lmf.a(this.b, status.b) && lmf.a(this.c, status.c) && lmf.a(this.d, status.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.d});
    }

    public final String toString() {
        u66 u66Var = new u66(this);
        String strG = this.b;
        if (strG == null) {
            int i = this.a;
            switch (i) {
                case -1:
                    strG = "SUCCESS_CACHE";
                    break;
                case 0:
                    strG = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    strG = px3.g(i, "unknown status code: ", new StringBuilder(String.valueOf(i).length() + 21));
                    break;
                case 2:
                    strG = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    strG = "SERVICE_DISABLED";
                    break;
                case 4:
                    strG = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    strG = "INVALID_ACCOUNT";
                    break;
                case 6:
                    strG = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    strG = "NETWORK_ERROR";
                    break;
                case 8:
                    strG = "INTERNAL_ERROR";
                    break;
                case 10:
                    strG = "DEVELOPER_ERROR";
                    break;
                case 13:
                    strG = "ERROR";
                    break;
                case 14:
                    strG = "INTERRUPTED";
                    break;
                case 15:
                    strG = "TIMEOUT";
                    break;
                case 16:
                    strG = "CANCELED";
                    break;
                case 17:
                    strG = "API_NOT_CONNECTED";
                    break;
                case 18:
                    strG = "DEAD_CLIENT";
                    break;
                case 19:
                    strG = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    strG = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    strG = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    strG = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        u66Var.a(strG, "statusCode");
        u66Var.a(this.c, "resolution");
        return u66Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.l(parcel, 2, this.b, false);
        tmd.k(parcel, 3, this.c, i, false);
        tmd.k(parcel, 4, this.d, i, false);
        tmd.t(parcel, iS);
    }

    @Override // defpackage.jv9
    public final Status getStatus() {
        return this;
    }
}
