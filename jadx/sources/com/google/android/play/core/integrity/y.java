package com.google.android.play.core.integrity;

import android.content.Context;
import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class y implements ae {
    private Context a;

    public /* synthetic */ y(aa aaVar) {
    }

    public final y a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.ae
    public final z b() {
        Context context = this.a;
        if (context != null) {
            return new z(context);
        }
        oq3.j(String.valueOf(Context.class.getCanonicalName()).concat(" must be set"));
        return null;
    }

    private y() {
        throw null;
    }
}
