package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cmb {
    public static final cmb a;
    public static final cmb b;
    public static final cmb c;
    public static final /* synthetic */ cmb[] d;

    /* JADX INFO: Fake field, exist only in values array */
    cmb EF0;

    static {
        cmb cmbVar = new cmb("Unknown", 0);
        cmb cmbVar2 = new cmb("Fixed", 1);
        a = cmbVar2;
        cmb cmbVar3 = new cmb("NotApplicable", 2);
        b = cmbVar3;
        cmb cmbVar4 = new cmb("NotFixed", 3);
        c = cmbVar4;
        d = new cmb[]{cmbVar, cmbVar2, cmbVar3, cmbVar4};
    }

    public static cmb valueOf(String str) {
        return (cmb) Enum.valueOf(cmb.class, str);
    }

    public static cmb[] values() {
        return (cmb[]) d.clone();
    }
}
