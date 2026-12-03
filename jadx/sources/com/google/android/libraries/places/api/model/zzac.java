package com.google.android.libraries.places.api.model;

import defpackage.ch0;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzac extends ContainingPlace {
    public final String a;
    public final String b;

    public zzac(String str, String str2) {
        if (str == null) {
            s16.u("Null resourceName");
            throw null;
        }
        this.a = str;
        if (str2 != null) {
            this.b = str2;
        } else {
            s16.u("Null id");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.ContainingPlace
    public final String a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.ContainingPlace
    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContainingPlace)) {
            return false;
        }
        ContainingPlace containingPlace = (ContainingPlace) obj;
        return this.a.equals(containingPlace.b()) && this.b.equals(containingPlace.a());
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str = this.a;
        int length = str.length() + 34;
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(ch0.a(length, 1, str2));
        qq6.o(sb, "ContainingPlace{resourceName=", str, ", id=", str2);
        sb.append('}');
        return sb.toString();
    }
}
