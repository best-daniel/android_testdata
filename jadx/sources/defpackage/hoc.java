package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hoc extends ync {
    public static final PorterDuff.Mode Z = PorterDuff.Mode.SRC_IN;
    public final Matrix X;
    public final Rect Y;
    public foc b;
    public PorterDuffColorFilter c;
    public ColorFilter d;
    public boolean e;
    public boolean f;
    public final float[] g;

    public hoc() {
        this.f = true;
        this.g = new float[9];
        this.X = new Matrix();
        this.Y = new Rect();
        foc focVar = new foc();
        focVar.c = null;
        focVar.d = Z;
        focVar.b = new eoc();
        this.b = focVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.Y;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.c;
        }
        Matrix matrix = this.X;
        canvas.getMatrix(matrix);
        float[] fArr = this.g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        foc focVar = this.b;
        Bitmap bitmap = focVar.f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != focVar.f.getHeight()) {
            focVar.f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            focVar.k = true;
        }
        boolean z = this.f;
        foc focVar2 = this.b;
        if (!z) {
            focVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(focVar2.f);
            eoc eocVar = focVar2.b;
            eocVar.a(eocVar.g, eoc.p, canvas2, iMin, iMin2);
        } else if (focVar2.k || focVar2.g != focVar2.c || focVar2.h != focVar2.d || focVar2.j != focVar2.e || focVar2.i != focVar2.b.getRootAlpha()) {
            foc focVar3 = this.b;
            focVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(focVar3.f);
            eoc eocVar2 = focVar3.b;
            eocVar2.a(eocVar2.g, eoc.p, canvas3, iMin, iMin2);
            foc focVar4 = this.b;
            focVar4.g = focVar4.c;
            focVar4.h = focVar4.d;
            focVar4.i = focVar4.b.getRootAlpha();
            focVar4.j = focVar4.e;
            focVar4.k = false;
        }
        foc focVar5 = this.b;
        if (focVar5.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (focVar5.l == null) {
                Paint paint2 = new Paint();
                focVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            focVar5.l.setAlpha(focVar5.b.getRootAlpha());
            focVar5.l.setColorFilter(colorFilter);
            paint = focVar5.l;
        }
        canvas.drawBitmap(focVar5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getAlpha() : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getColorFilter() : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.a != null) {
            return new goc(this.a.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        foc focVar = this.b;
        focVar.b = new eoc();
        TypedArray typedArrayG = edf.g(resources, theme, attributeSet, gd1.a);
        foc focVar2 = this.b;
        eoc eocVar = focVar2.b;
        int i5 = !edf.e(xmlPullParser, "tintMode") ? -1 : typedArrayG.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        focVar2.d = mode;
        ColorStateList colorStateListC = edf.c(typedArrayG, xmlPullParser, theme);
        if (colorStateListC != null) {
            focVar2.c = colorStateListC;
        }
        boolean z = focVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayG.getBoolean(5, z);
        }
        focVar2.e = z;
        float f = eocVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayG.getFloat(7, f);
        }
        eocVar.j = f;
        float f2 = eocVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayG.getFloat(8, f2);
        }
        eocVar.k = f2;
        if (eocVar.j <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        eocVar.h = typedArrayG.getDimension(3, eocVar.h);
        int i7 = 2;
        float dimension = typedArrayG.getDimension(2, eocVar.i);
        eocVar.i = dimension;
        if (eocVar.h <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayG.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = eocVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayG.getFloat(4, alpha);
        }
        eocVar.setAlpha(alpha);
        String string = typedArrayG.getString(0);
        if (string != null) {
            eocVar.m = string;
            eocVar.o.put(string, eocVar);
        }
        typedArrayG.recycle();
        focVar.a = getChangingConfigurations();
        int i8 = 1;
        focVar.k = true;
        foc focVar3 = this.b;
        eoc eocVar2 = focVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        boc bocVar = eocVar2.g;
        q40 q40Var = eocVar2.o;
        arrayDeque.push(bocVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
            if (eventType == i7) {
                String name = xmlPullParser.getName();
                boc bocVar2 = (boc) arrayDeque.peek();
                if (bocVar2 != null) {
                    ArrayList arrayList = bocVar2.b;
                    i = depth;
                    if ("path".equals(name)) {
                        aoc aocVar = new aoc();
                        aocVar.e = 0.0f;
                        aocVar.g = 1.0f;
                        aocVar.h = 1.0f;
                        aocVar.i = 0.0f;
                        aocVar.j = 1.0f;
                        aocVar.k = 0.0f;
                        Paint.Cap cap2 = Paint.Cap.BUTT;
                        aocVar.l = cap2;
                        Paint.Join join2 = Paint.Join.MITER;
                        aocVar.m = join2;
                        aocVar.n = 4.0f;
                        TypedArray typedArrayG2 = edf.g(resources, theme, attributeSet, gd1.c);
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            String string2 = typedArrayG2.getString(0);
                            if (string2 != null) {
                                aocVar.b = string2;
                            }
                            String string3 = typedArrayG2.getString(2);
                            if (string3 != null) {
                                aocVar.a = wof.b(string3);
                            }
                            aocVar.f = edf.d(typedArrayG2, xmlPullParser, theme, "fillColor", 1);
                            float f3 = aocVar.h;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                f3 = typedArrayG2.getFloat(12, f3);
                            }
                            aocVar.h = f3;
                            int i9 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayG2.getInt(8, -1) : -1;
                            Paint.Cap cap3 = aocVar.l;
                            if (i9 == 0) {
                                cap = cap2;
                            } else if (i9 != 1) {
                                cap = i9 != 2 ? cap3 : Paint.Cap.SQUARE;
                            } else {
                                cap = Paint.Cap.ROUND;
                            }
                            aocVar.l = cap;
                            int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayG2.getInt(9, -1) : -1;
                            Paint.Join join3 = aocVar.m;
                            if (i10 == 0) {
                                join = join2;
                            } else if (i10 != 1) {
                                join = i10 != 2 ? join3 : Paint.Join.BEVEL;
                            } else {
                                join = Paint.Join.ROUND;
                            }
                            aocVar.m = join;
                            float f4 = aocVar.n;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                f4 = typedArrayG2.getFloat(10, f4);
                            }
                            aocVar.n = f4;
                            aocVar.d = edf.d(typedArrayG2, xmlPullParser, theme, "strokeColor", 3);
                            float f5 = aocVar.g;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                f5 = typedArrayG2.getFloat(11, f5);
                            }
                            aocVar.g = f5;
                            float f6 = aocVar.e;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                f6 = typedArrayG2.getFloat(4, f6);
                            }
                            aocVar.e = f6;
                            float f7 = aocVar.j;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                f7 = typedArrayG2.getFloat(6, f7);
                            }
                            aocVar.j = f7;
                            float f8 = aocVar.k;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                f8 = typedArrayG2.getFloat(7, f8);
                            }
                            aocVar.k = f8;
                            float f9 = aocVar.i;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                f9 = typedArrayG2.getFloat(5, f9);
                            }
                            aocVar.i = f9;
                            int i11 = aocVar.c;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                i11 = typedArrayG2.getInt(13, i11);
                            }
                            aocVar.c = i11;
                        }
                        typedArrayG2.recycle();
                        arrayList.add(aocVar);
                        if (aocVar.getPathName() != null) {
                            q40Var.put(aocVar.getPathName(), aocVar);
                        }
                        focVar3.a = focVar3.a;
                        i4 = 1;
                        z2 = false;
                    } else {
                        if ("clip-path".equals(name)) {
                            znc zncVar = new znc();
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                TypedArray typedArrayG3 = edf.g(resources, theme, attributeSet, gd1.d);
                                String string4 = typedArrayG3.getString(0);
                                if (string4 != null) {
                                    zncVar.b = string4;
                                }
                                String string5 = typedArrayG3.getString(1);
                                if (string5 != null) {
                                    zncVar.a = wof.b(string5);
                                }
                                zncVar.c = !edf.e(xmlPullParser, "fillType") ? 0 : typedArrayG3.getInt(2, 0);
                                typedArrayG3.recycle();
                            }
                            arrayList.add(zncVar);
                            if (zncVar.getPathName() != null) {
                                q40Var.put(zncVar.getPathName(), zncVar);
                            }
                            focVar3.a = focVar3.a;
                        } else if ("group".equals(name)) {
                            boc bocVar3 = new boc();
                            TypedArray typedArrayG4 = edf.g(resources, theme, attributeSet, gd1.b);
                            float f10 = bocVar3.c;
                            if (edf.e(xmlPullParser, "rotation")) {
                                f10 = typedArrayG4.getFloat(5, f10);
                            }
                            bocVar3.c = f10;
                            i4 = 1;
                            bocVar3.d = typedArrayG4.getFloat(1, bocVar3.d);
                            bocVar3.e = typedArrayG4.getFloat(2, bocVar3.e);
                            float f11 = bocVar3.f;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                f11 = typedArrayG4.getFloat(3, f11);
                            }
                            bocVar3.f = f11;
                            float f12 = bocVar3.g;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                f12 = typedArrayG4.getFloat(4, f12);
                            }
                            bocVar3.g = f12;
                            float f13 = bocVar3.h;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                f13 = typedArrayG4.getFloat(6, f13);
                            }
                            bocVar3.h = f13;
                            float f14 = bocVar3.i;
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                f14 = typedArrayG4.getFloat(7, f14);
                            }
                            bocVar3.i = f14;
                            String string6 = typedArrayG4.getString(0);
                            if (string6 != null) {
                                bocVar3.k = string6;
                            }
                            bocVar3.c();
                            typedArrayG4.recycle();
                            arrayList.add(bocVar3);
                            arrayDeque.push(bocVar3);
                            if (bocVar3.getGroupName() != null) {
                                q40Var.put(bocVar3.getGroupName(), bocVar3);
                            }
                            focVar3.a = focVar3.a;
                        }
                        i4 = 1;
                    }
                } else {
                    i = depth;
                    i4 = 1;
                }
                i3 = i4;
                i2 = 3;
            } else {
                i = depth;
                i2 = i6;
                i3 = 1;
                if (eventType == i2 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i6 = i2;
            i8 = i3;
            depth = i;
            i7 = 2;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.c = a(focVar.c, focVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.isAutoMirrored() : this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        foc focVar = this.b;
        if (focVar == null) {
            return false;
        }
        eoc eocVar = focVar.b;
        Boolean boolValueOf = eocVar.n;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(eocVar.g.a());
            eocVar.n = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.b.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.e && super.mutate() == this) {
            foc focVar = this.b;
            foc focVar2 = new foc();
            focVar2.c = null;
            focVar2.d = Z;
            if (focVar != null) {
                focVar2.a = focVar.a;
                eoc eocVar = new eoc(focVar.b);
                focVar2.b = eocVar;
                if (focVar.b.e != null) {
                    eocVar.e = new Paint(focVar.b.e);
                }
                if (focVar.b.d != null) {
                    focVar2.b.d = new Paint(focVar.b.d);
                }
                focVar2.c = focVar.c;
                focVar2.d = focVar.d;
                focVar2.e = focVar.e;
            }
            this.b = focVar2;
            this.e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        foc focVar = this.b;
        ColorStateList colorStateList = focVar.c;
        if (colorStateList == null || (mode = focVar.d) == null) {
            z = false;
        } else {
            this.c = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        eoc eocVar = focVar.b;
        Boolean boolValueOf = eocVar.n;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(eocVar.g.a());
            eocVar.n = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            boolean zB = focVar.b.g.b(iArr);
            focVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.b.getRootAlpha() != i) {
            this.b.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        foc focVar = this.b;
        if (focVar.c != colorStateList) {
            focVar.c = colorStateList;
            this.c = a(colorStateList, focVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        foc focVar = this.b;
        if (focVar.d != mode) {
            focVar.d = mode;
            this.c = a(focVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public hoc(foc focVar) {
        this.f = true;
        this.g = new float[9];
        this.X = new Matrix();
        this.Y = new Rect();
        this.b = focVar;
        this.c = a(focVar.c, focVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
