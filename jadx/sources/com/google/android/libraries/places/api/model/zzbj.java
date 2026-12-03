package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbj extends ParkingOptions {
    public final Place.BooleanPlaceAttributeValue a;
    public final Place.BooleanPlaceAttributeValue b;
    public final Place.BooleanPlaceAttributeValue c;
    public final Place.BooleanPlaceAttributeValue d;
    public final Place.BooleanPlaceAttributeValue e;
    public final Place.BooleanPlaceAttributeValue f;
    public final Place.BooleanPlaceAttributeValue g;

    public zzbj(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7) {
        if (booleanPlaceAttributeValue == null) {
            s16.u("Null freeParkingLot");
            throw null;
        }
        this.a = booleanPlaceAttributeValue;
        if (booleanPlaceAttributeValue2 == null) {
            s16.u("Null paidParkingLot");
            throw null;
        }
        this.b = booleanPlaceAttributeValue2;
        if (booleanPlaceAttributeValue3 == null) {
            s16.u("Null freeStreetParking");
            throw null;
        }
        this.c = booleanPlaceAttributeValue3;
        if (booleanPlaceAttributeValue4 == null) {
            s16.u("Null paidStreetParking");
            throw null;
        }
        this.d = booleanPlaceAttributeValue4;
        if (booleanPlaceAttributeValue5 == null) {
            s16.u("Null valetParking");
            throw null;
        }
        this.e = booleanPlaceAttributeValue5;
        if (booleanPlaceAttributeValue6 == null) {
            s16.u("Null freeGarageParking");
            throw null;
        }
        this.f = booleanPlaceAttributeValue6;
        if (booleanPlaceAttributeValue7 != null) {
            this.g = booleanPlaceAttributeValue7;
        } else {
            s16.u("Null paidGarageParking");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.ParkingOptions
    public final Place.BooleanPlaceAttributeValue a() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.ParkingOptions
    public final Place.BooleanPlaceAttributeValue b() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.ParkingOptions
    public final Place.BooleanPlaceAttributeValue c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.ParkingOptions
    public final Place.BooleanPlaceAttributeValue d() {
        return this.g;
    }

    @Override // com.google.android.libraries.places.api.model.ParkingOptions
    public final Place.BooleanPlaceAttributeValue e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ParkingOptions)) {
            return false;
        }
        ParkingOptions parkingOptions = (ParkingOptions) obj;
        return this.a.equals(parkingOptions.b()) && this.b.equals(parkingOptions.e()) && this.c.equals(parkingOptions.c()) && this.d.equals(parkingOptions.f()) && this.e.equals(parkingOptions.g()) && this.f.equals(parkingOptions.a()) && this.g.equals(parkingOptions.d());
    }

    @Override // com.google.android.libraries.places.api.model.ParkingOptions
    public final Place.BooleanPlaceAttributeValue f() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.ParkingOptions
    public final Place.BooleanPlaceAttributeValue g() {
        return this.e;
    }

    public final int hashCode() {
        return this.g.hashCode() ^ ((((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String string2 = this.b.toString();
        int length2 = string2.length();
        String string3 = this.c.toString();
        int length3 = string3.length();
        String string4 = this.d.toString();
        int length4 = string4.length();
        String string5 = this.e.toString();
        int length5 = string5.length();
        String string6 = this.f.toString();
        int length6 = string6.length();
        String string7 = this.g.toString();
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 20 + length3 + 20 + length4 + 15 + length5 + 20 + length6 + 20 + string7.length() + 1);
        qq6.o(sb, "ParkingOptions{freeParkingLot=", string, ", paidParkingLot=", string2);
        qq6.o(sb, ", freeStreetParking=", string3, ", paidStreetParking=", string4);
        qq6.o(sb, ", valetParking=", string5, ", freeGarageParking=", string6);
        return hh3.j(sb, ", paidGarageParking=", string7, '}');
    }
}
