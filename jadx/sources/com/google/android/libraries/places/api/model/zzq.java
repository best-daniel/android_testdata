package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzq extends AuthorAttribution {
    public final String a;
    public final String b;
    public final String c;

    public zzq(String str, String str2, String str3) {
        if (str == null) {
            s16.u("Null name");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution
    public final String b() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution
    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AuthorAttribution)) {
            return false;
        }
        AuthorAttribution authorAttribution = (AuthorAttribution) obj;
        if (!this.a.equals(authorAttribution.a())) {
            return false;
        }
        String str = this.b;
        if (str == null) {
            if (authorAttribution.c() != null) {
                return false;
            }
        } else if (!str.equals(authorAttribution.c())) {
            return false;
        }
        String str2 = this.c;
        if (str2 == null) {
            return authorAttribution.b() == null;
        }
        return str2.equals(authorAttribution.b());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        String str = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        return iHashCode2 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.b;
        int length = String.valueOf(str).length();
        String str2 = this.c;
        int length2 = String.valueOf(str2).length();
        String str3 = this.a;
        StringBuilder sb = new StringBuilder(str3.length() + 29 + length + 11 + length2 + 1);
        qq6.o(sb, "AuthorAttribution{name=", str3, ", uri=", str);
        return hh3.j(sb, ", photoUri=", str2, '}');
    }
}
