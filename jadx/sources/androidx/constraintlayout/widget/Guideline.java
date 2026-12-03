package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import defpackage.qc3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    public boolean a;

    public Guideline(Context context) {
        super(context);
        this.a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z) {
        this.a = z;
    }

    public void setGuidelineBegin(int i) {
        qc3 qc3Var = (qc3) getLayoutParams();
        if (this.a && qc3Var.a == i) {
            return;
        }
        qc3Var.a = i;
        setLayoutParams(qc3Var);
    }

    public void setGuidelineEnd(int i) {
        qc3 qc3Var = (qc3) getLayoutParams();
        if (this.a && qc3Var.b == i) {
            return;
        }
        qc3Var.b = i;
        setLayoutParams(qc3Var);
    }

    public void setGuidelinePercent(float f) {
        qc3 qc3Var = (qc3) getLayoutParams();
        if (this.a && qc3Var.c == f) {
            return;
        }
        qc3Var.c = f;
        setLayoutParams(qc3Var);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
