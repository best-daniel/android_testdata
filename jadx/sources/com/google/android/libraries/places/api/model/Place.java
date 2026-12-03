package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.time.ZoneId;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Place implements Parcelable {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class BooleanPlaceAttributeValue implements Parcelable {
        public static final Parcelable.Creator<BooleanPlaceAttributeValue> CREATOR;
        public static final BooleanPlaceAttributeValue a;
        public static final BooleanPlaceAttributeValue b;
        public static final BooleanPlaceAttributeValue c;
        public static final /* synthetic */ BooleanPlaceAttributeValue[] d;

        static {
            BooleanPlaceAttributeValue booleanPlaceAttributeValue = new BooleanPlaceAttributeValue("UNKNOWN", 0);
            a = booleanPlaceAttributeValue;
            BooleanPlaceAttributeValue booleanPlaceAttributeValue2 = new BooleanPlaceAttributeValue("TRUE", 1);
            b = booleanPlaceAttributeValue2;
            BooleanPlaceAttributeValue booleanPlaceAttributeValue3 = new BooleanPlaceAttributeValue("FALSE", 2);
            c = booleanPlaceAttributeValue3;
            d = new BooleanPlaceAttributeValue[]{booleanPlaceAttributeValue, booleanPlaceAttributeValue2, booleanPlaceAttributeValue3};
            CREATOR = new k0();
        }

        public static BooleanPlaceAttributeValue valueOf(String str) {
            return (BooleanPlaceAttributeValue) Enum.valueOf(BooleanPlaceAttributeValue.class, str);
        }

        public static BooleanPlaceAttributeValue[] values() {
            return (BooleanPlaceAttributeValue[]) d.clone();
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
    public static final class BusinessStatus implements Parcelable {
        public static final Parcelable.Creator<BusinessStatus> CREATOR;
        public static final BusinessStatus a;
        public static final BusinessStatus b;
        public static final BusinessStatus c;
        public static final /* synthetic */ BusinessStatus[] d;

        static {
            BusinessStatus businessStatus = new BusinessStatus("OPERATIONAL", 0);
            a = businessStatus;
            BusinessStatus businessStatus2 = new BusinessStatus("CLOSED_TEMPORARILY", 1);
            b = businessStatus2;
            BusinessStatus businessStatus3 = new BusinessStatus("CLOSED_PERMANENTLY", 2);
            c = businessStatus3;
            d = new BusinessStatus[]{businessStatus, businessStatus2, businessStatus3};
            CREATOR = new l0();
        }

        public static BusinessStatus valueOf(String str) {
            return (BusinessStatus) Enum.valueOf(BusinessStatus.class, str);
        }

        public static BusinessStatus[] values() {
            return (BusinessStatus[]) d.clone();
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
    public static final class Field implements Parcelable {
        public static final Field A1;
        public static final Field A2;
        public static final Field B1;
        public static final Field B2;
        public static final Field C1;
        public static final Field C2;
        public static final Parcelable.Creator<Field> CREATOR;
        public static final Field D1;
        public static final Field D2;
        public static final Field E1;
        public static final Field E2;
        public static final Field F1;
        public static final Field F2;
        public static final Field G1;
        public static final Field G2;
        public static final Field H1;
        public static final Field H2;
        public static final Field I1;
        public static final /* synthetic */ Field[] I2;
        public static final Field J1;
        public static final Field K1;
        public static final Field L1;
        public static final Field M1;
        public static final Field N1;
        public static final Field O1;
        public static final Field P1;
        public static final Field Q1;
        public static final Field R1;
        public static final Field S1;
        public static final Field T1;
        public static final Field U1;
        public static final Field V1;
        public static final Field W1;
        public static final Field X;
        public static final Field X1;
        public static final Field Y;
        public static final Field Y1;
        public static final Field Z;
        public static final Field Z1;
        public static final Field a;
        public static final Field a2;
        public static final Field b;
        public static final Field b2;
        public static final Field c;
        public static final Field c2;
        public static final Field d;
        public static final Field d2;
        public static final Field e;
        public static final Field e2;
        public static final Field f;
        public static final Field f2;
        public static final Field g;
        public static final Field g2;
        public static final Field h2;
        public static final Field i2;
        public static final Field j2;
        public static final Field k2;
        public static final Field l2;
        public static final Field m2;
        public static final Field n2;
        public static final Field o2;
        public static final Field p2;
        public static final Field q2;
        public static final Field r2;
        public static final Field s2;
        public static final Field t2;
        public static final Field u2;
        public static final Field v2;
        public static final Field w2;
        public static final Field x2;
        public static final Field y1;
        public static final Field y2;
        public static final Field z1;
        public static final Field z2;

        static {
            Field field = new Field("ACCESSIBILITY_OPTIONS", 0);
            a = field;
            Field field2 = new Field("ADDRESS_COMPONENTS", 1);
            b = field2;
            Field field3 = new Field("ADDRESS_DESCRIPTOR", 2);
            c = field3;
            Field field4 = new Field("ADR_FORMAT_ADDRESS", 3);
            d = field4;
            Field field5 = new Field("ALLOWS_DOGS", 4);
            e = field5;
            Field field6 = new Field("BUSINESS_STATUS", 5);
            f = field6;
            Field field7 = new Field("CONSUMER_ALERT", 6);
            g = field7;
            Field field8 = new Field("CONTAINING_PLACES", 7);
            X = field8;
            Field field9 = new Field("CURBSIDE_PICKUP", 8);
            Y = field9;
            Field field10 = new Field("CURRENT_OPENING_HOURS", 9);
            Z = field10;
            Field field11 = new Field("CURRENT_SECONDARY_OPENING_HOURS", 10);
            y1 = field11;
            Field field12 = new Field("DELIVERY", 11);
            z1 = field12;
            Field field13 = new Field("DINE_IN", 12);
            A1 = field13;
            Field field14 = new Field("DISPLAY_NAME", 13);
            B1 = field14;
            Field field15 = new Field("EDITORIAL_SUMMARY", 14);
            C1 = field15;
            Field field16 = new Field("EV_CHARGE_AMENITY_SUMMARY", 15);
            D1 = field16;
            Field field17 = new Field("EV_CHARGE_OPTIONS", 16);
            E1 = field17;
            Field field18 = new Field("FORMATTED_ADDRESS", 17);
            F1 = field18;
            Field field19 = new Field("FUEL_OPTIONS", 18);
            G1 = field19;
            Field field20 = new Field("GENERATIVE_SUMMARY", 19);
            H1 = field20;
            Field field21 = new Field("GOOD_FOR_CHILDREN", 20);
            I1 = field21;
            Field field22 = new Field("GOOD_FOR_GROUPS", 21);
            J1 = field22;
            Field field23 = new Field("GOOD_FOR_WATCHING_SPORTS", 22);
            K1 = field23;
            Field field24 = new Field("GOOGLE_MAPS_LINKS", 23);
            L1 = field24;
            Field field25 = new Field("GOOGLE_MAPS_URI", 24);
            M1 = field25;
            Field field26 = new Field("ICON_BACKGROUND_COLOR", 25);
            N1 = field26;
            Field field27 = new Field("ICON_MASK_URL", 26);
            O1 = field27;
            Field field28 = new Field("ID", 27);
            P1 = field28;
            Field field29 = new Field("INTERNATIONAL_PHONE_NUMBER", 28);
            Q1 = field29;
            Field field30 = new Field("LIVE_MUSIC", 29);
            R1 = field30;
            Field field31 = new Field("LOCATION", 30);
            S1 = field31;
            Field field32 = new Field("MENU_FOR_CHILDREN", 31);
            T1 = field32;
            Field field33 = new Field("NATIONAL_PHONE_NUMBER", 32);
            U1 = field33;
            Field field34 = new Field("NEIGHBORHOOD_SUMMARY", 33);
            V1 = field34;
            Field field35 = new Field("OPENING_HOURS", 34);
            W1 = field35;
            Field field36 = new Field("OUTDOOR_SEATING", 35);
            X1 = field36;
            Field field37 = new Field("PARKING_OPTIONS", 36);
            Y1 = field37;
            Field field38 = new Field("PAYMENT_OPTIONS", 37);
            Z1 = field38;
            Field field39 = new Field("PLUS_CODE", 38);
            a2 = field39;
            Field field40 = new Field("POSTAL_ADDRESS", 39);
            b2 = field40;
            Field field41 = new Field("PRICE_LEVEL", 40);
            c2 = field41;
            Field field42 = new Field("PRICE_RANGE", 41);
            d2 = field42;
            Field field43 = new Field("PRIMARY_TYPE", 42);
            e2 = field43;
            Field field44 = new Field("PRIMARY_TYPE_DISPLAY_NAME", 43);
            f2 = field44;
            Field field45 = new Field("PURE_SERVICE_AREA_BUSINESS", 44);
            g2 = field45;
            Field field46 = new Field("RATING", 45);
            h2 = field46;
            Field field47 = new Field("RESERVABLE", 46);
            i2 = field47;
            Field field48 = new Field("RESOURCE_NAME", 47);
            j2 = field48;
            Field field49 = new Field("RESTROOM", 48);
            k2 = field49;
            Field field50 = new Field("REVIEW_SUMMARY", 49);
            l2 = field50;
            Field field51 = new Field("SECONDARY_OPENING_HOURS", 50);
            m2 = field51;
            Field field52 = new Field("SERVES_BEER", 51);
            n2 = field52;
            Field field53 = new Field("SERVES_BREAKFAST", 52);
            o2 = field53;
            Field field54 = new Field("SERVES_BRUNCH", 53);
            p2 = field54;
            Field field55 = new Field("SERVES_COCKTAILS", 54);
            q2 = field55;
            Field field56 = new Field("SERVES_COFFEE", 55);
            r2 = field56;
            Field field57 = new Field("SERVES_DESSERT", 56);
            s2 = field57;
            Field field58 = new Field("SERVES_DINNER", 57);
            t2 = field58;
            Field field59 = new Field("SERVES_LUNCH", 58);
            u2 = field59;
            Field field60 = new Field("SERVES_VEGETARIAN_FOOD", 59);
            v2 = field60;
            Field field61 = new Field("SERVES_WINE", 60);
            w2 = field61;
            Field field62 = new Field("SHORT_FORMATTED_ADDRESS", 61);
            x2 = field62;
            Field field63 = new Field("SUB_DESTINATIONS", 62);
            y2 = field63;
            Field field64 = new Field("TAKEOUT", 63);
            z2 = field64;
            Field field65 = new Field("TIME_ZONE", 64);
            A2 = field65;
            Field field66 = new Field("TYPES", 65);
            B2 = field66;
            Field field67 = new Field("USER_RATING_COUNT", 66);
            C2 = field67;
            Field field68 = new Field("UTC_OFFSET", 67);
            D2 = field68;
            Field field69 = new Field("VIEWPORT", 68);
            E2 = field69;
            Field field70 = new Field("WEBSITE_URI", 69);
            F2 = field70;
            Field field71 = new Field("PHOTO_METADATAS", 70);
            G2 = field71;
            Field field72 = new Field("REVIEWS", 71);
            H2 = field72;
            I2 = new Field[]{field, field2, field3, field4, field5, field6, field7, field8, field9, field10, field11, field12, field13, field14, field15, field16, field17, field18, field19, field20, field21, field22, field23, field24, field25, field26, field27, field28, field29, field30, field31, field32, field33, field34, field35, field36, field37, field38, field39, field40, field41, field42, field43, field44, field45, field46, field47, field48, field49, field50, field51, field52, field53, field54, field55, field56, field57, field58, field59, field60, field61, field62, field63, field64, field65, field66, field67, field68, field69, field70, field71, field72};
            CREATOR = new m0();
        }

        public static Field valueOf(String str) {
            return (Field) Enum.valueOf(Field.class, str);
        }

        public static Field[] values() {
            return (Field[]) I2.clone();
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

    public static r a() {
        r rVar = new r();
        BooleanPlaceAttributeValue booleanPlaceAttributeValue = BooleanPlaceAttributeValue.a;
        rVar.h = booleanPlaceAttributeValue;
        rVar.j = booleanPlaceAttributeValue;
        rVar.k = booleanPlaceAttributeValue;
        rVar.H = booleanPlaceAttributeValue;
        rVar.K = booleanPlaceAttributeValue;
        rVar.L = booleanPlaceAttributeValue;
        rVar.M = booleanPlaceAttributeValue;
        rVar.N = booleanPlaceAttributeValue;
        rVar.O = booleanPlaceAttributeValue;
        rVar.P = booleanPlaceAttributeValue;
        rVar.Q = booleanPlaceAttributeValue;
        rVar.R = booleanPlaceAttributeValue;
        rVar.b0 = booleanPlaceAttributeValue;
        rVar.c0 = booleanPlaceAttributeValue;
        rVar.d0 = booleanPlaceAttributeValue;
        rVar.e0 = booleanPlaceAttributeValue;
        rVar.f0 = booleanPlaceAttributeValue;
        rVar.g0 = booleanPlaceAttributeValue;
        rVar.h0 = booleanPlaceAttributeValue;
        rVar.i0 = booleanPlaceAttributeValue;
        rVar.j0 = booleanPlaceAttributeValue;
        rVar.k0 = booleanPlaceAttributeValue;
        rVar.l0 = booleanPlaceAttributeValue;
        rVar.o0 = booleanPlaceAttributeValue;
        return rVar;
    }

    public abstract EVChargeOptions A();

    public abstract List A0();

    public abstract BooleanPlaceAttributeValue B0();

    public abstract ZoneId C0();

    public abstract String D();

    public abstract Integer D0();

    public abstract FuelOptions E();

    public abstract Integer E0();

    public abstract GenerativeSummary F();

    public abstract LatLngBounds F0();

    public abstract BooleanPlaceAttributeValue G();

    public abstract Uri G0();

    public abstract BooleanPlaceAttributeValue H();

    public abstract r H0();

    public abstract BooleanPlaceAttributeValue I();

    public abstract GoogleMapsLinks J();

    public abstract Uri K();

    public abstract Integer L();

    public abstract String M();

    public abstract String N();

    public abstract String O();

    public abstract BooleanPlaceAttributeValue P();

    public abstract LatLng Q();

    public abstract BooleanPlaceAttributeValue R();

    public abstract String S();

    public abstract NeighborhoodSummary T();

    public abstract OpeningHours U();

    public abstract BooleanPlaceAttributeValue V();

    public abstract ParkingOptions W();

    public abstract PaymentOptions X();

    public abstract List Y();

    public abstract List Z();

    public abstract PlusCode a0();

    public abstract AccessibilityOptions b();

    public abstract PostalAddress b0();

    public abstract AddressComponents c();

    public abstract Integer c0();

    public abstract AddressDescriptor d();

    public abstract PriceRange d0();

    public abstract String e();

    public abstract String e0();

    public abstract BooleanPlaceAttributeValue f();

    public abstract String f0();

    public abstract List g();

    public abstract String g0();

    public abstract BooleanPlaceAttributeValue h0();

    public abstract Double i0();

    public abstract BusinessStatus j();

    public abstract BooleanPlaceAttributeValue j0();

    public abstract ConsumerAlert k();

    public abstract String k0();

    public abstract List l();

    public abstract BooleanPlaceAttributeValue l0();

    public abstract BooleanPlaceAttributeValue m();

    public abstract ReviewSummary m0();

    public abstract OpeningHours n();

    public abstract List n0();

    public abstract List o();

    public abstract List o0();

    public abstract BooleanPlaceAttributeValue p();

    public abstract BooleanPlaceAttributeValue p0();

    public abstract BooleanPlaceAttributeValue q();

    public abstract BooleanPlaceAttributeValue q0();

    public abstract String r();

    public abstract BooleanPlaceAttributeValue r0();

    public abstract BooleanPlaceAttributeValue s0();

    public abstract BooleanPlaceAttributeValue t0();

    public abstract BooleanPlaceAttributeValue u0();

    public abstract String v();

    public abstract BooleanPlaceAttributeValue v0();

    public abstract String w();

    public abstract BooleanPlaceAttributeValue w0();

    public abstract String x();

    public abstract BooleanPlaceAttributeValue x0();

    public abstract EvChargeAmenitySummary y();

    public abstract BooleanPlaceAttributeValue y0();

    public abstract String z0();
}
