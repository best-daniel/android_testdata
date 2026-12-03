package com.google.android.libraries.places.api.model;

import defpackage.s16;
import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzy extends ConnectorAggregation {
    public final EVConnectorType a;
    public final Double b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final Instant f;

    public zzy(EVConnectorType eVConnectorType, Double d, Integer num, Integer num2, Integer num3, Instant instant) {
        if (eVConnectorType == null) {
            s16.u("Null type");
            throw null;
        }
        this.a = eVConnectorType;
        this.b = d;
        this.c = num;
        this.d = num2;
        this.e = num3;
        this.f = instant;
    }

    @Override // com.google.android.libraries.places.api.model.ConnectorAggregation
    public final Instant a() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.ConnectorAggregation
    public final Integer b() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.ConnectorAggregation
    public final Integer c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.ConnectorAggregation
    public final Double d() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.ConnectorAggregation
    public final Integer e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectorAggregation)) {
            return false;
        }
        ConnectorAggregation connectorAggregation = (ConnectorAggregation) obj;
        if (!this.a.equals(connectorAggregation.f()) || !this.b.equals(connectorAggregation.d()) || !this.c.equals(connectorAggregation.c())) {
            return false;
        }
        Integer num = this.d;
        if (num == null) {
            if (connectorAggregation.b() != null) {
                return false;
            }
        } else if (!num.equals(connectorAggregation.b())) {
            return false;
        }
        Integer num2 = this.e;
        if (num2 == null) {
            if (connectorAggregation.e() != null) {
                return false;
            }
        } else if (!num2.equals(connectorAggregation.e())) {
            return false;
        }
        Instant instant = this.f;
        if (instant == null) {
            return connectorAggregation.a() == null;
        }
        return instant.equals(connectorAggregation.a());
    }

    @Override // com.google.android.libraries.places.api.model.ConnectorAggregation
    public final EVConnectorType f() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        Integer num = this.d;
        int iHashCode2 = ((iHashCode * 1000003) ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Integer num2 = this.e;
        int iHashCode3 = (iHashCode2 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        Instant instant = this.f;
        return iHashCode3 ^ (instant != null ? instant.hashCode() : 0);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f);
        Double d = this.b;
        int length2 = d.toString().length();
        Integer num = this.c;
        int length3 = num.toString().length();
        Integer num2 = this.d;
        int length4 = String.valueOf(num2).length();
        Integer num3 = this.e;
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 8 + length3 + 17 + length4 + 20 + String.valueOf(num3).length() + 29 + strValueOf.length() + 1);
        sb.append("ConnectorAggregation{type=");
        sb.append(string);
        sb.append(", maxChargeRateKw=");
        sb.append(d);
        sb.append(", count=");
        sb.append(num);
        sb.append(", availableCount=");
        sb.append(num2);
        sb.append(", outOfServiceCount=");
        sb.append(num3);
        sb.append(", availabilityLastUpdateTime=");
        sb.append(strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
