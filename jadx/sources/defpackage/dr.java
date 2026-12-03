package defpackage;

import android.view.WindowInsets;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dr extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ wsc b;
    public final /* synthetic */ lw6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dr(wsc wscVar, lw6 lw6Var, int i) {
        super(1);
        this.a = i;
        this.b = wscVar;
        this.c = lw6Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowInsets windowInsetsF;
        int i = this.a;
        iic iicVar = iic.a;
        lw6 lw6Var = this.c;
        wsc wscVar = this.b;
        switch (i) {
            case 0:
                mp8 mp8Var = (mp8) obj;
                zk zkVar = mp8Var instanceof zk ? (zk) mp8Var : null;
                if (zkVar != null) {
                    zkVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().put(wscVar, lw6Var);
                    zkVar.getAndroidViewsHandler$ui().addView(wscVar);
                    zkVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(lw6Var, wscVar);
                    wscVar.setImportantForAccessibility(1);
                    rsc.j(wscVar, new ok(zkVar, lw6Var, zkVar));
                }
                if (wscVar.getView().getParent() != wscVar) {
                    wscVar.addView(wscVar.getView());
                }
                break;
            case 1:
                qj1.g(wscVar, lw6Var);
                break;
            default:
                qj1.g(wscVar, lw6Var);
                ((zk) wscVar.c).Y1 = true;
                int[] iArr = wscVar.E1;
                int i2 = iArr[0];
                int i3 = iArr[1];
                wscVar.getView().getLocationOnScreen(iArr);
                long j = wscVar.F1;
                long jM = ((uv6) obj).m();
                wscVar.F1 = jM;
                n0d n0dVar = wscVar.G1;
                if (n0dVar != null && ((i2 != iArr[0] || i3 != iArr[1] || !xa6.a(j, jM)) && (windowInsetsF = wscVar.l(n0dVar).f()) != null)) {
                    wscVar.getView().dispatchApplyWindowInsets(windowInsetsF);
                }
                break;
        }
        return iicVar;
    }
}
