package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dpe;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class DayOfWeek implements Parcelable {
    public static final Parcelable.Creator<DayOfWeek> CREATOR;
    public static final /* synthetic */ DayOfWeek[] X;
    public static final DayOfWeek a;
    public static final DayOfWeek b;
    public static final DayOfWeek c;
    public static final DayOfWeek d;
    public static final DayOfWeek e;
    public static final DayOfWeek f;
    public static final DayOfWeek g;

    static {
        DayOfWeek dayOfWeek = new DayOfWeek("SUNDAY", 0);
        a = dayOfWeek;
        DayOfWeek dayOfWeek2 = new DayOfWeek("MONDAY", 1);
        b = dayOfWeek2;
        DayOfWeek dayOfWeek3 = new DayOfWeek("TUESDAY", 2);
        c = dayOfWeek3;
        DayOfWeek dayOfWeek4 = new DayOfWeek("WEDNESDAY", 3);
        d = dayOfWeek4;
        DayOfWeek dayOfWeek5 = new DayOfWeek("THURSDAY", 4);
        e = dayOfWeek5;
        DayOfWeek dayOfWeek6 = new DayOfWeek("FRIDAY", 5);
        f = dayOfWeek6;
        DayOfWeek dayOfWeek7 = new DayOfWeek("SATURDAY", 6);
        g = dayOfWeek7;
        X = new DayOfWeek[]{dayOfWeek, dayOfWeek2, dayOfWeek3, dayOfWeek4, dayOfWeek5, dayOfWeek6, dayOfWeek7};
        CREATOR = new dpe(16);
    }

    public static DayOfWeek valueOf(String str) {
        return (DayOfWeek) Enum.valueOf(DayOfWeek.class, str);
    }

    public static DayOfWeek[] values() {
        return (DayOfWeek[]) X.clone();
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
