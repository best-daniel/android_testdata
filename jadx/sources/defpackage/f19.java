package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f19 {
    public static final un a;
    public static final sm6 b;
    public static final qff c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            a = null;
            b = new sm6(8);
            c = new qff();
        } else if (property.equals("Dalvik")) {
            a = new un(0);
            b = new xo9(0);
            c = new w21();
        } else {
            a = null;
            b = new xo9(1);
            c = new w21();
        }
    }
}
