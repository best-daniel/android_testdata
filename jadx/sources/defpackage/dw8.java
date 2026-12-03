package defpackage;

import livekit.org.webrtc.MediaConstraints;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dw8 extends utb implements bb5 {
    public oo9 a;
    public int b;
    public final /* synthetic */ MediaConstraints c;
    public final /* synthetic */ sw8 d;
    public final /* synthetic */ mo9 e;
    public final /* synthetic */ oo9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw8(MediaConstraints mediaConstraints, sw8 sw8Var, mo9 mo9Var, oo9 oo9Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = mediaConstraints;
        this.d = sw8Var;
        this.e = mo9Var;
        this.f = oo9Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new dw8(this.c, this.d, this.e, this.f, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((dw8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:233:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:235:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:237:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:239:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:243:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x05c5, code lost:
    
        if (r0 == r14) goto L227;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:237:0x05e3, please report this as an issue */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) throws android.javax.sdp.SdpParseException {
        /*
            Method dump skipped, instruction units count: 1537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
