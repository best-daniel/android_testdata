package defpackage;

import androidx.media3.exoplayer.ExoPlayer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ds1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExoPlayer b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ds1(ExoPlayer exoPlayer, boolean z, int i) {
        this.a = i;
        this.b = exoPlayer;
        this.c = z;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        boolean z = this.c;
        ExoPlayer exoPlayer = this.b;
        switch (i) {
            case 0:
                ((cu4) exoPlayer).h1(z);
                break;
            case 1:
                ((cu4) exoPlayer).h1(z);
                break;
            default:
                ((cu4) exoPlayer).h1(z);
                break;
        }
        return iicVar;
    }
}
