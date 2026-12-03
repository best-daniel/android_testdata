package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e54 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ m54 b;

    public /* synthetic */ e54(m54 m54Var, int i) {
        this.a = i;
        this.b = m54Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        m54 m54Var = this.b;
        switch (i) {
            case 0:
                h54 h54Var = (h54) obj;
                h54Var.getClass();
                m54Var.c.a(h54Var.a, h54Var.b, h54Var.c);
                return iic.a;
            case 1:
                String str = (String) obj;
                str.getClass();
                fa0 fa0Var = m54Var.h;
                if (fa0Var != null) {
                    fa0Var.invoke(str);
                }
                return iic.a;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                c54 c54Var = m54Var.d;
                long jNanoTime = System.nanoTime();
                float fC = pj1.c((fFloatValue - (-2.0f)) / 12.0f, 0.0f, 1.0f);
                synchronized (c54Var.a) {
                    try {
                        if (c54Var.g == 0) {
                            c54Var.g = jNanoTime;
                        }
                        c54Var.e = Math.max(c54Var.e, fC);
                        while (true) {
                            long j = c54Var.g;
                            if (jNanoTime - j >= 50000000) {
                                c54Var.g = j + 50000000;
                                c54Var.a(c54Var.e, jNanoTime);
                                c54Var.e = fC;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return iic.a;
            case 3:
                String str2 = (String) obj;
                str2.getClass();
                fa0 fa0Var2 = m54Var.h;
                if (fa0Var2 != null) {
                    fa0Var2.invoke(str2);
                }
                return iic.a;
            default:
                ((String) obj).getClass();
                m83 m83Var = m54Var.i;
                if (m83Var != null) {
                    m83Var.invoke();
                }
                return iic.a;
        }
    }
}
