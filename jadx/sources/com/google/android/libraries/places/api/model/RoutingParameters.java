package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class RoutingParameters implements Parcelable {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class RoutingPreference implements Parcelable {

        /* JADX INFO: Fake field, exist only in values array */
        RoutingPreference EF5;
        public static final /* synthetic */ RoutingPreference[] a = {new RoutingPreference("ROUTING_PREFERENCE_UNSPECIFIED", 0), new RoutingPreference("TRAFFIC_UNAWARE", 1), new RoutingPreference("TRAFFIC_AWARE", 2), new RoutingPreference("TRAFFIC_AWARE_OPTIMAL", 3)};
        public static final Parcelable.Creator<RoutingPreference> CREATOR = new n0();

        public static RoutingPreference valueOf(String str) {
            return (RoutingPreference) Enum.valueOf(RoutingPreference.class, str);
        }

        public static RoutingPreference[] values() {
            return (RoutingPreference[]) a.clone();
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

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TravelMode implements Parcelable {

        /* JADX INFO: Fake field, exist only in values array */
        TravelMode EF5;
        public static final /* synthetic */ TravelMode[] a = {new TravelMode("TRAVEL_MODE_UNSPECIFIED", 0), new TravelMode("DRIVE", 1), new TravelMode("BICYCLE", 2), new TravelMode("WALK", 3), new TravelMode("TWO_WHEELER", 4)};
        public static final Parcelable.Creator<TravelMode> CREATOR = new o0();

        public static TravelMode valueOf(String str) {
            return (TravelMode) Enum.valueOf(TravelMode.class, str);
        }

        public static TravelMode[] values() {
            return (TravelMode[]) a.clone();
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

    public abstract LatLng a();

    public abstract RouteModifiers b();

    public abstract RoutingPreference c();

    public abstract TravelMode d();
}
