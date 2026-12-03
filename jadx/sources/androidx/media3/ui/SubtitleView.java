package androidx.media3.ui;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import defpackage.dxc;
import defpackage.g8a;
import defpackage.nv6;
import defpackage.ti1;
import defpackage.urb;
import defpackage.vi1;
import defpackage.vk3;
import defpackage.wk3;
import defpackage.y5f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {
    public List a;
    public vi1 b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;
    public int g;
    public urb y1;
    public View z1;

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = Collections.EMPTY_LIST;
        this.b = vi1.g;
        this.c = 0.0533f;
        this.d = 0.08f;
        this.e = true;
        this.f = true;
        ti1 ti1Var = new ti1(context, 0);
        this.y1 = ti1Var;
        this.z1 = ti1Var;
        addView(ti1Var);
        this.g = 1;
    }

    private List<wk3> getCuesWithStylingPreferencesApplied() {
        if (this.e && this.f) {
            return this.a;
        }
        ArrayList arrayList = new ArrayList(this.a.size());
        for (int i = 0; i < this.a.size(); i++) {
            vk3 vk3VarA = ((wk3) this.a.get(i)).a();
            if (!this.e) {
                vk3VarA.n = false;
                CharSequence charSequenceValueOf = vk3VarA.a;
                if (charSequenceValueOf instanceof Spanned) {
                    if (!(charSequenceValueOf instanceof Spannable)) {
                        charSequenceValueOf = SpannableString.valueOf(charSequenceValueOf);
                        vk3VarA.a = charSequenceValueOf;
                        vk3VarA.b = null;
                    }
                    charSequenceValueOf.getClass();
                    Spannable spannable = (Spannable) charSequenceValueOf;
                    for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                        if (!(obj instanceof nv6)) {
                            spannable.removeSpan(obj);
                        }
                    }
                }
                y5f.d(vk3VarA);
            } else if (!this.f) {
                y5f.d(vk3VarA);
            }
            arrayList.add(vk3VarA.a());
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private vi1 getUserCaptionStyle() {
        CaptioningManager captioningManager;
        boolean zIsInEditMode = isInEditMode();
        vi1 vi1Var = vi1.g;
        if (zIsInEditMode || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return vi1Var;
        }
        CaptioningManager.CaptionStyle userStyle = captioningManager.getUserStyle();
        return new vi1(userStyle.hasForegroundColor() ? userStyle.foregroundColor : -1, userStyle.hasBackgroundColor() ? userStyle.backgroundColor : -16777216, userStyle.hasWindowColor() ? userStyle.windowColor : 0, userStyle.hasEdgeType() ? userStyle.edgeType : 0, userStyle.hasEdgeColor() ? userStyle.edgeColor : -1, userStyle.getTypeface());
    }

    private <T extends View & urb> void setView(T t) {
        removeView(this.z1);
        View view = this.z1;
        if (view instanceof dxc) {
            ((dxc) view).b.destroy();
        }
        this.z1 = t;
        this.y1 = t;
        addView(t);
    }

    public final void a() {
        setStyle(getUserCaptionStyle());
    }

    public final void b() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public final void c() {
        this.y1.a(getCuesWithStylingPreferencesApplied(), this.b, this.c, this.d);
    }

    public void setApplyEmbeddedFontSizes(boolean z) {
        this.f = z;
        c();
    }

    public void setApplyEmbeddedStyles(boolean z) {
        this.e = z;
        c();
    }

    public void setBottomPaddingFraction(float f) {
        this.d = f;
        c();
    }

    public void setCues(List<wk3> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.a = list;
        c();
    }

    public void setFractionalTextSize(float f) {
        this.c = f;
        c();
    }

    public void setStyle(vi1 vi1Var) {
        this.b = vi1Var;
        c();
    }

    public void setViewType(int i) {
        if (this.g == i) {
            return;
        }
        if (i == 1) {
            setView(new ti1(getContext(), 0));
        } else {
            if (i != 2) {
                g8a.b();
                return;
            }
            setView(new dxc(getContext()));
        }
        this.g = i;
    }

    public SubtitleView(Context context) {
        this(context, null);
    }
}
