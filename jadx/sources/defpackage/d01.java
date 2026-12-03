package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import java.text.BreakIterator;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d01 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e11 b;

    public /* synthetic */ d01(e11 e11Var, int i) {
        this.a = i;
        this.b = e11Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0099  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        char cCharAt;
        char c;
        int i = this.a;
        e11 e11Var = this.b;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                ((Context) obj).getClass();
                return e11Var.f;
            case 1:
                ((y01) obj).getClass();
                r01 r01Var = e11Var.Z;
                ekb ekbVar = e11Var.x;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                e11Var.x = null;
                ekb ekbVar2 = e11Var.O;
                if (ekbVar2 != null) {
                    ekbVar2.cancel(null);
                }
                e11Var.O = null;
                ValueAnimator valueAnimator = e11Var.o;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                e11Var.o = null;
                ekb ekbVar3 = r01Var.x;
                if (ekbVar3 != null) {
                    ekbVar3.cancel(null);
                }
                r01Var.x = null;
                e11Var.i.c(false);
                qkf.c(e11Var.e, null);
                e11Var.Q.stopLoading();
                e11Var.Q.clearCache(true);
                e11Var.Q.destroy();
                xwc xwcVar = e11Var.S;
                if (xwcVar != null) {
                    xwcVar.a();
                }
                e11Var.S = null;
                cb9 cb9Var = e11Var.P;
                if (cb9Var == null) {
                    Log.i("BrowserLiveViewerController", "multi-profile unsupported: default profile cookies and web storage are left as they are");
                } else {
                    ProfileBoundaryInterface profileBoundaryInterface = cb9Var.a;
                    nwc nwcVar = owc.j;
                    if (!nwcVar.a()) {
                        throw owc.a();
                    }
                    profileBoundaryInterface.getCookieManager().removeAllCookies(null);
                    if (!nwcVar.a()) {
                        throw owc.a();
                    }
                    profileBoundaryInterface.getWebStorage().deleteAllData();
                }
                return iicVar;
            default:
                String str = (String) obj;
                str.getClass();
                BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                characterInstance.setText(str);
                int iFirst = characterInstance.first();
                int next = characterInstance.next();
                while (true) {
                    int i2 = next;
                    int i3 = iFirst;
                    iFirst = i2;
                    if (iFirst == -1) {
                        return iicVar;
                    }
                    String strSubstring = str.substring(i3, iFirst);
                    boolean zEquals = strSubstring.equals("\n");
                    e11 e11Var2 = this.b;
                    if (zEquals) {
                        e11Var2.s("Enter", "Enter", 13, false, false);
                    } else {
                        int iCodePointAt = strSubstring.codePointAt(0);
                        String str2 = "";
                        if (strSubstring.length() == 1) {
                            char cCharAt2 = strSubstring.charAt(0);
                            if (cCharAt2 < 128 && Character.isLetter(cCharAt2)) {
                                str2 = "Key" + Character.toUpperCase(cCharAt2);
                            } else if (cCharAt2 < 128 && Character.isDigit(cCharAt2)) {
                                str2 = "Digit" + cCharAt2;
                            } else if (cCharAt2 == ' ') {
                                str2 = "Space";
                            }
                        }
                        if (strSubstring.length() == 1 && (cCharAt = strSubstring.charAt(0)) < 128) {
                            if (Character.isLetter(cCharAt)) {
                                cCharAt = Character.toUpperCase(cCharAt);
                            } else if (!Character.isDigit(cCharAt) && cCharAt != ' ') {
                                c = 0;
                            }
                            c = cCharAt;
                        } else {
                            c = 0;
                        }
                        e11Var2.s(strSubstring, str2, c, true, Character.isUpperCase(iCodePointAt) || (strSubstring.length() == 1 && e11.d0.contains(Character.valueOf(strSubstring.charAt(0)))));
                    }
                    next = characterInstance.next();
                }
                break;
        }
    }
}
