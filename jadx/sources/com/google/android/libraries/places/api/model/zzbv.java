package com.google.android.libraries.places.api.model;

import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbv extends PriceRange {
    public final Money a;
    public final Money b;

    public zzbv(Money money, Money money2) {
        this.a = money;
        this.b = money2;
    }

    @Override // com.google.android.libraries.places.api.model.PriceRange
    public final Money a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.PriceRange
    public final Money b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PriceRange)) {
            return false;
        }
        PriceRange priceRange = (PriceRange) obj;
        Money money = this.a;
        if (money == null) {
            if (priceRange.b() != null) {
                return false;
            }
        } else if (!money.equals(priceRange.b())) {
            return false;
        }
        Money money2 = this.b;
        if (money2 == null) {
            return priceRange.a() == null;
        }
        return money2.equals(priceRange.a());
    }

    public final int hashCode() {
        Money money = this.a;
        int iHashCode = money == null ? 0 : money.hashCode();
        Money money2 = this.b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (money2 != null ? money2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length() + 1);
        qq6.o(sb, "PriceRange{startPrice=", strValueOf, ", endPrice=", strValueOf2);
        sb.append('}');
        return sb.toString();
    }
}
