package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.snf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzto implements Parcelable {
    public static final Parcelable.Creator<zzto> CREATOR;
    public static final zzto a;
    public static final /* synthetic */ zzto[] b;

    /* JADX INFO: Fake field, exist only in values array */
    zzto EF0;

    static {
        zzto zztoVar = new zzto("ONE_PLATFORM", 0);
        zzto zztoVar2 = new zzto("JWT_AND_ONE_PLATFORM", 1);
        a = zztoVar2;
        b = new zzto[]{zztoVar, zztoVar2};
        CREATOR = new snf(4);
    }

    public static zzto valueOf(String str) {
        return (zzto) Enum.valueOf(zzto.class, str);
    }

    public static zzto[] values() {
        return (zzto[]) b.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
