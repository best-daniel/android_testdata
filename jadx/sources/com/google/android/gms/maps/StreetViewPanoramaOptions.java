package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;
import defpackage.bnf;
import defpackage.tmd;
import defpackage.u66;
import defpackage.wbd;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new wbd(24);
    public Boolean X;
    public Boolean Y;
    public StreetViewSource Z;
    public StreetViewPanoramaCamera a;
    public String b;
    public LatLng c;
    public Integer d;
    public Boolean e;
    public Boolean f;
    public Boolean g;

    public final String toString() {
        u66 u66Var = new u66(this);
        u66Var.a(this.b, "PanoramaId");
        u66Var.a(this.c, "Position");
        u66Var.a(this.d, "Radius");
        u66Var.a(this.Z, "Source");
        u66Var.a(this.a, "StreetViewPanoramaCamera");
        u66Var.a(this.e, "UserNavigationEnabled");
        u66Var.a(this.f, "ZoomGesturesEnabled");
        u66Var.a(this.g, "PanningGesturesEnabled");
        u66Var.a(this.X, "StreetNamesEnabled");
        u66Var.a(this.Y, "UseViewLifecycleInFragment");
        return u66Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        tmd.k(parcel, 2, this.a, i, false);
        tmd.l(parcel, 3, this.b, false);
        tmd.k(parcel, 4, this.c, i, false);
        tmd.i(parcel, 5, this.d);
        byte bF = bnf.f(this.e);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(bF);
        byte bF2 = bnf.f(this.f);
        tmd.r(parcel, 7, 4);
        parcel.writeInt(bF2);
        byte bF3 = bnf.f(this.g);
        tmd.r(parcel, 8, 4);
        parcel.writeInt(bF3);
        byte bF4 = bnf.f(this.X);
        tmd.r(parcel, 9, 4);
        parcel.writeInt(bF4);
        byte bF5 = bnf.f(this.Y);
        tmd.r(parcel, 10, 4);
        parcel.writeInt(bF5);
        tmd.k(parcel, 11, this.Z, i, false);
        tmd.t(parcel, iS);
    }
}
