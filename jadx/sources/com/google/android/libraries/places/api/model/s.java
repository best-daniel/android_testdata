package com.google.android.libraries.places.api.model;

import defpackage.b66;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class s {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public List h;
    public List i;
    public String j;

    public final PostalAddress a() {
        List list = this.h;
        if (list != null) {
            this.h = b66.q(list);
        }
        List listQ = this.i;
        if (listQ != null) {
            listQ = b66.q(listQ);
            this.i = listQ;
        }
        return new zzgf(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, listQ, this.j);
    }
}
