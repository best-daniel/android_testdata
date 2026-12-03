package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fl4 {
    public static final Object i = new Object();
    public static volatile fl4 j;
    public final ReentrantReadWriteLock a;
    public final t40 b;
    public volatile int c;
    public final al4 d;
    public final el4 e;
    public final tsf f;
    public final int g;
    public final jt3 h;

    public fl4(h65 h65Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        el4 el4Var = (el4) h65Var.b;
        this.e = el4Var;
        int i2 = h65Var.a;
        this.g = i2;
        this.h = (jt3) h65Var.c;
        this.b = new t40(0);
        this.f = new tsf(23);
        al4 al4Var = new al4(this);
        this.d = al4Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                el4Var.b(new zk4(al4Var));
            } catch (Throwable th2) {
                g(th2);
            }
        }
    }

    public static fl4 a() {
        fl4 fl4Var;
        synchronized (i) {
            fl4Var = j;
            frf.e("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", fl4Var != null);
        }
        return fl4Var;
    }

    public static boolean d() {
        return j != null;
    }

    public final int b(int i2, CharSequence charSequence) {
        frf.e("Not initialized yet", e());
        frf.d(charSequence, "charSequence cannot be null");
        zr2 zr2Var = this.d.a;
        zr2Var.getClass();
        if (i2 < 0 || i2 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            pfc[] pfcVarArr = (pfc[]) spanned.getSpans(i2, i2 + 1, pfc.class);
            if (pfcVarArr.length > 0) {
                return spanned.getSpanStart(pfcVarArr[0]);
            }
        }
        return ((im4) zr2Var.J(charSequence, Math.max(0, i2 - 16), Math.min(charSequence.length(), i2 + 16), Integer.MAX_VALUE, true, new im4(i2))).b;
    }

    public final int c() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final boolean e() {
        return c() == 1;
    }

    public final void f() {
        frf.e("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.g == 1);
        if (e()) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            al4 al4Var = this.d;
            fl4 fl4Var = al4Var.c;
            try {
                fl4Var.e.b(new zk4(al4Var));
            } catch (Throwable th) {
                fl4Var.g(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void g(Throwable th) {
        t40 t40Var = this.b;
        ArrayList arrayList = new ArrayList(t40Var.c);
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(t40Var);
            t40Var.clear();
            this.a.writeLock().unlock();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                dl4 dl4Var = (dl4) arrayList.get(i2);
                dl4Var.b.execute(new cl4(dl4Var, th));
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a3 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:32:0x005e, B:35:0x0063, B:37:0x0067, B:39:0x0074, B:46:0x0093, B:48:0x009d, B:50:0x00a0, B:52:0x00a3, B:54:0x00b3, B:55:0x00b6), top: B:87:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b3 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:32:0x005e, B:35:0x0063, B:37:0x0067, B:39:0x0074, B:46:0x0093, B:48:0x009d, B:50:0x00a0, B:52:0x00a3, B:54:0x00b3, B:55:0x00b6), top: B:87:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final CharSequence h(int i2, int i3, int i4, CharSequence charSequence) throws Throwable {
        Throwable th;
        CharSequence charSequence2;
        int i5;
        int i6;
        pfc[] pfcVarArr;
        int spanStart;
        frf.e("Not initialized yet", e());
        tic ticVar = null;
        if (i2 < 0) {
            oq3.n("start cannot be negative");
            return null;
        }
        if (i3 < 0) {
            oq3.n("end cannot be negative");
            return null;
        }
        frf.a("start should be <= than end", i2 <= i3);
        if (charSequence == null) {
            return null;
        }
        frf.a("start should be < than charSequence length", i2 <= charSequence.length());
        frf.a("end should be < than charSequence length", i3 <= charSequence.length());
        if (charSequence.length() == 0 || i2 == i3) {
            return charSequence;
        }
        boolean z = i4 == 1;
        zr2 zr2Var = this.d.a;
        zr2Var.getClass();
        boolean z2 = charSequence instanceof mhb;
        if (z2) {
            ((mhb) charSequence).a();
        }
        if (z2) {
            ticVar = new tic((Spannable) charSequence);
            if (ticVar != null) {
                for (pfc pfcVar : pfcVarArr) {
                    spanStart = ticVar.b.getSpanStart(pfcVar);
                    int spanEnd = ticVar.b.getSpanEnd(pfcVar);
                    if (spanStart != i3) {
                        ticVar.removeSpan(pfcVar);
                    }
                    i2 = Math.min(spanStart, i2);
                    i3 = Math.max(spanEnd, i3);
                }
            }
            i5 = i2;
            i6 = i3;
            if (i5 != i6) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((mhb) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    ticVar = new tic((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((mhb) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i2 - 1, i3 + 1, pfc.class) <= i3) {
                ticVar = new tic();
                ticVar.a = false;
                ticVar.b = new SpannableString(charSequence);
            }
            if (ticVar != null && (pfcVarArr = (pfc[]) ticVar.b.getSpans(i2, i3, pfc.class)) != null && pfcVarArr.length > 0) {
                while (i < r2) {
                    spanStart = ticVar.b.getSpanStart(pfcVar);
                    int spanEnd2 = ticVar.b.getSpanEnd(pfcVar);
                    if (spanStart != i3) {
                        ticVar.removeSpan(pfcVar);
                    }
                    i2 = Math.min(spanStart, i2);
                    i3 = Math.max(spanEnd2, i3);
                }
            }
            i5 = i2;
            i6 = i3;
            if (i5 != i6 || i5 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    tic ticVar2 = (tic) zr2Var.J(charSequence2, i5, i6, Integer.MAX_VALUE, z, new hs3(22, ticVar, (tsf) zr2Var.b));
                    if (ticVar2 != null) {
                        Spannable spannable = ticVar2.b;
                        if (z2) {
                            ((mhb) charSequence2).b();
                        }
                        return spannable;
                    }
                    if (!z2) {
                        return charSequence2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((mhb) charSequence2).b();
                    throw th;
                }
            }
            ((mhb) charSequence2).b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((mhb) charSequence2).b();
        throw th;
    }

    public final void i(rpf rpfVar) {
        Handler handlerCreateAsync = Handler.createAsync(Looper.getMainLooper());
        Objects.requireNonNull(handlerCreateAsync);
        l63 l63Var = new l63(handlerCreateAsync, 0);
        dl4 dl4Var = new dl4();
        dl4Var.a = rpfVar;
        dl4Var.b = l63Var;
        this.a.writeLock().lock();
        try {
            if (this.c == 1) {
                l63Var.execute(new cl4(dl4Var));
            } else if (this.c == 2) {
                l63Var.execute(new cl4(dl4Var, new IllegalStateException("Initialization failed prior to registering this callback, please add an initialization callback to the EmojiCompat.Config instead to see the cause.")));
            } else {
                this.b.add(dl4Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void j(EditorInfo editorInfo) {
        if (!e() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        al4 al4Var = this.d;
        al4Var.getClass();
        Bundle bundle = editorInfo.extras;
        hy7 hy7Var = (hy7) al4Var.b.a;
        int iA = hy7Var.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) hy7Var.d).getInt(iA + hy7Var.a) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
