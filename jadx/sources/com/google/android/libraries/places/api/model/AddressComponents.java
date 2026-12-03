package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AddressComponents implements Parcelable {
    public static AddressComponents b(ArrayList arrayList) {
        return new zzdf(arrayList);
    }

    public abstract List a();
}
