package com.google.android.libraries.places.api.model;

import android.net.Uri;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.ch0;
import defpackage.qq6;
import defpackage.s16;
import java.time.ZoneId;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.libraries.places.api.model.$AutoValue_Place, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class C$AutoValue_Place extends Place {
    public final String A1;
    public final List A2;
    public final Integer B1;
    public final FuelOptions B2;
    public final String C1;
    public final Place.BooleanPlaceAttributeValue C2;
    public final String D1;
    public final GenerativeSummary D2;
    public final LatLng E1;
    public final EvChargeAmenitySummary E2;
    public final String F1;
    public final NeighborhoodSummary F2;
    public final String G1;
    public final ReviewSummary G2;
    public final String H1;
    public final GoogleMapsLinks H2;
    public final OpeningHours I1;
    public final List I2;
    public final String J1;
    public final ZoneId J2;
    public final String K1;
    public final AddressDescriptor K2;
    public final List L1;
    public final PostalAddress L2;
    public final List M1;
    public final List N1;
    public final PlusCode O1;
    public final Integer P1;
    public final PriceRange Q1;
    public final String R1;
    public final String S1;
    public final String T1;
    public final Double U1;
    public final Place.BooleanPlaceAttributeValue V1;
    public final List W1;
    public final Place.BooleanPlaceAttributeValue X;
    public final List X1;
    public final OpeningHours Y;
    public final Place.BooleanPlaceAttributeValue Y1;
    public final Place.BooleanPlaceAttributeValue Z;
    public final Place.BooleanPlaceAttributeValue Z1;
    public final String a;
    public final Place.BooleanPlaceAttributeValue a2;
    public final String b;
    public final Place.BooleanPlaceAttributeValue b2;
    public final String c;
    public final Place.BooleanPlaceAttributeValue c2;
    public final AddressComponents d;
    public final Place.BooleanPlaceAttributeValue d2;
    public final List e;
    public final Place.BooleanPlaceAttributeValue e2;
    public final Place.BusinessStatus f;
    public final Place.BooleanPlaceAttributeValue f2;
    public final ConsumerAlert g;
    public final Integer g2;
    public final Integer h2;
    public final LatLngBounds i2;
    public final Uri j2;
    public final Uri k2;
    public final AccessibilityOptions l2;
    public final ParkingOptions m2;
    public final PaymentOptions n2;
    public final EVChargeOptions o2;
    public final Place.BooleanPlaceAttributeValue p2;
    public final Place.BooleanPlaceAttributeValue q2;
    public final Place.BooleanPlaceAttributeValue r2;
    public final Place.BooleanPlaceAttributeValue s2;
    public final Place.BooleanPlaceAttributeValue t2;
    public final Place.BooleanPlaceAttributeValue u2;
    public final Place.BooleanPlaceAttributeValue v2;
    public final Place.BooleanPlaceAttributeValue w2;
    public final Place.BooleanPlaceAttributeValue x2;
    public final Place.BooleanPlaceAttributeValue y1;
    public final Place.BooleanPlaceAttributeValue y2;
    public final String z1;
    public final Place.BooleanPlaceAttributeValue z2;

    public C$AutoValue_Place(String str, String str2, String str3, AddressComponents addressComponents, List list, Place.BusinessStatus businessStatus, ConsumerAlert consumerAlert, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue, OpeningHours openingHours, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3, String str4, String str5, Integer num, String str6, String str7, LatLng latLng, String str8, String str9, String str10, OpeningHours openingHours2, String str11, String str12, List list2, List list3, List list4, PlusCode plusCode, Integer num2, PriceRange priceRange, String str13, String str14, String str15, Double d, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4, List list5, List list6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue5, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue6, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue7, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue8, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue9, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue10, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue11, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue12, Integer num3, Integer num4, LatLngBounds latLngBounds, Uri uri, Uri uri2, AccessibilityOptions accessibilityOptions, ParkingOptions parkingOptions, PaymentOptions paymentOptions, EVChargeOptions eVChargeOptions, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue13, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue14, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue15, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue16, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue17, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue18, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue19, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue20, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue21, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue22, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue23, List list7, FuelOptions fuelOptions, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue24, GenerativeSummary generativeSummary, EvChargeAmenitySummary evChargeAmenitySummary, NeighborhoodSummary neighborhoodSummary, ReviewSummary reviewSummary, GoogleMapsLinks googleMapsLinks, List list8, ZoneId zoneId, AddressDescriptor addressDescriptor, PostalAddress postalAddress) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = addressComponents;
        this.e = list;
        this.f = businessStatus;
        this.g = consumerAlert;
        if (booleanPlaceAttributeValue == null) {
            s16.u("Null curbsidePickup");
            throw null;
        }
        this.X = booleanPlaceAttributeValue;
        this.Y = openingHours;
        if (booleanPlaceAttributeValue2 == null) {
            s16.u("Null delivery");
            throw null;
        }
        this.Z = booleanPlaceAttributeValue2;
        if (booleanPlaceAttributeValue3 == null) {
            s16.u("Null dineIn");
            throw null;
        }
        this.y1 = booleanPlaceAttributeValue3;
        this.z1 = str4;
        this.A1 = str5;
        this.B1 = num;
        this.C1 = str6;
        this.D1 = str7;
        this.E1 = latLng;
        this.F1 = str8;
        this.G1 = str9;
        this.H1 = str10;
        this.I1 = openingHours2;
        this.J1 = str11;
        this.K1 = str12;
        this.L1 = list2;
        this.M1 = list3;
        this.N1 = list4;
        this.O1 = plusCode;
        this.P1 = num2;
        this.Q1 = priceRange;
        this.R1 = str13;
        this.S1 = str14;
        this.T1 = str15;
        this.U1 = d;
        if (booleanPlaceAttributeValue4 == null) {
            s16.u("Null reservable");
            throw null;
        }
        this.V1 = booleanPlaceAttributeValue4;
        this.W1 = list5;
        this.X1 = list6;
        if (booleanPlaceAttributeValue5 == null) {
            s16.u("Null servesBeer");
            throw null;
        }
        this.Y1 = booleanPlaceAttributeValue5;
        if (booleanPlaceAttributeValue6 == null) {
            s16.u("Null servesBreakfast");
            throw null;
        }
        this.Z1 = booleanPlaceAttributeValue6;
        if (booleanPlaceAttributeValue7 == null) {
            s16.u("Null servesBrunch");
            throw null;
        }
        this.a2 = booleanPlaceAttributeValue7;
        if (booleanPlaceAttributeValue8 == null) {
            s16.u("Null servesDinner");
            throw null;
        }
        this.b2 = booleanPlaceAttributeValue8;
        if (booleanPlaceAttributeValue9 == null) {
            s16.u("Null servesLunch");
            throw null;
        }
        this.c2 = booleanPlaceAttributeValue9;
        if (booleanPlaceAttributeValue10 == null) {
            s16.u("Null servesVegetarianFood");
            throw null;
        }
        this.d2 = booleanPlaceAttributeValue10;
        if (booleanPlaceAttributeValue11 == null) {
            s16.u("Null servesWine");
            throw null;
        }
        this.e2 = booleanPlaceAttributeValue11;
        if (booleanPlaceAttributeValue12 == null) {
            s16.u("Null takeout");
            throw null;
        }
        this.f2 = booleanPlaceAttributeValue12;
        this.g2 = num3;
        this.h2 = num4;
        this.i2 = latLngBounds;
        this.j2 = uri;
        this.k2 = uri2;
        this.l2 = accessibilityOptions;
        this.m2 = parkingOptions;
        this.n2 = paymentOptions;
        this.o2 = eVChargeOptions;
        if (booleanPlaceAttributeValue13 == null) {
            s16.u("Null outdoorSeating");
            throw null;
        }
        this.p2 = booleanPlaceAttributeValue13;
        if (booleanPlaceAttributeValue14 == null) {
            s16.u("Null liveMusic");
            throw null;
        }
        this.q2 = booleanPlaceAttributeValue14;
        if (booleanPlaceAttributeValue15 == null) {
            s16.u("Null menuForChildren");
            throw null;
        }
        this.r2 = booleanPlaceAttributeValue15;
        if (booleanPlaceAttributeValue16 == null) {
            s16.u("Null servesCocktails");
            throw null;
        }
        this.s2 = booleanPlaceAttributeValue16;
        if (booleanPlaceAttributeValue17 == null) {
            s16.u("Null servesDessert");
            throw null;
        }
        this.t2 = booleanPlaceAttributeValue17;
        if (booleanPlaceAttributeValue18 == null) {
            s16.u("Null servesCoffee");
            throw null;
        }
        this.u2 = booleanPlaceAttributeValue18;
        if (booleanPlaceAttributeValue19 == null) {
            s16.u("Null goodForChildren");
            throw null;
        }
        this.v2 = booleanPlaceAttributeValue19;
        if (booleanPlaceAttributeValue20 == null) {
            s16.u("Null allowsDogs");
            throw null;
        }
        this.w2 = booleanPlaceAttributeValue20;
        if (booleanPlaceAttributeValue21 == null) {
            s16.u("Null restroom");
            throw null;
        }
        this.x2 = booleanPlaceAttributeValue21;
        if (booleanPlaceAttributeValue22 == null) {
            s16.u("Null goodForGroups");
            throw null;
        }
        this.y2 = booleanPlaceAttributeValue22;
        if (booleanPlaceAttributeValue23 == null) {
            s16.u("Null goodForWatchingSports");
            throw null;
        }
        this.z2 = booleanPlaceAttributeValue23;
        this.A2 = list7;
        this.B2 = fuelOptions;
        if (booleanPlaceAttributeValue24 == null) {
            s16.u("Null pureServiceAreaBusiness");
            throw null;
        }
        this.C2 = booleanPlaceAttributeValue24;
        this.D2 = generativeSummary;
        this.E2 = evChargeAmenitySummary;
        this.F2 = neighborhoodSummary;
        this.G2 = reviewSummary;
        this.H2 = googleMapsLinks;
        this.I2 = list8;
        this.J2 = zoneId;
        this.K2 = addressDescriptor;
        this.L2 = postalAddress;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final EVChargeOptions A() {
        return this.o2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List A0() {
        return this.A2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue B0() {
        return this.f2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final ZoneId C0() {
        return this.J2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String D() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Integer D0() {
        return this.g2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final FuelOptions E() {
        return this.B2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Integer E0() {
        return this.h2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final GenerativeSummary F() {
        return this.D2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final LatLngBounds F0() {
        return this.i2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue G() {
        return this.v2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Uri G0() {
        return this.j2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue H() {
        return this.y2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final r H0() {
        r rVar = new r();
        rVar.a = this.a;
        rVar.b = this.b;
        rVar.c = this.c;
        rVar.d = this.d;
        rVar.e = this.e;
        rVar.f = this.f;
        rVar.g = this.g;
        rVar.h = this.X;
        rVar.i = this.Y;
        rVar.j = this.Z;
        rVar.k = this.y1;
        rVar.l = this.z1;
        rVar.m = this.A1;
        rVar.n = this.B1;
        rVar.o = this.C1;
        rVar.p = this.D1;
        rVar.q = this.E1;
        rVar.r = this.F1;
        rVar.s = this.G1;
        rVar.t = this.H1;
        rVar.u = this.I1;
        rVar.v = this.J1;
        rVar.w = this.K1;
        rVar.x = this.L1;
        rVar.y = this.M1;
        rVar.z = this.N1;
        rVar.A = this.O1;
        rVar.B = this.P1;
        rVar.C = this.Q1;
        rVar.D = this.R1;
        rVar.E = this.S1;
        rVar.F = this.T1;
        rVar.G = this.U1;
        rVar.H = this.V1;
        rVar.I = this.W1;
        rVar.J = this.X1;
        rVar.K = this.Y1;
        rVar.L = this.Z1;
        rVar.M = this.a2;
        rVar.N = this.b2;
        rVar.O = this.c2;
        rVar.P = this.d2;
        rVar.Q = this.e2;
        rVar.R = this.f2;
        rVar.S = this.g2;
        rVar.T = this.h2;
        rVar.U = this.i2;
        rVar.V = this.j2;
        rVar.W = this.k2;
        rVar.X = this.l2;
        rVar.Y = this.m2;
        rVar.Z = this.n2;
        rVar.a0 = this.o2;
        rVar.b0 = this.p2;
        rVar.c0 = this.q2;
        rVar.d0 = this.r2;
        rVar.e0 = this.s2;
        rVar.f0 = this.t2;
        rVar.g0 = this.u2;
        rVar.h0 = this.v2;
        rVar.i0 = this.w2;
        rVar.j0 = this.x2;
        rVar.k0 = this.y2;
        rVar.l0 = this.z2;
        rVar.m0 = this.A2;
        rVar.n0 = this.B2;
        rVar.o0 = this.C2;
        rVar.p0 = this.D2;
        rVar.q0 = this.E2;
        rVar.r0 = this.F2;
        rVar.s0 = this.G2;
        rVar.t0 = this.H2;
        rVar.u0 = this.I2;
        rVar.v0 = this.J2;
        rVar.w0 = this.K2;
        rVar.x0 = this.L2;
        return rVar;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue I() {
        return this.z2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final GoogleMapsLinks J() {
        return this.H2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Uri K() {
        return this.k2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Integer L() {
        return this.B1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String M() {
        return this.C1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String N() {
        return this.D1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String O() {
        return this.J1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue P() {
        return this.q2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final LatLng Q() {
        return this.E1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue R() {
        return this.r2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String S() {
        return this.K1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final NeighborhoodSummary T() {
        return this.F2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final OpeningHours U() {
        return this.I1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue V() {
        return this.p2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final ParkingOptions W() {
        return this.m2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final PaymentOptions X() {
        return this.n2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List Y() {
        return this.L1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List Z() {
        return this.N1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final PlusCode a0() {
        return this.O1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final AccessibilityOptions b() {
        return this.l2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final PostalAddress b0() {
        return this.L2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final AddressComponents c() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Integer c0() {
        return this.P1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final AddressDescriptor d() {
        return this.K2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final PriceRange d0() {
        return this.Q1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String e() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String e0() {
        return this.R1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Place)) {
            return false;
        }
        Place place = (Place) obj;
        String str = this.a;
        if (str == null) {
            if (place.D() != null) {
                return false;
            }
        } else if (!str.equals(place.D())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (place.z0() != null) {
                return false;
            }
        } else if (!str2.equals(place.z0())) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null) {
            if (place.e() != null) {
                return false;
            }
        } else if (!str3.equals(place.e())) {
            return false;
        }
        AddressComponents addressComponents = this.d;
        if (addressComponents == null) {
            if (place.c() != null) {
                return false;
            }
        } else if (!addressComponents.equals(place.c())) {
            return false;
        }
        List list = this.e;
        if (list == null) {
            if (place.g() != null) {
                return false;
            }
        } else if (!list.equals(place.g())) {
            return false;
        }
        Place.BusinessStatus businessStatus = this.f;
        if (businessStatus == null) {
            if (place.j() != null) {
                return false;
            }
        } else if (!businessStatus.equals(place.j())) {
            return false;
        }
        ConsumerAlert consumerAlert = this.g;
        if (consumerAlert == null) {
            if (place.k() != null) {
                return false;
            }
        } else if (!consumerAlert.equals(place.k())) {
            return false;
        }
        if (!this.X.equals(place.m())) {
            return false;
        }
        OpeningHours openingHours = this.Y;
        if (openingHours == null) {
            if (place.n() != null) {
                return false;
            }
        } else if (!openingHours.equals(place.n())) {
            return false;
        }
        if (!this.Z.equals(place.p()) || !this.y1.equals(place.q())) {
            return false;
        }
        String str4 = this.z1;
        if (str4 == null) {
            if (place.w() != null) {
                return false;
            }
        } else if (!str4.equals(place.w())) {
            return false;
        }
        String str5 = this.A1;
        if (str5 == null) {
            if (place.x() != null) {
                return false;
            }
        } else if (!str5.equals(place.x())) {
            return false;
        }
        Integer num = this.B1;
        if (num == null) {
            if (place.L() != null) {
                return false;
            }
        } else if (!num.equals(place.L())) {
            return false;
        }
        String str6 = this.C1;
        if (str6 == null) {
            if (place.M() != null) {
                return false;
            }
        } else if (!str6.equals(place.M())) {
            return false;
        }
        String str7 = this.D1;
        if (str7 == null) {
            if (place.N() != null) {
                return false;
            }
        } else if (!str7.equals(place.N())) {
            return false;
        }
        LatLng latLng = this.E1;
        if (latLng == null) {
            if (place.Q() != null) {
                return false;
            }
        } else if (!latLng.equals(place.Q())) {
            return false;
        }
        String str8 = this.F1;
        if (str8 == null) {
            if (place.r() != null) {
                return false;
            }
        } else if (!str8.equals(place.r())) {
            return false;
        }
        String str9 = this.G1;
        if (str9 == null) {
            if (place.v() != null) {
                return false;
            }
        } else if (!str9.equals(place.v())) {
            return false;
        }
        String str10 = this.H1;
        if (str10 == null) {
            if (place.k0() != null) {
                return false;
            }
        } else if (!str10.equals(place.k0())) {
            return false;
        }
        OpeningHours openingHours2 = this.I1;
        if (openingHours2 == null) {
            if (place.U() != null) {
                return false;
            }
        } else if (!openingHours2.equals(place.U())) {
            return false;
        }
        String str11 = this.J1;
        if (str11 == null) {
            if (place.O() != null) {
                return false;
            }
        } else if (!str11.equals(place.O())) {
            return false;
        }
        String str12 = this.K1;
        if (str12 == null) {
            if (place.S() != null) {
                return false;
            }
        } else if (!str12.equals(place.S())) {
            return false;
        }
        List list2 = this.L1;
        if (list2 == null) {
            if (place.Y() != null) {
                return false;
            }
        } else if (!list2.equals(place.Y())) {
            return false;
        }
        List list3 = this.M1;
        if (list3 == null) {
            if (place.n0() != null) {
                return false;
            }
        } else if (!list3.equals(place.n0())) {
            return false;
        }
        List list4 = this.N1;
        if (list4 == null) {
            if (place.Z() != null) {
                return false;
            }
        } else if (!list4.equals(place.Z())) {
            return false;
        }
        PlusCode plusCode = this.O1;
        if (plusCode == null) {
            if (place.a0() != null) {
                return false;
            }
        } else if (!plusCode.equals(place.a0())) {
            return false;
        }
        Integer num2 = this.P1;
        if (num2 == null) {
            if (place.c0() != null) {
                return false;
            }
        } else if (!num2.equals(place.c0())) {
            return false;
        }
        PriceRange priceRange = this.Q1;
        if (priceRange == null) {
            if (place.d0() != null) {
                return false;
            }
        } else if (!priceRange.equals(place.d0())) {
            return false;
        }
        String str13 = this.R1;
        if (str13 == null) {
            if (place.e0() != null) {
                return false;
            }
        } else if (!str13.equals(place.e0())) {
            return false;
        }
        String str14 = this.S1;
        if (str14 == null) {
            if (place.f0() != null) {
                return false;
            }
        } else if (!str14.equals(place.f0())) {
            return false;
        }
        String str15 = this.T1;
        if (str15 == null) {
            if (place.g0() != null) {
                return false;
            }
        } else if (!str15.equals(place.g0())) {
            return false;
        }
        Double d = this.U1;
        if (d == null) {
            if (place.i0() != null) {
                return false;
            }
        } else if (!d.equals(place.i0())) {
            return false;
        }
        if (!this.V1.equals(place.j0())) {
            return false;
        }
        List list5 = this.W1;
        if (list5 == null) {
            if (place.o0() != null) {
                return false;
            }
        } else if (!list5.equals(place.o0())) {
            return false;
        }
        List list6 = this.X1;
        if (list6 == null) {
            if (place.o() != null) {
                return false;
            }
        } else if (!list6.equals(place.o())) {
            return false;
        }
        if (!this.Y1.equals(place.p0()) || !this.Z1.equals(place.q0()) || !this.a2.equals(place.r0()) || !this.b2.equals(place.v0()) || !this.c2.equals(place.w0()) || !this.d2.equals(place.x0()) || !this.e2.equals(place.y0()) || !this.f2.equals(place.B0())) {
            return false;
        }
        Integer num3 = this.g2;
        if (num3 == null) {
            if (place.D0() != null) {
                return false;
            }
        } else if (!num3.equals(place.D0())) {
            return false;
        }
        Integer num4 = this.h2;
        if (num4 == null) {
            if (place.E0() != null) {
                return false;
            }
        } else if (!num4.equals(place.E0())) {
            return false;
        }
        LatLngBounds latLngBounds = this.i2;
        if (latLngBounds == null) {
            if (place.F0() != null) {
                return false;
            }
        } else if (!latLngBounds.equals(place.F0())) {
            return false;
        }
        Uri uri = this.j2;
        if (uri == null) {
            if (place.G0() != null) {
                return false;
            }
        } else if (!uri.equals(place.G0())) {
            return false;
        }
        Uri uri2 = this.k2;
        if (uri2 == null) {
            if (place.K() != null) {
                return false;
            }
        } else if (!uri2.equals(place.K())) {
            return false;
        }
        AccessibilityOptions accessibilityOptions = this.l2;
        if (accessibilityOptions == null) {
            if (place.b() != null) {
                return false;
            }
        } else if (!accessibilityOptions.equals(place.b())) {
            return false;
        }
        ParkingOptions parkingOptions = this.m2;
        if (parkingOptions == null) {
            if (place.W() != null) {
                return false;
            }
        } else if (!parkingOptions.equals(place.W())) {
            return false;
        }
        PaymentOptions paymentOptions = this.n2;
        if (paymentOptions == null) {
            if (place.X() != null) {
                return false;
            }
        } else if (!paymentOptions.equals(place.X())) {
            return false;
        }
        EVChargeOptions eVChargeOptions = this.o2;
        if (eVChargeOptions == null) {
            if (place.A() != null) {
                return false;
            }
        } else if (!eVChargeOptions.equals(place.A())) {
            return false;
        }
        if (!this.p2.equals(place.V()) || !this.q2.equals(place.P()) || !this.r2.equals(place.R()) || !this.s2.equals(place.s0()) || !this.t2.equals(place.u0()) || !this.u2.equals(place.t0()) || !this.v2.equals(place.G()) || !this.w2.equals(place.f()) || !this.x2.equals(place.l0()) || !this.y2.equals(place.H()) || !this.z2.equals(place.I())) {
            return false;
        }
        List list7 = this.A2;
        if (list7 == null) {
            if (place.A0() != null) {
                return false;
            }
        } else if (!list7.equals(place.A0())) {
            return false;
        }
        FuelOptions fuelOptions = this.B2;
        if (fuelOptions == null) {
            if (place.E() != null) {
                return false;
            }
        } else if (!fuelOptions.equals(place.E())) {
            return false;
        }
        if (!this.C2.equals(place.h0())) {
            return false;
        }
        GenerativeSummary generativeSummary = this.D2;
        if (generativeSummary == null) {
            if (place.F() != null) {
                return false;
            }
        } else if (!generativeSummary.equals(place.F())) {
            return false;
        }
        EvChargeAmenitySummary evChargeAmenitySummary = this.E2;
        if (evChargeAmenitySummary == null) {
            if (place.y() != null) {
                return false;
            }
        } else if (!evChargeAmenitySummary.equals(place.y())) {
            return false;
        }
        NeighborhoodSummary neighborhoodSummary = this.F2;
        if (neighborhoodSummary == null) {
            if (place.T() != null) {
                return false;
            }
        } else if (!neighborhoodSummary.equals(place.T())) {
            return false;
        }
        ReviewSummary reviewSummary = this.G2;
        if (reviewSummary == null) {
            if (place.m0() != null) {
                return false;
            }
        } else if (!reviewSummary.equals(place.m0())) {
            return false;
        }
        GoogleMapsLinks googleMapsLinks = this.H2;
        if (googleMapsLinks == null) {
            if (place.J() != null) {
                return false;
            }
        } else if (!googleMapsLinks.equals(place.J())) {
            return false;
        }
        List list8 = this.I2;
        if (list8 == null) {
            if (place.l() != null) {
                return false;
            }
        } else if (!list8.equals(place.l())) {
            return false;
        }
        ZoneId zoneId = this.J2;
        if (zoneId == null) {
            if (place.C0() != null) {
                return false;
            }
        } else if (!zoneId.equals(place.C0())) {
            return false;
        }
        AddressDescriptor addressDescriptor = this.K2;
        if (addressDescriptor == null) {
            if (place.d() != null) {
                return false;
            }
        } else if (!addressDescriptor.equals(place.d())) {
            return false;
        }
        PostalAddress postalAddress = this.L2;
        if (postalAddress == null) {
            return place.b0() == null;
        }
        return postalAddress.equals(place.b0());
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue f() {
        return this.w2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String f0() {
        return this.S1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List g() {
        return this.e;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String g0() {
        return this.T1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue h0() {
        return this.C2;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        String str3 = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        AddressComponents addressComponents = this.d;
        int iHashCode4 = (iHashCode3 ^ (addressComponents == null ? 0 : addressComponents.hashCode())) * 1000003;
        List list = this.e;
        int iHashCode5 = (iHashCode4 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        Place.BusinessStatus businessStatus = this.f;
        int iHashCode6 = (iHashCode5 ^ (businessStatus == null ? 0 : businessStatus.hashCode())) * 1000003;
        ConsumerAlert consumerAlert = this.g;
        int iHashCode7 = (((iHashCode6 ^ (consumerAlert == null ? 0 : consumerAlert.hashCode())) * 1000003) ^ this.X.hashCode()) * 1000003;
        OpeningHours openingHours = this.Y;
        int iHashCode8 = (((((iHashCode7 ^ (openingHours == null ? 0 : openingHours.hashCode())) * 1000003) ^ this.Z.hashCode()) * 1000003) ^ this.y1.hashCode()) * 1000003;
        String str4 = this.z1;
        int iHashCode9 = (iHashCode8 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.A1;
        int iHashCode10 = (iHashCode9 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        Integer num = this.B1;
        int iHashCode11 = (iHashCode10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str6 = this.C1;
        int iHashCode12 = (iHashCode11 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.D1;
        int iHashCode13 = (iHashCode12 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        LatLng latLng = this.E1;
        int iHashCode14 = (iHashCode13 ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003;
        String str8 = this.F1;
        int iHashCode15 = (iHashCode14 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.G1;
        int iHashCode16 = (iHashCode15 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.H1;
        int iHashCode17 = (iHashCode16 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        OpeningHours openingHours2 = this.I1;
        int iHashCode18 = (iHashCode17 ^ (openingHours2 == null ? 0 : openingHours2.hashCode())) * 1000003;
        String str11 = this.J1;
        int iHashCode19 = (iHashCode18 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
        String str12 = this.K1;
        int iHashCode20 = (iHashCode19 ^ (str12 == null ? 0 : str12.hashCode())) * 1000003;
        List list2 = this.L1;
        int iHashCode21 = (iHashCode20 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        List list3 = this.M1;
        int iHashCode22 = (iHashCode21 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
        List list4 = this.N1;
        int iHashCode23 = (iHashCode22 ^ (list4 == null ? 0 : list4.hashCode())) * 1000003;
        PlusCode plusCode = this.O1;
        int iHashCode24 = (iHashCode23 ^ (plusCode == null ? 0 : plusCode.hashCode())) * 1000003;
        Integer num2 = this.P1;
        int iHashCode25 = (iHashCode24 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        PriceRange priceRange = this.Q1;
        int iHashCode26 = (iHashCode25 ^ (priceRange == null ? 0 : priceRange.hashCode())) * 1000003;
        String str13 = this.R1;
        int iHashCode27 = (iHashCode26 ^ (str13 == null ? 0 : str13.hashCode())) * 1000003;
        String str14 = this.S1;
        int iHashCode28 = (iHashCode27 ^ (str14 == null ? 0 : str14.hashCode())) * 1000003;
        String str15 = this.T1;
        int iHashCode29 = (iHashCode28 ^ (str15 == null ? 0 : str15.hashCode())) * 1000003;
        Double d = this.U1;
        int iHashCode30 = (((iHashCode29 ^ (d == null ? 0 : d.hashCode())) * 1000003) ^ this.V1.hashCode()) * 1000003;
        List list5 = this.W1;
        int iHashCode31 = (iHashCode30 ^ (list5 == null ? 0 : list5.hashCode())) * 1000003;
        List list6 = this.X1;
        int iHashCode32 = (((((((((((((((((iHashCode31 ^ (list6 == null ? 0 : list6.hashCode())) * 1000003) ^ this.Y1.hashCode()) * 1000003) ^ this.Z1.hashCode()) * 1000003) ^ this.a2.hashCode()) * 1000003) ^ this.b2.hashCode()) * 1000003) ^ this.c2.hashCode()) * 1000003) ^ this.d2.hashCode()) * 1000003) ^ this.e2.hashCode()) * 1000003) ^ this.f2.hashCode()) * 1000003;
        Integer num3 = this.g2;
        int iHashCode33 = (iHashCode32 ^ (num3 == null ? 0 : num3.hashCode())) * 1000003;
        Integer num4 = this.h2;
        int iHashCode34 = (iHashCode33 ^ (num4 == null ? 0 : num4.hashCode())) * 1000003;
        LatLngBounds latLngBounds = this.i2;
        int iHashCode35 = (iHashCode34 ^ (latLngBounds == null ? 0 : latLngBounds.hashCode())) * 1000003;
        Uri uri = this.j2;
        int iHashCode36 = (iHashCode35 ^ (uri == null ? 0 : uri.hashCode())) * 1000003;
        Uri uri2 = this.k2;
        int iHashCode37 = (iHashCode36 ^ (uri2 == null ? 0 : uri2.hashCode())) * 1000003;
        AccessibilityOptions accessibilityOptions = this.l2;
        int iHashCode38 = (iHashCode37 ^ (accessibilityOptions == null ? 0 : accessibilityOptions.hashCode())) * 1000003;
        ParkingOptions parkingOptions = this.m2;
        int iHashCode39 = (iHashCode38 ^ (parkingOptions == null ? 0 : parkingOptions.hashCode())) * 1000003;
        PaymentOptions paymentOptions = this.n2;
        int iHashCode40 = (iHashCode39 ^ (paymentOptions == null ? 0 : paymentOptions.hashCode())) * 1000003;
        EVChargeOptions eVChargeOptions = this.o2;
        int iHashCode41 = (((((((((((((((((((((((iHashCode40 ^ (eVChargeOptions == null ? 0 : eVChargeOptions.hashCode())) * 1000003) ^ this.p2.hashCode()) * 1000003) ^ this.q2.hashCode()) * 1000003) ^ this.r2.hashCode()) * 1000003) ^ this.s2.hashCode()) * 1000003) ^ this.t2.hashCode()) * 1000003) ^ this.u2.hashCode()) * 1000003) ^ this.v2.hashCode()) * 1000003) ^ this.w2.hashCode()) * 1000003) ^ this.x2.hashCode()) * 1000003) ^ this.y2.hashCode()) * 1000003) ^ this.z2.hashCode()) * 1000003;
        List list7 = this.A2;
        int iHashCode42 = (iHashCode41 ^ (list7 == null ? 0 : list7.hashCode())) * 1000003;
        FuelOptions fuelOptions = this.B2;
        int iHashCode43 = (((iHashCode42 ^ (fuelOptions == null ? 0 : fuelOptions.hashCode())) * 1000003) ^ this.C2.hashCode()) * 1000003;
        GenerativeSummary generativeSummary = this.D2;
        int iHashCode44 = (iHashCode43 ^ (generativeSummary == null ? 0 : generativeSummary.hashCode())) * 1000003;
        EvChargeAmenitySummary evChargeAmenitySummary = this.E2;
        int iHashCode45 = (iHashCode44 ^ (evChargeAmenitySummary == null ? 0 : evChargeAmenitySummary.hashCode())) * 1000003;
        NeighborhoodSummary neighborhoodSummary = this.F2;
        int iHashCode46 = (iHashCode45 ^ (neighborhoodSummary == null ? 0 : neighborhoodSummary.hashCode())) * 1000003;
        ReviewSummary reviewSummary = this.G2;
        int iHashCode47 = (iHashCode46 ^ (reviewSummary == null ? 0 : reviewSummary.hashCode())) * 1000003;
        GoogleMapsLinks googleMapsLinks = this.H2;
        int iHashCode48 = (iHashCode47 ^ (googleMapsLinks == null ? 0 : googleMapsLinks.hashCode())) * 1000003;
        List list8 = this.I2;
        int iHashCode49 = (iHashCode48 ^ (list8 == null ? 0 : list8.hashCode())) * 1000003;
        ZoneId zoneId = this.J2;
        int iHashCode50 = (iHashCode49 ^ (zoneId == null ? 0 : zoneId.hashCode())) * 1000003;
        AddressDescriptor addressDescriptor = this.K2;
        int iHashCode51 = (iHashCode50 ^ (addressDescriptor == null ? 0 : addressDescriptor.hashCode())) * 1000003;
        PostalAddress postalAddress = this.L2;
        return iHashCode51 ^ (postalAddress != null ? postalAddress.hashCode() : 0);
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Double i0() {
        return this.U1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BusinessStatus j() {
        return this.f;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue j0() {
        return this.V1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final ConsumerAlert k() {
        return this.g;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String k0() {
        return this.H1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List l() {
        return this.I2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue l0() {
        return this.x2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue m() {
        return this.X;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final ReviewSummary m0() {
        return this.G2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final OpeningHours n() {
        return this.Y;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List n0() {
        return this.M1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List o() {
        return this.X1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final List o0() {
        return this.W1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue p() {
        return this.Z;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue p0() {
        return this.Y1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue q() {
        return this.y1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue q0() {
        return this.Z1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String r() {
        return this.F1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue r0() {
        return this.a2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue s0() {
        return this.s2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue t0() {
        return this.u2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.d);
        String strValueOf2 = String.valueOf(this.e);
        String strValueOf3 = String.valueOf(this.f);
        String strValueOf4 = String.valueOf(this.g);
        String string = this.X.toString();
        String strValueOf5 = String.valueOf(this.Y);
        String string2 = this.Z.toString();
        String string3 = this.y1.toString();
        String strValueOf6 = String.valueOf(this.E1);
        String strValueOf7 = String.valueOf(this.I1);
        String strValueOf8 = String.valueOf(this.L1);
        String strValueOf9 = String.valueOf(this.M1);
        String strValueOf10 = String.valueOf(this.N1);
        String strValueOf11 = String.valueOf(this.O1);
        String strValueOf12 = String.valueOf(this.Q1);
        String string4 = this.V1.toString();
        String strValueOf13 = String.valueOf(this.W1);
        String strValueOf14 = String.valueOf(this.X1);
        String string5 = this.Y1.toString();
        String string6 = this.Z1.toString();
        String string7 = this.a2.toString();
        String string8 = this.b2.toString();
        String string9 = this.c2.toString();
        String string10 = this.d2.toString();
        String string11 = this.e2.toString();
        String string12 = this.f2.toString();
        String strValueOf15 = String.valueOf(this.i2);
        String strValueOf16 = String.valueOf(this.j2);
        String strValueOf17 = String.valueOf(this.k2);
        String strValueOf18 = String.valueOf(this.l2);
        String strValueOf19 = String.valueOf(this.m2);
        String strValueOf20 = String.valueOf(this.n2);
        String strValueOf21 = String.valueOf(this.o2);
        String string13 = this.p2.toString();
        String string14 = this.q2.toString();
        String string15 = this.r2.toString();
        String string16 = this.s2.toString();
        String string17 = this.t2.toString();
        String string18 = this.u2.toString();
        String string19 = this.v2.toString();
        String string20 = this.w2.toString();
        String string21 = this.x2.toString();
        String string22 = this.y2.toString();
        String string23 = this.z2.toString();
        String strValueOf22 = String.valueOf(this.A2);
        String strValueOf23 = String.valueOf(this.B2);
        String string24 = this.C2.toString();
        String strValueOf24 = String.valueOf(this.D2);
        String strValueOf25 = String.valueOf(this.E2);
        String strValueOf26 = String.valueOf(this.F2);
        String strValueOf27 = String.valueOf(this.G2);
        String strValueOf28 = String.valueOf(this.H2);
        String strValueOf29 = String.valueOf(this.I2);
        String strValueOf30 = String.valueOf(this.J2);
        String strValueOf31 = String.valueOf(this.K2);
        String strValueOf32 = String.valueOf(this.L2);
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.c;
        int iA = ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(length2 + length + 47 + 19, 20, String.valueOf(str3)), 15, strValueOf), 17, strValueOf2), 16, strValueOf3), 17, strValueOf4), 22, string), 11, strValueOf5), 9, string2);
        int length3 = string3.length();
        String str4 = this.z1;
        int length4 = String.valueOf(str4).length() + iA + length3 + 19;
        String str5 = this.A1;
        int length5 = String.valueOf(str5).length();
        Integer num = this.B1;
        int i = length4 + 31 + length5 + 22;
        int length6 = String.valueOf(num).length();
        String str6 = this.C1;
        int length7 = String.valueOf(str6).length();
        String str7 = this.D1;
        int iA2 = ch0.a(i + length6 + 14 + length7 + 5, 11, String.valueOf(str7));
        int length8 = strValueOf6.length();
        String str8 = this.F1;
        int i2 = iA2 + length8 + 14;
        int length9 = String.valueOf(str8).length();
        String str9 = this.G1;
        int iA3 = ch0.a(i2 + length9 + 26, 15, String.valueOf(str9));
        String str10 = this.H1;
        int length10 = String.valueOf(str10).length() + iA3 + 15;
        int length11 = strValueOf7.length();
        String str11 = this.J1;
        int iA4 = ch0.a(length10 + length11 + 27, 22, String.valueOf(str11));
        String str12 = this.K1;
        int iA5 = ch0.a(ch0.a(ch0.a(String.valueOf(str12).length() + iA4 + 17, 10, strValueOf8), 13, strValueOf9), 11, strValueOf10);
        int length12 = strValueOf11.length();
        Integer num2 = this.P1;
        int iA6 = ch0.a(iA5 + length12 + 13, 13, String.valueOf(num2));
        int length13 = strValueOf12.length();
        String str13 = this.R1;
        int i3 = iA6 + length13 + 14;
        int length14 = String.valueOf(str13).length();
        String str14 = this.S1;
        int i4 = i3 + length14 + 25;
        int length15 = String.valueOf(str14).length();
        String str15 = this.T1;
        int iA7 = ch0.a(i4 + length15 + 37, 9, String.valueOf(str15));
        Double d = this.U1;
        int iA8 = ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(String.valueOf(d).length() + iA7 + 13, 24, string4), 31, strValueOf13), 13, strValueOf14), 18, string5), 15, string6), 15, string7);
        int length16 = string8.length();
        int iA9 = ch0.a(ch0.a(ch0.a(iA8 + length16 + 14 + string9.length() + 23, 13, string10), 10, string11), 18, string12);
        Integer num3 = this.g2;
        int length17 = String.valueOf(num3).length() + iA9 + 19;
        Integer num4 = this.h2;
        StringBuilder sb = new StringBuilder(strValueOf32.length() + ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(ch0.a(String.valueOf(num4).length() + length17 + 11, 13, strValueOf15), 16, strValueOf16), 23, strValueOf17), 17, strValueOf18), 17, strValueOf19), 18, strValueOf20), 17, strValueOf21), 12, string13), 18, string14), 18, string15), 16, string16), 15, string17), 18, string18), 13, string19), 11, string20), 16, string21), 24, string22), 18, string23), 14, strValueOf22), 26, strValueOf23), 20, string24), 25, strValueOf24), 22, strValueOf25), 16, strValueOf26), 18, strValueOf27), 19, strValueOf28), 11, strValueOf29), 20, strValueOf30), 16, strValueOf31) + 1);
        qq6.o(sb, "Place{formattedAddress=", str, ", shortFormattedAddress=", str2);
        qq6.o(sb, ", adrFormatAddress=", str3, ", addressComponents=", strValueOf);
        qq6.o(sb, ", attributions=", strValueOf2, ", businessStatus=", strValueOf3);
        qq6.o(sb, ", consumerAlert=", strValueOf4, ", curbsidePickup=", string);
        qq6.o(sb, ", currentOpeningHours=", strValueOf5, ", delivery=", string2);
        qq6.o(sb, ", dineIn=", string3, ", editorialSummary=", str4);
        sb.append(", editorialSummaryLanguageCode=");
        sb.append(str5);
        sb.append(", iconBackgroundColor=");
        sb.append(num);
        qq6.o(sb, ", iconMaskUrl=", str6, ", id=", str7);
        qq6.o(sb, ", location=", strValueOf6, ", displayName=", str8);
        qq6.o(sb, ", displayNameLanguageCode=", str9, ", resourceName=", str10);
        qq6.o(sb, ", openingHours=", strValueOf7, ", internationalPhoneNumber=", str11);
        qq6.o(sb, ", nationalPhoneNumber=", str12, ", photoMetadatas=", strValueOf8);
        qq6.o(sb, ", reviews=", strValueOf9, ", placeTypes=", strValueOf10);
        sb.append(", plusCode=");
        sb.append(strValueOf11);
        sb.append(", priceLevel=");
        sb.append(num2);
        qq6.o(sb, ", priceRange=", strValueOf12, ", primaryType=", str13);
        qq6.o(sb, ", primaryTypeDisplayName=", str14, ", primaryTypeDisplayNameLanguageCode=", str15);
        sb.append(", rating=");
        sb.append(d);
        sb.append(", reservable=");
        sb.append(string4);
        qq6.o(sb, ", secondaryOpeningHours=", strValueOf13, ", currentSecondaryOpeningHours=", strValueOf14);
        qq6.o(sb, ", servesBeer=", string5, ", servesBreakfast=", string6);
        qq6.o(sb, ", servesBrunch=", string7, ", servesDinner=", string8);
        qq6.o(sb, ", servesLunch=", string9, ", servesVegetarianFood=", string10);
        qq6.o(sb, ", servesWine=", string11, ", takeout=", string12);
        sb.append(", userRatingCount=");
        sb.append(num3);
        sb.append(", utcOffsetMinutes=");
        sb.append(num4);
        qq6.o(sb, ", viewport=", strValueOf15, ", websiteUri=", strValueOf16);
        qq6.o(sb, ", googleMapsUri=", strValueOf17, ", accessibilityOptions=", strValueOf18);
        qq6.o(sb, ", parkingOptions=", strValueOf19, ", paymentOptions=", strValueOf20);
        qq6.o(sb, ", evChargeOptions=", strValueOf21, ", outdoorSeating=", string13);
        qq6.o(sb, ", liveMusic=", string14, ", menuForChildren=", string15);
        qq6.o(sb, ", servesCocktails=", string16, ", servesDessert=", string17);
        qq6.o(sb, ", servesCoffee=", string18, ", goodForChildren=", string19);
        qq6.o(sb, ", allowsDogs=", string20, ", restroom=", string21);
        qq6.o(sb, ", goodForGroups=", string22, ", goodForWatchingSports=", string23);
        qq6.o(sb, ", subDestinations=", strValueOf22, ", fuelOptions=", strValueOf23);
        qq6.o(sb, ", pureServiceAreaBusiness=", string24, ", generativeSummary=", strValueOf24);
        qq6.o(sb, ", evChargeAmenitySummary=", strValueOf25, ", neighborhoodSummary=", strValueOf26);
        qq6.o(sb, ", reviewSummary=", strValueOf27, ", googleMapsLinks=", strValueOf28);
        qq6.o(sb, ", containingPlaces=", strValueOf29, ", timeZone=", strValueOf30);
        qq6.o(sb, ", addressDescriptor=", strValueOf31, ", postalAddress=", strValueOf32);
        sb.append('}');
        return sb.toString();
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue u0() {
        return this.t2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String v() {
        return this.G1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue v0() {
        return this.b2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String w() {
        return this.z1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue w0() {
        return this.c2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String x() {
        return this.A1;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue x0() {
        return this.d2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final EvChargeAmenitySummary y() {
        return this.E2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final Place.BooleanPlaceAttributeValue y0() {
        return this.e2;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public final String z0() {
        return this.b;
    }
}
