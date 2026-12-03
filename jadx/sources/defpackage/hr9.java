package defpackage;

import livekit.org.webrtc.MediaStreamTrack;
import livekit.org.webrtc.RtpReceiver;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hr9 extends utb implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a = 0;
    public int b;
    public int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr9(ir9 ir9Var, MediaStreamTrack mediaStreamTrack, String str, ro roVar, RtpReceiver rtpReceiver, boolean z, int i, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = ir9Var;
        this.f = mediaStreamTrack;
        this.g = str;
        this.X = roVar;
        this.Y = rtpReceiver;
        this.d = z;
        this.c = i;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (i) {
            case 0:
                return new hr9((ir9) obj6, (MediaStreamTrack) obj5, (String) obj4, (ro) obj3, (RtpReceiver) obj2, this.d, this.c, jf3Var);
            default:
                return new hr9(this.d, (rd6) obj6, (wqa) obj5, (k1d) obj4, (y68) obj3, (y68) obj2, jf3Var);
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
                break;
        }
        return ((hr9) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005e -> B:21:0x0062). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:32:0x0091
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hr9.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr9(boolean z, rd6 rd6Var, wqa wqaVar, k1d k1dVar, y68 y68Var, y68 y68Var2, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = z;
        this.e = rd6Var;
        this.f = wqaVar;
        this.g = k1dVar;
        this.X = y68Var;
        this.Y = y68Var2;
    }
}
