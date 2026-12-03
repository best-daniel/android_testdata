package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 dv2[], still in use, count: 1, list:
  (r0v1 dv2[]) from 0x0020: CONSTRUCTOR (r0v1 dv2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:33) call: qq4.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class dv2 {
    Active("active"),
    Done("done");

    public static final /* synthetic */ qq4 e;
    public final String a;

    static {
        e = new qq4(dv2VarArr);
    }

    public dv2(String str) {
        super(str, i);
        this.a = str;
    }

    public static dv2 valueOf(String str) {
        return (dv2) Enum.valueOf(dv2.class, str);
    }

    public static dv2[] values() {
        return (dv2[]) d.clone();
    }
}
