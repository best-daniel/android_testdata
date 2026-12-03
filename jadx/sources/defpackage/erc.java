package defpackage;

import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class erc implements n39 {
    public final /* synthetic */ String a;
    public final /* synthetic */ ExoPlayer b;
    public final /* synthetic */ String c;
    public final /* synthetic */ y68 d;
    public final /* synthetic */ y68 e;
    public final /* synthetic */ y68 f;

    public erc(String str, ExoPlayer exoPlayer, String str2, y68 y68Var, kk1 kk1Var, y68 y68Var2, y68 y68Var3) {
        this.a = str;
        this.b = exoPlayer;
        this.c = str2;
        this.d = y68Var;
        this.e = y68Var2;
        this.f = y68Var3;
    }

    @Override // defpackage.n39
    public final void D(xt7 xt7Var, int i) {
        if (this.a != null) {
            p39 p39Var = this.b;
            cu4 cu4Var = (cu4) p39Var;
            if (cu4Var.H0() == ((cu4) ((aq0) p39Var)).L0().o() - 1) {
                cu4Var.i1(1);
                if (this.c != null) {
                    this.d.setValue(Boolean.TRUE);
                }
            }
        }
    }

    @Override // defpackage.n39
    public final void E(PlaybackException playbackException) {
        playbackException.getClass();
        this.e.setValue(Boolean.TRUE);
    }

    @Override // defpackage.n39
    public final void a(jrc jrcVar) {
        jrcVar.getClass();
        this.f.setValue(jrcVar);
    }

    @Override // defpackage.n39
    public final void m(int i) {
        if (i == 4 && this.a == null) {
            this.d.setValue(Boolean.TRUE);
        }
    }

    @Override // defpackage.n39
    public final void w() {
    }
}
