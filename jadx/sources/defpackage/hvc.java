package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hvc implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ ji1 a;

    public hvc(ji1 ji1Var) {
        this.a = ji1Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        ji1 ji1Var = this.a;
        if (!(ji1Var.t() instanceof of8)) {
            return true;
        }
        ji1Var.resumeWith(Boolean.FALSE);
        return true;
    }
}
