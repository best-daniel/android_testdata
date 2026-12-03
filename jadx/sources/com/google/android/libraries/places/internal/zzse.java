package com.google.android.libraries.places.internal;

import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.widget.model.AutocompleteUiCustomization;
import defpackage.b66;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzse implements Parcelable {
    public abstract zzto a();

    public abstract LatLng b();

    public abstract String c();

    public abstract String d();

    public abstract LocationBias e();

    public abstract LocationRestriction f();

    public abstract b66 g();

    public abstract b66 j();

    public abstract String k();

    public abstract AutocompleteUiCustomization l();

    public abstract boolean m();

    public abstract AutocompleteSessionToken n();
}
