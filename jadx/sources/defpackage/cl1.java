package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cl1 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ cl1(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        View view = this.b;
        b94 b94Var = (b94) obj;
        switch (i) {
            case 0:
                b94Var.getClass();
                ViewParent parent = view.getParent();
                n44 n44Var = parent instanceof n44 ? (n44) parent : null;
                Window window = n44Var != null ? n44Var.getWindow() : null;
                if (window != null) {
                    ArrayList arrayList = gl1.a;
                    if (!arrayList.contains(window)) {
                        arrayList.add(window);
                    }
                }
                return new fc(window, 8);
            default:
                b94Var.getClass();
                return new qz6(view, 7);
        }
    }
}
