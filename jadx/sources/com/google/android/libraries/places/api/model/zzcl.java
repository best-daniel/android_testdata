package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.qq6;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzcl extends RoutingSummary {
    public final List a;
    public final Uri b;

    public zzcl(List list, Uri uri) {
        if (list == null) {
            s16.u("Null legs");
            throw null;
        }
        this.a = list;
        this.b = uri;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingSummary
    public final Uri a() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingSummary
    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RoutingSummary)) {
            return false;
        }
        RoutingSummary routingSummary = (RoutingSummary) obj;
        if (!this.a.equals(routingSummary.b())) {
            return false;
        }
        Uri uri = this.b;
        if (uri == null) {
            return routingSummary.a() == null;
        }
        return uri.equals(routingSummary.a());
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        Uri uri = this.b;
        return (uri == null ? 0 : uri.hashCode()) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(length + 36 + strValueOf.length() + 1);
        qq6.o(sb, "RoutingSummary{legs=", string, ", directionsUri=", strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
