package com.google.android.libraries.places.api.model;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzay extends LocalDate {
    public final int a;
    public final int b;
    public final int c;

    public zzay(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // com.google.android.libraries.places.api.model.LocalDate
    public final int b() {
        return this.c;
    }

    @Override // com.google.android.libraries.places.api.model.LocalDate
    public final int c() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.LocalDate
    public final int d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalDate)) {
            return false;
        }
        LocalDate localDate = (LocalDate) obj;
        return this.a == localDate.d() && this.b == localDate.c() && this.c == localDate.b();
    }

    public final int hashCode() {
        return this.c ^ ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }
}
