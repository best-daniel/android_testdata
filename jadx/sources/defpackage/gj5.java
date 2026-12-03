package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 gj5[], still in use, count: 1, list:
  (r0v1 gj5[]) from 0x001e: CONSTRUCTOR (r0v1 gj5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:31) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class gj5 {
    /* JADX INFO: Fake field, exist only in values array */
    Leading("leading"),
    Trailing("trailing");

    public static final tsf b = new tsf(27);
    public static final /* synthetic */ qq4 e;
    public final String a;

    static {
        e = new qq4(new gj5[]{r0, r1});
    }

    public gj5(String str) {
        super(str, i);
        this.a = str;
    }

    public static gj5 valueOf(String str) {
        return (gj5) Enum.valueOf(gj5.class, str);
    }

    public static gj5[] values() {
        return (gj5[]) d.clone();
    }
}
