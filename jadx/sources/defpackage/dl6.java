package defpackage;

import android.content.res.AssetFileDescriptor;
import android.opengl.GLException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.concurrent.Callable;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.a0;
import livekit.org.webrtc.q;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dl6 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dl6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return new el6((JsReplyProxyBoundaryInterface) obj);
            case 1:
                return (AssetFileDescriptor) obj;
            default:
                q qVar = (q) obj;
                a0 a0Var = qVar.X;
                a0Var.getClass();
                try {
                    return a0Var.a(qVar);
                } catch (GLException e) {
                    Logging.b(3, "YuvConverter", "Failed to convert TextureBuffer");
                    Logging.b(3, "YuvConverter", e.toString());
                    StringWriter stringWriter = new StringWriter();
                    e.printStackTrace(new PrintWriter(stringWriter));
                    Logging.b(3, "YuvConverter", stringWriter.toString());
                    return null;
                }
        }
    }
}
