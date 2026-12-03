package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gvc implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ ji1 a;

    public gvc(ji1 ji1Var) {
        this.a = ji1Var;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        ji1 ji1Var = this.a;
        if (ji1Var.t() instanceof of8) {
            ji1Var.resumeWith(Boolean.TRUE);
        }
    }
}
