package com.google.android.libraries.places.api.model;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public Comparable a;
    public Comparable b;
    public Comparable c;
    public Object d;
    public Object e;

    public GenerativeSummary a() {
        return new zzez((String) this.b, (String) this.c, (Uri) this.a, (String) this.d, (String) this.e);
    }

    public GoogleMapsLinks b() {
        return new zzfb((Uri) this.a, (Uri) this.b, (Uri) this.c, (Uri) this.d, (Uri) this.e);
    }

    public NeighborhoodSummary c() {
        return new zzfp((ContentBlock) this.d, (ContentBlock) this.e, (Uri) this.a, (String) this.b, (String) this.c);
    }

    public zzcw d() {
        return new zzdn((String) this.b, (String) this.c, (Integer) this.e, (String) this.d, (Integer) this.a);
    }
}
