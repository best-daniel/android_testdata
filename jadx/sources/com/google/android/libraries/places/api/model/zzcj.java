package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzcj extends RoutingParameters {
    public final LatLng a;
    public final RoutingParameters.TravelMode b;
    public final RouteModifiers c;
    public final RoutingParameters.RoutingPreference d;

    public zzcj(LatLng latLng, RoutingParameters.TravelMode travelMode, RouteModifiers routeModifiers, RoutingParameters.RoutingPreference routingPreference) {
        this.a = latLng;
        this.b = travelMode;
        this.c = routeModifiers;
        this.d = routingPreference;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters
    public final LatLng a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters
    public final RouteModifiers b() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters
    public final RoutingParameters.RoutingPreference c() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters
    public final RoutingParameters.TravelMode d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RoutingParameters)) {
            return false;
        }
        RoutingParameters routingParameters = (RoutingParameters) obj;
        LatLng latLng = this.a;
        if (latLng == null) {
            if (routingParameters.a() != null) {
                return false;
            }
        } else if (!latLng.equals(routingParameters.a())) {
            return false;
        }
        RoutingParameters.TravelMode travelMode = this.b;
        if (travelMode == null) {
            if (routingParameters.d() != null) {
                return false;
            }
        } else if (!travelMode.equals(routingParameters.d())) {
            return false;
        }
        RouteModifiers routeModifiers = this.c;
        if (routeModifiers == null) {
            if (routingParameters.b() != null) {
                return false;
            }
        } else if (!routeModifiers.equals(routingParameters.b())) {
            return false;
        }
        RoutingParameters.RoutingPreference routingPreference = this.d;
        if (routingPreference == null) {
            return routingParameters.c() == null;
        }
        return routingPreference.equals(routingParameters.c());
    }

    public final int hashCode() {
        LatLng latLng = this.a;
        int iHashCode = latLng == null ? 0 : latLng.hashCode();
        RoutingParameters.TravelMode travelMode = this.b;
        int iHashCode2 = travelMode == null ? 0 : travelMode.hashCode();
        int i = iHashCode ^ 1000003;
        RouteModifiers routeModifiers = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (routeModifiers == null ? 0 : routeModifiers.hashCode())) * 1000003;
        RoutingParameters.RoutingPreference routingPreference = this.d;
        return iHashCode3 ^ (routingPreference != null ? routingPreference.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.c);
        String strValueOf4 = String.valueOf(this.d);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 17 + strValueOf3.length() + 20 + strValueOf4.length() + 1);
        qq6.o(sb, "RoutingParameters{origin=", strValueOf, ", travelMode=", strValueOf2);
        qq6.o(sb, ", routeModifiers=", strValueOf3, ", routingPreference=", strValueOf4);
        sb.append('}');
        return sb.toString();
    }
}
