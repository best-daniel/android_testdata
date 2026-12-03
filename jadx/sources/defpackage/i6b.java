package defpackage;

import io.livekit.android.room.d;
import kotlin.jvm.functions.Function1;
import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i6b extends utb implements Function1 {
    public int a;
    public final /* synthetic */ d b;
    public final /* synthetic */ Request c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6b(d dVar, Request request, jf3 jf3Var) {
        super(1, jf3Var);
        this.b = dVar;
        this.c = request;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new i6b(this.b, this.c, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((i6b) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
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
        d dVar = this.b;
        Request request = this.c;
        this.a = 1;
        ji1 ji1Var = new ji1(1, kxe.j(this));
        ji1Var.u();
        dVar.n = ji1Var;
        ji1Var.w(new ej8(dVar, 10));
        dVar.g = dVar.a.b(request, dVar);
        Object objS = ji1Var.s();
        return objS == zh3Var ? zh3Var : objS;
    }
}
