package com.google.android.libraries.places.api.model;

import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AutocompleteSessionToken implements Parcelable {
    public static AutocompleteSessionToken a() {
        return new zzdz(new ParcelUuid(UUID.randomUUID()));
    }

    public abstract ParcelUuid b();

    public final String toString() {
        return b().toString();
    }
}
