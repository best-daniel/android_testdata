package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cn9 implements InputConnection {
    public final d26 a;
    public final boolean b;
    public final t17 c;
    public final l3c d;
    public final usc e;
    public int f;
    public t3c g;
    public int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public boolean k = true;

    public cn9(t3c t3cVar, d26 d26Var, boolean z, t17 t17Var, l3c l3cVar, usc uscVar) {
        this.a = d26Var;
        this.b = z;
        this.c = t17Var;
        this.d = l3cVar;
        this.e = uscVar;
        this.g = t3cVar;
    }

    public final void a(hj4 hj4Var) {
        this.f++;
        try {
            this.j.add(hj4Var);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            ArrayList arrayList = this.j;
            if (!arrayList.isEmpty()) {
                ((u17) this.a.b).c.invoke(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        this.f++;
        return true;
    }

    public final void c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        ArrayList arrayList = ((u17) this.a.b).j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (rg6.d(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new bx2(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new j24(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new k24(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new e05());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        t3c t3cVar = this.g;
        return TextUtils.getCapsMode(t3cVar.a.b, p5c.f(t3cVar.b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.i = z;
        if (z) {
            this.h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return yl3.d(this.g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (p5c.c(this.g.b)) {
            return null;
        }
        return e9f.c(this.g).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return e9f.d(this.g, i).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return e9f.e(this.g, i).b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    a(new l2b(0, this.g.a.b.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.k;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case 7:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        i2 = 1;
                        break;
                }
            } else {
                i2 = 1;
            }
            ((u17) this.a.b).d.invoke(new k56(i2));
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0268  */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        su suVar;
        long jH;
        int i;
        g5c g5cVarD;
        g5c g5cVarD2;
        e5c e5cVar;
        if (Build.VERSION.SDK_INT >= 34) {
            c08 c08Var = new c08(this, 25);
            t17 t17Var = this.c;
            int iA = 3;
            if (t17Var != null && (suVar = t17Var.j) != null) {
                g5c g5cVarD3 = t17Var.d();
                if (suVar.equals((g5cVarD3 == null || (e5cVar = g5cVarD3.a.a) == null) ? null : e5cVar.a)) {
                    boolean zY = fl5.y(handwritingGesture);
                    l3c l3cVar = this.d;
                    if (zY) {
                        SelectGesture selectGestureP = fl5.p(handwritingGesture);
                        long jD = qkd.d(t17Var, to3.f(selectGestureP.getSelectionArea()), selectGestureP.getGranularity() == 1 ? 1 : 0);
                        if (p5c.c(jD)) {
                            iA = ekd.a(fl5.l(selectGestureP), c08Var);
                        } else {
                            c08Var.invoke(new l2b((int) (jD >> 32), (int) (jD & 4294967295L)));
                            if (l3cVar != null) {
                                l3cVar.e(true);
                            }
                            iA = 1;
                        }
                    } else if (fl5.B(handwritingGesture)) {
                        DeleteGesture deleteGestureJ = fl5.j(handwritingGesture);
                        int i2 = deleteGestureJ.getGranularity() != 1 ? 0 : 1;
                        long jD2 = qkd.d(t17Var, to3.f(deleteGestureJ.getDeletionArea()), i2);
                        if (p5c.c(jD2)) {
                            iA = ekd.a(fl5.l(deleteGestureJ), c08Var);
                        } else {
                            ekd.d(jD2, suVar, i2 == 1, c08Var);
                            iA = 1;
                        }
                    } else if (fl5.C(handwritingGesture)) {
                        SelectRangeGesture selectRangeGestureQ = fl5.q(handwritingGesture);
                        long jE = qkd.e(t17Var, to3.f(selectRangeGestureQ.getSelectionStartArea()), to3.f(selectRangeGestureQ.getSelectionEndArea()), selectRangeGestureQ.getGranularity() == 1 ? 1 : 0);
                        if (p5c.c(jE)) {
                            iA = ekd.a(fl5.l(selectRangeGestureQ), c08Var);
                        } else {
                            c08Var.invoke(new l2b((int) (jE >> 32), (int) (jE & 4294967295L)));
                            if (l3cVar != null) {
                                l3cVar.e(true);
                            }
                            iA = 1;
                        }
                    } else if (fl5.D(handwritingGesture)) {
                        DeleteRangeGesture deleteRangeGestureK = fl5.k(handwritingGesture);
                        int i3 = deleteRangeGestureK.getGranularity() != 1 ? 0 : 1;
                        long jE2 = qkd.e(t17Var, to3.f(deleteRangeGestureK.getDeletionStartArea()), to3.f(deleteRangeGestureK.getDeletionEndArea()), i3);
                        if (p5c.c(jE2)) {
                            iA = ekd.a(fl5.l(deleteRangeGestureK), c08Var);
                        } else {
                            ekd.d(jE2, suVar, i3 == 1, c08Var);
                            iA = 1;
                        }
                    } else {
                        boolean zA = fl5.A(handwritingGesture);
                        usc uscVar = this.e;
                        if (zA) {
                            JoinOrSplitGesture joinOrSplitGestureN = fl5.n(handwritingGesture);
                            if (uscVar == null) {
                                iA = ekd.a(fl5.x(joinOrSplitGestureN), c08Var);
                            } else {
                                int iC = qkd.c(t17Var, qkd.l(joinOrSplitGestureN.getJoinOrSplitPoint()), uscVar);
                                if (iC == -1 || ((g5cVarD2 = t17Var.d()) != null && qkd.f(g5cVarD2.a, iC))) {
                                    iA = ekd.a(fl5.l(joinOrSplitGestureN), c08Var);
                                } else {
                                    int iCharCount = iC;
                                    while (iCharCount > 0) {
                                        int iCodePointBefore = Character.codePointBefore(suVar, iCharCount);
                                        if (!qkd.h(iCodePointBefore)) {
                                            break;
                                        } else {
                                            iCharCount -= Character.charCount(iCodePointBefore);
                                        }
                                    }
                                    while (iC < suVar.b.length()) {
                                        int iCodePointAt = Character.codePointAt(suVar, iC);
                                        if (!qkd.h(iCodePointAt)) {
                                            break;
                                        } else {
                                            iC += Character.charCount(iCodePointAt);
                                        }
                                    }
                                    long jD3 = faf.d(iCharCount, iC);
                                    if (p5c.c(jD3)) {
                                        int i4 = (int) (jD3 >> 32);
                                        c08Var.invoke(new gl5(new hj4[]{new l2b(i4, i4), new bx2(" ", 1)}));
                                    } else {
                                        ekd.d(jD3, suVar, false, c08Var);
                                    }
                                    iA = 1;
                                }
                            }
                        } else if (fl5.s(handwritingGesture)) {
                            InsertGesture insertGestureM = fl5.m(handwritingGesture);
                            if (uscVar == null) {
                                iA = ekd.a(fl5.x(insertGestureM), c08Var);
                            } else {
                                int iC2 = qkd.c(t17Var, qkd.l(insertGestureM.getInsertionPoint()), uscVar);
                                if (iC2 == -1 || ((g5cVarD = t17Var.d()) != null && qkd.f(g5cVarD.a, iC2))) {
                                    iA = ekd.a(fl5.l(insertGestureM), c08Var);
                                } else {
                                    c08Var.invoke(new gl5(new hj4[]{new l2b(iC2, iC2), new bx2(insertGestureM.getTextToInsert(), 1)}));
                                    iA = 1;
                                }
                            }
                        } else if (fl5.z(handwritingGesture)) {
                            RemoveSpaceGesture removeSpaceGestureO = fl5.o(handwritingGesture);
                            g5c g5cVarD4 = t17Var.d();
                            f5c f5cVar = g5cVarD4 != null ? g5cVarD4.a : null;
                            long jL = qkd.l(removeSpaceGestureO.getStartPoint());
                            long jL2 = qkd.l(removeSpaceGestureO.getEndPoint());
                            uv6 uv6VarC = t17Var.c();
                            if (f5cVar != null) {
                                m48 m48Var = f5cVar.b;
                                if (uv6VarC == null) {
                                    jH = p5c.b;
                                } else {
                                    long J = uv6VarC.J(jL);
                                    long J2 = uv6VarC.J(jL2);
                                    int iB = qkd.b(m48Var, J, uscVar);
                                    int iB2 = qkd.b(m48Var, J2, uscVar);
                                    if (iB != -1) {
                                        if (iB2 != -1) {
                                            iB = Math.min(iB, iB2);
                                        }
                                        iB2 = iB;
                                    } else if (iB2 == -1) {
                                        jH = p5c.b;
                                    }
                                    float fB = (m48Var.b(iB2) + m48Var.f(iB2)) / 2.0f;
                                    int i5 = (int) (J >> 32);
                                    int i6 = (int) (J2 >> 32);
                                    jH = m48Var.h(new fn9(Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB - 0.1f, Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB + 0.1f), 0, j48.y1);
                                }
                            } else {
                                jH = p5c.b;
                            }
                            if (p5c.c(jH)) {
                                iA = ekd.a(fl5.l(removeSpaceGestureO), c08Var);
                            } else {
                                mo9 mo9Var = new mo9();
                                mo9Var.a = -1;
                                mo9 mo9Var2 = new mo9();
                                mo9Var2.a = -1;
                                String strG = new kp9("\\s+").g(suVar.subSequence(p5c.f(jH), p5c.e(jH)).b, new l83(23, mo9Var, mo9Var2));
                                int i7 = mo9Var.a;
                                if (i7 == -1 || (i = mo9Var2.a) == -1) {
                                    iA = ekd.a(fl5.l(removeSpaceGestureO), c08Var);
                                } else {
                                    int i8 = (int) (jH >> 32);
                                    c08Var.invoke(new gl5(new hj4[]{new l2b(i8 + i7, i8 + i), new bx2(strG.substring(i7, strG.length() - (p5c.d(jH) - mo9Var2.a)), 1)}));
                                    iA = 1;
                                }
                            }
                        } else {
                            iA = 2;
                        }
                    }
                }
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new oq(intConsumer, iA, 1));
            } else {
                intConsumer.accept(iA);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        t17 t17Var;
        su suVar;
        e5c e5cVar;
        if (Build.VERSION.SDK_INT >= 34 && (t17Var = this.c) != null && (suVar = t17Var.j) != null) {
            g5c g5cVarD = t17Var.d();
            if (suVar.equals((g5cVarD == null || (e5cVar = g5cVarD.a.a) == null) ? null : e5cVar.a)) {
                boolean zY = fl5.y(previewableHandwritingGesture);
                int i = 1;
                wk5 wk5Var = wk5.a;
                l3c l3cVar = this.d;
                if (zY) {
                    SelectGesture selectGestureP = fl5.p(previewableHandwritingGesture);
                    if (l3cVar != null) {
                        long jD = qkd.d(t17Var, to3.f(selectGestureP.getSelectionArea()), selectGestureP.getGranularity() != 1 ? 0 : 1);
                        t17 t17Var2 = l3cVar.d;
                        if (t17Var2 != null) {
                            t17Var2.f(jD);
                        }
                        t17 t17Var3 = l3cVar.d;
                        if (t17Var3 != null) {
                            t17Var3.e(p5c.b);
                        }
                        if (!p5c.c(jD)) {
                            l3cVar.u(false);
                            l3cVar.r(wk5Var);
                        }
                    }
                } else if (fl5.B(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureJ = fl5.j(previewableHandwritingGesture);
                    if (l3cVar != null) {
                        long jD2 = qkd.d(t17Var, to3.f(deleteGestureJ.getDeletionArea()), deleteGestureJ.getGranularity() != 1 ? 0 : 1);
                        t17 t17Var4 = l3cVar.d;
                        if (t17Var4 != null) {
                            t17Var4.e(jD2);
                        }
                        t17 t17Var5 = l3cVar.d;
                        if (t17Var5 != null) {
                            t17Var5.f(p5c.b);
                        }
                        if (!p5c.c(jD2)) {
                            l3cVar.u(false);
                            l3cVar.r(wk5Var);
                        }
                    }
                } else if (fl5.C(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureQ = fl5.q(previewableHandwritingGesture);
                    if (l3cVar != null) {
                        long jE = qkd.e(t17Var, to3.f(selectRangeGestureQ.getSelectionStartArea()), to3.f(selectRangeGestureQ.getSelectionEndArea()), selectRangeGestureQ.getGranularity() != 1 ? 0 : 1);
                        t17 t17Var6 = l3cVar.d;
                        if (t17Var6 != null) {
                            t17Var6.f(jE);
                        }
                        t17 t17Var7 = l3cVar.d;
                        if (t17Var7 != null) {
                            t17Var7.e(p5c.b);
                        }
                        if (!p5c.c(jE)) {
                            l3cVar.u(false);
                            l3cVar.r(wk5Var);
                        }
                    }
                } else if (fl5.D(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureK = fl5.k(previewableHandwritingGesture);
                    if (l3cVar != null) {
                        long jE2 = qkd.e(t17Var, to3.f(deleteRangeGestureK.getDeletionStartArea()), to3.f(deleteRangeGestureK.getDeletionEndArea()), deleteRangeGestureK.getGranularity() != 1 ? 0 : 1);
                        t17 t17Var8 = l3cVar.d;
                        if (t17Var8 != null) {
                            t17Var8.e(jE2);
                        }
                        t17 t17Var9 = l3cVar.d;
                        if (t17Var9 != null) {
                            t17Var9.f(p5c.b);
                        }
                        if (!p5c.c(jE2)) {
                            l3cVar.u(false);
                            l3cVar.r(wk5Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new h43(l3cVar, i));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        p17 p17Var;
        boolean z4 = this.k;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z5 = true;
                } else {
                    z = z5;
                    z5 = true;
                }
                z2 = z5;
            }
            p17Var = ((u17) this.a.b).m;
            synchronized (p17Var.c) {
                try {
                    p17Var.f = z2;
                    p17Var.g = z3;
                    p17Var.h = z5;
                    p17Var.i = z;
                    if (z6) {
                        p17Var.e = true;
                        if (p17Var.j != null) {
                            p17Var.a();
                        }
                    }
                    p17Var.d = z7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        p17Var = ((u17) this.a.b).m;
        synchronized (p17Var.c) {
            p17Var.f = z2;
            p17Var.g = z3;
            p17Var.h = z5;
            p17Var.i = z;
            if (z6) {
                p17Var.e = true;
                if (p17Var.j != null) {
                    p17Var.a();
                }
            }
            p17Var.d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((u17) this.a.b).k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.k;
        if (z) {
            a(new j2b(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new k2b(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new l2b(i, i2));
        return true;
    }
}
