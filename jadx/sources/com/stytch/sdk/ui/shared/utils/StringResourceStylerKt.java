package com.stytch.sdk.ui.shared.utils;

import android.content.Context;
import android.text.Annotation;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.CharacterStyle;
import defpackage.qu;
import defpackage.rg6;
import defpackage.sob;
import defpackage.su;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class StringResourceStylerKt {
    private static final void applyStyle(Spannable spannable, CharacterStyle characterStyle, int i, int i2) {
        spannable.setSpan(characterStyle, i, i2, 33);
    }

    public static /* synthetic */ void applyStyle$default(Spannable spannable, CharacterStyle characterStyle, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = spannable.length();
        }
        applyStyle(spannable, characterStyle, i, i2);
    }

    public static final su getStyledText(Context context, int i, Object... objArr) {
        context.getClass();
        objArr.getClass();
        CharSequence text = context.getText(i);
        text.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder((SpannedString) text);
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Annotation.class);
        spans.getClass();
        for (Object obj : spans) {
            Annotation annotation = (Annotation) obj;
            int spanStart = spannableStringBuilder.getSpanStart(annotation);
            int spanEnd = spannableStringBuilder.getSpanEnd(annotation);
            if (rg6.d(annotation.getKey(), StringResourceStyler.KEY_ARGUMENT)) {
                String value = annotation.getValue();
                value.getClass();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) String.format(value, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)));
            } else {
                String value2 = annotation.getValue();
                value2.getClass();
                List<String> listY = sob.Y(value2, new String[]{"|"}, 6);
                ArrayList arrayList = new ArrayList();
                for (String str : listY) {
                    StringResourceStyler stringResourceStyler = StringResourceStyler.INSTANCE;
                    String key = annotation.getKey();
                    key.getClass();
                    CharacterStyle characterStyle = stringResourceStyler.getCharacterStyle(key, str);
                    if (characterStyle != null) {
                        arrayList.add(characterStyle);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    applyStyle(spannableStringBuilder, (CharacterStyle) obj2, spanStart, spanEnd);
                }
            }
        }
        return toAnnotatedString(spannableStringBuilder);
    }

    private static final su toAnnotatedString(Spannable spannable) {
        qu quVar = new qu(spannable.toString());
        for (SpanCopier spanCopier : SpanCopier.getEntries()) {
            Object[] spans = spannable.getSpans(0, spannable.length(), spanCopier.getSpanClass());
            spans.getClass();
            for (Object obj : spans) {
                CharacterStyle characterStyle = (CharacterStyle) obj;
                characterStyle.getClass();
                spanCopier.copySpan(characterStyle, spannable.getSpanStart(characterStyle), spannable.getSpanEnd(characterStyle), quVar);
            }
        }
        return quVar.l();
    }
}
