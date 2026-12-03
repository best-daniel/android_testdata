package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cb4 extends dv9 implements bb5 {
    public final /* synthetic */ fb4 A1;
    public final /* synthetic */ float B1;
    public final /* synthetic */ boolean C1;
    public final /* synthetic */ f05 D1;
    public final /* synthetic */ ma5 E1;
    public final /* synthetic */ Function1 F1;
    public final /* synthetic */ float G1;
    public final /* synthetic */ Function1 H1;
    public final /* synthetic */ y68 I1;
    public float X;
    public float Y;
    public float Z;
    public b59 b;
    public long c;
    public int d;
    public int e;
    public int f;
    public float g;
    public int y1;
    public /* synthetic */ Object z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb4(fb4 fb4Var, float f, boolean z, f05 f05Var, ma5 ma5Var, Function1 function1, float f2, Function1 function2, y68 y68Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.A1 = fb4Var;
        this.B1 = f;
        this.C1 = z;
        this.D1 = f05Var;
        this.E1 = ma5Var;
        this.F1 = function1;
        this.G1 = f2;
        this.H1 = function2;
        this.I1 = y68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        cb4 cb4Var = new cb4(this.A1, this.B1, this.C1, this.D1, this.E1, this.F1, this.G1, this.H1, this.I1, jf3Var);
        cb4Var.z1 = obj;
        return cb4Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((cb4) create((ztb) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00bd -> B:173:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 7781. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
