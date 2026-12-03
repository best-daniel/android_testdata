package defpackage;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hs1 implements a94 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExoPlayer b;

    public /* synthetic */ hs1(ExoPlayer exoPlayer, int i) {
        this.a = i;
        this.b = exoPlayer;
    }

    @Override // defpackage.a94
    public final void a() {
        int i = this.a;
        p39 p39Var = this.b;
        switch (i) {
            case 0:
                ((cu4) p39Var).a1();
                break;
            default:
                ((cu4) ((aq0) p39Var)).h1(false);
                ((cu4) p39Var).a1();
                break;
        }
    }
}
