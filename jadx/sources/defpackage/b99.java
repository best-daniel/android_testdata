package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b99 extends FrameLayout {
    public final s84 A1;
    public final um1 B1;
    public final z86 C1;
    public y89 a;
    public c99 b;
    public final lca c;
    public final x89 d;
    public boolean e;
    public final t58 f;
    public final AtomicReference g;
    public final d99 y1;
    public ye1 z1;

    public b99(Context context) {
        super(context, null, 0, 0);
        this.a = y89.PERFORMANCE;
        x89 x89Var = new x89();
        x89Var.h = z89.FILL_CENTER;
        this.d = x89Var;
        this.e = true;
        this.f = new t58(a99.a);
        this.g = new AtomicReference();
        this.y1 = new d99(x89Var);
        this.A1 = new s84(this, 1);
        this.B1 = new um1(this, 5);
        this.C1 = new z86((Object) this);
        abf.b();
        Resources.Theme theme = context.getTheme();
        int[] iArr = yi9.a;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        WeakHashMap weakHashMap = rsc.a;
        osc.b(this, context, iArr, null, typedArrayObtainStyledAttributes, 0, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(1, x89Var.h.a);
            for (z89 z89Var : z89.values()) {
                if (z89Var.a == integer) {
                    setScaleType(z89Var);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(0, 0);
                    for (y89 y89Var : y89.values()) {
                        if (y89Var.a == integer2) {
                            setImplementationMode(y89Var);
                            typedArrayObtainStyledAttributes.recycle();
                            new vm6(context, new lb8(11));
                            if (getBackground() == null) {
                                setBackgroundColor(getContext().getColor(R.color.black));
                            }
                            lca lcaVar = new lca(context, null, 0, 0);
                            lcaVar.setBackgroundColor(-1);
                            lcaVar.setAlpha(0.0f);
                            lcaVar.setElevation(Float.MAX_VALUE);
                            this.c = lcaVar;
                            lcaVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(ktb ktbVar, y89 y89Var) {
        boolean zEquals = ktbVar.d.q().q().equals("androidx.camera.camera2.legacy");
        boolean z = (u34.a.b(SurfaceViewStretchedQuirk.class) == null && u34.a.b(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (!zEquals && !z) {
            int iOrdinal = y89Var.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                ms4.m(y89Var, "Invalid implementation mode: ");
                return false;
            }
        }
        return true;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private l36 getScreenFlashInternal() {
        return this.c.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    lb8.v(getScaleType(), "Unexpected scale type: ");
                    return 0;
                }
            }
        }
        return i;
    }

    private void setScreenFlashUiInfo(l36 l36Var) {
        s9f.g("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public final void a() {
        Rect rect;
        Display defaultDisplay;
        ye1 ye1Var;
        abf.b();
        if (this.b != null) {
            if (this.e && (defaultDisplay = getDefaultDisplay()) != null && (ye1Var = this.z1) != null) {
                x89 x89Var = this.d;
                int iV = ye1Var.v(defaultDisplay.getRotation());
                int rotation = defaultDisplay.getRotation();
                if (x89Var.g) {
                    x89Var.c = iV;
                    x89Var.e = rotation;
                }
            }
            this.b.f();
        }
        d99 d99Var = this.y1;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        d99Var.getClass();
        abf.b();
        synchronized (d99Var) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = d99Var.c) != null) {
                    d99Var.d = d99Var.b.a(size, layoutDirection, rect);
                    return;
                }
                d99Var.d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap getBitmap() {
        abf.b();
        c99 c99Var = this.b;
        if (c99Var == null) {
            return null;
        }
        FrameLayout frameLayout = c99Var.b;
        Bitmap bitmapB = c99Var.b();
        if (bitmapB == null) {
            return null;
        }
        x89 x89Var = c99Var.c;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        if (!x89Var.f()) {
            return bitmapB;
        }
        Matrix matrixD = x89Var.d();
        RectF rectFE = x89Var.e(layoutDirection, size);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapB.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixD);
        matrix.postScale(rectFE.width() / x89Var.a.getWidth(), rectFE.height() / x89Var.a.getHeight());
        matrix.postTranslate(rectFE.left, rectFE.top);
        canvas.drawBitmap(bitmapB, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public nd1 getController() {
        abf.b();
        return null;
    }

    public Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        return display != null ? display : getDisplay();
    }

    public y89 getImplementationMode() {
        abf.b();
        return this.a;
    }

    public qy7 getMeteringPointFactory() {
        abf.b();
        return this.y1;
    }

    public to8 getOutputTransform() {
        Matrix matrixC;
        x89 x89Var = this.d;
        abf.b();
        try {
            matrixC = x89Var.c(getLayoutDirection(), new Size(getWidth(), getHeight()));
        } catch (IllegalStateException unused) {
            matrixC = null;
        }
        Rect rect = x89Var.b;
        if (matrixC == null || rect == null) {
            s9f.g("PreviewView", "Transform info is not ready");
            return null;
        }
        RectF rectF = kcc.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(kcc.a, rectF2, Matrix.ScaleToFit.FILL);
        matrixC.preConcat(matrix);
        if (this.b instanceof r6c) {
            matrixC.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            s9f.r("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        new Size(rect.width(), rect.height());
        return new to8();
    }

    public e77 getPreviewStreamState() {
        return this.f;
    }

    public z89 getScaleType() {
        abf.b();
        return this.d.h;
    }

    public l36 getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        abf.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        x89 x89Var = this.d;
        if (!x89Var.f()) {
            return null;
        }
        Matrix matrix = new Matrix(x89Var.d);
        matrix.postConcat(x89Var.c(layoutDirection, size));
        return matrix;
    }

    public q89 getSurfaceProvider() {
        abf.b();
        return this.C1;
    }

    public auc getViewPort() {
        abf.b();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        defaultDisplay.getRotation();
        abf.b();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        new Rational(getWidth(), getHeight());
        getViewPortScaleType();
        getLayoutDirection();
        return new auc();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        DisplayManager displayManager;
        super.onAttachedToWindow();
        if (!isInEditMode() && (displayManager = getDisplayManager()) != null) {
            displayManager.registerDisplayListener(this.A1, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.B1);
        c99 c99Var = this.b;
        if (c99Var != null) {
            c99Var.c();
        }
        abf.b();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        DisplayManager displayManager;
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.B1);
        c99 c99Var = this.b;
        if (c99Var != null) {
            c99Var.d();
        }
        if (isInEditMode() || (displayManager = getDisplayManager()) == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.A1);
    }

    public void setController(nd1 nd1Var) {
        abf.b();
        abf.b();
        getViewPort();
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(y89 y89Var) {
        abf.b();
        this.a = y89Var;
    }

    public void setScaleType(z89 z89Var) {
        abf.b();
        this.d.h = z89Var;
        a();
        abf.b();
        getViewPort();
    }

    public void setScreenFlashOverlayColor(int i) {
        this.c.setBackgroundColor(i);
    }

    public void setScreenFlashWindow(Window window) {
        abf.b();
        this.c.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }
}
