package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cv0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ykb b;

    public /* synthetic */ cv0(ykb ykbVar, int i) {
        this.a = i;
        this.b = ykbVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        ykb ykbVar = this.b;
        switch (i) {
            case 0:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 1:
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                fw9Var2.m(((Number) ykbVar.getValue()).floatValue());
                fw9Var2.v(icf.a(0.0f, 0.5f));
                return iicVar;
            case 2:
                s6c s6cVar = (s6c) obj;
                s6cVar.getClass();
                s6cVar.setMirror(((Boolean) ykbVar.getValue()).booleanValue());
                return iicVar;
            case 3:
                fw9 fw9Var3 = (fw9) obj;
                fw9Var3.getClass();
                fw9Var3.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 4:
                fw9 fw9Var4 = (fw9) obj;
                fw9Var4.getClass();
                fw9Var4.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 5:
                fw9 fw9Var5 = (fw9) obj;
                fw9Var5.getClass();
                fw9Var5.b(((Number) ykbVar.getValue()).floatValue());
                fw9Var5.z((1.0f - ((Number) ykbVar.getValue()).floatValue()) * fw9Var5.E1.c() * 12.0f);
                return iicVar;
            case 6:
                fw9 fw9Var6 = (fw9) obj;
                fw9Var6.getClass();
                float fFloatValue = 1.0f - (((Number) ykbVar.getValue()).floatValue() * 0.4f);
                fw9Var6.m(fFloatValue);
                fw9Var6.n(fFloatValue);
                fw9Var6.b(1.0f - ((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 7:
                fw9 fw9Var7 = (fw9) obj;
                fw9Var7.getClass();
                float fFloatValue2 = (((Number) ykbVar.getValue()).floatValue() * 0.5f) + 0.5f;
                fw9Var7.m(fFloatValue2);
                fw9Var7.n(fFloatValue2);
                fw9Var7.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 8:
                fw9 fw9Var8 = (fw9) obj;
                fw9Var8.getClass();
                fw9Var8.l((1.0f - ((Number) ykbVar.getValue()).floatValue()) * (-45.0f));
                fw9Var8.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 9:
                fw9 fw9Var9 = (fw9) obj;
                fw9Var9.getClass();
                fw9Var9.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 10:
                fw9 fw9Var10 = (fw9) obj;
                fw9Var10.getClass();
                fw9Var10.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 11:
                fw9 fw9Var11 = (fw9) obj;
                fw9Var11.getClass();
                fw9Var11.l(((Number) ykbVar.getValue()).floatValue() - 90.0f);
                fw9Var11.b(((Number) ykbVar.getValue()).floatValue() / 90.0f);
                return iicVar;
            case 12:
                fw9 fw9Var12 = (fw9) obj;
                fw9Var12.getClass();
                fw9Var12.l(((Number) ykbVar.getValue()).floatValue());
                fw9Var12.b(1.0f - (((Number) ykbVar.getValue()).floatValue() / 90.0f));
                return iicVar;
            case 13:
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                float fK0 = pc4Var.k0(3.0f);
                float f = fK0 / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (pc4Var.f() >> 32)) - fK0)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (pc4Var.f() & 4294967295L)) - fK0)) & 4294967295L);
                long j = qv2.e;
                pc4.a0(pc4Var, qv2.c(0.35f, j), (d8b.c(pc4Var.f()) - fK0) / 2.0f, 0L, 0.0f, new apb(fK0, 0.0f, 0, 0, null, 30), 108);
                pc4.L(pc4Var, j, -90.0f, Math.max(0.02f, ((Number) ykbVar.getValue()).floatValue()) * 360.0f, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32), jFloatToRawIntBits, 0.0f, new apb(fK0, 0.0f, 1, 0, null, 26), 832);
                return iicVar;
            case 14:
                fw9 fw9Var13 = (fw9) obj;
                fw9Var13.getClass();
                fw9Var13.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 15:
                fw9 fw9Var14 = (fw9) obj;
                fw9Var14.getClass();
                fw9Var14.l(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 16:
                fw9 fw9Var15 = (fw9) obj;
                fw9Var15.getClass();
                c28.n(fw9Var15, ((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 17:
                fw9 fw9Var16 = (fw9) obj;
                fw9Var16.getClass();
                fw9Var16.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 18:
                fw9 fw9Var17 = (fw9) obj;
                fw9Var17.getClass();
                fw9Var17.b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 19:
                return new pa6(((long) ((p24) obj).z0(((ja4) ykbVar.getValue()).a)) << 32);
            default:
                ((fw9) obj).b(((Number) ykbVar.getValue()).floatValue());
                return iicVar;
        }
    }
}
