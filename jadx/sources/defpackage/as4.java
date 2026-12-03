package defpackage;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class as4 extends utb implements bb5 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ds4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as4(ds4 ds4Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = ds4Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        as4 as4Var = new as4(this.c, jf3Var);
        as4Var.b = obj;
        return as4Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((as4) create((Request) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Request request = (Request) this.b;
        zh3 zh3Var = zh3.a;
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        OkHttpClient.Builder builderC = ((bk7) this.c.b).f.c();
        Duration durationOfSeconds = Duration.ofSeconds(60L);
        durationOfSeconds.getClass();
        long millis = durationOfSeconds.toMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        builderC.y = _UtilJvmKt.b(millis, timeUnit);
        RealCall realCallA = new OkHttpClient(builderC).a(request);
        this.c.h = realCallA;
        this.b = null;
        this.a = 1;
        Object objB = s6.b(realCallA, this);
        return objB == zh3Var ? zh3Var : objB;
    }
}
