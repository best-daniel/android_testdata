package com.google.android.libraries.places.api.model;

import defpackage.hh3;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzr extends AuthorAttributions {
    public final List a;

    public zzr(List list) {
        if (list != null) {
            this.a = list;
        } else {
            s16.u("Null asList");
            throw null;
        }
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttributions
    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AuthorAttributions) {
            return this.a.equals(((AuthorAttributions) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String string = this.a.toString();
        return hh3.j(new StringBuilder(string.length() + 27), "AuthorAttributions{asList=", string, '}');
    }
}
