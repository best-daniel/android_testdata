package com.google.android.libraries.places.api.model;

import defpackage.qq6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzg extends AddressDescriptor {
    public final List a;
    public final List b;

    public zzg(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    @Override // com.google.android.libraries.places.api.model.AddressDescriptor
    public final List a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.AddressDescriptor
    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddressDescriptor)) {
            return false;
        }
        AddressDescriptor addressDescriptor = (AddressDescriptor) obj;
        List list = this.a;
        if (list == null) {
            if (addressDescriptor.b() != null) {
                return false;
            }
        } else if (!list.equals(addressDescriptor.b())) {
            return false;
        }
        List list2 = this.b;
        if (list2 == null) {
            return addressDescriptor.a() == null;
        }
        return list2.equals(addressDescriptor.a());
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = list == null ? 0 : list.hashCode();
        List list2 = this.b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 36 + strValueOf2.length() + 1);
        qq6.o(sb, "AddressDescriptor{landmarks=", strValueOf, ", areas=", strValueOf2);
        sb.append('}');
        return sb.toString();
    }
}
