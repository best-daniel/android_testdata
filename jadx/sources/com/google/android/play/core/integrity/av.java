package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class av extends IntegrityTokenResponse {
    private final String a;
    private final ag b;
    private final long c;
    private boolean d;
    private final Object e = new Object();

    public av(String str, long j, ag agVar) {
        this.a = str;
        this.b = agVar;
        this.c = j;
    }

    public final long a() {
        return this.c;
    }

    public final void b(boolean z) {
        synchronized (this.e) {
            this.d = true;
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.e) {
            z = !this.d;
        }
        return z;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final Task<Integer> showDialog(Activity activity, int i) {
        return this.b.a(activity, i);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final String token() {
        return this.a;
    }
}
