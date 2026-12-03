package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import com.google.android.gms.internal.auth.zzbz;
import defpackage.oe9;
import defpackage.oq3;
import defpackage.q40;
import defpackage.snf;
import defpackage.tmd;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new snf(3);
    public static final q40 g;
    public final int a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;

    static {
        q40 q40Var = new q40(0);
        g = q40Var;
        q40Var.put("registered", FastJsonResponse$Field.a(2, "registered"));
        q40Var.put("in_progress", FastJsonResponse$Field.a(3, "in_progress"));
        q40Var.put("success", FastJsonResponse$Field.a(4, "success"));
        q40Var.put("failed", FastJsonResponse$Field.a(5, "failed"));
        q40Var.put("escrowed", FastJsonResponse$Field.a(6, "escrowed"));
    }

    public zzs(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = i;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = arrayList4;
        this.f = arrayList5;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Map a() {
        return g;
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final Object b(FastJsonResponse$Field fastJsonResponse$Field) {
        int i = fastJsonResponse$Field.g;
        switch (i) {
            case 1:
                return Integer.valueOf(this.a);
            case 2:
                return this.b;
            case 3:
                return this.c;
            case 4:
                return this.d;
            case 5:
                return this.e;
            case 6:
                return this.f;
            default:
                oq3.j(oe9.j(i, "Unknown SafeParcelable id="));
                return null;
        }
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public final boolean d(FastJsonResponse$Field fastJsonResponse$Field) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.r(parcel, 1, 4);
        parcel.writeInt(this.a);
        tmd.n(parcel, 2, this.b);
        tmd.n(parcel, 3, this.c);
        tmd.n(parcel, 4, this.d);
        tmd.n(parcel, 5, this.e);
        tmd.n(parcel, 6, this.f);
        tmd.t(parcel, iS);
    }
}
