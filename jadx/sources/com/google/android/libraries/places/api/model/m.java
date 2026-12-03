package com.google.android.libraries.places.api.model;

import defpackage.oq3;
import java.time.Instant;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends b {
    public OpeningHours.HoursType a;
    public List b;
    public List c;
    public List d;
    public Boolean e;
    public Instant f;
    public Instant g;

    @Override // com.google.android.libraries.places.api.model.b
    public final OpeningHours b() {
        List list;
        List list2;
        List list3 = this.b;
        if (list3 != null && (list = this.c) != null && (list2 = this.d) != null) {
            return new zzfr(this.a, list3, list, list2, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" periods");
        }
        if (this.c == null) {
            sb.append(" specialDays");
        }
        if (this.d == null) {
            sb.append(" weekdayText");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
