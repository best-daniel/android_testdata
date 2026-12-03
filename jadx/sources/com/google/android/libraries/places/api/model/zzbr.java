package com.google.android.libraries.places.api.model;

import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbr extends PlusCode {
    public final String a;
    public final String b;

    public zzbr(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // com.google.android.libraries.places.api.model.PlusCode
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.PlusCode
    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlusCode)) {
            return false;
        }
        PlusCode plusCode = (PlusCode) obj;
        String str = this.a;
        if (str == null) {
            if (plusCode.a() != null) {
                return false;
            }
        } else if (!str.equals(plusCode.a())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            return plusCode.b() == null;
        }
        return str2.equals(plusCode.b());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(length + 35 + String.valueOf(str2).length() + 1);
        qq6.o(sb, "PlusCode{compoundCode=", str, ", globalCode=", str2);
        sb.append('}');
        return sb.toString();
    }
}
