package com.google.android.libraries.places.api.model;

import defpackage.px3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzu extends zzhh {
    public final int a;
    public final int b;

    public zzu(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // com.google.android.libraries.places.api.model.zzhh
    public final int a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.zzhh
    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhh)) {
            return false;
        }
        zzhh zzhhVar = (zzhh) obj;
        return this.a == zzhhVar.a() && this.b == zzhhVar.b();
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        int i = this.a;
        int length = String.valueOf(i).length();
        int i2 = this.b;
        StringBuilder sb = new StringBuilder(length + 31 + String.valueOf(i2).length() + 1);
        px3.u(sb, "SubstringMatch{offset=", i, ", length=", i2);
        sb.append('}');
        return sb.toString();
    }
}
