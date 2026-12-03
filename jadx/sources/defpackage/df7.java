package defpackage;

import android.net.Uri;
import android.util.Log;
import androidx.media3.common.PlaybackException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class df7 implements n39 {
    public final /* synthetic */ ef7 a;

    public df7(ef7 ef7Var) {
        this.a = ef7Var;
    }

    @Override // defpackage.n39
    public final void E(PlaybackException playbackException) {
        playbackException.getClass();
        Log.e("LocalBgmPlayer", "bgm scheduled file unreadable; clearing playback for retry on next state");
        ef7 ef7Var = this.a;
        Uri uri = ef7Var.k;
        if (uri != null && rg6.d(uri.getScheme(), "file")) {
            ef7Var.c.invoke(uri);
        }
        ef7Var.n++;
        ekb ekbVar = ef7Var.o;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        ef7Var.o = null;
        ef7Var.j = null;
        ef7Var.k = null;
        ef7Var.f = null;
        ef7Var.q = 0.0f;
        cu4 cu4Var = ef7Var.e;
        if (cu4Var != null) {
            cu4Var.n1();
            cu4Var.h();
            cu4Var.m1(0.0f);
        }
    }

    @Override // defpackage.n39
    public final void H(boolean z) {
        if (z) {
            this.a.a();
        }
    }
}
