package com.google.android.libraries.places.api.model;

import android.text.TextUtils;
import defpackage.b66;
import defpackage.crf;
import defpackage.oq3;
import defpackage.s16;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public String a;
    public Object b;
    public Object c;

    public AddressComponent a() {
        zzd zzdVar = (zzd) d();
        crf.c("Name must not be empty.", !zzdVar.a.isEmpty());
        List list = zzdVar.c;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            crf.c("Types must not contain null or empty values.", !TextUtils.isEmpty((String) it.next()));
        }
        b66 b66VarQ = b66.q(list);
        if (b66VarQ != null) {
            this.c = b66VarQ;
            return d();
        }
        s16.u("Null types");
        return null;
    }

    public AuthorAttribution b() {
        String str = this.a;
        if (str == null) {
            oq3.j("Missing required properties: name");
            return null;
        }
        new zzdr(str, (String) this.b, (String) this.c);
        crf.c("Name must not be empty.", !str.isEmpty());
        String str2 = this.a;
        if (str2 != null) {
            return new zzdr(str2, (String) this.b, (String) this.c);
        }
        oq3.j("Missing required properties: name");
        return null;
    }

    public ConsumerAlert c() {
        return new zzef(this.a, (ConsumerAlertDetails) this.b, (String) this.c);
    }

    public AddressComponent d() {
        List list;
        String str = this.a;
        if (str != null && (list = (List) this.c) != null) {
            return new zzdd(str, (String) this.b, list);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" name");
        }
        if (((List) this.c) == null) {
            sb.append(" types");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }

    public zzcx e() {
        return new zzdl((zzcw) this.b, this.a, (String) this.c);
    }

    public zzho f() {
        String str = this.a;
        if (str != null) {
            return new zzfl(str, (zzcz) this.b, (zzcx) this.c);
        }
        oq3.j("Missing required properties: mediaResourceName");
        return null;
    }
}
