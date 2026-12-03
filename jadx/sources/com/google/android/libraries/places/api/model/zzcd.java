package com.google.android.libraries.places.api.model;

import defpackage.qq6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzcd extends zzhz {
    public final zzhx a;
    public final List b;

    public zzcd(zzhx zzhxVar, List list) {
        this.a = zzhxVar;
        this.b = list;
    }

    @Override // com.google.android.libraries.places.api.model.zzhz
    public final zzhx a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.zzhz
    public final List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhz)) {
            return false;
        }
        zzhz zzhzVar = (zzhz) obj;
        zzhx zzhxVar = this.a;
        if (zzhxVar == null) {
            if (zzhzVar.a() != null) {
                return false;
            }
        } else if (!zzhxVar.equals(zzhzVar.a())) {
            return false;
        }
        List list = this.b;
        if (list == null) {
            return zzhzVar.b() == null;
        }
        return list.equals(zzhzVar.b());
    }

    public final int hashCode() {
        zzhx zzhxVar = this.a;
        int iHashCode = zzhxVar == null ? 0 : zzhxVar.hashCode();
        List list = this.b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 45 + strValueOf2.length() + 1);
        qq6.o(sb, "ReviewPostAndMediaAssets{reviewPost=", strValueOf, ", assets=", strValueOf2);
        sb.append('}');
        return sb.toString();
    }
}
