package defpackage;

import android.media.AudioTrack;
import java.io.Closeable;
import livekit.org.webrtc.JniCommon;
import livekit.org.webrtc.audio.JavaAudioDeviceModule;
import livekit.org.webrtc.h;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ee0 implements Closeable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ee0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                kx2 kx2Var = (kx2) obj;
                kx2Var.b.close();
                kx2Var.stop();
                AudioTrack audioTrack = kx2Var.e;
                if (audioTrack != null) {
                    synchronized (audioTrack) {
                        audioTrack.release();
                    }
                    return;
                }
                return;
            case 1:
                JavaAudioDeviceModule javaAudioDeviceModule = (JavaAudioDeviceModule) obj;
                synchronized (javaAudioDeviceModule.g) {
                    try {
                        long j = javaAudioDeviceModule.h;
                        if (j != 0) {
                            JniCommon.nativeReleaseRef(j);
                            javaAudioDeviceModule.h = 0L;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                ((h) obj).release();
                return;
        }
    }
}
