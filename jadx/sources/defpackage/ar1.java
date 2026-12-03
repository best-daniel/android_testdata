package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ar1[], still in use, count: 1, list:
  (r0v1 ar1[]) from 0x0032: CONSTRUCTOR (r0v1 ar1[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:51) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ar1 {
    /* JADX INFO: Fake field, exist only in values array */
    Bar("bar"),
    /* JADX INFO: Fake field, exist only in values array */
    Line("line"),
    /* JADX INFO: Fake field, exist only in values array */
    Pie("pie"),
    Scatter("scatter");

    public static final /* synthetic */ qq4 d;
    public final String a;

    static {
        d = new qq4(ar1VarArr);
    }

    public ar1(String str) {
        super(str, i);
        this.a = str;
    }

    public static ar1 valueOf(String str) {
        return (ar1) Enum.valueOf(ar1.class, str);
    }

    public static ar1[] values() {
        return (ar1[]) c.clone();
    }
}
