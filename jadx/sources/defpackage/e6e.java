package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e6e {
    public final int a;
    public final fee b;
    public final n7e c;
    public final pfe d;
    public final ScheduledExecutorService e;
    public final h8e f;
    public final Executor g;
    public final c6e h;
    public final w6e i;

    public e6e(d6e d6eVar) {
        Integer num = d6eVar.a;
        crf.l(num, "defaultPort not set");
        this.a = num.intValue();
        fee feeVar = d6eVar.b;
        crf.l(feeVar, "proxyDetector not set");
        this.b = feeVar;
        n7e n7eVar = d6eVar.c;
        crf.l(n7eVar, "syncContext not set");
        this.c = n7eVar;
        pfe pfeVar = d6eVar.d;
        crf.l(pfeVar, "serviceConfigParser not set");
        this.d = pfeVar;
        this.e = d6eVar.e;
        this.f = d6eVar.f;
        this.g = d6eVar.g;
        c6e c6eVar = d6eVar.h;
        this.h = c6eVar == null ? new um6(19) : c6eVar;
        this.i = d6eVar.i;
    }

    public final String toString() {
        m30 m30VarG = fjf.g(this);
        m30VarG.g("defaultPort", String.valueOf(this.a));
        m30VarG.f(this.b, "proxyDetector");
        m30VarG.f(this.c, "syncContext");
        m30VarG.f(this.d, "serviceConfigParser");
        m30VarG.f(null, "customArgs");
        m30VarG.f(this.e, "scheduledExecutorService");
        m30VarG.f(this.f, "channelLogger");
        m30VarG.f(this.g, "executor");
        m30VarG.f(null, "overrideAuthority");
        m30VarG.f(this.h, "metricRecorder");
        m30VarG.f(this.i, "nameResolverRegistry");
        return m30VarG.toString();
    }
}
