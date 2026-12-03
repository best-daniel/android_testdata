package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bd0 extends BroadcastReceiver {
    public final yt4 a;
    public final hxb b;
    public final /* synthetic */ m30 c;

    public bd0(m30 m30Var, hxb hxbVar, yt4 yt4Var) {
        this.c = m30Var;
        this.b = hxbVar;
        this.a = yt4Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.f(new b2(this, 6));
        }
    }
}
