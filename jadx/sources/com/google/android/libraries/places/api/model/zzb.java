package com.google.android.libraries.places.api.model;

import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzb extends AccessibilityOptions {
    public final Place.BooleanPlaceAttributeValue a;
    public final Place.BooleanPlaceAttributeValue b;
    public final Place.BooleanPlaceAttributeValue c;
    public final Place.BooleanPlaceAttributeValue d;

    public zzb(Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue2, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue3, Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue4) {
        if (booleanPlaceAttributeValue == null) {
            s16.u("Null wheelchairAccessibleParking");
            throw null;
        }
        this.a = booleanPlaceAttributeValue;
        if (booleanPlaceAttributeValue2 == null) {
            s16.u("Null wheelchairAccessibleEntrance");
            throw null;
        }
        this.b = booleanPlaceAttributeValue2;
        if (booleanPlaceAttributeValue3 == null) {
            s16.u("Null wheelchairAccessibleRestroom");
            throw null;
        }
        this.c = booleanPlaceAttributeValue3;
        if (booleanPlaceAttributeValue4 != null) {
            this.d = booleanPlaceAttributeValue4;
        } else {
            s16.u("Null wheelchairAccessibleSeating");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.AccessibilityOptions
    public final Place.BooleanPlaceAttributeValue a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.AccessibilityOptions
    public final Place.BooleanPlaceAttributeValue b() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.AccessibilityOptions
    public final Place.BooleanPlaceAttributeValue c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.AccessibilityOptions
    public final Place.BooleanPlaceAttributeValue d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AccessibilityOptions)) {
            return false;
        }
        AccessibilityOptions accessibilityOptions = (AccessibilityOptions) obj;
        return this.a.equals(accessibilityOptions.b()) && this.b.equals(accessibilityOptions.a()) && this.c.equals(accessibilityOptions.c()) && this.d.equals(accessibilityOptions.d());
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String string2 = this.b.toString();
        int length2 = string2.length();
        String string3 = this.c.toString();
        int length3 = string3.length();
        String string4 = this.d.toString();
        StringBuilder sb = new StringBuilder(length + 80 + length2 + 31 + length3 + 30 + string4.length() + 1);
        qq6.o(sb, "AccessibilityOptions{wheelchairAccessibleParking=", string, ", wheelchairAccessibleEntrance=", string2);
        qq6.o(sb, ", wheelchairAccessibleRestroom=", string3, ", wheelchairAccessibleSeating=", string4);
        sb.append('}');
        return sb.toString();
    }
}
