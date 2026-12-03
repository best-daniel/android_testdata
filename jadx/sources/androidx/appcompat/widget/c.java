package androidx.appcompat.widget;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements AppCompatTextView.SuperCaller {
    public final /* synthetic */ AppCompatTextView a;

    public c(AppCompatTextView appCompatTextView) {
        this.a = appCompatTextView;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final void a(int[] iArr, int i) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final int[] b() {
        return super/*android.widget.TextView*/.getAutoSizeTextAvailableSizes();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final TextClassifier c() {
        return super/*android.widget.TextView*/.getTextClassifier();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final int d() {
        return super/*android.widget.TextView*/.getAutoSizeMaxTextSize();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final void e(TextClassifier textClassifier) {
        super/*android.widget.TextView*/.setTextClassifier(textClassifier);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final void g(int i, int i2, int i3, int i4) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final int h() {
        return super/*android.widget.TextView*/.getAutoSizeTextType();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final int i() {
        return super/*android.widget.TextView*/.getAutoSizeMinTextSize();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final int k() {
        return super/*android.widget.TextView*/.getAutoSizeStepGranularity();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public final void l(int i) {
        super/*android.widget.TextView*/.setAutoSizeTextTypeWithDefaults(i);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView.SuperCaller
    public void m(int i, float f) {
    }
}
