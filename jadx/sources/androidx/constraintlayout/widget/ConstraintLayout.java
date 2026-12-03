package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.abf;
import defpackage.ad3;
import defpackage.b20;
import defpackage.cd3;
import defpackage.ch0;
import defpackage.gp5;
import defpackage.hc7;
import defpackage.hh3;
import defpackage.ip0;
import defpackage.jd9;
import defpackage.jp0;
import defpackage.jpc;
import defpackage.kyc;
import defpackage.l4b;
import defpackage.lo1;
import defpackage.ms4;
import defpackage.my3;
import defpackage.nc3;
import defpackage.oc3;
import defpackage.pc3;
import defpackage.pj5;
import defpackage.pz0;
import defpackage.qc3;
import defpackage.qj5;
import defpackage.rc3;
import defpackage.s47;
import defpackage.tc3;
import defpackage.uc3;
import defpackage.wc3;
import defpackage.wh8;
import defpackage.xc3;
import defpackage.yc3;
import defpackage.zc3;
import defpackage.zi9;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static l4b I1;
    public yc3 A1;
    public pz0 B1;
    public int C1;
    public HashMap D1;
    public final SparseArray E1;
    public final jd9 F1;
    public int G1;
    public int H1;
    public final SparseArray a;
    public final ArrayList b;
    public final ad3 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean y1;
    public int z1;

    public ConstraintLayout(Context context) {
        super(context);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new ad3();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.y1 = true;
        this.z1 = 257;
        this.A1 = null;
        this.B1 = null;
        this.C1 = -1;
        this.D1 = new HashMap();
        this.E1 = new SparseArray();
        this.F1 = new jd9(this, this);
        this.G1 = 0;
        this.H1 = 0;
        i(null);
    }

    public static qc3 a() {
        qc3 qc3Var = new qc3(-2, -2);
        qc3Var.a = -1;
        qc3Var.b = -1;
        qc3Var.c = -1.0f;
        qc3Var.d = true;
        qc3Var.e = -1;
        qc3Var.f = -1;
        qc3Var.g = -1;
        qc3Var.h = -1;
        qc3Var.i = -1;
        qc3Var.j = -1;
        qc3Var.k = -1;
        qc3Var.l = -1;
        qc3Var.m = -1;
        qc3Var.n = -1;
        qc3Var.o = -1;
        qc3Var.p = -1;
        qc3Var.q = 0;
        qc3Var.r = 0.0f;
        qc3Var.s = -1;
        qc3Var.t = -1;
        qc3Var.u = -1;
        qc3Var.v = -1;
        qc3Var.w = Integer.MIN_VALUE;
        qc3Var.x = Integer.MIN_VALUE;
        qc3Var.y = Integer.MIN_VALUE;
        qc3Var.z = Integer.MIN_VALUE;
        qc3Var.A = Integer.MIN_VALUE;
        qc3Var.B = Integer.MIN_VALUE;
        qc3Var.C = Integer.MIN_VALUE;
        qc3Var.D = 0;
        qc3Var.E = 0.5f;
        qc3Var.F = 0.5f;
        qc3Var.G = null;
        qc3Var.H = -1.0f;
        qc3Var.I = -1.0f;
        qc3Var.J = 0;
        qc3Var.K = 0;
        qc3Var.L = 0;
        qc3Var.M = 0;
        qc3Var.N = 0;
        qc3Var.O = 0;
        qc3Var.P = 0;
        qc3Var.Q = 0;
        qc3Var.R = 1.0f;
        qc3Var.S = 1.0f;
        qc3Var.T = -1;
        qc3Var.U = -1;
        qc3Var.V = -1;
        qc3Var.W = false;
        qc3Var.X = false;
        qc3Var.Y = null;
        qc3Var.Z = 0;
        qc3Var.a0 = true;
        qc3Var.b0 = true;
        qc3Var.c0 = false;
        qc3Var.d0 = false;
        qc3Var.e0 = false;
        qc3Var.f0 = -1;
        qc3Var.g0 = -1;
        qc3Var.h0 = -1;
        qc3Var.i0 = -1;
        qc3Var.j0 = Integer.MIN_VALUE;
        qc3Var.k0 = Integer.MIN_VALUE;
        qc3Var.l0 = 0.5f;
        qc3Var.p0 = new zc3();
        return qc3Var;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static l4b getSharedValues() {
        l4b l4bVar = I1;
        if (l4bVar != null) {
            return l4bVar;
        }
        l4b l4bVar2 = new l4b();
        new SparseIntArray();
        new HashMap();
        I1 = l4bVar2;
        return l4bVar2;
    }

    public final zc3 b(View view) {
        if (view == this) {
            return this.c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof qc3) {
            return ((qc3) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof qc3) {
            return ((qc3) view.getLayoutParams()).p0;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof qc3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((oc3) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.y1 = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        qc3 qc3Var = new qc3(context, attributeSet);
        qc3Var.a = -1;
        qc3Var.b = -1;
        qc3Var.c = -1.0f;
        qc3Var.d = true;
        qc3Var.e = -1;
        qc3Var.f = -1;
        qc3Var.g = -1;
        qc3Var.h = -1;
        qc3Var.i = -1;
        qc3Var.j = -1;
        qc3Var.k = -1;
        qc3Var.l = -1;
        qc3Var.m = -1;
        qc3Var.n = -1;
        qc3Var.o = -1;
        qc3Var.p = -1;
        qc3Var.q = 0;
        qc3Var.r = 0.0f;
        qc3Var.s = -1;
        qc3Var.t = -1;
        qc3Var.u = -1;
        qc3Var.v = -1;
        qc3Var.w = Integer.MIN_VALUE;
        qc3Var.x = Integer.MIN_VALUE;
        qc3Var.y = Integer.MIN_VALUE;
        qc3Var.z = Integer.MIN_VALUE;
        qc3Var.A = Integer.MIN_VALUE;
        qc3Var.B = Integer.MIN_VALUE;
        qc3Var.C = Integer.MIN_VALUE;
        qc3Var.D = 0;
        qc3Var.E = 0.5f;
        qc3Var.F = 0.5f;
        qc3Var.G = null;
        qc3Var.H = -1.0f;
        qc3Var.I = -1.0f;
        qc3Var.J = 0;
        qc3Var.K = 0;
        qc3Var.L = 0;
        qc3Var.M = 0;
        qc3Var.N = 0;
        qc3Var.O = 0;
        qc3Var.P = 0;
        qc3Var.Q = 0;
        qc3Var.R = 1.0f;
        qc3Var.S = 1.0f;
        qc3Var.T = -1;
        qc3Var.U = -1;
        qc3Var.V = -1;
        qc3Var.W = false;
        qc3Var.X = false;
        qc3Var.Y = null;
        qc3Var.Z = 0;
        qc3Var.a0 = true;
        qc3Var.b0 = true;
        qc3Var.c0 = false;
        qc3Var.d0 = false;
        qc3Var.e0 = false;
        qc3Var.f0 = -1;
        qc3Var.g0 = -1;
        qc3Var.h0 = -1;
        qc3Var.i0 = -1;
        qc3Var.j0 = Integer.MIN_VALUE;
        qc3Var.k0 = Integer.MIN_VALUE;
        qc3Var.l0 = 0.5f;
        qc3Var.p0 = new zc3();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zi9.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = pc3.a.get(index);
            switch (i2) {
                case 1:
                    qc3Var.V = typedArrayObtainStyledAttributes.getInt(index, qc3Var.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.p);
                    qc3Var.p = resourceId;
                    if (resourceId == -1) {
                        qc3Var.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    qc3Var.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.q);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, qc3Var.r) % 360.0f;
                    qc3Var.r = f;
                    if (f < 0.0f) {
                        qc3Var.r = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    qc3Var.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, qc3Var.a);
                    break;
                case 6:
                    qc3Var.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, qc3Var.b);
                    break;
                case 7:
                    qc3Var.c = typedArrayObtainStyledAttributes.getFloat(index, qc3Var.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.e);
                    qc3Var.e = resourceId2;
                    if (resourceId2 == -1) {
                        qc3Var.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.f);
                    qc3Var.f = resourceId3;
                    if (resourceId3 == -1) {
                        qc3Var.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.g);
                    qc3Var.g = resourceId4;
                    if (resourceId4 == -1) {
                        qc3Var.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.h);
                    qc3Var.h = resourceId5;
                    if (resourceId5 == -1) {
                        qc3Var.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.i);
                    qc3Var.i = resourceId6;
                    if (resourceId6 == -1) {
                        qc3Var.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.j);
                    qc3Var.j = resourceId7;
                    if (resourceId7 == -1) {
                        qc3Var.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.k);
                    qc3Var.k = resourceId8;
                    if (resourceId8 == -1) {
                        qc3Var.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.l);
                    qc3Var.l = resourceId9;
                    if (resourceId9 == -1) {
                        qc3Var.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.m);
                    qc3Var.m = resourceId10;
                    if (resourceId10 == -1) {
                        qc3Var.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.s);
                    qc3Var.s = resourceId11;
                    if (resourceId11 == -1) {
                        qc3Var.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.t);
                    qc3Var.t = resourceId12;
                    if (resourceId12 == -1) {
                        qc3Var.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.u);
                    qc3Var.u = resourceId13;
                    if (resourceId13 == -1) {
                        qc3Var.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.v);
                    qc3Var.v = resourceId14;
                    if (resourceId14 == -1) {
                        qc3Var.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    qc3Var.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.w);
                    break;
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    qc3Var.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.x);
                    break;
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    qc3Var.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.y);
                    break;
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    qc3Var.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.z);
                    break;
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    qc3Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.A);
                    break;
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    qc3Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.B);
                    break;
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    qc3Var.W = typedArrayObtainStyledAttributes.getBoolean(index, qc3Var.W);
                    break;
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    qc3Var.X = typedArrayObtainStyledAttributes.getBoolean(index, qc3Var.X);
                    break;
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                    qc3Var.E = typedArrayObtainStyledAttributes.getFloat(index, qc3Var.E);
                    break;
                case 30:
                    qc3Var.F = typedArrayObtainStyledAttributes.getFloat(index, qc3Var.F);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    qc3Var.L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    qc3Var.M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        qc3Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, qc3Var.N) == -2) {
                            qc3Var.N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        qc3Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, qc3Var.P) == -2) {
                            qc3Var.P = -2;
                        }
                    }
                    break;
                case 35:
                    qc3Var.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, qc3Var.R));
                    qc3Var.L = 2;
                    break;
                case 36:
                    try {
                        qc3Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, qc3Var.O) == -2) {
                            qc3Var.O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        qc3Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, qc3Var.Q) == -2) {
                            qc3Var.Q = -2;
                        }
                    }
                    break;
                case 38:
                    qc3Var.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, qc3Var.S));
                    qc3Var.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            yc3.g(qc3Var, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            qc3Var.H = typedArrayObtainStyledAttributes.getFloat(index, qc3Var.H);
                            break;
                        case 46:
                            qc3Var.I = typedArrayObtainStyledAttributes.getFloat(index, qc3Var.I);
                            break;
                        case 47:
                            qc3Var.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            qc3Var.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            qc3Var.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, qc3Var.T);
                            break;
                        case 50:
                            qc3Var.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, qc3Var.U);
                            break;
                        case 51:
                            qc3Var.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.n);
                            qc3Var.n = resourceId15;
                            if (resourceId15 == -1) {
                                qc3Var.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, qc3Var.o);
                            qc3Var.o = resourceId16;
                            if (resourceId16 == -1) {
                                qc3Var.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            qc3Var.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.D);
                            break;
                        case 55:
                            qc3Var.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, qc3Var.C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    yc3.f(qc3Var, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    yc3.f(qc3Var, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    qc3Var.Z = typedArrayObtainStyledAttributes.getInt(index, qc3Var.Z);
                                    break;
                                case 67:
                                    qc3Var.d = typedArrayObtainStyledAttributes.getBoolean(index, qc3Var.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        qc3Var.a();
        return qc3Var;
    }

    public int getMaxHeight() {
        return this.g;
    }

    public int getMaxWidth() {
        return this.f;
    }

    public int getMinHeight() {
        return this.e;
    }

    public int getMinWidth() {
        return this.d;
    }

    public int getOptimizationLevel() {
        return this.c.C0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        ad3 ad3Var = this.c;
        String resourceEntryName = ad3Var.j;
        if (resourceEntryName == null) {
            int id2 = getId();
            if (id2 != -1) {
                resourceEntryName = getContext().getResources().getResourceEntryName(id2);
                ad3Var.j = resourceEntryName;
            } else {
                resourceEntryName = "parent";
                ad3Var.j = "parent";
            }
        }
        if (ad3Var.g0 == null) {
            ad3Var.g0 = resourceEntryName;
            Log.v("ConstraintLayout", " setDebugName " + ad3Var.g0);
        }
        ArrayList arrayList = ad3Var.p0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            zc3 zc3Var = (zc3) obj;
            View view = zc3Var.e0;
            if (view != null) {
                if (zc3Var.j == null && (id = view.getId()) != -1) {
                    zc3Var.j = getContext().getResources().getResourceEntryName(id);
                }
                if (zc3Var.g0 == null) {
                    zc3Var.g0 = zc3Var.j;
                    Log.v("ConstraintLayout", " setDebugName " + zc3Var.g0);
                }
            }
        }
        ad3Var.l(sb);
        return sb.toString();
    }

    public final void i(AttributeSet attributeSet) {
        ad3 ad3Var = this.c;
        ad3Var.e0 = this;
        jd9 jd9Var = this.F1;
        ad3Var.t0 = jd9Var;
        ad3Var.r0.g = jd9Var;
        this.a.put(getId(), this);
        this.A1 = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, zi9.b, 0, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 16) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                } else if (index == 17) {
                    this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.e);
                } else if (index == 14) {
                    this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f);
                } else if (index == 15) {
                    this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 113) {
                    this.z1 = typedArrayObtainStyledAttributes.getInt(index, this.z1);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.B1 = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        yc3 yc3Var = new yc3();
                        this.A1 = yc3Var;
                        yc3Var.d(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.A1 = null;
                    }
                    this.C1 = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        ad3Var.C0 = this.z1;
        s47.p = ad3Var.S(512);
    }

    public final void j(int i) {
        String str;
        Context context = getContext();
        pz0 pz0Var = new pz0(21, false);
        pz0Var.b = new SparseArray();
        pz0Var.c = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            wh8 wh8Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                pz0Var.o(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                wh8Var = new wh8(context, xml);
                                ((SparseArray) pz0Var.b).put(wh8Var.b, wh8Var);
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                rc3 rc3Var = new rc3(context, xml);
                                if (wh8Var != null) {
                                    ((ArrayList) wh8Var.d).add(rc3Var);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
        this.B1 = pz0Var;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x030d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0329  */
    /* JADX WARN: Code duplicated, block: B:161:0x032c  */
    /* JADX WARN: Code duplicated, block: B:165:0x034d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0369  */
    /* JADX WARN: Code duplicated, block: B:228:0x0477  */
    /* JADX WARN: Code duplicated, block: B:368:0x039a A[SYNTHETIC] */
    public final void k(ad3 ad3Var, int i, int i2, int i3) {
        int iMin;
        int iMax;
        int iMin2;
        int iMax2;
        int i4;
        char c;
        boolean z;
        int i5;
        int i6;
        ArrayList arrayList;
        jd9 jd9Var;
        int i7;
        boolean zP;
        int i8;
        boolean z2;
        boolean z3;
        int i9;
        jd9 jd9Var2;
        int i10;
        gp5 gp5Var;
        jpc jpcVar;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z4;
        int size;
        int i18;
        int size2;
        int i19;
        kyc kycVar;
        kyc kycVar2;
        int mode = View.MeasureSpec.getMode(i2);
        int size3 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size4 = View.MeasureSpec.getSize(i3);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i20 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        jd9 jd9Var3 = this.F1;
        jd9Var3.a = iMax3;
        jd9Var3.b = iMax4;
        jd9Var3.c = paddingWidth;
        jd9Var3.d = i20;
        jd9Var3.e = i2;
        jd9Var3.f = i3;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        int i21 = 1;
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i22 = size3 - paddingWidth;
        int i23 = size4 - i20;
        int i24 = jd9Var3.d;
        int i25 = jd9Var3.c;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax = Math.max(0, this.d);
                iMin = iMax;
            } else {
                iMin = i22;
            }
            i21 = 2;
        } else if (mode == 0) {
            if (childCount == 0) {
                iMax = Math.max(0, this.d);
                iMin = iMax;
            } else {
                iMin = 0;
            }
            i21 = 2;
        } else if (mode != 1073741824) {
            iMin = 0;
        } else {
            iMin = Math.min(this.f - i25, i22);
            i21 = 1;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.e);
                iMin2 = iMax2;
            } else {
                iMin2 = i23;
            }
            i4 = 2;
        } else if (mode2 != 0) {
            iMin2 = mode2 != 1073741824 ? 0 : Math.min(this.g - i24, i23);
            i4 = 1;
        } else {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.e);
                iMin2 = iMax2;
            } else {
                iMin2 = 0;
            }
            i4 = 2;
        }
        int iO = ad3Var.o();
        my3 my3Var = ad3Var.r0;
        int[] iArr = ad3Var.C;
        int i26 = iMin;
        if (i26 == iO && iMin2 == ad3Var.i()) {
            c = 1;
        } else {
            my3Var.c = true;
            c = 1;
        }
        ad3Var.X = 0;
        ad3Var.Y = 0;
        iArr[0] = this.f - i25;
        iArr[c] = this.g - i24;
        ad3Var.a0 = 0;
        ad3Var.b0 = 0;
        ad3Var.I(i21);
        ad3Var.K(i26);
        ad3Var.J(i4);
        ad3Var.H(iMin2);
        int i27 = this.d - i25;
        if (i27 < 0) {
            ad3Var.a0 = 0;
        } else {
            ad3Var.a0 = i27;
        }
        int i28 = this.e - i24;
        if (i28 < 0) {
            ad3Var.b0 = 0;
        } else {
            ad3Var.b0 = i28;
        }
        ad3Var.w0 = iMax5;
        ad3Var.x0 = iMax3;
        b20 b20Var = ad3Var.q0;
        ad3 ad3Var2 = (ad3) b20Var.c;
        ArrayList arrayList2 = (ArrayList) b20Var.a;
        jd9 jd9Var4 = ad3Var.t0;
        int size5 = ad3Var.p0.size();
        int iO2 = ad3Var.o();
        int i29 = ad3Var.i();
        boolean zD = abf.d(i, 128);
        boolean z5 = zD || abf.d(i, 64);
        if (z5) {
            int i30 = 0;
            while (true) {
                if (i30 < size5) {
                    boolean z6 = z5;
                    zc3 zc3Var = (zc3) ad3Var.p0.get(i30);
                    i5 = size5;
                    int[] iArr2 = zc3Var.o0;
                    int i31 = i30;
                    boolean z7 = (iArr2[0] == 3) && (iArr2[1] == 3) && zc3Var.V > 0.0f;
                    if ((zc3Var.v() && z7) || ((zc3Var.w() && z7) || zc3Var.v() || zc3Var.w())) {
                        i6 = 1073741824;
                        z = false;
                    } else {
                        i30 = i31 + 1;
                        z5 = z6;
                        size5 = i5;
                    }
                } else {
                    z = z5;
                    i5 = size5;
                    i6 = 1073741824;
                }
            }
        } else {
            z = z5;
            i5 = size5;
            i6 = 1073741824;
        }
        boolean z8 = z & ((mode == i6 && mode2 == i6) || zD);
        if (z8) {
            int iMin3 = Math.min(iArr[0], i22);
            int iMin4 = Math.min(iArr[1], i23);
            int i32 = 1073741824;
            if (mode == 1073741824) {
                if (ad3Var.o() != iMin3) {
                    ad3Var.K(iMin3);
                    my3Var.b = true;
                }
                i32 = 1073741824;
            }
            if (mode2 == i32 && ad3Var.i() != iMin4) {
                ad3Var.H(iMin4);
                my3Var.b = true;
            }
            if (mode == i32 && mode2 == i32) {
                ArrayList arrayList3 = (ArrayList) my3Var.d;
                ad3 ad3Var3 = (ad3) my3Var.e;
                if (my3Var.b || my3Var.c) {
                    ArrayList arrayList4 = ad3Var3.p0;
                    int size6 = arrayList4.size();
                    int i33 = 0;
                    while (i33 < size6) {
                        Object obj = arrayList4.get(i33);
                        int i34 = i33 + 1;
                        zc3 zc3Var2 = (zc3) obj;
                        zc3Var2.f();
                        zc3Var2.a = false;
                        zc3Var2.d.n();
                        zc3Var2.e.m();
                        arrayList4 = arrayList4;
                        i33 = i34;
                    }
                    ad3Var3.f();
                    i13 = 0;
                    ad3Var3.a = false;
                    ad3Var3.d.n();
                    ad3Var3.e.m();
                    my3Var.c = false;
                } else {
                    i13 = 0;
                }
                my3Var.b((ad3) my3Var.f);
                ad3Var3.X = i13;
                int[] iArr3 = ad3Var3.o0;
                ad3Var3.Y = i13;
                int iH = ad3Var3.h(i13);
                int iH2 = ad3Var3.h(1);
                if (my3Var.b) {
                    my3Var.c();
                }
                int iP = ad3Var3.p();
                jd9Var = jd9Var4;
                int iQ = ad3Var3.q();
                arrayList = arrayList2;
                ad3Var3.d.h.d(iP);
                ad3Var3.e.h.d(iQ);
                my3Var.u();
                if (iH == 2 || iH2 == 2) {
                    if (zD) {
                        int size7 = arrayList3.size();
                        i14 = iQ;
                        int i35 = 0;
                        while (i35 < size7) {
                            Object obj2 = arrayList3.get(i35);
                            i35++;
                            if (!((kyc) obj2).k()) {
                                zD = false;
                                break;
                            }
                        }
                    } else {
                        i14 = iQ;
                    }
                    if (zD && iH == 2) {
                        ad3Var3.I(1);
                        ad3Var3.K(my3Var.e(ad3Var3, 0));
                        ad3Var3.d.e.d(ad3Var3.o());
                    }
                    if (zD && iH2 == 2) {
                        i15 = 1;
                        ad3Var3.J(1);
                        ad3Var3.H(my3Var.e(ad3Var3, 1));
                        ad3Var3.e.e.d(ad3Var3.i());
                    }
                    i16 = iArr3[0];
                    if (i16 != i15 || i16 == 4) {
                        int iO3 = ad3Var3.o() + iP;
                        ad3Var3.d.i.d(iO3);
                        ad3Var3.d.e.d(iO3 - iP);
                        my3Var.u();
                        i17 = iArr3[1];
                        if (i17 != 1 || i17 == 4) {
                            int i36 = ad3Var3.i() + i14;
                            ad3Var3.e.i.d(i36);
                            ad3Var3.e.e.d(i36 - i14);
                        }
                        my3Var.u();
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    size = arrayList3.size();
                    i18 = 0;
                    while (i18 < size) {
                        Object obj3 = arrayList3.get(i18);
                        i18++;
                        kycVar2 = (kyc) obj3;
                        if (kycVar2.b == ad3Var3 || kycVar2.g) {
                            kycVar2.e();
                        }
                    }
                    size2 = arrayList3.size();
                    i19 = 0;
                    while (true) {
                        if (i19 < size2) {
                            zP = true;
                            break;
                        }
                        Object obj4 = arrayList3.get(i19);
                        i19++;
                        kycVar = (kyc) obj4;
                        if (!z4 || kycVar.b != ad3Var3) {
                            if (kycVar.h.j || ((!kycVar.i.j && !(kycVar instanceof qj5)) || (!kycVar.e.j && !(kycVar instanceof lo1) && !(kycVar instanceof qj5)))) {
                                zP = false;
                                break;
                            }
                        }
                    }
                    ad3Var3.I(iH);
                    ad3Var3.J(iH2);
                    i7 = 2;
                    i12 = 1073741824;
                } else {
                    i14 = iQ;
                }
                i15 = 1;
                i16 = iArr3[0];
                if (i16 != i15) {
                    int iO4 = ad3Var3.o() + iP;
                    ad3Var3.d.i.d(iO4);
                    ad3Var3.d.e.d(iO4 - iP);
                    my3Var.u();
                    i17 = iArr3[1];
                    if (i17 != 1) {
                        int i37 = ad3Var3.i() + i14;
                        ad3Var3.e.i.d(i37);
                        ad3Var3.e.e.d(i37 - i14);
                    } else {
                        int i38 = ad3Var3.i() + i14;
                        ad3Var3.e.i.d(i38);
                        ad3Var3.e.e.d(i38 - i14);
                    }
                    my3Var.u();
                    z4 = true;
                } else {
                    int iO5 = ad3Var3.o() + iP;
                    ad3Var3.d.i.d(iO5);
                    ad3Var3.d.e.d(iO5 - iP);
                    my3Var.u();
                    i17 = iArr3[1];
                    if (i17 != 1) {
                        int i39 = ad3Var3.i() + i14;
                        ad3Var3.e.i.d(i39);
                        ad3Var3.e.e.d(i39 - i14);
                    } else {
                        int i310 = ad3Var3.i() + i14;
                        ad3Var3.e.i.d(i310);
                        ad3Var3.e.e.d(i310 - i14);
                    }
                    my3Var.u();
                    z4 = true;
                }
                size = arrayList3.size();
                i18 = 0;
                while (i18 < size) {
                    Object obj5 = arrayList3.get(i18);
                    i18++;
                    kycVar2 = (kyc) obj5;
                    if (kycVar2.b == ad3Var3) {
                    }
                    kycVar2.e();
                }
                size2 = arrayList3.size();
                i19 = 0;
                while (true) {
                    if (i19 < size2) {
                        zP = true;
                        break;
                    }
                    Object obj6 = arrayList3.get(i19);
                    i19++;
                    kycVar = (kyc) obj6;
                    if (!z4) {
                    }
                    if (kycVar.h.j) {
                    }
                    zP = false;
                    break;
                }
                ad3Var3.I(iH);
                ad3Var3.J(iH2);
                i7 = 2;
                i12 = 1073741824;
            } else {
                z8 = z8;
                arrayList = arrayList2;
                jd9Var = jd9Var4;
                ad3 ad3Var4 = (ad3) my3Var.e;
                if (my3Var.b) {
                    ArrayList arrayList5 = ad3Var4.p0;
                    int size8 = arrayList5.size();
                    int i40 = 0;
                    while (i40 < size8) {
                        Object obj7 = arrayList5.get(i40);
                        i40++;
                        zc3 zc3Var3 = (zc3) obj7;
                        zc3Var3.f();
                        zc3Var3.a = false;
                        gp5 gp5Var2 = zc3Var3.d;
                        ArrayList arrayList6 = arrayList5;
                        gp5Var2.e.j = false;
                        gp5Var2.g = false;
                        gp5Var2.n();
                        jpc jpcVar2 = zc3Var3.e;
                        jpcVar2.e.j = false;
                        jpcVar2.g = false;
                        jpcVar2.m();
                        arrayList5 = arrayList6;
                    }
                    i11 = 0;
                    ad3Var4.f();
                    ad3Var4.a = false;
                    gp5 gp5Var3 = ad3Var4.d;
                    gp5Var3.e.j = false;
                    gp5Var3.g = false;
                    gp5Var3.n();
                    jpc jpcVar3 = ad3Var4.e;
                    jpcVar3.e.j = false;
                    jpcVar3.g = false;
                    jpcVar3.m();
                    my3Var.c();
                } else {
                    i11 = 0;
                }
                my3Var.b((ad3) my3Var.f);
                ad3Var4.X = i11;
                ad3Var4.Y = i11;
                ad3Var4.d.h.d(i11);
                ad3Var4.e.h.d(i11);
                i12 = 1073741824;
                if (mode == 1073741824) {
                    zP = ad3Var.P(i11, zD);
                    i7 = 1;
                } else {
                    i7 = 0;
                    zP = true;
                }
                if (mode2 == 1073741824) {
                    zP &= ad3Var.P(1, zD);
                    i7++;
                }
            }
            if (zP) {
                ad3Var.L(mode == i12, mode2 == i12);
            }
        } else {
            z8 = z8;
            arrayList = arrayList2;
            jd9Var = jd9Var4;
            i7 = 0;
            zP = false;
        }
        if (zP && i7 == 2) {
            return;
        }
        int i41 = ad3Var.C0;
        if (i5 > 0) {
            int size9 = ad3Var.p0.size();
            boolean zS = ad3Var.S(64);
            jd9 jd9Var5 = ad3Var.t0;
            for (int i42 = 0; i42 < size9; i42++) {
                zc3 zc3Var4 = (zc3) ad3Var.p0.get(i42);
                if (!(zc3Var4 instanceof pj5) && !(zc3Var4 instanceof jp0)) {
                    zc3Var4.getClass();
                    if (!zS || (gp5Var = zc3Var4.d) == null || (jpcVar = zc3Var4.e) == null || !gp5Var.e.j || !jpcVar.e.j) {
                        int iH3 = zc3Var4.h(0);
                        int iH4 = zc3Var4.h(1);
                        boolean z9 = iH3 == 3 && zc3Var4.r != 1 && iH4 == 3 && zc3Var4.s != 1;
                        if (!z9 && ad3Var.S(1)) {
                            if (iH3 == 3 && zc3Var4.r == 0 && iH4 != 3 && !zc3Var4.v()) {
                                z9 = true;
                            }
                            if (iH4 == 3 && zc3Var4.s == 0 && iH3 != 3 && !zc3Var4.v()) {
                                z9 = true;
                            }
                            if ((iH3 == 3 || iH4 == 3) && zc3Var4.V > 0.0f) {
                                z9 = true;
                            }
                        }
                        if (!z9) {
                            b20Var.P(0, zc3Var4, jd9Var5);
                        }
                    }
                }
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) jd9Var5.g;
            int childCount2 = constraintLayout.getChildCount();
            ArrayList arrayList7 = constraintLayout.b;
            for (int i43 = 0; i43 < childCount2; i43++) {
                constraintLayout.getChildAt(i43);
            }
            int size10 = arrayList7.size();
            if (size10 > 0) {
                for (int i44 = 0; i44 < size10; i44++) {
                    ((oc3) arrayList7.get(i44)).getClass();
                }
            }
        }
        b20Var.d0(ad3Var);
        int size11 = arrayList.size();
        int i45 = 0;
        if (i5 > 0) {
            b20Var.b0(ad3Var, 0, iO2, i29);
        }
        if (size11 > 0) {
            int[] iArr4 = ad3Var.o0;
            boolean z10 = iArr4[0] == 2;
            boolean z11 = iArr4[1] == 2;
            int iMax7 = Math.max(ad3Var.o(), ad3Var2.a0);
            int iMax8 = Math.max(ad3Var.i(), ad3Var2.b0);
            for (int i46 = 0; i46 < size11; i46++) {
            }
            ArrayList arrayList8 = arrayList;
            int i47 = 0;
            while (i47 < 2) {
                int i48 = i45;
                int i49 = i48;
                while (i48 < size11) {
                    zc3 zc3Var5 = (zc3) arrayList8.get(i48);
                    if ((zc3Var5 instanceof jp0) || (zc3Var5 instanceof pj5)) {
                        i8 = size11;
                    } else {
                        i8 = size11;
                        if (zc3Var5.f0 != 8 && (!z8 || !zc3Var5.d.e.j || !zc3Var5.e.e.j)) {
                            int iO6 = zc3Var5.o();
                            int i50 = zc3Var5.i();
                            z2 = z11;
                            int i51 = zc3Var5.Z;
                            z3 = z10;
                            int i52 = i47 == 1 ? 2 : 1;
                            i9 = i47;
                            jd9Var2 = jd9Var;
                            int i53 = (b20Var.P(i52, zc3Var5, jd9Var2) ? 1 : 0) | i49;
                            int iO7 = zc3Var5.o();
                            int i54 = i53;
                            int i55 = zc3Var5.i();
                            if (iO7 != iO6) {
                                zc3Var5.K(iO7);
                                if (z3 && zc3Var5.p() + zc3Var5.T > iMax7) {
                                    iMax7 = Math.max(iMax7, zc3Var5.g(4).d() + zc3Var5.p() + zc3Var5.T);
                                }
                                i54 = 1;
                            }
                            if (i55 != i50) {
                                zc3Var5.H(i55);
                                if (z2 && zc3Var5.q() + zc3Var5.U > iMax8) {
                                    iMax8 = Math.max(iMax8, zc3Var5.g(5).d() + zc3Var5.q() + zc3Var5.U);
                                }
                                i10 = 1;
                            } else {
                                i10 = i54;
                            }
                            if (zc3Var5.E && i51 != zc3Var5.Z) {
                                i10 = 1;
                            }
                        }
                        i48++;
                        size11 = i8;
                        z11 = z2;
                        jd9Var = jd9Var2;
                        i49 = i10;
                        z10 = z3;
                        i47 = i9;
                    }
                    z2 = z11;
                    z3 = z10;
                    i9 = i47;
                    i10 = i49;
                    jd9Var2 = jd9Var;
                    i48++;
                    size11 = i8;
                    z11 = z2;
                    jd9Var = jd9Var2;
                    i49 = i10;
                    z10 = z3;
                    i47 = i9;
                }
                int i56 = size11;
                boolean z12 = z11;
                boolean z13 = z10;
                int i57 = i47;
                jd9 jd9Var6 = jd9Var;
                if (i49 == 0) {
                    break;
                }
                int i58 = i57 + 1;
                b20Var.b0(ad3Var, i58, iO2, i29);
                z11 = z12;
                jd9Var = jd9Var6;
                z10 = z13;
                i45 = 0;
                i47 = i58;
                size11 = i56;
            }
        }
        ad3Var.C0 = i41;
        s47.p = ad3Var.S(512);
    }

    public final void l(zc3 zc3Var, qc3 qc3Var, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.a.get(i);
        zc3 zc3Var2 = (zc3) sparseArray.get(i);
        if (zc3Var2 == null || view == null || !(view.getLayoutParams() instanceof qc3)) {
            return;
        }
        qc3Var.c0 = true;
        if (i2 == 6) {
            qc3 qc3Var2 = (qc3) view.getLayoutParams();
            qc3Var2.c0 = true;
            qc3Var2.p0.E = true;
        }
        zc3Var.g(6).a(zc3Var2.g(i2), qc3Var.D, qc3Var.C);
        zc3Var.E = true;
        zc3Var.g(3).g();
        zc3Var.g(5).g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            qc3 qc3Var = (qc3) childAt.getLayoutParams();
            zc3 zc3Var = qc3Var.p0;
            if (childAt.getVisibility() != 8 || qc3Var.d0 || qc3Var.e0 || zIsInEditMode) {
                int iP = zc3Var.p();
                int iQ = zc3Var.q();
                childAt.layout(iP, iQ, zc3Var.o() + iP, zc3Var.i() + iQ);
            }
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((oc3) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:233:0x0623  */
    /* JADX WARN: Code duplicated, block: B:243:0x0660  */
    /* JADX WARN: Code duplicated, block: B:245:0x0664  */
    /* JADX WARN: Code duplicated, block: B:286:0x0731  */
    /* JADX WARN: Code duplicated, block: B:288:0x073a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0744  */
    /* JADX WARN: Code duplicated, block: B:298:0x075d  */
    /* JADX WARN: Code duplicated, block: B:300:0x0766  */
    /* JADX WARN: Code duplicated, block: B:301:0x0772  */
    /* JADX WARN: Code duplicated, block: B:303:0x0779  */
    /* JADX WARN: Code duplicated, block: B:308:0x0799  */
    /* JADX WARN: Code duplicated, block: B:311:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:313:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:316:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:323:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:324:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:326:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:327:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:329:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:332:0x0802  */
    /* JADX WARN: Code duplicated, block: B:335:0x080a  */
    /* JADX WARN: Code duplicated, block: B:407:0x092e  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ad3 ad3Var;
        boolean z;
        boolean z2;
        SparseArray sparseArray;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        zc3 zc3Var;
        int i7;
        int i8;
        int i9;
        int i10;
        zc3 zc3Var2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        zc3 zc3Var3;
        int i17;
        int i18;
        int i19;
        zc3 zc3Var4;
        float f2;
        int i20;
        int i21;
        zc3 zc3Var5;
        int i22;
        int i23;
        int i24;
        int i25;
        float f3;
        zc3 zc3Var6;
        zc3 zc3Var7;
        int i26;
        zc3 zc3Var8;
        int i27;
        int i28;
        int i29;
        float fAbs;
        int i30;
        byte b;
        SparseArray sparseArray2;
        String str;
        int iD;
        SparseArray sparseArray3;
        HashSet hashSet;
        int i31;
        ad3 ad3Var2;
        boolean z4;
        boolean z5;
        int i32;
        ad3 ad3Var3;
        String resourceEntryName;
        zc3 zc3Var9;
        ConstraintLayout constraintLayout = this;
        if (constraintLayout.G1 == i) {
            int i33 = constraintLayout.H1;
        }
        if (!constraintLayout.y1) {
            int childCount = constraintLayout.getChildCount();
            for (int i34 = 0; i34 < childCount; i34++) {
                if (constraintLayout.getChildAt(i34).isLayoutRequested()) {
                    constraintLayout.y1 = true;
                    break;
                }
            }
        }
        constraintLayout.G1 = i;
        constraintLayout.H1 = i2;
        boolean z6 = (constraintLayout.getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == constraintLayout.getLayoutDirection();
        ad3 ad3Var4 = constraintLayout.c;
        ad3Var4.u0 = z6;
        if (constraintLayout.y1) {
            constraintLayout.y1 = false;
            int childCount2 = constraintLayout.getChildCount();
            int i35 = 0;
            while (true) {
                if (i35 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i35).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i35++;
                }
            }
            if (z) {
                boolean zIsInEditMode = constraintLayout.isInEditMode();
                int childCount3 = constraintLayout.getChildCount();
                for (int i36 = 0; i36 < childCount3; i36++) {
                    zc3 zc3VarB = constraintLayout.b(constraintLayout.getChildAt(i36));
                    if (zc3VarB != null) {
                        zc3VarB.A();
                    }
                }
                SparseArray sparseArray4 = constraintLayout.a;
                if (zIsInEditMode) {
                    for (int i37 = 0; i37 < childCount3; i37++) {
                        View childAt = constraintLayout.getChildAt(i37);
                        try {
                            String resourceName = constraintLayout.getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                if (constraintLayout.D1 == null) {
                                    constraintLayout.D1 = new HashMap();
                                }
                                int iIndexOf = resourceName.indexOf("/");
                                constraintLayout.D1.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = (View) sparseArray4.get(id);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                zc3Var9 = viewFindViewById == constraintLayout ? ad3Var4 : viewFindViewById == null ? null : ((qc3) viewFindViewById.getLayoutParams()).p0;
                            }
                            zc3Var9.g0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (constraintLayout.C1 != -1) {
                    for (int i38 = 0; i38 < childCount3; i38++) {
                        constraintLayout.getChildAt(i38).getId();
                    }
                }
                yc3 yc3Var = constraintLayout.A1;
                if (yc3Var != null) {
                    int childCount4 = constraintLayout.getChildCount();
                    HashMap map = yc3Var.b;
                    HashSet<Integer> hashSet2 = new HashSet(map.keySet());
                    int i39 = 0;
                    while (i39 < childCount4) {
                        View childAt2 = constraintLayout.getChildAt(i39);
                        int id2 = childAt2.getId();
                        if (!map.containsKey(Integer.valueOf(id2))) {
                            StringBuilder sb = new StringBuilder("id unknown ");
                            try {
                                resourceEntryName = childAt2.getContext().getResources().getResourceEntryName(childAt2.getId());
                            } catch (Exception unused2) {
                                resourceEntryName = "UNKNOWN";
                            }
                            sb.append(resourceEntryName);
                            Log.w("ConstraintSet", sb.toString());
                        } else {
                            if (id2 == -1) {
                                ms4.h("All children of ConstraintLayout must have ids to use ConstraintSet");
                                return;
                            }
                            if (id2 != -1) {
                                if (map.containsKey(Integer.valueOf(id2))) {
                                    hashSet2.remove(Integer.valueOf(id2));
                                    tc3 tc3Var = (tc3) map.get(Integer.valueOf(id2));
                                    if (tc3Var != null) {
                                        wc3 wc3Var = tc3Var.b;
                                        hashSet = hashSet2;
                                        uc3 uc3Var = tc3Var.d;
                                        i31 = i39;
                                        xc3 xc3Var = tc3Var.e;
                                        z4 = z;
                                        if (childAt2 instanceof ip0) {
                                            uc3Var.h0 = 1;
                                            ip0 ip0Var = (ip0) childAt2;
                                            ip0Var.setId(id2);
                                            ip0Var.setType(uc3Var.f0);
                                            ip0Var.setMargin(uc3Var.g0);
                                            ip0Var.setAllowsGoneWidget(uc3Var.n0);
                                            int[] iArr = uc3Var.i0;
                                            if (iArr != null) {
                                                ip0Var.setReferencedIds(iArr);
                                            } else {
                                                String str2 = uc3Var.j0;
                                                if (str2 != null) {
                                                    int[] iArrB = yc3.b(ip0Var, str2);
                                                    uc3Var.i0 = iArrB;
                                                    ip0Var.setReferencedIds(iArrB);
                                                }
                                            }
                                        }
                                        qc3 qc3Var = (qc3) childAt2.getLayoutParams();
                                        qc3Var.a();
                                        tc3Var.a(qc3Var);
                                        HashMap map2 = tc3Var.f;
                                        z5 = zIsInEditMode;
                                        Class<?> cls = childAt2.getClass();
                                        for (String str3 : map2.keySet()) {
                                            int i40 = childCount3;
                                            nc3 nc3Var = (nc3) map2.get(str3);
                                            HashMap map3 = map2;
                                            String strI = !nc3Var.a ? ch0.i("set", str3) : str3;
                                            SparseArray sparseArray5 = sparseArray4;
                                            try {
                                                int iB = hh3.B(nc3Var.b);
                                                Class cls2 = Float.TYPE;
                                                Class cls3 = Integer.TYPE;
                                                switch (iB) {
                                                    case 0:
                                                        ad3Var3 = ad3Var4;
                                                        cls.getMethod(strI, cls3).invoke(childAt2, Integer.valueOf(nc3Var.c));
                                                        break;
                                                    case 1:
                                                        ad3Var3 = ad3Var4;
                                                        cls.getMethod(strI, cls2).invoke(childAt2, Float.valueOf(nc3Var.d));
                                                        break;
                                                    case 2:
                                                        ad3Var3 = ad3Var4;
                                                        cls.getMethod(strI, cls3).invoke(childAt2, Integer.valueOf(nc3Var.g));
                                                        break;
                                                    case 3:
                                                        Method method = cls.getMethod(strI, Drawable.class);
                                                        ad3Var3 = ad3Var4;
                                                        try {
                                                            ColorDrawable colorDrawable = new ColorDrawable();
                                                            colorDrawable.setColor(nc3Var.g);
                                                            method.invoke(childAt2, colorDrawable);
                                                        } catch (IllegalAccessException e) {
                                                            e = e;
                                                            StringBuilder sbR = hh3.r(" Custom Attribute \"", str3, "\" not found on ");
                                                            sbR.append(cls.getName());
                                                            Log.e("TransitionLayout", sbR.toString());
                                                            e.printStackTrace();
                                                        } catch (NoSuchMethodException e2) {
                                                            e = e2;
                                                            Log.e("TransitionLayout", e.getMessage());
                                                            Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                                            StringBuilder sb2 = new StringBuilder(cls.getName());
                                                            sb2.append(" must have a method ");
                                                            sb2.append(strI);
                                                            Log.e("TransitionLayout", sb2.toString());
                                                        } catch (InvocationTargetException e3) {
                                                            e = e3;
                                                            StringBuilder sbR2 = hh3.r(" Custom Attribute \"", str3, "\" not found on ");
                                                            sbR2.append(cls.getName());
                                                            Log.e("TransitionLayout", sbR2.toString());
                                                            e.printStackTrace();
                                                        }
                                                        break;
                                                    case 4:
                                                        cls.getMethod(strI, CharSequence.class).invoke(childAt2, nc3Var.e);
                                                        ad3Var3 = ad3Var4;
                                                        break;
                                                    case 5:
                                                        cls.getMethod(strI, Boolean.TYPE).invoke(childAt2, Boolean.valueOf(nc3Var.f));
                                                        ad3Var3 = ad3Var4;
                                                        break;
                                                    case 6:
                                                        cls.getMethod(strI, cls2).invoke(childAt2, Float.valueOf(nc3Var.d));
                                                        ad3Var3 = ad3Var4;
                                                        break;
                                                    case 7:
                                                        cls.getMethod(strI, cls3).invoke(childAt2, Integer.valueOf(nc3Var.c));
                                                        ad3Var3 = ad3Var4;
                                                        break;
                                                    default:
                                                        ad3Var3 = ad3Var4;
                                                        break;
                                                }
                                            } catch (IllegalAccessException e4) {
                                                e = e4;
                                                ad3Var3 = ad3Var4;
                                            } catch (NoSuchMethodException e5) {
                                                e = e5;
                                                ad3Var3 = ad3Var4;
                                            } catch (InvocationTargetException e6) {
                                                e = e6;
                                                ad3Var3 = ad3Var4;
                                            }
                                            childCount3 = i40;
                                            map2 = map3;
                                            sparseArray4 = sparseArray5;
                                            ad3Var4 = ad3Var3;
                                        }
                                        sparseArray3 = sparseArray4;
                                        ad3Var2 = ad3Var4;
                                        i32 = childCount3;
                                        childAt2.setLayoutParams(qc3Var);
                                        if (wc3Var.b == 0) {
                                            childAt2.setVisibility(wc3Var.a);
                                        }
                                        childAt2.setAlpha(wc3Var.c);
                                        childAt2.setRotation(xc3Var.a);
                                        childAt2.setRotationX(xc3Var.b);
                                        childAt2.setRotationY(xc3Var.c);
                                        childAt2.setScaleX(xc3Var.d);
                                        childAt2.setScaleY(xc3Var.e);
                                        if (xc3Var.h != -1) {
                                            View viewFindViewById2 = ((View) childAt2.getParent()).findViewById(xc3Var.h);
                                            if (viewFindViewById2 != null) {
                                                float bottom = (viewFindViewById2.getBottom() + viewFindViewById2.getTop()) / 2.0f;
                                                float right = (viewFindViewById2.getRight() + viewFindViewById2.getLeft()) / 2.0f;
                                                if (childAt2.getRight() - childAt2.getLeft() > 0 && childAt2.getBottom() - childAt2.getTop() > 0) {
                                                    float left = right - childAt2.getLeft();
                                                    float top = bottom - childAt2.getTop();
                                                    childAt2.setPivotX(left);
                                                    childAt2.setPivotY(top);
                                                }
                                            }
                                        } else {
                                            if (!Float.isNaN(xc3Var.f)) {
                                                childAt2.setPivotX(xc3Var.f);
                                            }
                                            if (!Float.isNaN(xc3Var.g)) {
                                                childAt2.setPivotY(xc3Var.g);
                                            }
                                        }
                                        childAt2.setTranslationX(xc3Var.i);
                                        childAt2.setTranslationY(xc3Var.j);
                                        childAt2.setTranslationZ(xc3Var.k);
                                        if (xc3Var.l) {
                                            childAt2.setElevation(xc3Var.m);
                                        }
                                    }
                                } else {
                                    sparseArray3 = sparseArray4;
                                    hashSet = hashSet2;
                                    i31 = i39;
                                    ad3Var2 = ad3Var4;
                                    z4 = z;
                                    z5 = zIsInEditMode;
                                    i32 = childCount3;
                                    Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                                }
                            }
                            i39 = i31 + 1;
                            hashSet2 = hashSet;
                            z = z4;
                            zIsInEditMode = z5;
                            childCount3 = i32;
                            sparseArray4 = sparseArray3;
                            ad3Var4 = ad3Var2;
                        }
                        sparseArray3 = sparseArray4;
                        hashSet = hashSet2;
                        i31 = i39;
                        ad3Var2 = ad3Var4;
                        z4 = z;
                        z5 = zIsInEditMode;
                        i32 = childCount3;
                        i39 = i31 + 1;
                        hashSet2 = hashSet;
                        z = z4;
                        zIsInEditMode = z5;
                        childCount3 = i32;
                        sparseArray4 = sparseArray3;
                        ad3Var4 = ad3Var2;
                    }
                    sparseArray = sparseArray4;
                    ad3 ad3Var5 = ad3Var4;
                    z2 = z;
                    z3 = zIsInEditMode;
                    i3 = childCount3;
                    for (Integer num : hashSet2) {
                        tc3 tc3Var2 = (tc3) map.get(num);
                        if (tc3Var2 != null) {
                            uc3 uc3Var2 = tc3Var2.d;
                            if (uc3Var2.h0 == 1) {
                                Context context = constraintLayout.getContext();
                                ip0 ip0Var2 = new ip0(context);
                                ip0Var2.a = new int[32];
                                ip0Var2.g = new HashMap();
                                ip0Var2.c = context;
                                jp0 jp0Var = new jp0();
                                jp0Var.p0 = new zc3[4];
                                jp0Var.q0 = 0;
                                jp0Var.r0 = 0;
                                jp0Var.s0 = true;
                                jp0Var.t0 = 0;
                                jp0Var.u0 = false;
                                ip0Var2.z1 = jp0Var;
                                ip0Var2.d = jp0Var;
                                ip0Var2.e();
                                ip0Var2.setVisibility(8);
                                ip0Var2.setId(num.intValue());
                                int[] iArr2 = uc3Var2.i0;
                                if (iArr2 != null) {
                                    ip0Var2.setReferencedIds(iArr2);
                                } else {
                                    String str4 = uc3Var2.j0;
                                    if (str4 != null) {
                                        int[] iArrB2 = yc3.b(ip0Var2, str4);
                                        uc3Var2.i0 = iArrB2;
                                        ip0Var2.setReferencedIds(iArrB2);
                                    }
                                }
                                ip0Var2.setType(uc3Var2.f0);
                                ip0Var2.setMargin(uc3Var2.g0);
                                qc3 qc3VarA = a();
                                ip0Var2.e();
                                tc3Var2.a(qc3VarA);
                                constraintLayout.addView(ip0Var2, qc3VarA);
                            }
                            if (uc3Var2.a) {
                                Guideline guideline = new Guideline(constraintLayout.getContext());
                                guideline.setId(num.intValue());
                                qc3 qc3VarA2 = a();
                                tc3Var2.a(qc3VarA2);
                                constraintLayout.addView(guideline, qc3VarA2);
                            }
                        }
                    }
                    for (int i41 = 0; i41 < childCount4; i41++) {
                        constraintLayout.getChildAt(i41);
                    }
                    ad3Var = ad3Var5;
                } else {
                    sparseArray = sparseArray4;
                    z2 = z;
                    z3 = zIsInEditMode;
                    i3 = childCount3;
                    ad3Var = ad3Var4;
                }
                ad3Var.p0.clear();
                ArrayList arrayList = constraintLayout.b;
                int size = arrayList.size();
                char c = 2;
                if (size > 0) {
                    int i42 = 0;
                    while (i42 < size) {
                        oc3 oc3Var = (oc3) arrayList.get(i42);
                        HashMap map4 = oc3Var.g;
                        if (oc3Var.isInEditMode()) {
                            oc3Var.setIds(oc3Var.e);
                        }
                        jp0 jp0Var2 = oc3Var.d;
                        if (jp0Var2 == null) {
                            sparseArray2 = sparseArray;
                        } else {
                            jp0Var2.q0 = 0;
                            Arrays.fill(jp0Var2.p0, (Object) null);
                            int i43 = 0;
                            while (i43 < oc3Var.b) {
                                int i44 = oc3Var.a[i43];
                                SparseArray sparseArray6 = sparseArray;
                                View view = (View) sparseArray6.get(i44);
                                if (view == null && (iD = oc3Var.d(constraintLayout, (str = (String) map4.get(Integer.valueOf(i44))))) != 0) {
                                    oc3Var.a[i43] = iD;
                                    map4.put(Integer.valueOf(iD), str);
                                    view = (View) sparseArray6.get(iD);
                                }
                                if (view != null) {
                                    jp0 jp0Var3 = oc3Var.d;
                                    zc3 zc3VarB2 = constraintLayout.b(view);
                                    jp0Var3.getClass();
                                    if (zc3VarB2 != jp0Var3 && zc3VarB2 != null) {
                                        int i45 = jp0Var3.q0 + 1;
                                        zc3[] zc3VarArr = jp0Var3.p0;
                                        if (i45 > zc3VarArr.length) {
                                            zc3VarArr = (zc3[]) Arrays.copyOf(zc3VarArr, zc3VarArr.length * 2);
                                            jp0Var3.p0 = zc3VarArr;
                                        }
                                        int i46 = jp0Var3.q0;
                                        zc3VarArr[i46] = zc3VarB2;
                                        jp0Var3.q0 = i46 + 1;
                                    }
                                }
                                i43++;
                                sparseArray = sparseArray6;
                            }
                            sparseArray2 = sparseArray;
                            oc3Var.d.getClass();
                        }
                        i42++;
                        sparseArray = sparseArray2;
                    }
                }
                int i47 = i3;
                for (int i48 = 0; i48 < i47; i48++) {
                    constraintLayout.getChildAt(i48);
                }
                SparseArray sparseArray7 = constraintLayout.E1;
                sparseArray7.clear();
                sparseArray7.put(0, ad3Var);
                sparseArray7.put(constraintLayout.getId(), ad3Var);
                for (int i49 = 0; i49 < i47; i49++) {
                    View childAt3 = constraintLayout.getChildAt(i49);
                    sparseArray7.put(childAt3.getId(), constraintLayout.b(childAt3));
                }
                int i50 = 0;
                while (i50 < i47) {
                    View childAt4 = constraintLayout.getChildAt(i50);
                    zc3 zc3VarB3 = constraintLayout.b(childAt4);
                    if (zc3VarB3 != null) {
                        qc3 qc3Var2 = (qc3) childAt4.getLayoutParams();
                        ad3Var.p0.add(zc3VarB3);
                        ad3 ad3Var6 = zc3VarB3.S;
                        if (ad3Var6 != null) {
                            ad3Var6.p0.remove(zc3VarB3);
                            zc3VarB3.A();
                        }
                        zc3VarB3.S = ad3Var;
                        qc3Var2.a();
                        zc3VarB3.f0 = childAt4.getVisibility();
                        zc3VarB3.e0 = childAt4;
                        if (childAt4 instanceof oc3) {
                            boolean z7 = ad3Var.u0;
                            int i51 = ((ip0) ((oc3) childAt4)).y1;
                            if (z7) {
                                if (i51 == 5) {
                                    i51 = 1;
                                } else if (i51 == 6) {
                                    i51 = 0;
                                }
                            } else if (i51 == 5) {
                                i51 = 0;
                            } else if (i51 == 6) {
                                i51 = 1;
                            }
                            if (zc3VarB3 instanceof jp0) {
                                ((jp0) zc3VarB3).r0 = i51;
                            }
                        }
                        if (qc3Var2.d0) {
                            pj5 pj5Var = (pj5) zc3VarB3;
                            int i52 = qc3Var2.m0;
                            int i53 = qc3Var2.n0;
                            float f4 = qc3Var2.o0;
                            if (f4 == -1.0f) {
                                b = -1;
                                if (i52 != -1) {
                                    if (i52 > -1) {
                                        pj5Var.p0 = -1.0f;
                                        pj5Var.q0 = i52;
                                        pj5Var.r0 = -1;
                                    }
                                } else if (i53 != -1 && i53 > -1) {
                                    pj5Var.p0 = -1.0f;
                                    pj5Var.q0 = -1;
                                    pj5Var.r0 = i53;
                                }
                            } else if (f4 > -1.0f) {
                                pj5Var.p0 = f4;
                                b = -1;
                                pj5Var.q0 = -1;
                                pj5Var.r0 = -1;
                            }
                        } else {
                            int i54 = qc3Var2.f0;
                            int i55 = qc3Var2.g0;
                            int i56 = qc3Var2.h0;
                            int i57 = qc3Var2.i0;
                            int i58 = qc3Var2.j0;
                            int i59 = qc3Var2.k0;
                            float f5 = qc3Var2.l0;
                            int i60 = qc3Var2.p;
                            if (i60 != -1) {
                                zc3 zc3Var10 = (zc3) sparseArray7.get(i60);
                                if (zc3Var10 != null) {
                                    float f6 = qc3Var2.r;
                                    zc3VarB3.t(7, 7, qc3Var2.q, 0, zc3Var10);
                                    zc3VarB3.D = f6;
                                }
                                zc3Var5 = zc3VarB3;
                                i21 = 4;
                                i22 = 2;
                                i16 = 5;
                                i24 = 3;
                            } else {
                                if (i54 != -1) {
                                    zc3 zc3Var11 = (zc3) sparseArray7.get(i54);
                                    if (zc3Var11 != null) {
                                        i5 = i59;
                                        f = f5;
                                        i4 = i57;
                                        i6 = 2;
                                        zc3VarB3.t(2, 2, ((ViewGroup.MarginLayoutParams) qc3Var2).leftMargin, i58, zc3Var11);
                                    } else {
                                        i4 = i57;
                                        i5 = i59;
                                        f = f5;
                                        i6 = 2;
                                    }
                                } else {
                                    i4 = i57;
                                    i5 = i59;
                                    i6 = 2;
                                    if (i55 == -1 || (zc3Var = (zc3) sparseArray7.get(i55)) == null) {
                                        f = f5;
                                    } else {
                                        f = f5;
                                        zc3VarB3.t(2, 4, ((ViewGroup.MarginLayoutParams) qc3Var2).leftMargin, i58, zc3Var);
                                        i7 = 2;
                                        i8 = 4;
                                    }
                                    if (i56 != -1) {
                                        zc3Var8 = (zc3) sparseArray7.get(i56);
                                        if (zc3Var8 != null) {
                                            zc3VarB3.t(i8, i7, ((ViewGroup.MarginLayoutParams) qc3Var2).rightMargin, i5, zc3Var8);
                                        }
                                        i9 = i7;
                                    } else {
                                        i9 = i7;
                                        i10 = i5;
                                        if (i4 != -1 && (zc3Var2 = (zc3) sparseArray7.get(i4)) != null) {
                                            zc3VarB3.t(i8, i8, ((ViewGroup.MarginLayoutParams) qc3Var2).rightMargin, i10, zc3Var2);
                                        }
                                    }
                                    i11 = i8;
                                    i12 = qc3Var2.i;
                                    if (i12 != -1) {
                                        zc3Var7 = (zc3) sparseArray7.get(i12);
                                        if (zc3Var7 != null) {
                                            i26 = 3;
                                            zc3VarB3.t(3, 3, ((ViewGroup.MarginLayoutParams) qc3Var2).topMargin, qc3Var2.x, zc3Var7);
                                        } else {
                                            i26 = 3;
                                        }
                                        i15 = i26;
                                        i16 = 5;
                                        i14 = -1;
                                    } else {
                                        i13 = qc3Var2.j;
                                        if (i13 != -1 || (zc3Var3 = (zc3) sparseArray7.get(i13)) == null) {
                                            i14 = -1;
                                            i15 = 3;
                                            i16 = 5;
                                        } else {
                                            i14 = -1;
                                            zc3VarB3.t(3, 5, ((ViewGroup.MarginLayoutParams) qc3Var2).topMargin, qc3Var2.x, zc3Var3);
                                            i15 = 3;
                                            i16 = 5;
                                        }
                                    }
                                    i17 = qc3Var2.k;
                                    if (i17 != i14) {
                                        zc3Var6 = (zc3) sparseArray7.get(i17);
                                        if (zc3Var6 != null) {
                                            zc3VarB3.t(i16, i15, ((ViewGroup.MarginLayoutParams) qc3Var2).bottomMargin, qc3Var2.z, zc3Var6);
                                        }
                                        i18 = i15;
                                    } else {
                                        i18 = i15;
                                        i19 = qc3Var2.l;
                                        if (i19 != i14 && (zc3Var4 = (zc3) sparseArray7.get(i19)) != null) {
                                            zc3VarB3.t(i16, i16, ((ViewGroup.MarginLayoutParams) qc3Var2).bottomMargin, qc3Var2.z, zc3Var4);
                                        }
                                    }
                                    f2 = f;
                                    i20 = qc3Var2.m;
                                    if (i20 != -1) {
                                        i22 = i9;
                                        i21 = i11;
                                        zc3Var5 = zc3VarB3;
                                        constraintLayout.l(zc3Var5, qc3Var2, sparseArray7, i20, 6);
                                        constraintLayout = this;
                                        i24 = i18;
                                    } else {
                                        i21 = i11;
                                        zc3Var5 = zc3VarB3;
                                        i22 = i9;
                                        i23 = qc3Var2.n;
                                        if (i23 != -1) {
                                            constraintLayout = this;
                                            int i61 = i18;
                                            constraintLayout.l(zc3Var5, qc3Var2, sparseArray7, i23, i61);
                                            i24 = i61;
                                        } else {
                                            i24 = i18;
                                            i25 = qc3Var2.o;
                                            constraintLayout = this;
                                            if (i25 != -1) {
                                                constraintLayout.l(zc3Var5, qc3Var2, sparseArray7, i25, i16);
                                            }
                                        }
                                    }
                                    if (f2 >= 0.0f) {
                                        zc3Var5.c0 = f2;
                                    }
                                    f3 = qc3Var2.F;
                                    if (f3 >= 0.0f) {
                                        zc3Var5.d0 = f3;
                                    }
                                }
                                i7 = i6;
                                i8 = 4;
                                if (i56 != -1) {
                                    zc3Var8 = (zc3) sparseArray7.get(i56);
                                    if (zc3Var8 != null) {
                                        zc3VarB3.t(i8, i7, ((ViewGroup.MarginLayoutParams) qc3Var2).rightMargin, i5, zc3Var8);
                                    }
                                    i9 = i7;
                                } else {
                                    i9 = i7;
                                    i10 = i5;
                                    if (i4 != -1) {
                                        zc3VarB3.t(i8, i8, ((ViewGroup.MarginLayoutParams) qc3Var2).rightMargin, i10, zc3Var2);
                                    }
                                }
                                i11 = i8;
                                i12 = qc3Var2.i;
                                if (i12 != -1) {
                                    zc3Var7 = (zc3) sparseArray7.get(i12);
                                    if (zc3Var7 != null) {
                                        i26 = 3;
                                        zc3VarB3.t(3, 3, ((ViewGroup.MarginLayoutParams) qc3Var2).topMargin, qc3Var2.x, zc3Var7);
                                    } else {
                                        i26 = 3;
                                    }
                                    i15 = i26;
                                    i16 = 5;
                                    i14 = -1;
                                } else {
                                    i13 = qc3Var2.j;
                                    if (i13 != -1) {
                                        i14 = -1;
                                        i15 = 3;
                                        i16 = 5;
                                    } else {
                                        i14 = -1;
                                        i15 = 3;
                                        i16 = 5;
                                    }
                                }
                                i17 = qc3Var2.k;
                                if (i17 != i14) {
                                    zc3Var6 = (zc3) sparseArray7.get(i17);
                                    if (zc3Var6 != null) {
                                        zc3VarB3.t(i16, i15, ((ViewGroup.MarginLayoutParams) qc3Var2).bottomMargin, qc3Var2.z, zc3Var6);
                                    }
                                    i18 = i15;
                                } else {
                                    i18 = i15;
                                    i19 = qc3Var2.l;
                                    if (i19 != i14) {
                                        zc3VarB3.t(i16, i16, ((ViewGroup.MarginLayoutParams) qc3Var2).bottomMargin, qc3Var2.z, zc3Var4);
                                    }
                                }
                                f2 = f;
                                i20 = qc3Var2.m;
                                if (i20 != -1) {
                                    i22 = i9;
                                    i21 = i11;
                                    zc3Var5 = zc3VarB3;
                                    constraintLayout.l(zc3Var5, qc3Var2, sparseArray7, i20, 6);
                                    constraintLayout = this;
                                    i24 = i18;
                                } else {
                                    i21 = i11;
                                    zc3Var5 = zc3VarB3;
                                    i22 = i9;
                                    i23 = qc3Var2.n;
                                    if (i23 != -1) {
                                        constraintLayout = this;
                                        int i62 = i18;
                                        constraintLayout.l(zc3Var5, qc3Var2, sparseArray7, i23, i62);
                                        i24 = i62;
                                    } else {
                                        i24 = i18;
                                        i25 = qc3Var2.o;
                                        constraintLayout = this;
                                        if (i25 != -1) {
                                            constraintLayout.l(zc3Var5, qc3Var2, sparseArray7, i25, i16);
                                        }
                                    }
                                }
                                if (f2 >= 0.0f) {
                                    zc3Var5.c0 = f2;
                                }
                                f3 = qc3Var2.F;
                                if (f3 >= 0.0f) {
                                    zc3Var5.d0 = f3;
                                }
                            }
                            if (z3 && ((i30 = qc3Var2.T) != -1 || qc3Var2.U != -1)) {
                                int i63 = qc3Var2.U;
                                zc3Var5.X = i30;
                                zc3Var5.Y = i63;
                            }
                            if (qc3Var2.a0) {
                                zc3Var5.I(1);
                                zc3Var5.K(((ViewGroup.MarginLayoutParams) qc3Var2).width);
                                if (((ViewGroup.MarginLayoutParams) qc3Var2).width == -2) {
                                    zc3Var5.I(2);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) qc3Var2).width == -1) {
                                if (qc3Var2.W) {
                                    zc3Var5.I(3);
                                } else {
                                    zc3Var5.I(4);
                                }
                                zc3Var5.g(i22).g = ((ViewGroup.MarginLayoutParams) qc3Var2).leftMargin;
                                zc3Var5.g(i21).g = ((ViewGroup.MarginLayoutParams) qc3Var2).rightMargin;
                            } else {
                                zc3Var5.I(3);
                                zc3Var5.K(0);
                            }
                            if (qc3Var2.b0) {
                                i27 = -1;
                                zc3Var5.J(1);
                                zc3Var5.H(((ViewGroup.MarginLayoutParams) qc3Var2).height);
                                if (((ViewGroup.MarginLayoutParams) qc3Var2).height == -2) {
                                    zc3Var5.J(2);
                                }
                            } else {
                                i27 = -1;
                                if (((ViewGroup.MarginLayoutParams) qc3Var2).height == -1) {
                                    if (qc3Var2.X) {
                                        zc3Var5.J(3);
                                    } else {
                                        zc3Var5.J(4);
                                    }
                                    zc3Var5.g(i24).g = ((ViewGroup.MarginLayoutParams) qc3Var2).topMargin;
                                    zc3Var5.g(i16).g = ((ViewGroup.MarginLayoutParams) qc3Var2).bottomMargin;
                                } else {
                                    zc3Var5.J(3);
                                    zc3Var5.H(0);
                                }
                            }
                            String str5 = qc3Var2.G;
                            if (str5 == null || str5.length() == 0) {
                                zc3Var5.V = 0.0f;
                            } else {
                                int length = str5.length();
                                int iIndexOf3 = str5.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i28 = i27;
                                    i29 = 0;
                                } else {
                                    String strSubstring = str5.substring(0, iIndexOf3);
                                    i28 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i27;
                                    i29 = iIndexOf3 + 1;
                                }
                                int iIndexOf4 = str5.indexOf(58);
                                if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                    String strSubstring2 = str5.substring(i29);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str5.substring(i29, iIndexOf4);
                                    String strSubstring4 = str5.substring(iIndexOf4 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f7 = Float.parseFloat(strSubstring3);
                                            float f8 = Float.parseFloat(strSubstring4);
                                            if (f7 <= 0.0f || f8 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i28 == 1 ? Math.abs(f8 / f7) : Math.abs(f7 / f8);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    zc3Var5.V = fAbs;
                                    zc3Var5.W = i28;
                                }
                            }
                            float f9 = qc3Var2.H;
                            float[] fArr = zc3Var5.j0;
                            fArr[0] = f9;
                            fArr[1] = qc3Var2.I;
                            zc3Var5.h0 = qc3Var2.J;
                            zc3Var5.i0 = qc3Var2.K;
                            int i64 = qc3Var2.Z;
                            if (i64 >= 0 && i64 <= 3) {
                                zc3Var5.q = i64;
                            }
                            int i65 = qc3Var2.L;
                            int i66 = qc3Var2.N;
                            int i67 = qc3Var2.P;
                            float f10 = qc3Var2.R;
                            zc3Var5.r = i65;
                            zc3Var5.u = i66;
                            if (i67 == Integer.MAX_VALUE) {
                                i67 = 0;
                            }
                            zc3Var5.v = i67;
                            zc3Var5.w = f10;
                            if (f10 > 0.0f && f10 < 1.0f && i65 == 0) {
                                zc3Var5.r = 2;
                            }
                            int i68 = qc3Var2.M;
                            int i69 = qc3Var2.O;
                            int i70 = qc3Var2.Q;
                            float f11 = qc3Var2.S;
                            zc3Var5.s = i68;
                            zc3Var5.x = i69;
                            if (i70 == Integer.MAX_VALUE) {
                                i70 = 0;
                            }
                            zc3Var5.y = i70;
                            zc3Var5.z = f11;
                            if (f11 <= 0.0f || f11 >= 1.0f || i68 != 0) {
                                c = 2;
                            } else {
                                c = 2;
                                zc3Var5.s = 2;
                            }
                        }
                    }
                    i50++;
                    c = c;
                }
            } else {
                ad3Var = ad3Var4;
                z2 = z;
            }
            if (z2) {
                ad3Var.q0.d0(ad3Var);
            }
        } else {
            ad3Var = ad3Var4;
        }
        constraintLayout.k(ad3Var, constraintLayout.z1, i, i2);
        int iO = ad3Var.o();
        int i71 = ad3Var.i();
        boolean z8 = ad3Var.D0;
        boolean z9 = ad3Var.E0;
        jd9 jd9Var = constraintLayout.F1;
        int i72 = jd9Var.d;
        int iResolveSizeAndState = View.resolveSizeAndState(iO + jd9Var.c, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i71 + i72, i2, 0) & 16777215;
        int iMin = Math.min(constraintLayout.f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(constraintLayout.g, iResolveSizeAndState2);
        if (z8) {
            iMin |= 16777216;
        }
        if (z9) {
            iMin2 |= 16777216;
        }
        constraintLayout.setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        zc3 zc3VarB = b(view);
        if ((view instanceof Guideline) && !(zc3VarB instanceof pj5)) {
            qc3 qc3Var = (qc3) view.getLayoutParams();
            pj5 pj5Var = new pj5();
            qc3Var.p0 = pj5Var;
            qc3Var.d0 = true;
            pj5Var.O(qc3Var.V);
        }
        if (view instanceof oc3) {
            oc3 oc3Var = (oc3) view;
            oc3Var.e();
            ((qc3) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.b;
            if (!arrayList.contains(oc3Var)) {
                arrayList.add(oc3Var);
            }
        }
        this.a.put(view.getId(), view);
        this.y1 = true;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.a.remove(view.getId());
        zc3 zc3VarB = b(view);
        this.c.p0.remove(zc3VarB);
        zc3VarB.A();
        this.b.remove(view);
        this.y1 = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.y1 = true;
        super.requestLayout();
    }

    public void setConstraintSet(yc3 yc3Var) {
        this.A1 = yc3Var;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.a;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.g) {
            return;
        }
        this.g = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f) {
            return;
        }
        this.f = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.e) {
            return;
        }
        this.e = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.d) {
            return;
        }
        this.d = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(cd3 cd3Var) {
        pz0 pz0Var = this.B1;
        if (pz0Var != null) {
            pz0Var.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.z1 = i;
        ad3 ad3Var = this.c;
        ad3Var.C0 = i;
        s47.p = ad3Var.S(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new SparseArray();
        this.b = new ArrayList(4);
        this.c = new ad3();
        this.d = 0;
        this.e = 0;
        this.f = Integer.MAX_VALUE;
        this.g = Integer.MAX_VALUE;
        this.y1 = true;
        this.z1 = 257;
        this.A1 = null;
        this.B1 = null;
        this.C1 = -1;
        this.D1 = new HashMap();
        this.E1 = new SparseArray();
        this.F1 = new jd9(this, this);
        this.G1 = 0;
        this.H1 = 0;
        i(attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        qc3 qc3Var = new qc3(layoutParams);
        qc3Var.a = -1;
        qc3Var.b = -1;
        qc3Var.c = -1.0f;
        qc3Var.d = true;
        qc3Var.e = -1;
        qc3Var.f = -1;
        qc3Var.g = -1;
        qc3Var.h = -1;
        qc3Var.i = -1;
        qc3Var.j = -1;
        qc3Var.k = -1;
        qc3Var.l = -1;
        qc3Var.m = -1;
        qc3Var.n = -1;
        qc3Var.o = -1;
        qc3Var.p = -1;
        qc3Var.q = 0;
        qc3Var.r = 0.0f;
        qc3Var.s = -1;
        qc3Var.t = -1;
        qc3Var.u = -1;
        qc3Var.v = -1;
        qc3Var.w = Integer.MIN_VALUE;
        qc3Var.x = Integer.MIN_VALUE;
        qc3Var.y = Integer.MIN_VALUE;
        qc3Var.z = Integer.MIN_VALUE;
        qc3Var.A = Integer.MIN_VALUE;
        qc3Var.B = Integer.MIN_VALUE;
        qc3Var.C = Integer.MIN_VALUE;
        qc3Var.D = 0;
        qc3Var.E = 0.5f;
        qc3Var.F = 0.5f;
        qc3Var.G = null;
        qc3Var.H = -1.0f;
        qc3Var.I = -1.0f;
        qc3Var.J = 0;
        qc3Var.K = 0;
        qc3Var.L = 0;
        qc3Var.M = 0;
        qc3Var.N = 0;
        qc3Var.O = 0;
        qc3Var.P = 0;
        qc3Var.Q = 0;
        qc3Var.R = 1.0f;
        qc3Var.S = 1.0f;
        qc3Var.T = -1;
        qc3Var.U = -1;
        qc3Var.V = -1;
        qc3Var.W = false;
        qc3Var.X = false;
        qc3Var.Y = null;
        qc3Var.Z = 0;
        qc3Var.a0 = true;
        qc3Var.b0 = true;
        qc3Var.c0 = false;
        qc3Var.d0 = false;
        qc3Var.e0 = false;
        qc3Var.f0 = -1;
        qc3Var.g0 = -1;
        qc3Var.h0 = -1;
        qc3Var.i0 = -1;
        qc3Var.j0 = Integer.MIN_VALUE;
        qc3Var.k0 = Integer.MIN_VALUE;
        qc3Var.l0 = 0.5f;
        qc3Var.p0 = new zc3();
        return qc3Var;
    }
}
