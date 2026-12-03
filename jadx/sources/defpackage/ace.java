package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ace implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ sce a;

    public ace(sce sceVar) {
        this.a = sceVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Logger logger = sce.c0;
        Level level = Level.SEVERE;
        sce sceVar = this.a;
        n3e n3eVar = sceVar.b;
        String strValueOf = String.valueOf(n3eVar);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 59);
        sb.append('[');
        sb.append(strValueOf);
        sb.append("] Uncaught exception in the SynchronizationContext. Panic!");
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", sb.toString(), th);
        try {
            sceVar.j(th);
        } catch (Throwable th2) {
            String strValueOf2 = String.valueOf(n3eVar);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 37);
            sb2.append('[');
            sb2.append(strValueOf2);
            sb2.append("] Uncaught exception while panicking");
            logger.logp(level, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", sb2.toString(), th2);
        }
    }
}
