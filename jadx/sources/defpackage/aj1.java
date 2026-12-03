package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import livekit.org.webrtc.VideoFrame;
import livekit.org.webrtc.VideoSink;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aj1 implements wk1 {
    public final LinkedHashSet a = new LinkedHashSet();
    public final LinkedHashSet b = new LinkedHashSet();

    @Override // defpackage.wk1
    public final synchronized void b(VideoFrame videoFrame) {
        try {
            videoFrame.getClass();
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((wk1) it.next()).b(videoFrame);
            }
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                ((VideoSink) it2.next()).onFrame(videoFrame);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.wk1
    public final synchronized void c() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((wk1) it.next()).c();
        }
    }

    @Override // defpackage.wk1
    public final synchronized void d(boolean z) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((wk1) it.next()).d(z);
        }
    }
}
