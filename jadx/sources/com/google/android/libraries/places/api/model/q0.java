package com.google.android.libraries.places.api.model;

import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 {
    public int a;
    public int b;
    public byte c;

    public final zzhh a() {
        if (this.c == 3) {
            return new zzdx(this.a, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.c & 1) == 0) {
            sb.append(" offset");
        }
        if ((this.c & 2) == 0) {
            sb.append(" length");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
