package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gc8 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kc8 b;

    public /* synthetic */ gc8(kc8 kc8Var, int i) {
        this.a = i;
        this.b = kc8Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        float fFloatValue;
        int i = this.a;
        kc8 kc8Var = this.b;
        switch (i) {
            case 0:
                fFloatValue = ((Number) kc8Var.j.e()).floatValue();
                break;
            case 1:
                fFloatValue = ((Number) kc8Var.j.e()).floatValue();
                break;
            case 2:
                fFloatValue = ((Number) kc8Var.i.e()).floatValue();
                break;
            case 3:
                fFloatValue = ((Number) kc8Var.j.e()).floatValue();
                break;
            case 4:
                fFloatValue = ((Number) kc8Var.j.e()).floatValue();
                break;
            default:
                fFloatValue = ((Number) kc8Var.i.e()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
