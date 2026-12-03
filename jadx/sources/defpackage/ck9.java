package defpackage;

import io.livekit.android.room.a;
import livekit.org.webrtc.PeerConnection;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck9 extends utb implements bb5 {
    public int a;
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck9(a aVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = aVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new ck9(this.b, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((ck9) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            sw8 sw8Var = this.b.t;
            if (sw8Var == null) {
                return null;
            }
            this.a = 1;
            obj = sw8Var.h(this);
            zh3 zh3Var = zh3.a;
            if (obj == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return (PeerConnection.SignalingState) obj;
    }
}
