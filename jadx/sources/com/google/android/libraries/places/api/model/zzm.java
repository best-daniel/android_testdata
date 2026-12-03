package com.google.android.libraries.places.api.model;

import defpackage.hh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzm extends zzcw {
    public final String a;
    public final Integer b;
    public final Integer c;
    public final String d;
    public final String e;

    public zzm(String str, String str2, Integer num, String str3, Integer num2) {
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = str2;
        this.e = str3;
    }

    @Override // com.google.android.libraries.places.api.model.zzcw
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.zzcw
    public final Integer b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.zzcw
    public final Integer c() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.zzcw
    public final String d() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.zzcw
    public final String e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzcw)) {
            return false;
        }
        zzcw zzcwVar = (zzcw) obj;
        String str = this.a;
        if (str == null) {
            if (zzcwVar.a() != null) {
                return false;
            }
        } else if (!str.equals(zzcwVar.a())) {
            return false;
        }
        Integer num = this.b;
        if (num == null) {
            if (zzcwVar.b() != null) {
                return false;
            }
        } else if (!num.equals(zzcwVar.b())) {
            return false;
        }
        Integer num2 = this.c;
        if (num2 == null) {
            if (zzcwVar.c() != null) {
                return false;
            }
        } else if (!num2.equals(zzcwVar.c())) {
            return false;
        }
        String str2 = this.d;
        if (str2 == null) {
            if (zzcwVar.d() != null) {
                return false;
            }
        } else if (!str2.equals(zzcwVar.d())) {
            return false;
        }
        String str3 = this.e;
        if (str3 == null) {
            return zzcwVar.e() == null;
        }
        return str3.equals(zzcwVar.e());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.b;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        int i = iHashCode ^ 1000003;
        Integer num2 = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.e;
        return iHashCode4 ^ (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        int length = String.valueOf(str).length();
        Integer num = this.b;
        int length2 = String.valueOf(num).length();
        Integer num2 = this.c;
        int length3 = String.valueOf(num2).length();
        String str2 = this.d;
        int length4 = String.valueOf(str2).length();
        String str3 = this.e;
        StringBuilder sb = new StringBuilder(length + 20 + length2 + 11 + length3 + 17 + length4 + 29 + String.valueOf(str3).length() + 1);
        sb.append("Photo{url=");
        sb.append(str);
        sb.append(", widthPx=");
        sb.append(num);
        sb.append(", heightPx=");
        sb.append(num2);
        sb.append(", lastUpdateTime=");
        sb.append(str2);
        return hh3.j(sb, ", lastUpdateTimeLanguageCode=", str3, '}');
    }
}
