package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.crf;
import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public LocalDate h;
    public Object i;
    public Object j;
    public Comparable k;
    public Comparable l;

    public Review a() {
        Double d = ((zzbz) b()).f;
        boolean z = false;
        if (d.doubleValue() >= 1.0d && d.doubleValue() <= 5.0d) {
            z = true;
        }
        crf.h(z, "Rating must between 1.0 and 5.0 (inclusive), but was: %s.", d);
        return b();
    }

    public Review b() {
        AuthorAttribution authorAttribution;
        String str;
        Double d = (Double) this.i;
        if (d != null && (authorAttribution = (AuthorAttribution) this.j) != null && (str = this.f) != null) {
            return new zzgl(this.a, this.b, this.c, this.d, this.e, d, authorAttribution, str, this.g, (Uri) this.k, this.h, (Uri) this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (((Double) this.i) == null) {
            sb.append(" rating");
        }
        if (((AuthorAttribution) this.j) == null) {
            sb.append(" authorAttribution");
        }
        if (this.f == null) {
            sb.append(" attribution");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }

    public zzhx c() {
        String str = this.a;
        if (str == null) {
            oq3.j("Missing required properties: reviewPostResourceName");
            return null;
        }
        zzcz zzczVar = (zzcz) this.i;
        Integer num = (Integer) this.j;
        zzgn zzgnVar = new zzgn(str, zzczVar, num, this.b, this.c, this.d, this.e, this.f, this.g, (String) this.k, (String) this.l, this.h);
        if (num == null || (num.intValue() > 0 && num.intValue() <= 5)) {
            return zzgnVar;
        }
        oq3.n("Rating must be between 1 and 5.");
        return null;
    }
}
