package defpackage;

import io.livekit.android.room.d;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ej8 extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ej8(Object obj, int i) {
        super(1);
        this.a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                ((fj8) this.b).a1((hq9) obj);
                return iic.a;
            case 1:
                return obj == ((i68) this.b) ? "(this)" : String.valueOf(obj);
            case 2:
                String str = (String) obj;
                str.getClass();
                bl8 bl8Var = ((db9) this.b).l2;
                if (bl8Var != null) {
                    bl8Var.d.j(str);
                    return iic.a;
                }
                rg6.l("viewModel");
                throw null;
            case 3:
                ((ma5) this.b).invoke();
                return iic.a;
            case 4:
                ((ji1) this.b).resumeWith(obj);
                return iic.a;
            case 5:
                Throwable th = (Throwable) obj;
                if (th instanceof CancellationException) {
                    ((ekb) this.b).y((CancellationException) th);
                }
                return iic.a;
            case 6:
                return obj == ((r68) this.b) ? "(this)" : String.valueOf(obj);
            case 7:
                cua.g((eua) obj, ((ex9) this.b).a);
                return iic.a;
            case 8:
                ((List) obj).add((Float) ((b07) this.b).invoke());
                return true;
            case 9:
                fw9 fw9Var = (fw9) obj;
                c3b c3bVar = (c3b) this.b;
                fw9Var.o(fw9Var.E1.c() * 3.0f);
                fw9Var.r(c3bVar.b);
                fw9Var.e(c3bVar.c);
                fw9Var.d(c3bVar.d);
                fw9Var.u(c3bVar.e);
                return iic.a;
            case 10:
                fi7 fi7Var = fi7.a;
                if (fi7Var.compareTo(g7f.a) >= 0) {
                    ou6.d(fi7Var, null, "connect cancelled, abort websocket");
                }
                ((d) this.b).n = null;
                WebSocket webSocket = ((d) this.b).g;
                if (webSocket != null) {
                    webSocket.cancel();
                }
                return iic.a;
            case 11:
                fw9 fw9Var2 = (fw9) obj;
                w6b w6bVar = (w6b) this.b;
                fw9Var2.m(w6bVar.C1);
                fw9Var2.n(w6bVar.D1);
                fw9Var2.b(w6bVar.E1);
                fw9Var2.x(0.0f);
                fw9Var2.z(0.0f);
                fw9Var2.o(w6bVar.F1);
                fw9Var2.l(w6bVar.G1);
                float f = w6bVar.H1;
                if (fw9Var2.y1 != f) {
                    fw9Var2.a |= 2048;
                    fw9Var2.y1 = f;
                }
                fw9Var2.v(w6bVar.I1);
                fw9Var2.r(w6bVar.J1);
                fw9Var2.e(w6bVar.K1);
                fw9Var2.k(null);
                fw9Var2.d(w6bVar.L1);
                fw9Var2.u(w6bVar.M1);
                fw9Var2.j(w6bVar.N1);
                int i = w6bVar.O1;
                if (fw9Var2.I1 != i) {
                    fw9Var2.a |= 524288;
                    fw9Var2.I1 = i;
                }
                fw9Var2.g(null);
                return iic.a;
            default:
                Throwable th2 = (Throwable) obj;
                ztb ztbVar = (ztb) this.b;
                ji1 ji1Var = ztbVar.c;
                if (ji1Var != null) {
                    ji1Var.n(th2);
                }
                ztbVar.c = null;
                return iic.a;
        }
    }
}
