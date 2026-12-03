package com.google.android.libraries.places.api.model;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzch extends RouteModifiers {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public zzch(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean a() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean c() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.RouteModifiers
    public final boolean d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RouteModifiers)) {
            return false;
        }
        RouteModifiers routeModifiers = (RouteModifiers) obj;
        return this.a == routeModifiers.d() && this.b == routeModifiers.b() && this.c == routeModifiers.a() && this.d == routeModifiers.c();
    }

    public final int hashCode() {
        int i = true != this.a ? 1237 : 1231;
        return ((((((i ^ 1000003) * 1000003) ^ (true != this.b ? 1237 : 1231)) * 1000003) ^ (true != this.c ? 1237 : 1231)) * 1000003) ^ (true != this.d ? 1237 : 1231);
    }

    public final String toString() {
        boolean z = this.a;
        int length = String.valueOf(z).length();
        boolean z2 = this.b;
        int length2 = String.valueOf(z2).length();
        boolean z3 = this.c;
        int length3 = String.valueOf(z3).length();
        boolean z4 = this.d;
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 15 + length3 + 16 + String.valueOf(z4).length() + 1);
        sb.append("RouteModifiers{tollAvoided=");
        sb.append(z);
        sb.append(", highwayAvoided=");
        sb.append(z2);
        sb.append(", ferryAvoided=");
        sb.append(z3);
        sb.append(", indoorAvoided=");
        sb.append(z4);
        sb.append('}');
        return sb.toString();
    }
}
