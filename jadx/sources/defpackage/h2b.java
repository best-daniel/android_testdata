package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 h2b[], still in use, count: 1, list:
  (r0v1 h2b[]) from 0x0026: CONSTRUCTOR (r0v1 h2b[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class h2b {
    /* JADX INFO: Fake field, exist only in values array */
    BOOT_FAILURE("boot_failure"),
    /* JADX INFO: Fake field, exist only in values array */
    UPDATE_REQUIRED("update_required"),
    /* JADX INFO: Fake field, exist only in values array */
    ACCOUNT_READ_FAILURE("account_read_failure");

    public static final /* synthetic */ qq4 c;
    public final String a;

    static {
        c = new qq4(h2bVarArr);
    }

    public h2b(String str) {
        super(str, i);
        this.a = str;
    }

    public static h2b valueOf(String str) {
        return (h2b) Enum.valueOf(h2b.class, str);
    }

    public static h2b[] values() {
        return (h2b[]) b.clone();
    }
}
