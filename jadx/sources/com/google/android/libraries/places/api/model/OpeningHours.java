package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.time.Instant;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class OpeningHours implements Parcelable {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class HoursType implements Parcelable {
        public static final HoursType A1;
        public static final /* synthetic */ HoursType[] B1;
        public static final Parcelable.Creator<HoursType> CREATOR;
        public static final HoursType X;
        public static final HoursType Y;
        public static final HoursType Z;
        public static final HoursType a;
        public static final HoursType b;
        public static final HoursType c;
        public static final HoursType d;
        public static final HoursType e;
        public static final HoursType f;
        public static final HoursType g;
        public static final HoursType y1;
        public static final HoursType z1;

        static {
            HoursType hoursType = new HoursType("ACCESS", 0);
            a = hoursType;
            HoursType hoursType2 = new HoursType("BREAKFAST", 1);
            b = hoursType2;
            HoursType hoursType3 = new HoursType("BRUNCH", 2);
            c = hoursType3;
            HoursType hoursType4 = new HoursType("DELIVERY", 3);
            d = hoursType4;
            HoursType hoursType5 = new HoursType("DINNER", 4);
            e = hoursType5;
            HoursType hoursType6 = new HoursType("DRIVE_THROUGH", 5);
            f = hoursType6;
            HoursType hoursType7 = new HoursType("HAPPY_HOUR", 6);
            g = hoursType7;
            HoursType hoursType8 = new HoursType("KITCHEN", 7);
            X = hoursType8;
            HoursType hoursType9 = new HoursType("LUNCH", 8);
            Y = hoursType9;
            HoursType hoursType10 = new HoursType("ONLINE_SERVICE_HOURS", 9);
            Z = hoursType10;
            HoursType hoursType11 = new HoursType("PICKUP", 10);
            y1 = hoursType11;
            HoursType hoursType12 = new HoursType("SENIOR_HOURS", 11);
            z1 = hoursType12;
            HoursType hoursType13 = new HoursType("TAKEOUT", 12);
            A1 = hoursType13;
            B1 = new HoursType[]{hoursType, hoursType2, hoursType3, hoursType4, hoursType5, hoursType6, hoursType7, hoursType8, hoursType9, hoursType10, hoursType11, hoursType12, hoursType13};
            CREATOR = new i0();
        }

        public static HoursType valueOf(String str) {
            return (HoursType) Enum.valueOf(HoursType.class, str);
        }

        public static HoursType[] values() {
            return (HoursType[]) B1.clone();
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

    public abstract HoursType a();

    public abstract List b();

    public abstract List c();

    public abstract List d();

    public abstract Boolean e();

    public abstract Instant f();

    public abstract Instant g();
}
