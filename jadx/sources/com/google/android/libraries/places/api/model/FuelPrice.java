package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.s16;
import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class FuelPrice implements Parcelable {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class FuelType implements Parcelable {
        public static final FuelType A1;
        public static final FuelType B1;
        public static final FuelType C1;
        public static final Parcelable.Creator<FuelType> CREATOR;
        public static final FuelType D1;
        public static final FuelType E1;
        public static final FuelType F1;
        public static final FuelType G1;
        public static final FuelType H1;
        public static final FuelType I1;
        public static final /* synthetic */ FuelType[] J1;
        public static final FuelType X;
        public static final FuelType Y;
        public static final FuelType Z;
        public static final FuelType a;
        public static final FuelType b;
        public static final FuelType c;
        public static final FuelType d;
        public static final FuelType e;
        public static final FuelType f;
        public static final FuelType g;
        public static final FuelType y1;
        public static final FuelType z1;

        static {
            FuelType fuelType = new FuelType("FUEL_TYPE_UNSPECIFIED", 0);
            a = fuelType;
            FuelType fuelType2 = new FuelType("DIESEL", 1);
            b = fuelType2;
            FuelType fuelType3 = new FuelType("DIESEL_PLUS", 2);
            c = fuelType3;
            FuelType fuelType4 = new FuelType("REGULAR_UNLEADED", 3);
            d = fuelType4;
            FuelType fuelType5 = new FuelType("MIDGRADE", 4);
            e = fuelType5;
            FuelType fuelType6 = new FuelType("PREMIUM", 5);
            f = fuelType6;
            FuelType fuelType7 = new FuelType("SP91", 6);
            g = fuelType7;
            FuelType fuelType8 = new FuelType("SP91_E10", 7);
            X = fuelType8;
            FuelType fuelType9 = new FuelType("SP92", 8);
            Y = fuelType9;
            FuelType fuelType10 = new FuelType("SP95", 9);
            Z = fuelType10;
            FuelType fuelType11 = new FuelType("SP95_E10", 10);
            y1 = fuelType11;
            FuelType fuelType12 = new FuelType("SP98", 11);
            z1 = fuelType12;
            FuelType fuelType13 = new FuelType("SP99", 12);
            A1 = fuelType13;
            FuelType fuelType14 = new FuelType("SP100", 13);
            B1 = fuelType14;
            FuelType fuelType15 = new FuelType("LPG", 14);
            C1 = fuelType15;
            FuelType fuelType16 = new FuelType("E80", 15);
            D1 = fuelType16;
            FuelType fuelType17 = new FuelType("E85", 16);
            E1 = fuelType17;
            FuelType fuelType18 = new FuelType("E100", 17);
            F1 = fuelType18;
            FuelType fuelType19 = new FuelType("METHANE", 18);
            G1 = fuelType19;
            FuelType fuelType20 = new FuelType("BIO_DIESEL", 19);
            H1 = fuelType20;
            FuelType fuelType21 = new FuelType("TRUCK_DIESEL", 20);
            I1 = fuelType21;
            J1 = new FuelType[]{fuelType, fuelType2, fuelType3, fuelType4, fuelType5, fuelType6, fuelType7, fuelType8, fuelType9, fuelType10, fuelType11, fuelType12, fuelType13, fuelType14, fuelType15, fuelType16, fuelType17, fuelType18, fuelType19, fuelType20, fuelType21};
            CREATOR = new h0();
        }

        public static FuelType valueOf(String str) {
            return (FuelType) Enum.valueOf(FuelType.class, str);
        }

        public static FuelType[] values() {
            return (FuelType[]) J1.clone();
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

    public static FuelPrice d(FuelType fuelType, Money money, Instant instant) {
        if (instant != null) {
            return new zzex(fuelType, money, instant);
        }
        s16.u("Null updateTime");
        return null;
    }

    public abstract Money a();

    public abstract FuelType b();

    public abstract Instant c();
}
