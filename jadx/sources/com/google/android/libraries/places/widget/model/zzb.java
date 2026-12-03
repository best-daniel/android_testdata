package com.google.android.libraries.places.widget.model;

import defpackage.hh3;
import defpackage.oe9;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzb extends SearchMediaOptions {
    public final String a;
    public final int b;

    public zzb(String str, int i) {
        if (str == null) {
            s16.u("Null query");
            throw null;
        }
        this.a = str;
        if (i != 0) {
            this.b = i;
        } else {
            s16.u("Null rankPreference");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.widget.model.SearchMediaOptions
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.widget.model.SearchMediaOptions
    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchMediaOptions)) {
            return false;
        }
        SearchMediaOptions searchMediaOptions = (SearchMediaOptions) obj;
        return this.a.equals(searchMediaOptions.a()) && hh3.a(this.b, searchMediaOptions.b());
    }

    public final int hashCode() {
        return hh3.B(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String strX = oe9.x(this.b);
        int length = strX.length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 42 + length + 1);
        qq6.o(sb, "SearchMediaOptions{query=", str, ", rankPreference=", strX);
        sb.append('}');
        return sb.toString();
    }
}
