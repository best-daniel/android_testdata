package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.s16;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzaj extends EncodedPolyline {
    public final String a;

    public zzaj(String str) {
        if (str != null) {
            this.a = str;
        } else {
            s16.u("Null encodedPolyline");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.EncodedPolyline
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof EncodedPolyline) {
            return this.a.equals(((EncodedPolyline) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String str = this.a;
        return hh3.j(new StringBuilder(str.length() + 33), "EncodedPolyline{encodedPolyline=", str, '}');
    }
}
