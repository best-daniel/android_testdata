package com.stytch.sdk.ui.shared.utils;

import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import defpackage.b3b;
import defpackage.g2c;
import defpackage.iqf;
import defpackage.jhb;
import defpackage.mq0;
import defpackage.pq4;
import defpackage.qg7;
import defpackage.qu;
import defpackage.s65;
import defpackage.t65;
import defpackage.w3c;
import defpackage.w55;
import defpackage.w65;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
enum SpanCopier {
    UNDERLINE { // from class: com.stytch.sdk.ui.shared.utils.SpanCopier.UNDERLINE
        private final Class<UnderlineSpan> spanClass = UnderlineSpan.class;

        @Override // com.stytch.sdk.ui.shared.utils.SpanCopier
        public void copySpan(Object obj, int i, int i2, qu quVar) {
            obj.getClass();
            quVar.getClass();
            quVar.b(new jhb(0L, 0L, (w65) null, (s65) null, (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, g2c.c, (b3b) null, 61439), i, i2);
        }

        @Override // com.stytch.sdk.ui.shared.utils.SpanCopier
        public Class<UnderlineSpan> getSpanClass() {
            return this.spanClass;
        }
    },
    STYLE { // from class: com.stytch.sdk.ui.shared.utils.SpanCopier.STYLE
        private final Class<StyleSpan> spanClass = StyleSpan.class;

        @Override // com.stytch.sdk.ui.shared.utils.SpanCopier
        public void copySpan(Object obj, int i, int i2, qu quVar) {
            jhb jhbVar;
            obj.getClass();
            quVar.getClass();
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                jhbVar = new jhb(0L, 0L, w65.X, (s65) null, (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65531);
            } else if (style != 2) {
                jhbVar = style != 3 ? new jhb(0L, 0L, (w65) null, (s65) null, (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65535) : new jhb(0L, 0L, w65.X, new s65(1), (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65523);
            } else {
                jhbVar = new jhb(0L, 0L, (w65) null, new s65(1), (t65) null, (w55) null, (String) null, 0L, (mq0) null, (w3c) null, (qg7) null, 0L, (g2c) null, (b3b) null, 65527);
            }
            quVar.b(jhbVar, i, i2);
        }

        @Override // com.stytch.sdk.ui.shared.utils.SpanCopier
        public Class<StyleSpan> getSpanClass() {
            return this.spanClass;
        }
    };

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());

    /* synthetic */ SpanCopier(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    public abstract void copySpan(Object obj, int i, int i2, qu quVar);

    public abstract Class<? extends CharacterStyle> getSpanClass();
}
