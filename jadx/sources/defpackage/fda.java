package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fda extends utb implements bb5 {
    public final /* synthetic */ bb5 A1;
    public final /* synthetic */ Function3 B1;
    public final /* synthetic */ String C1;
    public final /* synthetic */ boolean D1;
    public final /* synthetic */ Function1 E1;
    public final /* synthetic */ int F1;
    public final /* synthetic */ Function1 G1;
    public final /* synthetic */ kda X;
    public final /* synthetic */ ye4 Y;
    public final /* synthetic */ bca Z;
    public no9 a;
    public hca b;
    public long c;
    public long d;
    public int e;
    public int f;
    public /* synthetic */ Object g;
    public final /* synthetic */ String y1;
    public final /* synthetic */ int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fda(kda kdaVar, ye4 ye4Var, bca bcaVar, String str, int i, bb5 bb5Var, Function3 function3, String str2, boolean z, Function1 function1, int i2, Function1 function2, jf3 jf3Var) {
        super(2, jf3Var);
        this.X = kdaVar;
        this.Y = ye4Var;
        this.Z = bcaVar;
        this.y1 = str;
        this.z1 = i;
        this.A1 = bb5Var;
        this.B1 = function3;
        this.C1 = str2;
        this.D1 = z;
        this.E1 = function1;
        this.F1 = i2;
        this.G1 = function2;
    }

    public static final void h(kda kdaVar, boolean z, int i, Function1 function1, long j, no9 no9Var, nda ndaVar) {
        Integer num;
        long jLongValue = ((Number) kdaVar.b.invoke()).longValue();
        boolean z2 = z || ((num = kdaVar.l) != null && num.intValue() == i);
        if (function1 != null) {
            long j2 = kdaVar.f;
            Long l = kdaVar.g;
            function1.invoke(new oda(ndaVar, z2, ((j2 + (l != null ? jLongValue - l.longValue() : 0L)) - j) / 1.0E9d, (jLongValue - no9Var.a) / 1.0E9d));
        }
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        fda fdaVar = new fda(this.X, this.Y, this.Z, this.y1, this.z1, this.A1, this.B1, this.C1, this.D1, this.E1, this.F1, this.G1, jf3Var);
        fdaVar.g = obj;
        return fdaVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((fda) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12591. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r43) {
        /*
            Method dump skipped, instruction units count: 1259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fda.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
