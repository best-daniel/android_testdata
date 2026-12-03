package defpackage;

import androidx.media3.common.VideoFrameProcessingException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cx3 implements af5, bqc {
    public final /* synthetic */ int a;
    public final /* synthetic */ gqc b;

    public /* synthetic */ cx3(gqc gqcVar, int i) {
        this.a = i;
        this.b = gqcVar;
    }

    @Override // defpackage.af5, defpackage.bqc
    public final void a(VideoFrameProcessingException videoFrameProcessingException) {
        int i = this.a;
        this.b.a(videoFrameProcessingException);
    }
}
