package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hc9 extends dv9 implements bb5 {
    public float X;
    public int Y;
    public /* synthetic */ Object Z;
    public no9 b;
    public z86 c;
    public int d;
    public int e;
    public long f;
    public long g;
    public final /* synthetic */ ec9 y1;
    public final /* synthetic */ xh3 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc9(ec9 ec9Var, xh3 xh3Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.y1 = ec9Var;
        this.z1 = xh3Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        hc9 hc9Var = new hc9(this.y1, this.z1, jf3Var);
        hc9Var.Z = obj;
        return hc9Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((hc9) create((ztb) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02af  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:113:0x0358  */
    /* JADX WARN: Code duplicated, block: B:114:0x0360  */
    /* JADX WARN: Code duplicated, block: B:116:0x0364  */
    /* JADX WARN: Code duplicated, block: B:119:0x0392  */
    /* JADX WARN: Code duplicated, block: B:120:0x039b  */
    /* JADX WARN: Code duplicated, block: B:122:0x039f  */
    /* JADX WARN: Code duplicated, block: B:123:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:125:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:129:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:139:0x040f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0420  */
    /* JADX WARN: Code duplicated, block: B:147:0x0436 A[LOOP:0: B:37:0x00db->B:147:0x0436, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x041b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0143 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[LOOP:4: B:27:0x00b5->B:171:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:45:0x010c  */
    /* JADX WARN: Code duplicated, block: B:49:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0130  */
    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code duplicated, block: B:56:0x013d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x023d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0246  */
    /* JADX WARN: Code duplicated, block: B:90:0x024a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0253  */
    /* JADX WARN: Code duplicated, block: B:94:0x027f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0288  */
    /* JADX WARN: Code duplicated, block: B:97:0x028c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0295  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00a0 -> B:7:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x00bb
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r42) {
        /*
            Method dump skipped, instruction units count: 1123
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
