package com.google.android.libraries.places.api.model;

import defpackage.b66;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public String a;
    public String b;
    public String c;
    public String d;
    public b66 e;
    public int f;
    public Double g;
    public Double h;

    public final Landmark a() {
        b66 b66VarQ = this.e;
        if (b66VarQ != null) {
            b66VarQ = b66.q(b66VarQ);
            this.e = b66VarQ;
        }
        return new zzfd(this.a, this.b, this.c, this.d, b66VarQ, this.f, this.g, this.h);
    }
}
