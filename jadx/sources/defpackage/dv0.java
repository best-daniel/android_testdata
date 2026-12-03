package defpackage;

import java.io.IOException;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dv0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dv0(long j, ykb ykbVar) {
        this.a = 7;
        this.b = j;
        this.c = ykbVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws NoSuchMethodException, ClassNotFoundException, IOException {
        int i = this.a;
        long j = this.b;
        iic iicVar = iic.a;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                a61 a61Var = (a61) obj;
                a61Var.getClass();
                long jF = a61Var.a.f();
                float fC = a61Var.c();
                int i2 = rn5.a;
                return a61Var.b(new iv0(((qn5) obj2).f(jF, fC, vv6.a), this.b, new apb(1.2f * a61Var.c(), 0.0f, 0, 0, null, 30), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (a61Var.a.f() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L)) - (a61Var.c() * 2.0f)) - (a61Var.c() * 0.9f))) & 4294967295L)));
            case 1:
                f11 f11Var = (f11) obj2;
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                if (f11Var != null) {
                    pc4.F0(pc4Var, f11Var, 0L, 0L, 0.0f, null, 0, 126);
                } else {
                    pc4.m0(pc4Var, this.b, 0L, 0L, 0.0f, 126);
                }
                return iicVar;
            case 2:
                String str = (String) obj2;
                j5a j5aVar = (j5a) obj;
                j5aVar.getClass();
                Set set = f92.a;
                str.getClass();
                lr8 lr8Var = (lr8) vb2.h(j5aVar, "SELECT read_seq, cursor_seq FROM rooms WHERE room_id = ?", new Object[]{str}, new i62(7));
                if (lr8Var != null && j <= ((Number) lr8Var.a).longValue()) {
                    return e92.a;
                }
                e92 e92Var = e92.b;
                if (lr8Var == null || j > ((Number) lr8Var.b).longValue()) {
                    Integer numI = vb2.i(j5aVar, "SELECT EXISTS (SELECT 1 FROM messages WHERE room_id = ? AND seq = ? AND origin != 'send')", str, Long.valueOf(j));
                    if ((numI != null ? numI.intValue() : 0) == 0) {
                        return e92.c;
                    }
                }
                return e92Var;
            case 3:
                a61 a61Var2 = (a61) obj;
                a61Var2.getClass();
                return a61Var2.b(new dv0((bpb) ((Function1) obj2).invoke(a61Var2), j, 4));
            case 4:
                bpb bpbVar = (bpb) obj2;
                pc4 pc4Var2 = (pc4) obj;
                pc4Var2.getClass();
                pc4.N0(pc4Var2, bpbVar.a, this.b, 0.0f, bpbVar.b, 52);
                return iicVar;
            case 5:
                zy6 zy6Var = (zy6) obj2;
                zy6Var.d(pa6.d(((pa6) ((yr) obj).e()).a, j));
                zy6Var.c.invoke();
                return iicVar;
            case 6:
                p09 p09Var = (p09) obj2;
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                o09Var.j(0.0f, 0, bd3.g(j) - p09Var.b, p09Var);
                return iicVar;
            default:
                pc4.m0((pc4) obj, this.b, 0L, 0L, pj1.c(((Number) ((ykb) obj2).getValue()).floatValue(), 0.0f, 1.0f), 118);
                return iicVar;
        }
    }

    public /* synthetic */ dv0(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }
}
