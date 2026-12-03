package defpackage;

import livekit.org.webrtc.PeerConnection;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bw8 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sw8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw8(sw8 sw8Var, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = sw8Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        sw8 sw8Var = this.b;
        switch (i) {
            case 0:
                return new bw8(sw8Var, jf3Var, 0);
            default:
                return new bw8(sw8Var, jf3Var, 1);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                ((bw8) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            default:
                return ((bw8) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        sw8 sw8Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                sw8Var.j.set(true);
                sw8Var.e.h();
                return iic.a;
            default:
                mwc.g(obj);
                PeerConnection peerConnection = sw8Var.e;
                peerConnection.getClass();
                PeerConnection.PeerConnectionState peerConnectionStateC = peerConnection.c();
                peerConnectionStateC.getClass();
                return Boolean.valueOf(peerConnectionStateC == PeerConnection.PeerConnectionState.b);
        }
    }
}
