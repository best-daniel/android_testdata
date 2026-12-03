package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import defpackage.hc7;
import defpackage.oq3;
import defpackage.s16;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ y(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i;
        int i2 = 0;
        switch (this.a) {
            case 0:
                return new zzdd(parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readArrayList(AddressComponent.class.getClassLoader()));
            case 1:
                return new zzdf(parcel.readArrayList(AddressComponents.class.getClassLoader()));
            case 2:
                return new zzdh(parcel.readArrayList(AddressDescriptor.class.getClassLoader()), parcel.readArrayList(AddressDescriptor.class.getClassLoader()));
            case 3:
                String string = parcel.readInt() == 0 ? parcel.readString() : null;
                String string2 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string3 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string4 = parcel.readInt() == 0 ? parcel.readString() : null;
                if (parcel.readInt() == 0) {
                    String string5 = parcel.readString();
                    if (string5 == null) {
                        s16.u("Name is null");
                    } else if (string5.equals("CONTAINMENT_UNSPECIFIED")) {
                        i2 = 1;
                    } else if (string5.equals("WITHIN")) {
                        i2 = 2;
                    } else if (string5.equals("OUTSKIRTS")) {
                        i2 = 3;
                    } else if (string5.equals("NEAR")) {
                        i2 = 4;
                    } else {
                        oq3.n("No enum constant com.google.android.libraries.places.api.model.Area.Containment.".concat(string5));
                    }
                }
                return new zzdj(string, string2, string3, string4, i2);
            case 4:
                return new zzdl((zzcw) parcel.readParcelable(zzcx.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case 5:
                return new zzdn(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null);
            case 6:
                return new zzdp(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case 7:
                return new zzdr(parcel.readString(), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case 8:
                return new zzdt(parcel.readArrayList(AuthorAttributions.class.getClassLoader()));
            case 9:
                return new zzdv(parcel.readString(), parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readArrayList(AutocompletePrediction.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readArrayList(AutocompletePrediction.class.getClassLoader()), parcel.readArrayList(AutocompletePrediction.class.getClassLoader()), parcel.readArrayList(AutocompletePrediction.class.getClassLoader()));
            case 10:
                return new zzdx(parcel.readInt(), parcel.readInt());
            case 11:
                return new zzdz((ParcelUuid) parcel.readParcelable(AutocompleteSessionToken.class.getClassLoader()));
            case 12:
                return new zzeb((LatLng) parcel.readParcelable(CircularBounds.class.getClassLoader()), parcel.readDouble());
            case 13:
                return new zzed((EVConnectorType) parcel.readParcelable(ConnectorAggregation.class.getClassLoader()), Double.valueOf(parcel.readDouble()), Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() == 0 ? (Instant) parcel.readSerializable() : null);
            case 14:
                return new zzef(parcel.readInt() == 0 ? parcel.readString() : null, (ConsumerAlertDetails) parcel.readParcelable(ConsumerAlert.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null);
            case 15:
                return new zzeh((Uri) parcel.readParcelable(ConsumerAlertDetails.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case 16:
                return new zzej(parcel.readString(), parcel.readString());
            case 17:
                return new zzel(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, parcel.readArrayList(ContentBlock.class.getClassLoader()), parcel.readArrayList(ContentBlock.class.getClassLoader()));
            case 18:
                return new zzen(Integer.valueOf(parcel.readInt()), parcel.readArrayList(EVChargeOptions.class.getClassLoader()));
            case 19:
                return new zzep(parcel.readInt() == 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readArrayList(EVSearchOptions.class.getClassLoader()));
            case 20:
                return new zzer(parcel.readString());
            case 21:
                return new zzet((ContentBlock) parcel.readParcelable(EvChargeAmenitySummary.class.getClassLoader()), (ContentBlock) parcel.readParcelable(EvChargeAmenitySummary.class.getClassLoader()), (ContentBlock) parcel.readParcelable(EvChargeAmenitySummary.class.getClassLoader()), (ContentBlock) parcel.readParcelable(EvChargeAmenitySummary.class.getClassLoader()), (Uri) parcel.readParcelable(EvChargeAmenitySummary.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new zzev(parcel.readArrayList(FuelOptions.class.getClassLoader()));
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new zzez(parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null, (Uri) parcel.readParcelable(GenerativeSummary.class.getClassLoader()), parcel.readInt() == 0 ? parcel.readString() : null, parcel.readInt() == 0 ? parcel.readString() : null);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new zzfb((Uri) parcel.readParcelable(GoogleMapsLinks.class.getClassLoader()), (Uri) parcel.readParcelable(GoogleMapsLinks.class.getClassLoader()), (Uri) parcel.readParcelable(GoogleMapsLinks.class.getClassLoader()), (Uri) parcel.readParcelable(GoogleMapsLinks.class.getClassLoader()), (Uri) parcel.readParcelable(GoogleMapsLinks.class.getClassLoader()));
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                String string6 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string7 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string8 = parcel.readInt() == 0 ? parcel.readString() : null;
                String string9 = parcel.readInt() == 0 ? parcel.readString() : null;
                ArrayList arrayList = parcel.readArrayList(Landmark.class.getClassLoader());
                if (parcel.readInt() == 0) {
                    String string10 = parcel.readString();
                    if (string10 != null) {
                        if (string10.equals("NEAR")) {
                            i = 1;
                        } else if (string10.equals("WITHIN")) {
                            i = 2;
                        } else if (string10.equals("BESIDE")) {
                            i = 3;
                        } else if (string10.equals("ACROSS_THE_ROAD")) {
                            i = 4;
                        } else if (string10.equals("DOWN_THE_ROAD")) {
                            i = 5;
                        } else if (string10.equals("AROUND_THE_CORNER")) {
                            i = 6;
                        } else if (string10.equals("BEHIND")) {
                            i = 7;
                        } else {
                            oq3.n("No enum constant com.google.android.libraries.places.api.model.Landmark.SpatialRelationship.".concat(string10));
                        }
                        i2 = i;
                    } else {
                        s16.u("Name is null");
                    }
                    i = 0;
                    i2 = i;
                }
                return new zzfd(string6, string7, string8, string9, arrayList, i2, parcel.readInt() == 0 ? Double.valueOf(parcel.readDouble()) : null, parcel.readInt() == 0 ? Double.valueOf(parcel.readDouble()) : null);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new zzff((Duration) parcel.readSerializable(), parcel.readInt());
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new zzfh(parcel.readInt(), parcel.readInt(), parcel.readInt());
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new zzfj(parcel.readInt(), parcel.readInt());
            default:
                return new zzfl(parcel.readString(), (zzcz) parcel.readParcelable(zzho.class.getClassLoader()), (zzcx) parcel.readParcelable(zzho.class.getClassLoader()));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zzdd[i];
            case 1:
                return new zzdf[i];
            case 2:
                return new zzdh[i];
            case 3:
                return new zzdj[i];
            case 4:
                return new zzdl[i];
            case 5:
                return new zzdn[i];
            case 6:
                return new zzdp[i];
            case 7:
                return new zzdr[i];
            case 8:
                return new zzdt[i];
            case 9:
                return new zzdv[i];
            case 10:
                return new zzdx[i];
            case 11:
                return new zzdz[i];
            case 12:
                return new zzeb[i];
            case 13:
                return new zzed[i];
            case 14:
                return new zzef[i];
            case 15:
                return new zzeh[i];
            case 16:
                return new zzej[i];
            case 17:
                return new zzel[i];
            case 18:
                return new zzen[i];
            case 19:
                return new zzep[i];
            case 20:
                return new zzer[i];
            case 21:
                return new zzet[i];
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new zzev[i];
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new zzez[i];
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new zzfb[i];
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new zzfd[i];
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new zzff[i];
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new zzfh[i];
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new zzfj[i];
            default:
                return new zzfl[i];
        }
    }
}
