package com.google.android.libraries.places.api.model;

import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbe extends Money {
    public final String a;
    public final Long b;
    public final Integer c;

    public zzbe(Long l, String str, Integer num) {
        if (str == null) {
            s16.u("Null currencyCode");
            throw null;
        }
        this.a = str;
        this.b = l;
        this.c = num;
    }

    @Override // com.google.android.libraries.places.api.model.Money
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.Money
    public final Integer b() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.Money
    public final Long c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Money)) {
            return false;
        }
        Money money = (Money) obj;
        return this.a.equals(money.a()) && this.b.equals(money.c()) && this.c.equals(money.b());
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        Long l = this.b;
        int length = l.toString().length();
        Integer num = this.c;
        int length2 = num.toString().length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 27 + length + 8 + length2 + 1);
        sb.append("Money{currencyCode=");
        sb.append(str);
        sb.append(", units=");
        sb.append(l);
        sb.append(", nanos=");
        sb.append(num);
        sb.append('}');
        return sb.toString();
    }
}
