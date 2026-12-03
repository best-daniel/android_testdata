package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzd extends AddressComponent {
    public final String a;
    public final String b;
    public final List c;

    public zzd(String str, String str2, List list) {
        if (str == null) {
            s16.u("Null name");
            throw null;
        }
        this.a = str;
        this.b = str2;
        if (list != null) {
            this.c = list;
        } else {
            s16.u("Null types");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final String b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.AddressComponent
    public final List c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressComponent)) {
            return false;
        }
        AddressComponent addressComponent = (AddressComponent) obj;
        if (!this.a.equals(addressComponent.a())) {
            return false;
        }
        String str = this.b;
        if (str == null) {
            if (addressComponent.b() != null) {
                return false;
            }
        } else if (!str.equals(addressComponent.b())) {
            return false;
        }
        return this.c.equals(addressComponent.c());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        String str = this.b;
        return this.c.hashCode() ^ (((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003);
    }

    public final String toString() {
        String string = this.c.toString();
        String str = this.b;
        int length = String.valueOf(str).length();
        int length2 = string.length();
        String str2 = this.a;
        StringBuilder sb = new StringBuilder(str2.length() + 34 + length + 8 + length2 + 1);
        qq6.o(sb, "AddressComponent{name=", str2, ", shortName=", str);
        return hh3.j(sb, ", types=", string, '}');
    }
}
