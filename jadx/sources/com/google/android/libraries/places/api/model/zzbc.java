package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbc extends zzho {
    public final String a;
    public final zzcz b;
    public final zzcx c;

    public zzbc(String str, zzcz zzczVar, zzcx zzcxVar) {
        if (str == null) {
            s16.u("Null mediaResourceName");
            throw null;
        }
        this.a = str;
        this.b = zzczVar;
        this.c = zzcxVar;
    }

    @Override // com.google.android.libraries.places.api.model.zzho
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.zzho
    public final zzcz b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.zzho
    public final zzcx c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzho)) {
            return false;
        }
        zzho zzhoVar = (zzho) obj;
        if (!this.a.equals(zzhoVar.a())) {
            return false;
        }
        zzcz zzczVar = this.b;
        if (zzczVar == null) {
            if (zzhoVar.b() != null) {
                return false;
            }
        } else if (!zzczVar.equals(zzhoVar.b())) {
            return false;
        }
        zzcx zzcxVar = this.c;
        if (zzcxVar == null) {
            return zzhoVar.c() == null;
        }
        return zzcxVar.equals(zzhoVar.c());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        zzcz zzczVar = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (zzczVar == null ? 0 : zzczVar.hashCode())) * 1000003;
        zzcx zzcxVar = this.c;
        return iHashCode2 ^ (zzcxVar != null ? zzcxVar.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.c);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 33 + length + 8 + length2 + 1);
        qq6.o(sb, "Media{mediaResourceName=", str, ", author=", strValueOf);
        return hh3.j(sb, ", asset=", strValueOf2, '}');
    }
}
