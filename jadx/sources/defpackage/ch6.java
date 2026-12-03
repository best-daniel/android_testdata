package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ch6 {
    public static final int a = Color.rgb(247, 247, 247);
    public static final int b = Color.rgb(138, 142, 149);

    public static void a(Canvas canvas, String str, TextPaint textPaint, float f, float f2, float f3, int i, sk skVar) {
        float textSize = textPaint.getTextSize() * 1.2f;
        float fFloatValue = ((Number) skVar.invoke(Float.valueOf(textPaint.ascent()), Float.valueOf(textPaint.descent()), Float.valueOf(textSize))).floatValue();
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length() && i3 < i) {
            boolean z = i3 == i + (-1);
            int iBreakText = textPaint.breakText(str, i2, str.length(), true, f, null);
            int i4 = i2 + iBreakText;
            String strSubstring = str.substring(i2, i4);
            if (z && i4 < str.length()) {
                strSubstring = TextUtils.ellipsize(str.substring(i2), textPaint, f, TextUtils.TruncateAt.END).toString();
                iBreakText = str.length() - i2;
            }
            canvas.drawText(strSubstring, f2, (i3 * textSize) + f3 + fFloatValue, textPaint);
            i2 += iBreakText;
            i3++;
        }
    }

    public static TextPaint b(float f, Typeface typeface, int i, int i2) {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(f);
        textPaint.setTypeface(typeface);
        textPaint.setFontVariationSettings("'wght' " + i);
        textPaint.setColor(i2);
        textPaint.setTextAlign(Paint.Align.CENTER);
        return textPaint;
    }
}
