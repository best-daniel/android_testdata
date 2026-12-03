package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.pickle.client.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class am4 extends FrameLayout {
    public static final Set e = q2b.k("👪");
    public final View a;
    public final List b;
    public final LinearLayout c;
    public final aq0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am4(Context context, View view, um4 um4Var, ul4 ul4Var) {
        aq0 yl4Var;
        super(context, null, 0);
        um4Var.getClass();
        this.a = view;
        List list = um4Var.b;
        this.b = list;
        String str = um4Var.a;
        View viewFindViewById = View.inflate(context, R.layout.variant_popup, null).findViewById(R.id.variant_popup);
        viewFindViewById.getClass();
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.c = linearLayout;
        int iOrdinal = getLayout().ordinal();
        if (iOrdinal == 0) {
            yl4Var = new yl4(context, view, list, linearLayout, ul4Var, 1);
        } else if (iOrdinal == 1) {
            yl4Var = new yl4(context, view, list, linearLayout, ul4Var, 0);
        } else if (iOrdinal == 2) {
            yl4Var = new xl4(context, view, list, linearLayout, ul4Var, str);
        } else {
            if (iOrdinal != 3) {
                x21.d();
                throw null;
            }
            yl4Var = new vl4(context, view, list, linearLayout, ul4Var);
        }
        this.d = yl4Var;
        yl4Var.c();
        yl4Var.d();
        yl4Var.b();
        addView(linearLayout);
    }

    private final zl4 getLayout() {
        List list = this.b;
        if (list.size() == 26) {
            return e.contains(list.get(0)) ? zl4.b : zl4.c;
        }
        return list.size() == 36 ? zl4.d : zl4.a;
    }

    public final int getPopupViewHeight() {
        int height = this.a.getHeight() * this.d.z();
        LinearLayout linearLayout = this.c;
        return linearLayout.getPaddingBottom() + linearLayout.getPaddingTop() + height;
    }

    public final int getPopupViewWidth() {
        int width = this.a.getWidth() * this.d.y();
        LinearLayout linearLayout = this.c;
        return linearLayout.getPaddingEnd() + linearLayout.getPaddingStart() + width;
    }
}
