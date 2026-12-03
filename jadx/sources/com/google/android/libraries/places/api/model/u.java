package com.google.android.libraries.places.api.model;

import android.net.Uri;
import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Comparable e;
    public Comparable f;

    public ConnectorAggregation a() {
        return new zzed((EVConnectorType) this.a, (Double) this.b, (Integer) this.c, (Integer) this.d, (Integer) this.e, (Instant) this.f);
    }

    public ReviewSummary b() {
        return new zzgr((String) this.a, (String) this.b, (Uri) this.e, (String) this.c, (String) this.d, (Uri) this.f);
    }
}
