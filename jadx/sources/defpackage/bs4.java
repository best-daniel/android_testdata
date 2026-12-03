package defpackage;

import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bs4 extends kf3 {
    public int A1;
    public int X;
    public int Y;
    public double Z;
    public Request.Builder a;
    public oo9 b;
    public Response c;
    public RealCall d;
    public Object e;
    public iic f;
    public int g;
    public /* synthetic */ Object y1;
    public final /* synthetic */ ds4 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs4(ds4 ds4Var, kf3 kf3Var) {
        super(kf3Var);
        this.z1 = ds4Var;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        this.y1 = obj;
        this.A1 |= Integer.MIN_VALUE;
        return this.z1.f(this);
    }
}
