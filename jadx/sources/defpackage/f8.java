package defpackage;

import kotlin.jvm.functions.Function1;
import livekit.org.webrtc.PeerConnection;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f8 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8() {
        super(2, null);
        this.a = 1;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                f8 f8Var = new f8(2, jf3Var, 0);
                f8Var.c = obj;
                return f8Var;
            case 1:
                f8 f8Var2 = new f8(2, jf3Var, 1);
                f8Var2.c = obj;
                return f8Var2;
            case 2:
                f8 f8Var3 = new f8(2, jf3Var, 2);
                f8Var3.c = obj;
                return f8Var3;
            case 3:
                f8 f8Var4 = new f8(2, jf3Var, 3);
                f8Var4.c = obj;
                return f8Var4;
            case 4:
                f8 f8Var5 = new f8(2, jf3Var, 4);
                f8Var5.c = obj;
                return f8Var5;
            default:
                f8 f8Var6 = new f8(2, jf3Var, 5);
                f8Var6.c = obj;
                return f8Var6;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((f8) create((g8) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                ((f8) create((va9) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3.a;
            case 2:
                return ((f8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((f8) create((PeerConnection) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((f8) create((Function1) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((f8) create((x25) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00dd -> B:56:0x00e0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:47:0x00bc
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f8(int i, jf3 jf3Var, int i2) {
        super(i, jf3Var);
        this.a = i2;
    }
}
