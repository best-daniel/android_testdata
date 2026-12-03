package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f38 extends utb implements bb5 {
    public final /* synthetic */ oo9 X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ h38 Z;
    public jo9 a;
    public jo9 b;
    public int c;
    public int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ lo9 f;
    public final /* synthetic */ oo9 g;
    public final /* synthetic */ float y1;
    public final /* synthetic */ yja z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f38(lo9 lo9Var, oo9 oo9Var, oo9 oo9Var2, float f, h38 h38Var, float f2, yja yjaVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.f = lo9Var;
        this.g = oo9Var;
        this.X = oo9Var2;
        this.Y = f;
        this.Z = h38Var;
        this.y1 = f2;
        this.z1 = yjaVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        f38 f38Var = new f38(this.f, this.g, this.X, this.Y, this.Z, this.y1, this.z1, jf3Var);
        f38Var.e = obj;
        return f38Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((f38) create((xja) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x007c  */
    /* JADX WARN: Code duplicated, block: B:17:0x009e  */
    /* JADX WARN: Code duplicated, block: B:20:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:22:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:26:0x016b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0172  */
    /* JADX WARN: Code duplicated, block: B:32:0x0177  */
    /* JADX WARN: Code duplicated, block: B:35:0x0196  */
    /* JADX WARN: Code duplicated, block: B:38:0x01a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0196 -> B:36:0x0197). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01a9 -> B:13:0x0076). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f38.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
