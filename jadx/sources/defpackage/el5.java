package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 el5[], still in use, count: 1, list:
  (r0v1 el5[]) from 0x0054: CONSTRUCTOR (r0v1 el5[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:85) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class el5 {
    PLANNED("planned"),
    RUNNING("running"),
    WAITING("waiting"),
    /* JADX INFO: Fake field, exist only in values array */
    DONE("done"),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED("failed"),
    /* JADX INFO: Fake field, exist only in values array */
    INTERRUPTED("interrupted"),
    /* JADX INFO: Fake field, exist only in values array */
    CANCELED("canceled");

    public static final pt2 b = new pt2(28);
    public static final /* synthetic */ qq4 g;
    public final String a;

    static {
        g = new qq4(new el5[]{r0, r1, r2, new el5("done"), new el5("failed"), new el5("interrupted"), new el5("canceled")});
    }

    public el5(String str) {
        super(str, i);
        this.a = str;
    }

    public static el5 valueOf(String str) {
        return (el5) Enum.valueOf(el5.class, str);
    }

    public static el5[] values() {
        return (el5[]) f.clone();
    }
}
