package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 hg8[], still in use, count: 1, list:
  (r0v1 hg8[]) from 0x0030: CONSTRUCTOR (r0v1 hg8[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:49) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class hg8 {
    /* JADX INFO: Fake field, exist only in values array */
    CREATED("created"),
    /* JADX INFO: Fake field, exist only in values array */
    UPDATED("updated"),
    /* JADX INFO: Fake field, exist only in values array */
    DELETED("deleted"),
    /* JADX INFO: Fake field, exist only in values array */
    META("meta");

    public static final ir6 b = new ir6(4);
    public static final /* synthetic */ qq4 d = new qq4(new hg8[]{new hg8("created"), new hg8("updated"), new hg8("deleted"), new hg8("meta")});
    public final String a;

    static {
    }

    public hg8(String str) {
        super(str, i);
        this.a = str;
    }

    public static hg8 valueOf(String str) {
        return (hg8) Enum.valueOf(hg8.class, str);
    }

    public static hg8[] values() {
        return (hg8[]) c.clone();
    }
}
