package com.google.android.libraries.places.api.model;

import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class v {
    public LocalDate a;
    public boolean b;
    public byte c;

    public final SpecialDay a() {
        LocalDate localDate;
        if (this.c == 1 && (localDate = this.a) != null) {
            return new zzhb(localDate, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" date");
        }
        if (this.c == 0) {
            sb.append(" exceptional");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
