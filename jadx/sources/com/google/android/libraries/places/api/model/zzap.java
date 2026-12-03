package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;
import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzap extends FuelPrice {
    public final FuelPrice.FuelType a;
    public final Money b;
    public final Instant c;

    public zzap(FuelPrice.FuelType fuelType, Money money, Instant instant) {
        if (fuelType == null) {
            s16.u("Null type");
            throw null;
        }
        this.a = fuelType;
        if (money == null) {
            s16.u("Null price");
            throw null;
        }
        this.b = money;
        if (instant != null) {
            this.c = instant;
        } else {
            s16.u("Null updateTime");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.FuelPrice
    public final Money a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.FuelPrice
    public final FuelPrice.FuelType b() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.FuelPrice
    public final Instant c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FuelPrice)) {
            return false;
        }
        FuelPrice fuelPrice = (FuelPrice) obj;
        return this.a.equals(fuelPrice.b()) && this.b.equals(fuelPrice.a()) && this.c.equals(fuelPrice.c());
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String string2 = this.b.toString();
        int length2 = string2.length();
        String string3 = this.c.toString();
        StringBuilder sb = new StringBuilder(length + 23 + length2 + 13 + string3.length() + 1);
        qq6.o(sb, "FuelPrice{type=", string, ", price=", string2);
        return hh3.j(sb, ", updateTime=", string3, '}');
    }
}
