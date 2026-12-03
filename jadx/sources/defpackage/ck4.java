package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import livekit.org.webrtc.Logging;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck4 extends Handler {
    public final Object a;
    public final ArrayList b;

    public ck4(Looper looper) {
        super(looper);
        this.a = new Object();
        this.b = new ArrayList();
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) throws Exception {
        try {
            super.dispatchMessage(message);
        } catch (Exception e) {
            Logging.a("EglThread", "Exception on EglThread", e);
            synchronized (this.a) {
                try {
                    ArrayList arrayList = this.b;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((Runnable) obj).run();
                    }
                    throw e;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
