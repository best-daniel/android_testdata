package com.google.android.gms.maps;

import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.bnf;
import defpackage.j9d;
import defpackage.tmd;
import defpackage.u66;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new j9d(17);
    public Boolean A1;
    public Float B1;
    public Float C1;
    public LatLngBounds D1;
    public Boolean E1;
    public Integer F1;
    public String G1;
    public int H1;
    public Boolean X;
    public Boolean Y;
    public Boolean Z;
    public Boolean a;
    public Boolean b;
    public int c;
    public CameraPosition d;
    public Boolean e;
    public Boolean f;
    public Boolean g;
    public Boolean y1;
    public Boolean z1;

    static {
        Color.argb(255, 236, 233, 225);
    }

    public final String toString() {
        u66 u66Var = new u66(this);
        u66Var.a(Integer.valueOf(this.c), "MapType");
        u66Var.a(this.y1, "LiteMode");
        u66Var.a(this.d, "Camera");
        u66Var.a(this.f, "CompassEnabled");
        u66Var.a(this.e, "ZoomControlsEnabled");
        u66Var.a(this.g, "ScrollGesturesEnabled");
        u66Var.a(this.X, "ZoomGesturesEnabled");
        u66Var.a(this.Y, "TiltGesturesEnabled");
        u66Var.a(this.Z, "RotateGesturesEnabled");
        u66Var.a(this.E1, "ScrollGesturesEnabledDuringRotateOrZoom");
        u66Var.a(this.z1, "MapToolbarEnabled");
        u66Var.a(this.A1, "AmbientEnabled");
        u66Var.a(this.B1, "MinZoomPreference");
        u66Var.a(this.C1, "MaxZoomPreference");
        u66Var.a(this.F1, "BackgroundColor");
        u66Var.a(this.D1, "LatLngBoundsForCameraTarget");
        u66Var.a(this.a, "ZOrderOnTop");
        u66Var.a(this.b, "UseViewLifecycleInFragment");
        u66Var.a(Integer.valueOf(this.H1), "mapColorScheme");
        return u66Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iS = tmd.s(parcel, 20293);
        byte bF = bnf.f(this.a);
        tmd.r(parcel, 2, 4);
        parcel.writeInt(bF);
        byte bF2 = bnf.f(this.b);
        tmd.r(parcel, 3, 4);
        parcel.writeInt(bF2);
        int i2 = this.c;
        tmd.r(parcel, 4, 4);
        parcel.writeInt(i2);
        tmd.k(parcel, 5, this.d, i, false);
        byte bF3 = bnf.f(this.e);
        tmd.r(parcel, 6, 4);
        parcel.writeInt(bF3);
        byte bF4 = bnf.f(this.f);
        tmd.r(parcel, 7, 4);
        parcel.writeInt(bF4);
        byte bF5 = bnf.f(this.g);
        tmd.r(parcel, 8, 4);
        parcel.writeInt(bF5);
        byte bF6 = bnf.f(this.X);
        tmd.r(parcel, 9, 4);
        parcel.writeInt(bF6);
        byte bF7 = bnf.f(this.Y);
        tmd.r(parcel, 10, 4);
        parcel.writeInt(bF7);
        byte bF8 = bnf.f(this.Z);
        tmd.r(parcel, 11, 4);
        parcel.writeInt(bF8);
        byte bF9 = bnf.f(this.y1);
        tmd.r(parcel, 12, 4);
        parcel.writeInt(bF9);
        byte bF10 = bnf.f(this.z1);
        tmd.r(parcel, 14, 4);
        parcel.writeInt(bF10);
        byte bF11 = bnf.f(this.A1);
        tmd.r(parcel, 15, 4);
        parcel.writeInt(bF11);
        tmd.f(parcel, 16, this.B1);
        tmd.f(parcel, 17, this.C1);
        tmd.k(parcel, 18, this.D1, i, false);
        byte bF12 = bnf.f(this.E1);
        tmd.r(parcel, 19, 4);
        parcel.writeInt(bF12);
        tmd.i(parcel, 20, this.F1);
        tmd.l(parcel, 21, this.G1, false);
        int i3 = this.H1;
        tmd.r(parcel, 23, 4);
        parcel.writeInt(i3);
        tmd.t(parcel, iS);
    }
}
