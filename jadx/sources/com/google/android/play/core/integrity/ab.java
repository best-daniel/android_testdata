package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class ab implements ba {
    private Context a;

    public /* synthetic */ ab(ad adVar) {
    }

    public final ab a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ba
    public final ac b() {
        Context context = this.a;
        if (context != null) {
            return new ac(context);
        }
        oq3.j(String.valueOf(Context.class.getCanonicalName()).concat(" must be set"));
        return null;
    }

    private ab() {
        throw null;
    }
}
