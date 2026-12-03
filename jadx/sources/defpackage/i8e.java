package defpackage;

import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i8e {
    public static final Logger c = Logger.getLogger(w1e.class.getName());
    public final Object a = new Object();
    public final n3e b;

    public i8e(n3e n3eVar, long j, String str) {
        this.b = n3eVar;
        h3e h3eVar = new h3e();
        h3eVar.a = str.concat(" created");
        h3eVar.b = i3e.a;
        h3eVar.c = Long.valueOf(j);
        a(h3eVar.a());
    }

    public static void b(n3e n3eVar, Level level, String str) {
        Logger logger = c;
        if (logger.isLoggable(level)) {
            String strValueOf = String.valueOf(n3eVar);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 3 + String.valueOf(str).length());
            sb.append('[');
            sb.append(strValueOf);
            sb.append("] ");
            sb.append(str);
            LogRecord logRecord = new LogRecord(level, sb.toString());
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    public final void a(j3e j3eVar) {
        Level level;
        int iOrdinal = j3eVar.b.ordinal();
        if (iOrdinal != 2) {
            level = iOrdinal != 3 ? Level.FINEST : Level.FINE;
        } else {
            level = Level.FINER;
        }
        synchronized (this.a) {
        }
        b(this.b, level, j3eVar.a);
    }
}
