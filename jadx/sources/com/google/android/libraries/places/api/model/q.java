package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.crf;
import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public String a;
    public int b;
    public int c;
    public String d;
    public String e;
    public AuthorAttributions f;
    public Uri g;
    public Uri h;
    public byte i;

    public final PhotoMetadata a() {
        String str;
        String str2;
        if (this.i == 3 && (str = this.a) != null && (str2 = this.d) != null) {
            int i = this.b;
            int i2 = this.c;
            zzfz zzfzVar = new zzfz(str, i, i2, str2, this.e, this.f, this.g, this.h);
            crf.d("Width must not be < 0, but was: %s.", i2, i2 >= 0);
            crf.d("Height must not be < 0, but was: %s.", i, i >= 0);
            crf.c("PhotoReference must not be empty.", !str2.isEmpty());
            return zzfzVar;
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" attributions");
        }
        if ((this.i & 1) == 0) {
            sb.append(" height");
        }
        if ((this.i & 2) == 0) {
            sb.append(" width");
        }
        if (this.d == null) {
            sb.append(" photoReference");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
