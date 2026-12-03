package androidx.viewpager2.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import defpackage.ch0;
import defpackage.fu3;
import defpackage.g8a;
import defpackage.gj9;
import defpackage.i6;
import defpackage.il7;
import defpackage.kn9;
import defpackage.kq8;
import defpackage.mia;
import defpackage.nia;
import defpackage.ny7;
import defpackage.oq3;
import defpackage.osc;
import defpackage.pn9;
import defpackage.px3;
import defpackage.q53;
import defpackage.r91;
import defpackage.rsc;
import defpackage.rtc;
import defpackage.sn9;
import defpackage.stc;
import defpackage.ttc;
import defpackage.u85;
import defpackage.ulb;
import defpackage.utc;
import defpackage.w4c;
import defpackage.wtc;
import defpackage.xtc;
import defpackage.yab;
import defpackage.yn7;
import defpackage.ytc;
import defpackage.ztc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    public ztc A1;
    public ytc B1;
    public nia C1;
    public q53 D1;
    public yn7 E1;
    public kq8 F1;
    public pn9 G1;
    public boolean H1;
    public boolean I1;
    public int J1;
    public ny7 K1;
    public final Rect a;
    public final Rect b;
    public final q53 c;
    public int d;
    public boolean e;
    public final rtc f;
    public utc g;
    public int y1;
    public Parcelable z1;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;
        public Parcelable c;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeParcelable(this.c, i);
        }
    }

    public ViewPager2(Context context) {
        super(context);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new q53();
        this.e = false;
        this.f = new rtc(this, 0);
        this.y1 = -1;
        this.G1 = null;
        this.H1 = false;
        this.I1 = true;
        this.J1 = -1;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        ny7 ny7Var = new ny7();
        ny7Var.d = this;
        ny7Var.a = new w4c(ny7Var, 4);
        int i = 0;
        ny7Var.b = new wtc(ny7Var, i);
        this.K1 = ny7Var;
        ztc ztcVar = new ztc(this, context);
        this.A1 = ztcVar;
        ztcVar.setId(View.generateViewId());
        this.A1.setDescendantFocusability(131072);
        utc utcVar = new utc(this);
        this.g = utcVar;
        this.A1.setLayoutManager(utcVar);
        int i2 = 1;
        this.A1.setScrollingTouchSlop(1);
        int[] iArr = gj9.a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        WeakHashMap weakHashMap = rsc.a;
        osc.b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            this.A1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ztc ztcVar2 = this.A1;
            ttc ttcVar = new ttc();
            ArrayList arrayList = ztcVar2.T1;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ztcVar2.T1 = arrayList;
            }
            arrayList.add(ttcVar);
            nia niaVar = new nia(this);
            this.C1 = niaVar;
            this.E1 = new yn7(niaVar, 27);
            ytc ytcVar = new ytc(this);
            this.B1 = ytcVar;
            ztc ztcVar3 = this.A1;
            ztc ztcVar4 = ytcVar.a;
            if (ztcVar4 != ztcVar3) {
                yab yabVar = ytcVar.b;
                if (ztcVar4 != null) {
                    ArrayList arrayList2 = ztcVar4.x2;
                    if (arrayList2 != null) {
                        arrayList2.remove(yabVar);
                    }
                    ytcVar.a.setOnFlingListener(null);
                }
                ytcVar.a = ztcVar3;
                if (ztcVar3 != null) {
                    if (ztcVar3.getOnFlingListener() != null) {
                        oq3.j("An instance of OnFlingListener already set.");
                        return;
                    }
                    ytcVar.a.h(yabVar);
                    ytcVar.a.setOnFlingListener(ytcVar);
                    new Scroller(ytcVar.a.getContext(), new DecelerateInterpolator());
                    ytcVar.g();
                }
            }
            this.A1.h(this.C1);
            q53 q53Var = new q53();
            this.D1 = q53Var;
            this.C1.a = q53Var;
            stc stcVar = new stc(this, i);
            stc stcVar2 = new stc(this, i2);
            ((ArrayList) q53Var.b).add(stcVar);
            ((ArrayList) this.D1.b).add(stcVar2);
            ny7 ny7Var2 = this.K1;
            ztc ztcVar5 = this.A1;
            ny7Var2.getClass();
            ztcVar5.setImportantForAccessibility(2);
            ny7Var2.c = new rtc(ny7Var2, i2);
            ViewPager2 viewPager2 = (ViewPager2) ny7Var2.d;
            if (viewPager2.getImportantForAccessibility() == 0) {
                viewPager2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.D1.b).add(this.c);
            kq8 kq8Var = new kq8();
            this.F1 = kq8Var;
            ((ArrayList) this.D1.b).add(kq8Var);
            ztc ztcVar6 = this.A1;
            attachViewToParent(ztcVar6, 0, ztcVar6.getLayoutParams());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        kn9 adapter;
        Fragment fragmentS;
        if (this.y1 == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.z1;
        if (parcelable != null) {
            if (adapter instanceof ulb) {
                u85 u85Var = (u85) ((ulb) adapter);
                il7 il7Var = u85Var.e;
                il7 il7Var2 = u85Var.f;
                if (!il7Var2.g() || !il7Var.g()) {
                    oq3.j("Expected the adapter to be 'fresh' while restoring state.");
                    return;
                }
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(u85Var.getClass().getClassLoader());
                }
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    int i = 2;
                    if (!it.hasNext()) {
                        if (!il7Var.g()) {
                            u85Var.k = true;
                            u85Var.j = true;
                            u85Var.m();
                            Handler handler = new Handler(Looper.getMainLooper());
                            i6 i6Var = new i6(u85Var, 13);
                            u85Var.c.a(new fu3(i, handler, i6Var));
                            handler.postDelayed(i6Var, 10000L);
                            break;
                        }
                        break;
                    }
                    String next = it.next();
                    if (next.startsWith("f#") && next.length() > 2) {
                        long j = Long.parseLong(next.substring(2));
                        j jVar = u85Var.d;
                        jVar.getClass();
                        String string = bundle.getString(next);
                        if (string == null) {
                            fragmentS = null;
                        } else {
                            fragmentS = jVar.c.s(string);
                            if (fragmentS == null) {
                                jVar.e0(new IllegalStateException(ch0.j("Fragment no longer exists for key ", next, ": unique id ", string)));
                                throw null;
                            }
                        }
                        il7Var.i(fragmentS, j);
                    } else {
                        if (!next.startsWith("s#") || next.length() <= 2) {
                            oq3.n("Unexpected key in savedState: ".concat(next));
                            return;
                        }
                        long j2 = Long.parseLong(next.substring(2));
                        Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(next);
                        if (u85Var.l(j2)) {
                            il7Var2.i(savedState, j2);
                        }
                    }
                }
            }
            this.z1 = null;
        }
        int iMax = Math.max(0, Math.min(this.y1, adapter.a() - 1));
        this.d = iMax;
        this.y1 = -1;
        this.A1.e0(iMax);
        this.K1.J();
    }

    public final void c(int i, boolean z) {
        Object obj = this.E1.b;
        d(i, z);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.A1.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.A1.canScrollVertically(i);
    }

    public final void d(int i, boolean z) {
        q53 q53Var;
        kn9 adapter = getAdapter();
        if (adapter == null) {
            if (this.y1 != -1) {
                this.y1 = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.a() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), adapter.a() - 1);
        int i2 = this.d;
        if (iMin == i2 && this.C1.f == 0) {
            return;
        }
        if (iMin == i2 && z) {
            return;
        }
        double d = i2;
        this.d = iMin;
        this.K1.J();
        nia niaVar = this.C1;
        if (niaVar.f != 0) {
            niaVar.e();
            mia miaVar = niaVar.g;
            d = ((double) miaVar.b) + ((double) miaVar.a);
        }
        nia niaVar2 = this.C1;
        niaVar2.getClass();
        niaVar2.e = z ? 2 : 3;
        boolean z2 = niaVar2.i != iMin;
        niaVar2.i = iMin;
        niaVar2.c(2);
        if (z2 && (q53Var = niaVar2.a) != null) {
            q53Var.c(iMin);
        }
        if (!z) {
            this.A1.e0(iMin);
            return;
        }
        double d2 = iMin;
        double dAbs = Math.abs(d2 - d);
        ztc ztcVar = this.A1;
        if (dAbs > 3.0d) {
            ztcVar.e0(d2 > d ? iMin - 3 : iMin + 3);
            ztc ztcVar2 = this.A1;
            ztcVar2.post(new r91(iMin, ztcVar2));
        } else {
            if (ztcVar.O1) {
                return;
            }
            sn9 sn9Var = ztcVar.E1;
            if (sn9Var == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                sn9Var.A0(ztcVar, iMin);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i = ((SavedState) parcelable).a;
            sparseArray.put(this.A1.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public final void e() {
        ytc ytcVar = this.B1;
        if (ytcVar == null) {
            oq3.j("Design assumption violated.");
            return;
        }
        View viewD = ytcVar.d(this.g);
        if (viewD == null) {
            return;
        }
        this.g.getClass();
        int iH = sn9.H(viewD);
        if (iH != this.d && getScrollState() == 0) {
            this.D1.c(iH);
        }
        this.e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.K1.getClass();
        this.K1.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public kn9 getAdapter() {
        return this.A1.getAdapter();
    }

    public int getCurrentItem() {
        return this.d;
    }

    public int getItemDecorationCount() {
        return this.A1.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.J1;
    }

    public int getOrientation() {
        return this.g.p == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        ztc ztcVar = this.A1;
        if (getOrientation() == 0) {
            height = ztcVar.getWidth() - ztcVar.getPaddingLeft();
            paddingBottom = ztcVar.getPaddingRight();
        } else {
            height = ztcVar.getHeight() - ztcVar.getPaddingTop();
            paddingBottom = ztcVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.C1.f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int iA;
        int iA2;
        int iA3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = (ViewPager2) this.K1.d;
        if (viewPager2.getAdapter() == null) {
            iA = 0;
            iA2 = 0;
        } else if (viewPager2.getOrientation() == 1) {
            iA = viewPager2.getAdapter().a();
            iA2 = 1;
        } else {
            iA2 = viewPager2.getAdapter().a();
            iA = 1;
        }
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(iA, iA2, false, 0));
        kn9 adapter = viewPager2.getAdapter();
        if (adapter == null || (iA3 = adapter.a()) == 0 || !viewPager2.I1) {
            return;
        }
        if (viewPager2.d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (viewPager2.d < iA3 - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.A1.getMeasuredWidth();
        int measuredHeight = this.A1.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.a;
        rect.left = paddingLeft;
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.A1.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.e) {
            e();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.A1, i, i2);
        int measuredWidth = this.A1.getMeasuredWidth();
        int measuredHeight = this.A1.getMeasuredHeight();
        int measuredState = this.A1.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.y1 = savedState.b;
        this.z1 = savedState.c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.A1.getId();
        int i = this.y1;
        if (i == -1) {
            i = this.d;
        }
        savedState.b = i;
        Parcelable parcelable = this.z1;
        if (parcelable != null) {
            savedState.c = parcelable;
            return savedState;
        }
        Object adapter = this.A1.getAdapter();
        if (adapter instanceof ulb) {
            u85 u85Var = (u85) ((ulb) adapter);
            u85Var.getClass();
            il7 il7Var = u85Var.e;
            int iK = il7Var.k();
            il7 il7Var2 = u85Var.f;
            Bundle bundle = new Bundle(il7Var2.k() + iK);
            for (int i2 = 0; i2 < il7Var.k(); i2++) {
                long jH = il7Var.h(i2);
                Fragment fragment = (Fragment) il7Var.d(jH);
                if (fragment != null && fragment.p()) {
                    String strH = px3.h(jH, "f#");
                    j jVar = u85Var.d;
                    jVar.getClass();
                    if (fragment.F1 != jVar) {
                        jVar.e0(new IllegalStateException(px3.i("Fragment ", fragment, " is not currently in the FragmentManager")));
                        throw null;
                    }
                    bundle.putString(strH, fragment.e);
                }
            }
            for (int i3 = 0; i3 < il7Var2.k(); i3++) {
                long jH2 = il7Var2.h(i3);
                if (u85Var.l(jH2)) {
                    bundle.putParcelable(px3.h(jH2, "s#"), (Parcelable) il7Var2.d(jH2));
                }
            }
            savedState.c = bundle;
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.K1.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        ny7 ny7Var = this.K1;
        ny7Var.getClass();
        ViewPager2 viewPager2 = (ViewPager2) ny7Var.d;
        if (i != 8192 && i != 4096) {
            g8a.p();
            return false;
        }
        int currentItem = i == 8192 ? viewPager2.getCurrentItem() - 1 : viewPager2.getCurrentItem() + 1;
        if (viewPager2.I1) {
            viewPager2.d(currentItem, true);
        }
        return true;
    }

    public void setAdapter(kn9 kn9Var) {
        kn9 adapter = this.A1.getAdapter();
        ny7 ny7Var = this.K1;
        if (adapter != null) {
            adapter.a.unregisterObserver((rtc) ny7Var.c);
        } else {
            ny7Var.getClass();
        }
        rtc rtcVar = this.f;
        if (adapter != null) {
            adapter.a.unregisterObserver(rtcVar);
        }
        this.A1.setAdapter(kn9Var);
        this.d = 0;
        b();
        ny7 ny7Var2 = this.K1;
        ny7Var2.J();
        if (kn9Var != null) {
            kn9Var.a.registerObserver((rtc) ny7Var2.c);
        }
        if (kn9Var != null) {
            kn9Var.a.registerObserver(rtcVar);
        }
    }

    public void setCurrentItem(int i) {
        c(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.K1.J();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            oq3.n("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        } else {
            this.J1 = i;
            this.A1.requestLayout();
        }
    }

    public void setOrientation(int i) {
        this.g.c1(i);
        this.K1.J();
    }

    public void setPageTransformer(xtc xtcVar) {
        boolean z = this.H1;
        if (xtcVar != null) {
            if (!z) {
                this.G1 = this.A1.getItemAnimator();
                this.H1 = true;
            }
            this.A1.setItemAnimator(null);
        } else if (z) {
            this.A1.setItemAnimator(this.G1);
            this.G1 = null;
            this.H1 = false;
        }
        this.F1.getClass();
        if (xtcVar == null) {
            return;
        }
        this.F1.getClass();
        this.F1.getClass();
    }

    public void setUserInputEnabled(boolean z) {
        this.I1 = z;
        this.K1.J();
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Rect();
        this.b = new Rect();
        this.c = new q53();
        this.e = false;
        this.f = new rtc(this, 0);
        this.y1 = -1;
        this.G1 = null;
        this.H1 = false;
        this.I1 = true;
        this.J1 = -1;
        a(context, attributeSet);
    }
}
