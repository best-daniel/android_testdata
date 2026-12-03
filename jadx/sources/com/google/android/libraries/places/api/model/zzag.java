package com.google.android.libraries.places.api.model;

import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzag extends EVChargeOptions {
    public final Integer a;
    public final List b;

    public zzag(Integer num, List list) {
        this.a = num;
        if (list != null) {
            this.b = list;
        } else {
            s16.u("Null connectorAggregations");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.EVChargeOptions
    public final List a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.EVChargeOptions
    public final Integer b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EVChargeOptions)) {
            return false;
        }
        EVChargeOptions eVChargeOptions = (EVChargeOptions) obj;
        return this.a.equals(eVChargeOptions.b()) && this.b.equals(eVChargeOptions.a());
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String string = this.b.toString();
        Integer num = this.a;
        StringBuilder sb = new StringBuilder(num.toString().length() + 55 + string.length() + 1);
        sb.append("EVChargeOptions{connectorCount=");
        sb.append(num);
        sb.append(", connectorAggregations=");
        sb.append(string);
        sb.append('}');
        return sb.toString();
    }
}
