package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aqa extends utb implements bb5 {
    public int a;
    public final /* synthetic */ double b;
    public final /* synthetic */ cqa c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aqa(double d, cqa cqaVar, int i, long j, long j2, jf3 jf3Var) {
        super(2, jf3Var);
        this.b = d;
        this.c = cqaVar;
        this.d = i;
        this.e = j;
        this.f = j2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new aqa(this.b, this.c, this.d, this.e, this.f, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((aqa) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Double d;
        zh3 zh3Var = zh3.a;
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            long j = (long) (this.b * 1000.0d);
            this.a = 1;
            if (zmf.d(j, this) == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        cqa cqaVar = this.c;
        Object obj2 = cqaVar.f;
        int i2 = this.d;
        long j2 = this.e;
        long j3 = this.f;
        synchronized (obj2) {
            if (((HashMap) cqaVar.g.d).containsKey(new Integer(i2))) {
                long jNanoTime = System.nanoTime();
                long j4 = jNanoTime - j2;
                tpa tpaVar = cqaVar.g;
                long j5 = tpaVar.b;
                Long l = (Long) tpaVar.e;
                d = new Double(120.0d - ((j4 - Math.min(j4, (j5 + (l != null ? jNanoTime - l.longValue() : 0L)) - j3)) / 1.0E9d));
            } else {
                d = null;
            }
        }
        if (d == null) {
            return iic.a;
        }
        double dDoubleValue = d.doubleValue();
        cqa cqaVar2 = this.c;
        int i3 = this.d;
        if (dDoubleValue <= 0.01d) {
            cqaVar2.b(i3, new ppa("program_timeout", ""));
        } else {
            wye.e(cqaVar2.e, null, null, new aqa(Math.max(d.doubleValue(), 0.25d), cqaVar2, i3, this.e, this.f, null), 3);
        }
        return iic.a;
    }
}
