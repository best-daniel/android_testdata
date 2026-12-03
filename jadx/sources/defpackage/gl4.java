package defpackage;

import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gl4 implements du3 {
    public final /* synthetic */ j27 a;

    public gl4(EmojiCompatInitializer emojiCompatInitializer, j27 j27Var) {
        this.a = j27Var;
    }

    @Override // defpackage.du3
    public final void onResume(a37 a37Var) {
        Handler.createAsync(Looper.getMainLooper()).postDelayed(new il4(0), 500L);
        this.a.d(this);
    }
}
