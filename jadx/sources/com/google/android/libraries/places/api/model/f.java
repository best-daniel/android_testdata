package com.google.android.libraries.places.api.model;

import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a {
    public Place.BooleanPlaceAttributeValue a;
    public Place.BooleanPlaceAttributeValue b;
    public Place.BooleanPlaceAttributeValue c;
    public Place.BooleanPlaceAttributeValue d;

    public final AccessibilityOptions a() {
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3;
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4 = this.a;
        if (booleanPlaceAttributeValue4 != null && (booleanPlaceAttributeValue = this.b) != null && (booleanPlaceAttributeValue2 = this.c) != null && (booleanPlaceAttributeValue3 = this.d) != null) {
            return new zzdb(booleanPlaceAttributeValue4, booleanPlaceAttributeValue, booleanPlaceAttributeValue2, booleanPlaceAttributeValue3);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" wheelchairAccessibleParking");
        }
        if (this.b == null) {
            sb.append(" wheelchairAccessibleEntrance");
        }
        if (this.c == null) {
            sb.append(" wheelchairAccessibleRestroom");
        }
        if (this.d == null) {
            sb.append(" wheelchairAccessibleSeating");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
