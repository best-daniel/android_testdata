package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.b66;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public String a;
    public String b;
    public Object c;
    public Object d;

    public ConsumerAlertDetails a() {
        return new zzeh((Uri) this.d, this.a, this.b, (String) this.c);
    }

    public ContentBlock b() {
        List list = (List) this.c;
        if (list != null) {
            this.c = b66.q(list);
        }
        b66 b66VarQ = (b66) this.d;
        if (b66VarQ != null) {
            b66VarQ = b66.q(b66VarQ);
            this.d = b66VarQ;
        }
        return new zzel(this.a, this.b, (List) this.c, b66VarQ);
    }

    public zzcz c() {
        return new zzdp(this.a, this.b, (String) this.c, (String) this.d);
    }
}
