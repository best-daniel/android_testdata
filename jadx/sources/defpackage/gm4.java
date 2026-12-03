package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pickle.client.R;
import defpackage.rg6;
import defpackage.rsc;
import defpackage.tn9;
import defpackage.z40;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gm4 extends FrameLayout {
    public static boolean C1;
    public rl4 A1;
    public nd3 B1;
    public Float a;
    public int b;
    public final zw9 c;
    public final cf3 d;
    public rm9 e;
    public boolean f;
    public final ArrayList g;
    public qh6 y1;
    public z40 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:15:0x006b  */
    public gm4(Context context) {
        super(context, null, 0);
        jf3 jf3Var = null;
        this.b = 9;
        this.c = new zw9(context, 17);
        cf3 cf3VarA = qkf.a(ym4.a);
        this.d = cf3VarA;
        this.e = new hs3(context, 7);
        int i = 1;
        this.f = true;
        this.g = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, cj9.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        this.a = typedArrayObtainStyledAttributes.hasValue(1) ? Float.valueOf(typedArrayObtainStyledAttributes.getFloat(1, 0.0f)) : null;
        setEmojiGridColumns(typedArrayObtainStyledAttributes.getInt(0, 9));
        typedArrayObtainStyledAttributes.recycle();
        if (fl4.d()) {
            int iC = fl4.a().c();
            if (iC == 0) {
                fl4.a().i(new rt3(i, this, context));
            } else if (iC == 1) {
                C1 = true;
            } else if (iC == 3) {
                fl4.a().i(new rt3(i, this, context));
            }
        }
        fv3 fv3Var = q84.a;
        wye.e(cf3VarA, ut3.c, null, new ib3(this, context, jf3Var, 10), 2);
    }

    public final z40 a() {
        m57 m57VarE = kv2.e();
        String string = getContext().getString(R.string.emoji_category_recent);
        string.getClass();
        jn1 jn1Var = new jn1(string);
        Integer numValueOf = Integer.valueOf(this.b * 3);
        String string2 = getContext().getString(R.string.emoji_empty_recent_category);
        string2.getClass();
        qh6 qh6Var = new qh6(R.drawable.quantum_gm_ic_access_time_filled_vd_theme_24, jn1Var, this.g, numValueOf, new w09(string2));
        this.y1 = qh6Var;
        m57VarE.add(qh6Var);
        List<y21> list = ike.d;
        if (list == null) {
            oq3.j("BundledEmojiListLoader.load is not called or complete");
            return null;
        }
        int i = 0;
        for (y21 y21Var : list) {
            int i2 = i + 1;
            int i3 = y21Var.a;
            jn1 jn1Var2 = new jn1(y21Var.b);
            List list2 = y21Var.c;
            ArrayList arrayList = new ArrayList(kv2.d(list2, 10));
            int i4 = 0;
            for (Object obj : list2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    kv2.s();
                    throw null;
                }
                String str = ((um4) obj).a;
                zw9 zw9Var = this.c;
                zw9Var.getClass();
                str.getClass();
                String str2 = (String) ((Map) ((xub) zw9Var.c).getValue()).get(str);
                if (str2 != null) {
                    str = str2;
                }
                arrayList.add(new qm4(str, i4 + i, 2));
                i4 = i5;
            }
            m57VarE.add(new qh6(i3, jn1Var2, arrayList, null, null));
            i = i2;
        }
        return new z40(kv2.c(m57VarE));
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
        } else {
            g8a.r("Adding views to the EmojiPickerView is unsupported");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(kf3 kf3Var) {
        cm4 cm4Var;
        int iB;
        Object objR;
        if (kf3Var instanceof cm4) {
            cm4Var = (cm4) kf3Var;
            int i = cm4Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cm4Var.e = i - Integer.MIN_VALUE;
            } else {
                cm4Var = new cm4(this, kf3Var);
            }
        } else {
            cm4Var = new cm4(this, kf3Var);
        }
        Object obj = cm4Var.c;
        int i2 = cm4Var.e;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(obj);
            if (this.f) {
                qh6 qh6Var = this.y1;
                iB = qh6Var != null ? qh6Var.b() : 0;
                rm9 rm9Var = this.e;
                cm4Var.a = this;
                cm4Var.b = iB;
                cm4Var.e = 1;
                objR = rm9Var.r();
                if (objR != zh3Var) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                mwc.g(obj);
                return iicVar;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i3 = cm4Var.b;
        gm4 gm4Var = cm4Var.a;
        mwc.g(obj);
        iB = i3;
        this = gm4Var;
        objR = obj;
        fv3 fv3Var = q84.a;
        yk5 yk5Var = in7.a;
        v83 v83Var = new v83(this, (List) objR, iB, (jf3) null);
        cm4Var.a = null;
        cm4Var.e = 2;
        return wye.g(yk5Var, v83Var, cm4Var) == zh3Var ? zh3Var : iicVar;
    }

    public final void c() {
        this.z1 = a();
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.b);
        gridLayoutManager.K = new fm4(this);
        Context context = getContext();
        context.getClass();
        z40 z40Var = this.z1;
        if (z40Var == null) {
            rg6.l("emojiPickerItems");
            throw null;
        }
        tl4 tl4Var = new tl4(context, z40Var, new ro(11, this, gridLayoutManager));
        super.removeAllViews();
        View viewInflate = View.inflate(getContext(), R.layout.emoji_picker, this);
        WeakHashMap weakHashMap = rsc.a;
        RecyclerView recyclerView = (RecyclerView) ((View) nsc.d(viewInflate, R.id.emoji_picker_header));
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager() { // from class: androidx.emoji2.emojipicker.EmojiPickerView$showEmojiPickerView$1$1$1
            {
                super(0);
            }

            @Override // defpackage.sn9
            public final boolean f(tn9 tn9Var) {
                int paddingStart;
                int i = this.n;
                RecyclerView recyclerView2 = this.b;
                int paddingEnd = 0;
                if (recyclerView2 != null) {
                    WeakHashMap weakHashMap2 = rsc.a;
                    paddingStart = recyclerView2.getPaddingStart();
                } else {
                    paddingStart = 0;
                }
                int i2 = i - paddingStart;
                RecyclerView recyclerView3 = this.b;
                if (recyclerView3 != null) {
                    WeakHashMap weakHashMap3 = rsc.a;
                    paddingEnd = recyclerView3.getPaddingEnd();
                }
                int i3 = i2 - paddingEnd;
                z40 z40Var2 = this.E.z1;
                if (z40Var2 != null) {
                    ((ViewGroup.MarginLayoutParams) tn9Var).width = i3 / ((List) z40Var2.b).size();
                    return true;
                }
                rg6.l("emojiPickerItems");
                throw null;
            }
        });
        recyclerView.setAdapter(tl4Var);
        RecyclerView recyclerView2 = (RecyclerView) ((View) nsc.d(viewInflate, R.id.emoji_picker_body));
        recyclerView2.setLayoutManager(gridLayoutManager);
        Context context2 = getContext();
        context2.getClass();
        rl4 rl4Var = new rl4(context2, this.b, this.a, this.c, new qo(this, 13), new c2(this, 12));
        if (rl4Var.a.a()) {
            oq3.j("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            return;
        }
        rl4Var.b = true;
        this.A1 = rl4Var;
        recyclerView2.setAdapter(rl4Var);
        recyclerView2.h(new em4(tl4Var, this, gridLayoutManager));
        recyclerView2.setItemAnimator(null);
        xn9 xn9Var = new xn9();
        wn9 wn9VarA = xn9Var.a(2);
        wn9VarA.b = 100;
        ArrayList arrayList = wn9VarA.a;
        while (arrayList.size() > 100) {
            arrayList.remove(arrayList.size() - 1);
        }
        recyclerView2.setRecycledViewPool(xn9Var);
    }

    public final int getEmojiGridColumns() {
        return this.b;
    }

    public final float getEmojiGridRows() {
        Float f = this.a;
        if (f != null) {
            return f.floatValue();
        }
        return -1.0f;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        throw new UnsupportedOperationException("Removing views from the EmojiPickerView is unsupported");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        throw new UnsupportedOperationException("Removing views from the EmojiPickerView is unsupported");
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        throw new UnsupportedOperationException("Removing views from the EmojiPickerView is unsupported");
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        throw new UnsupportedOperationException("Removing views from the EmojiPickerView is unsupported");
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        throw new UnsupportedOperationException("Removing views from the EmojiPickerView is unsupported");
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        throw new UnsupportedOperationException("Removing views from the EmojiPickerView is unsupported");
    }

    public final void setEmojiGridColumns(int i) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        this.b = numValueOf != null ? numValueOf.intValue() : 9;
        if (isLaidOut()) {
            c();
        }
    }

    public final void setEmojiGridRows(float f) {
        Float fValueOf = Float.valueOf(f);
        if (fValueOf.floatValue() <= 0.0f) {
            fValueOf = null;
        }
        this.a = fValueOf;
        if (isLaidOut()) {
            c();
        }
    }

    public final void setOnEmojiPickedListener(nd3 nd3Var) {
        this.B1 = nd3Var;
    }

    public final void setRecentEmojiProvider(rm9 rm9Var) {
        rm9Var.getClass();
        this.e = rm9Var;
        wye.e(this.d, null, null, new dm4(this, null, 0), 3);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
        } else {
            g8a.r("Adding views to the EmojiPickerView is unsupported");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        if (getChildCount() <= 0) {
            super.addView(view, i);
        } else {
            g8a.r("Adding views to the EmojiPickerView is unsupported");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i, layoutParams);
        } else {
            g8a.r("Adding views to the EmojiPickerView is unsupported");
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        if (getChildCount() <= 0) {
            super.addView(view, i, i2);
        } else {
            g8a.r("Adding views to the EmojiPickerView is unsupported");
        }
    }
}
