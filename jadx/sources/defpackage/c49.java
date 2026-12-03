package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.pickle.client.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c49 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ g49 b;

    public /* synthetic */ c49(g49 g49Var, int i) {
        this.a = i;
        this.b = g49Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5 A[LOOP:3: B:37:0x00af->B:39:0x00b5, LOOP_END] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        g49 g49Var = this.b;
        switch (i) {
            case 0:
                g49Var.k();
                break;
            case 1:
                View view = g49Var.k;
                ViewGroup viewGroup = g49Var.f;
                if (viewGroup != null) {
                    viewGroup.setVisibility(g49Var.B ? 0 : 4);
                }
                if (view != null) {
                    int dimensionPixelSize = g49Var.a.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (g49Var.B) {
                            dimensionPixelSize = 0;
                        }
                        marginLayoutParams.bottomMargin = dimensionPixelSize;
                        view.setLayoutParams(marginLayoutParams);
                    }
                    if (view instanceof fw3) {
                        fw3 fw3Var = (fw3) view;
                        Rect rect = fw3Var.a;
                        ValueAnimator valueAnimator = fw3Var.V1;
                        if (g49Var.B) {
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            fw3Var.X1 = true;
                            fw3Var.W1 = 0.0f;
                            fw3Var.invalidate(rect);
                        } else {
                            int i2 = g49Var.A;
                            if (i2 == 1) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                fw3Var.X1 = false;
                                fw3Var.W1 = 0.0f;
                                fw3Var.invalidate(rect);
                            } else if (i2 != 3) {
                                if (valueAnimator.isStarted()) {
                                    valueAnimator.cancel();
                                }
                                fw3Var.X1 = false;
                                fw3Var.W1 = 1.0f;
                                fw3Var.invalidate(rect);
                            }
                        }
                    }
                }
                ArrayList arrayList = g49Var.z;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    View view2 = (View) obj;
                    view2.setVisibility((g49Var.B && g49.j(view2)) ? 4 : 0);
                }
                break;
            case 2:
                ValueAnimator valueAnimator2 = g49Var.s;
                View view3 = g49Var.l;
                b49 b49Var = g49Var.a;
                ViewGroup viewGroup2 = g49Var.h;
                ViewGroup viewGroup3 = g49Var.g;
                if (viewGroup3 != null && viewGroup2 != null) {
                    int width = (b49Var.getWidth() - b49Var.getPaddingLeft()) - b49Var.getPaddingRight();
                    while (viewGroup2.getChildCount() > 1) {
                        int childCount = viewGroup2.getChildCount() - 2;
                        View childAt = viewGroup2.getChildAt(childCount);
                        viewGroup2.removeViewAt(childCount);
                        viewGroup3.addView(childAt, 0);
                    }
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    int iC = g49.c(g49Var.j);
                    int childCount2 = viewGroup3.getChildCount() - 1;
                    for (int i4 = 0; i4 < childCount2; i4++) {
                        iC += g49.c(viewGroup3.getChildAt(i4));
                    }
                    if (iC > width) {
                        if (view3 != null) {
                            view3.setVisibility(0);
                            iC += g49.c(view3);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (int i5 = 0; i5 < childCount2; i5++) {
                            View childAt2 = viewGroup3.getChildAt(i5);
                            iC -= g49.c(childAt2);
                            arrayList2.add(childAt2);
                            if (iC <= width) {
                                if (!arrayList2.isEmpty()) {
                                    viewGroup3.removeViews(0, arrayList2.size());
                                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                        viewGroup2.addView((View) arrayList2.get(i6), viewGroup2.getChildCount() - 1);
                                    }
                                }
                            }
                            break;
                        }
                        if (!arrayList2.isEmpty()) {
                            viewGroup3.removeViews(0, arrayList2.size());
                            while (i6 < arrayList2.size()) {
                                viewGroup2.addView((View) arrayList2.get(i6), viewGroup2.getChildCount() - 1);
                            }
                        }
                        break;
                    } else {
                        ViewGroup viewGroup4 = g49Var.i;
                        if (viewGroup4 != null && viewGroup4.getVisibility() == 0 && !valueAnimator2.isStarted()) {
                            g49Var.r.cancel();
                            valueAnimator2.start();
                            break;
                        }
                    }
                }
                break;
            case 3:
                g49Var.o.start();
                break;
            case 4:
                g49Var.n.start();
                break;
            case 5:
                g49Var.m.start();
                g49Var.e(g49Var.v, 2000L);
                break;
            default:
                g49Var.i(2);
                break;
        }
    }
}
