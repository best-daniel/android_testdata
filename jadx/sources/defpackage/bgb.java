package defpackage;

import java.util.ArrayList;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 bgb[], still in use, count: 1, list:
  (r0v1 bgb[]) from 0x0044: CONSTRUCTOR (r1v2 qq4) = (r0v1 bgb[]) A[MD:(java.lang.Enum[]):void (m)] (LINE:69) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bgb {
    FRIENDS("friends"),
    BLOCKED("blocked"),
    INVITE("invite"),
    ACTIVITY("activity"),
    REQUESTS("requests");

    public static final /* synthetic */ qq4 Y;
    public static final um6 b;
    public final String a;

    static {
        qq4 qq4Var = new qq4(bgbVarArr);
        Y = qq4Var;
        b = new um6(10);
        ArrayList arrayList = new ArrayList();
        x2 x2Var = new x2(qq4Var, 0);
        while (x2Var.hasNext()) {
            Object next = x2Var.next();
            ((bgb) next).getClass();
            arrayList.add(next);
        }
        jv2.A0(arrayList);
    }

    public bgb(String str) {
        super(str, i);
        this.a = str;
    }

    public static bgb valueOf(String str) {
        return (bgb) Enum.valueOf(bgb.class, str);
    }

    public static bgb[] values() {
        return (bgb[]) X.clone();
    }
}
