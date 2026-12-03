package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzk extends zzcx {
    public final zzcw a;
    public final String b;
    public final String c;

    public zzk(zzcw zzcwVar, String str, String str2) {
        this.a = zzcwVar;
        this.b = str;
        this.c = str2;
    }

    @Override // com.google.android.libraries.places.api.model.zzcx
    public final zzcw a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.zzcx
    public final String b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.zzcx
    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzcx)) {
            return false;
        }
        zzcx zzcxVar = (zzcx) obj;
        zzcw zzcwVar = this.a;
        if (zzcwVar == null) {
            if (zzcxVar.a() != null) {
                return false;
            }
        } else if (!zzcwVar.equals(zzcxVar.a())) {
            return false;
        }
        String str = this.b;
        if (str == null) {
            if (zzcxVar.b() != null) {
                return false;
            }
        } else if (!str.equals(zzcxVar.b())) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null) {
            return zzcxVar.c() == null;
        }
        return str2.equals(zzcxVar.c());
    }

    public final int hashCode() {
        zzcw zzcwVar = this.a;
        int iHashCode = zzcwVar == null ? 0 : zzcwVar.hashCode();
        String str = this.b;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i = iHashCode ^ 1000003;
        String str2 = this.c;
        return (((i * 1000003) ^ iHashCode2) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        int length = strValueOf.length();
        String str = this.b;
        int length2 = String.valueOf(str).length();
        String str2 = this.c;
        StringBuilder sb = new StringBuilder(length + 28 + length2 + 17 + String.valueOf(str2).length() + 1);
        qq6.o(sb, "Asset{photo=", strValueOf, ", googleMapsUrl=", str);
        return hh3.j(sb, ", flagContentUrl=", str2, '}');
    }
}
