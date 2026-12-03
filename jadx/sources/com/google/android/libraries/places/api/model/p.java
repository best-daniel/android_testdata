package com.google.android.libraries.places.api.model;

import android.net.Uri;
import defpackage.b66;
import defpackage.oq3;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    public Object a;
    public Object b;

    public AddressDescriptor a() {
        List list = (List) this.a;
        if (list != null) {
            this.a = b66.q(list);
        }
        List listQ = (List) this.b;
        if (listQ != null) {
            listQ = b66.q(listQ);
            this.b = listQ;
        }
        return new zzdh((List) this.a, listQ);
    }

    public Period b() {
        return new zzfx((TimeOfWeek) this.a, (TimeOfWeek) this.b);
    }

    public PriceRange c() {
        return new zzgh((Money) this.a, (Money) this.b);
    }

    public RoutingSummary d() {
        List list = (List) this.a;
        if (list == null) {
            oq3.j("Property \"legs\" has not been set");
            return null;
        }
        b66 b66VarQ = b66.q(list);
        if (b66VarQ != null) {
            this.a = b66VarQ;
            return new zzgx(b66VarQ, (Uri) this.b);
        }
        s16.u("Null legs");
        return null;
    }

    public zzhz e() {
        b66 b66VarQ = (b66) this.b;
        if (b66VarQ != null) {
            b66VarQ = b66.q(b66VarQ);
            this.b = b66VarQ;
        }
        return new zzgp((zzhx) this.a, b66VarQ);
    }
}
