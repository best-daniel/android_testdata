package com.google.android.libraries.places.api.model;

import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzo extends zzcz {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public zzo(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // com.google.android.libraries.places.api.model.zzcz
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.zzcz
    public final String b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.zzcz
    public final String c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.zzcz
    public final String d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzcz)) {
            return false;
        }
        zzcz zzczVar = (zzcz) obj;
        String str = this.a;
        if (str == null) {
            if (zzczVar.a() != null) {
                return false;
            }
        } else if (!str.equals(zzczVar.a())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (zzczVar.b() != null) {
                return false;
            }
        } else if (!str2.equals(zzczVar.b())) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null) {
            if (zzczVar.c() != null) {
                return false;
            }
        } else if (!str3.equals(zzczVar.c())) {
            return false;
        }
        String str4 = this.d;
        if (str4 == null) {
            return zzczVar.d() == null;
        }
        return str4.equals(zzczVar.d());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        String str3 = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.d;
        return iHashCode3 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.c;
        int length3 = String.valueOf(str3).length();
        String str4 = this.d;
        StringBuilder sb = new StringBuilder(length + 45 + length2 + 6 + length3 + 11 + String.valueOf(str4).length() + 1);
        qq6.o(sb, "Author{displayName=", str, ", displayNameLanguageCode=", str2);
        qq6.o(sb, ", url=", str3, ", photoUrl=", str4);
        sb.append('}');
        return sb.toString();
    }
}
