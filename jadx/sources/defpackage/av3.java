package defpackage;

import java.util.HashMap;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class av3 {
    public static final ag0 h = new ag0(2);
    public static final Random i = new Random();
    public cu7 d;
    public String f;
    public final a8c a = new a8c();
    public final z7c b = new z7c();
    public final HashMap c = new HashMap();
    public b8c e = b8c.a;
    public long g = -1;

    public final void a(zu3 zu3Var) {
        long j = zu3Var.c;
        if (j != -1 && zu3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final zu3 b(int i2, mu7 mu7Var) {
        long j;
        long j2;
        long j3;
        HashMap map = this.c;
        zu3 zu3Var = null;
        long j4 = Long.MAX_VALUE;
        for (zu3 zu3Var2 : map.values()) {
            long j5 = zu3Var2.c;
            mu7 mu7Var2 = zu3Var2.d;
            if (j5 == -1 && i2 == zu3Var2.b && mu7Var != null) {
                long j6 = mu7Var.d;
                av3 av3Var = zu3Var2.g;
                j = -1;
                zu3 zu3Var3 = (zu3) av3Var.c.get(av3Var.f);
                if (zu3Var3 != null) {
                    j3 = zu3Var3.c;
                    if (j3 == -1) {
                        j3 = av3Var.g + 1;
                    }
                } else {
                    j3 = av3Var.g + 1;
                }
                if (j6 >= j3) {
                    zu3Var2.c = j6;
                }
            } else {
                j = -1;
            }
            if (mu7Var != null) {
                long j7 = mu7Var.d;
                if (j7 != j) {
                    if (mu7Var2 == null) {
                        if (!mu7Var.c() && j7 == zu3Var2.c) {
                            j2 = zu3Var2.c;
                            if (j2 != j || j2 < j4) {
                                zu3Var = zu3Var2;
                                j4 = j2;
                            } else if (j2 == j4) {
                                String str = mmc.a;
                                if (zu3Var.d != null && mu7Var2 != null) {
                                    zu3Var = zu3Var2;
                                }
                            }
                        }
                    } else if (j7 == mu7Var2.d && mu7Var.b == mu7Var2.b && mu7Var.c == mu7Var2.c) {
                        j2 = zu3Var2.c;
                        if (j2 != j) {
                        }
                        zu3Var = zu3Var2;
                        j4 = j2;
                    }
                }
            }
            if (i2 == zu3Var2.b) {
                j2 = zu3Var2.c;
                if (j2 != j) {
                }
                zu3Var = zu3Var2;
                j4 = j2;
            }
        }
        if (zu3Var != null) {
            return zu3Var;
        }
        String str2 = (String) h.get();
        zu3 zu3Var4 = new zu3(this, str2, i2, mu7Var);
        map.put(str2, zu3Var4);
        return zu3Var4;
    }

    public final synchronized String c(b8c b8cVar, mu7 mu7Var) {
        return b(b8cVar.g(mu7Var.a, this.b).c, mu7Var).a;
    }

    public final void d(mi miVar) {
        mu7 mu7Var;
        b8c b8cVar = miVar.b;
        int i2 = miVar.c;
        mu7 mu7Var2 = miVar.d;
        boolean zP = b8cVar.p();
        String str = this.f;
        HashMap map = this.c;
        if (zP) {
            if (str != null) {
                zu3 zu3Var = (zu3) map.get(str);
                zu3Var.getClass();
                a(zu3Var);
                return;
            }
            return;
        }
        zu3 zu3Var2 = (zu3) map.get(str);
        this.f = b(i2, mu7Var2).a;
        e(miVar);
        if (mu7Var2 != null) {
            long j = mu7Var2.d;
            if (mu7Var2.c()) {
                if (zu3Var2 != null && zu3Var2.c == j && (mu7Var = zu3Var2.d) != null && mu7Var.b == mu7Var2.b && mu7Var.c == mu7Var2.c) {
                    return;
                }
                b(i2, new mu7(mu7Var2.a, j));
                this.d.getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x001c, B:13:0x0028, B:16:0x002f, B:22:0x003a, B:24:0x0046, B:26:0x004c, B:32:0x0057, B:34:0x0063, B:35:0x0067, B:37:0x006c, B:39:0x0072, B:41:0x0089, B:42:0x00b6, B:44:0x00ba, B:45:0x00c1, B:47:0x00cb, B:49:0x00cf), top: B:54:0x0001 }] */
    public final synchronized void e(mi miVar) {
        long j;
        this.d.getClass();
        if (miVar.b.p()) {
            return;
        }
        mu7 mu7Var = miVar.d;
        if (mu7Var != null) {
            long j2 = mu7Var.d;
            if (j2 != -1) {
                zu3 zu3Var = (zu3) this.c.get(this.f);
                if (zu3Var != null) {
                    j = zu3Var.c;
                    if (j == -1) {
                        j = this.g + 1;
                    }
                } else {
                    j = this.g + 1;
                }
                if (j2 < j) {
                    return;
                }
            }
            zu3 zu3Var2 = (zu3) this.c.get(this.f);
            if (zu3Var2 != null && zu3Var2.c == -1 && zu3Var2.b != miVar.c) {
                return;
            }
        }
        zu3 zu3VarB = b(miVar.c, miVar.d);
        if (this.f == null) {
            this.f = zu3VarB.a;
        }
        mu7 mu7Var2 = miVar.d;
        if (mu7Var2 != null && mu7Var2.c()) {
            mu7 mu7Var3 = miVar.d;
            zu3 zu3VarB2 = b(miVar.c, new mu7(mu7Var3.a, mu7Var3.d, mu7Var3.b));
            if (!zu3VarB2.e) {
                zu3VarB2.e = true;
                miVar.b.g(miVar.d.a, this.b);
                this.b.d(miVar.d.b);
                Math.max(0L, mmc.T(0L) + mmc.T(this.b.e));
                this.d.getClass();
            }
        }
        if (!zu3VarB.e) {
            zu3VarB.e = true;
            this.d.getClass();
        }
        if (zu3VarB.a.equals(this.f) && !zu3VarB.f) {
            zu3VarB.f = true;
            this.d.e(miVar, zu3VarB.a);
        }
    }
}
