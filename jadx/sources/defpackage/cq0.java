package defpackage;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cq0 extends q08 {
    @Override // defpackage.q08, android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("BasePendingResult", px3.g(i, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i).length() + 34)), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).c(Status.X);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        if (pair.first != null) {
            lb8.a();
            return;
        }
        try {
            throw null;
        } catch (RuntimeException e) {
            ne neVar = BasePendingResult.j;
            throw e;
        }
    }
}
