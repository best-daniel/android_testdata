package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 ik6[], still in use, count: 1, list:
  (r0v1 ik6[]) from 0x0026: CONSTRUCTOR (r0v1 ik6[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class ik6 {
    /* JADX INFO: Fake field, exist only in values array */
    Icon("icon"),
    /* JADX INFO: Fake field, exist only in values array */
    Portrait("portrait"),
    /* JADX INFO: Fake field, exist only in values array */
    Stage("stage");

    public static final qff b = new qff();
    public static final /* synthetic */ qq4 d = new qq4(new ik6[]{new ik6("icon"), new ik6("portrait"), new ik6("stage")});
    public final String a;

    static {
    }

    public ik6(String str) {
        super(str, i);
        this.a = str;
    }

    public static ik6 valueOf(String str) {
        return (ik6) Enum.valueOf(ik6.class, str);
    }

    public static ik6[] values() {
        return (ik6[]) c.clone();
    }
}
