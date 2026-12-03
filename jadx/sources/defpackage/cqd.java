package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.SizeF;
import android.widget.RemoteViews;
import com.pickle.client.R;
import com.pickle.client.platform.widget.HomeScreenWidgetProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.b;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cqd {
    public static final l3b a = l3b.d;

    public static final int a(int i, int i2) {
        return pj1.d((int) ((0.19999999f * (((-1) >> i2) & 255)) + (((i >> i2) & 255) * 0.8f)), 0, 255);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:63:0x016e  */
    public static xx1 b(Context context) {
        Object ev9Var;
        wo5 wo5Var;
        Bitmap bitmapDecodeFile;
        String strB;
        Integer numValueOf;
        Bitmap bitmap;
        Long lX;
        File file;
        File file2 = new File(new File(context.getFilesDir(), "home-screen-widget"), "snapshot.json");
        Bitmap bitmap2 = null;
        if (file2.isFile()) {
            try {
                JSONObject jSONObject = new JSONObject(sz4.l(file2, zq1.a));
                String strOptString = jSONObject.optString("name");
                strOptString.getClass();
                String strOptString2 = jSONObject.optString("bodyKind");
                strOptString2.getClass();
                String strOptString3 = jSONObject.optString("bodyHex");
                strOptString3.getClass();
                String strOptString4 = jSONObject.optString("portraitFile");
                strOptString4.getClass();
                ev9Var = new wo5(strOptString, strOptString2, strOptString3, strOptString4);
            } catch (Throwable th) {
                ev9Var = new ev9(th);
            }
            if (ev9Var instanceof ev9) {
                ev9Var = null;
            }
            wo5Var = (wo5) ev9Var;
        } else {
            wo5Var = null;
        }
        if (wo5Var != null) {
            String str = wo5Var.d;
            if (str.length() == 0) {
                file = null;
            } else {
                file = new File(new File(context.getFilesDir(), "home-screen-widget"), str);
                if (!file.isFile()) {
                    file = null;
                }
            }
            if (file != null) {
                bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath());
            } else {
                bitmapDecodeFile = null;
            }
        } else {
            bitmapDecodeFile = null;
        }
        boolean zD = rg6.d(wo5Var != null ? wo5Var.b : null, "critter");
        String languageTags = context.getResources().getConfiguration().getLocales().toLanguageTags();
        languageTags.getClass();
        List listX = sob.X(languageTags, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        h20.b.getClass();
        h20 h20VarC = g20.c(null, arrayList);
        if (wo5Var != null) {
            strB = wo5Var.a;
            if (strB.length() == 0) {
                strB = null;
            }
            if (strB == null) {
                strB = x09.c.b(h20VarC);
            }
        } else {
            strB = x09.c.b(h20VarC);
        }
        String strB2 = x09.b.b(h20VarC);
        String strB3 = x09.a.b(h20VarC);
        boolean zD2 = rg6.d(wo5Var != null ? wo5Var.b : null, "solid");
        if (wo5Var != null) {
            String str2 = wo5Var.c;
            wi2 wi2Var = HomeScreenWidgetProvider.a;
            if (str2.length() == 6 && (lX = zob.x(16, str2)) != null) {
                numValueOf = Integer.valueOf((int) (lX.longValue() | 4278190080L));
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (bitmapDecodeFile == null) {
            bitmap = null;
        } else {
            bitmap = !zD ? bitmapDecodeFile : null;
            if (bitmap != null) {
                wi2 wi2Var2 = HomeScreenWidgetProvider.a;
                if (bitmap.getWidth() != 447 || bitmap.getHeight() != 447) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(447, 447, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    new Canvas(bitmapCreateBitmap).drawBitmap(bitmap, (447 - bitmap.getWidth()) / 2.0f, (447 - bitmap.getHeight()) / 2.0f, (Paint) null);
                    bitmap = bitmapCreateBitmap;
                }
            } else {
                bitmap = null;
            }
        }
        if (bitmapDecodeFile != null) {
            if (!zD) {
                bitmapDecodeFile = null;
            }
            if (bitmapDecodeFile != null) {
                wi2 wi2Var3 = HomeScreenWidgetProvider.a;
                int iMin = Math.min(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight());
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap2.getClass();
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmapDecodeFile, tileMode, tileMode);
                Matrix matrix = new Matrix();
                matrix.setTranslate((-(bitmapDecodeFile.getWidth() - iMin)) / 2.0f, (-(bitmapDecodeFile.getHeight() - iMin)) / 2.0f);
                bitmapShader.setLocalMatrix(matrix);
                Paint paint = new Paint(1);
                paint.setShader(bitmapShader);
                float f = iMin / 2.0f;
                new Canvas(bitmapCreateBitmap2).drawCircle(f, f, f, paint);
                bitmap2 = bitmapCreateBitmap2;
            }
        }
        ih1.x(strB, strB2, strB3);
        xx1 xx1Var = new xx1();
        xx1Var.b = strB;
        xx1Var.c = strB2;
        xx1Var.d = strB3;
        xx1Var.a = zD2;
        xx1Var.e = numValueOf;
        xx1Var.f = bitmap;
        xx1Var.g = bitmap2;
        return xx1Var;
    }

    public static final int c(t40 t40Var, Object obj, int i) {
        int i2 = t40Var.c;
        if (i2 == 0) {
            return -1;
        }
        try {
            int iA = jwe.a(i2, i, t40Var.a);
            if (iA < 0 || rg6.d(obj, t40Var.b[iA])) {
                return iA;
            }
            int i3 = iA + 1;
            while (i3 < i2 && t40Var.a[i3] == i) {
                if (rg6.d(obj, t40Var.b[i3])) {
                    return i3;
                }
                i3++;
            }
            for (int i4 = iA - 1; i4 >= 0 && t40Var.a[i4] == i; i4--) {
                if (rg6.d(obj, t40Var.b[i4])) {
                    return i4;
                }
            }
            return ~i3;
        } catch (IndexOutOfBoundsException unused) {
            oq3.e();
            return 0;
        }
    }

    public static String d(String str, Map map) {
        map.getClass();
        if (map.isEmpty()) {
            return str;
        }
        List<Map.Entry> listM0 = jv2.m0(map.entrySet(), new qx7(9));
        ArrayList arrayList = new ArrayList(kv2.d(listM0, 10));
        for (Map.Entry entry : listM0) {
            arrayList.add(((String) entry.getKey()) + "=" + bv4.d((b) entry.getValue()));
        }
        return jv2.V(jv2.e0(kv2.m(str), arrayList), "|", null, null, null, 62);
    }

    public static PendingIntent e(Context context, Uri uri, int i) {
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).setPackage(context.getPackageName()).addFlags(268435456);
        intentAddFlags.getClass();
        PendingIntent activity = PendingIntent.getActivity(context, i, intentAddFlags, 201326592);
        activity.getClass();
        return activity;
    }

    public static RemoteViews f(Context context, vo5 vo5Var, xx1 xx1Var, Bundle bundle) {
        b85 b85Var = vo5Var.d;
        int i = vo5Var.c;
        int i2 = vo5Var.b;
        if (b85Var == null) {
            return g(context, vo5Var, xx1Var, i2, i);
        }
        SizeF sizeF = (SizeF) b85Var.b;
        if (Build.VERSION.SDK_INT >= 31) {
            return ke3.m(jq7.g(new lr8(sizeF, g(context, vo5Var, xx1Var, i2, i)), new lr8((SizeF) b85Var.c, g(context, vo5Var, xx1Var, R.layout.home_screen_widget_2x1_compact, R.layout.home_screen_widget_2x1_compact_solid))));
        }
        return (((float) bundle.getInt("appWidgetMinWidth")) < sizeF.getWidth() || ((float) bundle.getInt("appWidgetMaxHeight")) < sizeF.getHeight()) ? g(context, vo5Var, xx1Var, R.layout.home_screen_widget_2x1_compact, R.layout.home_screen_widget_2x1_compact_solid) : g(context, vo5Var, xx1Var, i2, i);
    }

    public static RemoteViews g(Context context, vo5 vo5Var, xx1 xx1Var, int i, int i2) {
        int iRgb;
        String packageName = context.getPackageName();
        boolean z = xx1Var.a;
        if (z) {
            i = i2;
        }
        RemoteViews remoteViews = new RemoteViews(packageName, i);
        int i3 = R.drawable.home_screen_widget_circle_neutral;
        if (z) {
            Integer num = (Integer) xx1Var.e;
            if (num != null) {
                int iIntValue = num.intValue();
                wi2 wi2Var = HomeScreenWidgetProvider.a;
                iRgb = Color.rgb(a(iIntValue, 16), a(iIntValue, 8), a(iIntValue, 0));
            } else {
                iRgb = -1;
            }
            remoteViews.setInt(R.id.home_screen_widget_backdrop, "setColorFilter", iRgb);
            if (num != null) {
                i3 = R.drawable.home_screen_widget_circle;
            }
            remoteViews.setImageViewResource(R.id.home_screen_widget_circle, i3);
            remoteViews.setInt(R.id.home_screen_widget_circle, "setColorFilter", num != null ? num.intValue() : 0);
        } else {
            Bitmap bitmap = (Bitmap) xx1Var.f;
            Bitmap bitmap2 = (Bitmap) xx1Var.g;
            remoteViews.setViewVisibility(R.id.home_screen_widget_portrait, bitmap != null ? 0 : 8);
            remoteViews.setViewVisibility(R.id.home_screen_widget_circle, bitmap == null ? 0 : 8);
            if (bitmap != null) {
                remoteViews.setImageViewBitmap(R.id.home_screen_widget_portrait, bitmap);
            }
            if (bitmap2 != null) {
                remoteViews.setImageViewBitmap(R.id.home_screen_widget_circle, bitmap2);
            } else {
                remoteViews.setImageViewResource(R.id.home_screen_widget_circle, R.drawable.home_screen_widget_circle_neutral);
            }
            if (vo5Var == vo5.CELLS_2X2) {
                remoteViews.setViewPadding(R.id.home_screen_widget_name, 0, context.getResources().getDimensionPixelSize(bitmap != null ? R.dimen.home_screen_widget_portrait_name_top : R.dimen.home_screen_widget_circle_name_top), 0, 0);
            }
        }
        remoteViews.setTextViewText(R.id.home_screen_widget_name, (String) xx1Var.b);
        remoteViews.setContentDescription(R.id.home_screen_widget_chat, (String) xx1Var.c);
        remoteViews.setContentDescription(R.id.home_screen_widget_call, (String) xx1Var.d);
        wi2 wi2Var2 = HomeScreenWidgetProvider.a;
        w20 w20Var = w20.b;
        remoteViews.setOnClickPendingIntent(R.id.home_screen_widget_root, e(context, w20Var.a, 1));
        remoteViews.setOnClickPendingIntent(R.id.home_screen_widget_chat, e(context, w20Var.a, 1));
        remoteViews.setOnClickPendingIntent(R.id.home_screen_widget_call, e(context, w20.c.a, 2));
        return remoteViews;
    }
}
