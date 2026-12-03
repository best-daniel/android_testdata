package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 hs6[], still in use, count: 1, list:
  (r0v1 hs6[]) from 0x001e: CONSTRUCTOR (r0v1 hs6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:31) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class hs6 {
    REQUESTING("requesting"),
    /* JADX INFO: Fake field, exist only in values array */
    APPROVING("approving");

    public static final /* synthetic */ qq4 d;
    public final String a;

    static {
        d = new qq4(hs6VarArr);
    }

    public hs6(String str) {
        super(str, i);
        this.a = str;
    }

    public static hs6 valueOf(String str) {
        return (hs6) Enum.valueOf(hs6.class, str);
    }

    public static hs6[] values() {
        return (hs6[]) c.clone();
    }
}
