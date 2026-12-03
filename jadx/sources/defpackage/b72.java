package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b72 implements Function1 {
    public final /* synthetic */ int a = 4;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b72(nr4 nr4Var, ns9 ns9Var, b bVar, int i, int i2) {
        this.d = nr4Var;
        this.e = ns9Var;
        this.f = bVar;
        this.b = i;
        this.c = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        wb2 wb2Var;
        int i = this.a;
        int i2 = 0;
        iic iicVar = iic.a;
        int i3 = this.c;
        int i4 = this.b;
        Object obj2 = this.f;
        Object obj3 = this.d;
        Object obj4 = this.e;
        switch (i) {
            case 0:
                p09 p09Var = (p09) obj3;
                es0 es0Var = (es0) obj2;
                p09 p09Var2 = (p09) obj4;
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                o09.m(o09Var, p09Var, 0, es0Var.a(p09Var.b, i4));
                o09.m(o09Var, p09Var2, i3 - p09Var2.a, es0Var.a(p09Var2.b, i4));
                return iicVar;
            case 1:
                String str = (String) obj3;
                tb2 tb2Var = (tb2) obj4;
                String str2 = (String) obj2;
                j5a j5aVar = (j5a) obj;
                j5aVar.getClass();
                jec jecVar = str != null ? (jec) vb2.h(j5aVar, "SELECT COALESCE(seq, send_after_seq) AS sort_seq, (seq IS NULL) AS provisional, local_order\nFROM messages WHERE room_id = ? AND id = ?", new Object[]{str2, str}, new i62(16)) : null;
                if (jecVar == null) {
                    int i5 = i4 + i3;
                    tb2Var.getClass();
                    List listP = tb2.p(j5aVar, str2, i5 + 1, true);
                    wb2Var = new wb2(tb2Var.o(j5aVar, str2, jv2.i0(jv2.n0(listP, i5))), ((ArrayList) listP).size() > i5, true);
                } else {
                    Object obj5 = jecVar.c;
                    Object obj6 = jecVar.b;
                    Object obj7 = jecVar.a;
                    String strE = tob.e("\n                    SELECT * FROM messages WHERE room_id = ? AND (kind IN ('call', 'agent_request') OR channel = 'chat')\n                        AND (COALESCE(seq, send_after_seq), seq IS NULL, local_order) < (?, ?, ?)\n                    ORDER BY COALESCE(seq, send_after_seq) DESC, (seq IS NULL) DESC, local_order DESC LIMIT ?\n                    ");
                    Object[] objArr = {str2, obj7, obj6, obj5, Integer.valueOf(i4 + 1)};
                    p5a p5aVarT0 = j5aVar.t0(strE);
                    try {
                        vb2.a(p5aVarT0, objArr);
                        ArrayList arrayListF = vb2.f(new bl3(p5aVarT0));
                        u0e.i(p5aVarT0, null);
                        String strE2 = tob.e("\n                    SELECT * FROM messages WHERE room_id = ? AND (kind IN ('call', 'agent_request') OR channel = 'chat')\n                        AND (COALESCE(seq, send_after_seq), seq IS NULL, local_order) >= (?, ?, ?)\n                    ORDER BY COALESCE(seq, send_after_seq), (seq IS NULL), local_order LIMIT ?\n                    ");
                        int i6 = i3 + 2;
                        Object[] objArr2 = {str2, obj7, obj6, obj5, Integer.valueOf(i6)};
                        p5a p5aVarT1 = j5aVar.t0(strE2);
                        try {
                            vb2.a(p5aVarT1, objArr2);
                            ArrayList arrayListF2 = vb2.f(new bl3(p5aVarT1));
                            u0e.i(p5aVarT1, null);
                            wb2Var = new wb2(tb2Var.o(j5aVar, str2, jv2.e0(jv2.i0(jv2.n0(arrayListF, i4)), jv2.n0(arrayListF2, i3 + 1))), arrayListF.size() > i4, arrayListF2.size() < i6);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                u0e.i(p5aVarT1, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            u0e.i(p5aVarT0, th3);
                            throw th4;
                        }
                    }
                }
                return wb2Var;
            case 2:
                p09[] p09VarArr = (p09[]) obj3;
                z1a z1aVar = (z1a) obj4;
                int[] iArr = (int[]) obj2;
                o09 o09Var2 = (o09) obj;
                int length = p09VarArr.length;
                int i7 = 0;
                while (i2 < length) {
                    p09 p09Var3 = p09VarArr[i2];
                    int i8 = i7 + 1;
                    p09Var3.getClass();
                    Object objC = p09Var3.C();
                    x1a x1aVar = objC instanceof x1a ? (x1a) objC : null;
                    ykf ykfVar = x1aVar != null ? x1aVar.c : null;
                    int i9 = this.b;
                    o09Var2.j(0.0f, iArr[i7], ykfVar != null ? ykfVar.b(i9, p09Var3.b, vv6.a, p09Var3, this.c) : z1aVar.b.a(p09Var3.b, i9), p09Var3);
                    i2++;
                    i7 = i8;
                }
                return iicVar;
            case 3:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return pc6.a(pc6Var, null, ((nr4) obj3).f(((ns9) obj4).b, (b) obj2, i4, i3).b, null, false, true, false, null, null, null, false, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -83);
            default:
                p09 p09Var4 = (p09) obj3;
                o09.l((o09) obj, p09Var4, ((pa6) ((g2d) obj4).E1.invoke(new xa6((((long) (i4 - p09Var4.a)) << 32) | (((long) (i3 - p09Var4.b)) & 4294967295L)), ((ls7) obj2).getLayoutDirection())).a);
                return iicVar;
        }
    }

    public /* synthetic */ b72(p09 p09Var, es0 es0Var, int i, p09 p09Var2, int i2) {
        this.d = p09Var;
        this.f = es0Var;
        this.b = i;
        this.e = p09Var2;
        this.c = i2;
    }

    public /* synthetic */ b72(g2d g2dVar, int i, p09 p09Var, int i2, ls7 ls7Var) {
        this.e = g2dVar;
        this.b = i;
        this.d = p09Var;
        this.c = i2;
        this.f = ls7Var;
    }

    public /* synthetic */ b72(String str, int i, int i2, tb2 tb2Var, String str2) {
        this.d = str;
        this.b = i;
        this.c = i2;
        this.e = tb2Var;
        this.f = str2;
    }

    public /* synthetic */ b72(p09[] p09VarArr, z1a z1aVar, int i, int i2, int[] iArr) {
        this.d = p09VarArr;
        this.e = z1aVar;
        this.b = i;
        this.c = i2;
        this.f = iArr;
    }
}
