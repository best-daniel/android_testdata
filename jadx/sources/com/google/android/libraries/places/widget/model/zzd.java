package com.google.android.libraries.places.widget.model;

import defpackage.hh3;
import defpackage.oe9;
import defpackage.qq6;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzd extends SearchReviewsOptions {
    public final String a;
    public final int b;

    public zzd(String str, int i) {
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

    @Override // com.google.android.libraries.places.widget.model.SearchReviewsOptions
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.widget.model.SearchReviewsOptions
    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchReviewsOptions)) {
            return false;
        }
        SearchReviewsOptions searchReviewsOptions = (SearchReviewsOptions) obj;
        return this.a.equals(searchReviewsOptions.a()) && hh3.a(this.b, searchReviewsOptions.b());
    }

    public final int hashCode() {
        return hh3.B(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        String strY = oe9.y(this.b);
        int length = strY.length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 44 + length + 1);
        qq6.o(sb, "SearchReviewsOptions{query=", str, ", rankPreference=", strY);
        sb.append('}');
        return sb.toString();
    }
}
