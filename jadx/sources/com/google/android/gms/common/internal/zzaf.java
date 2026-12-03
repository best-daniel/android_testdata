package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;
import defpackage.brf;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaf extends Exception {
    public final ConnectionResult a;

    public zzaf(ConnectionResult connectionResult) {
        brf.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", (connectionResult.b == 0 || connectionResult.c == null) ? false : true);
        this.a = connectionResult;
    }
}
