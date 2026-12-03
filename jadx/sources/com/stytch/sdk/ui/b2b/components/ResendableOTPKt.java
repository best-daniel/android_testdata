package com.stytch.sdk.ui.b2b.components;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.b;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2b.components.ResendableOTPKt;
import com.stytch.sdk.ui.shared.components.BackButtonKt;
import com.stytch.sdk.ui.shared.components.BodyTextKt;
import com.stytch.sdk.ui.shared.components.OTPEntryKt;
import com.stytch.sdk.ui.shared.components.PageTitleKt;
import com.stytch.sdk.ui.shared.components.StytchAlertDialogKt;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import com.stytch.sdk.ui.shared.utils.StringResourceStylerKt;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.bjf;
import defpackage.c1c;
import defpackage.c5c;
import defpackage.cjf;
import defpackage.e53;
import defpackage.f63;
import defpackage.fte;
import defpackage.gjf;
import defpackage.gx8;
import defpackage.hh3;
import defpackage.hw2;
import defpackage.i6c;
import defpackage.iic;
import defpackage.iw2;
import defpackage.j48;
import defpackage.j5f;
import defpackage.kjd;
import defpackage.l43;
import defpackage.m43;
import defpackage.ma5;
import defpackage.mm5;
import defpackage.n5e;
import defpackage.nr;
import defpackage.qbb;
import defpackage.qc5;
import defpackage.qv2;
import defpackage.r08;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.su;
import defpackage.t69;
import defpackage.tcf;
import defpackage.x62;
import defpackage.xh3;
import defpackage.xze;
import defpackage.y58;
import defpackage.y68;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ResendableOTPKt {
    private static final int DEFAULT_OTP_EXIPRATION_MINUTES = 2;
    private static final long ONE_SECOND = 1000;

    /* JADX WARN: Code duplicated, block: B:100:0x011a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:106:0x015c  */
    /* JADX WARN: Code duplicated, block: B:109:0x017e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x0200  */
    /* JADX WARN: Code duplicated, block: B:128:0x0242  */
    /* JADX WARN: Code duplicated, block: B:129:0x0246  */
    /* JADX WARN: Code duplicated, block: B:132:0x0259  */
    /* JADX WARN: Code duplicated, block: B:134:0x0267  */
    /* JADX WARN: Code duplicated, block: B:137:0x0277  */
    /* JADX WARN: Code duplicated, block: B:139:0x0281  */
    /* JADX WARN: Code duplicated, block: B:140:0x0283  */
    /* JADX WARN: Code duplicated, block: B:143:0x028a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:144:0x028c  */
    /* JADX WARN: Code duplicated, block: B:146:0x029f  */
    /* JADX WARN: Code duplicated, block: B:149:0x031a  */
    /* JADX WARN: Code duplicated, block: B:152:0x035f  */
    /* JADX WARN: Code duplicated, block: B:154:0x036b  */
    /* JADX WARN: Code duplicated, block: B:157:0x039c  */
    /* JADX WARN: Code duplicated, block: B:160:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:161:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:164:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:165:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:168:0x03d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:171:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:173:0x0403  */
    /* JADX WARN: Code duplicated, block: B:177:0x040f  */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0068  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:96:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x017e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v2, types: [androidx.compose.runtime.Composer, qc5] */
    /* JADX WARN: Type inference failed for: r15v4, types: [androidx.compose.runtime.Composer, qc5] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9, types: [qc5] */
    /* JADX WARN: Type inference failed for: r28v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    public static final void ResendableOTP(final String str, final su suVar, final boolean z, ma5 ma5Var, final Function1 function1, final ma5 ma5Var2, String str2, int i, Composer composer, final int i2, final int i3) {
        String str3;
        int i4;
        int i5;
        int i6;
        ma5 ma5Var3;
        int i7;
        int i8;
        int i9;
        int i10;
        String str4;
        int i11;
        int i12;
        int i13;
        int i14;
        String str5;
        int i15;
        Object objS;
        j48 j48Var;
        y68 y68Var;
        Object objS2;
        ?? r15;
        y58 y58Var;
        Object objS3;
        y68 y68Var2;
        Object objS4;
        xh3 xh3Var;
        Context context;
        boolean zI;
        Object objS5;
        int i16;
        boolean z2;
        Object objS6;
        int i17;
        int iB;
        f63 f63Var;
        nr nrVar;
        ?? r6;
        Object objS7;
        ?? r16;
        int i18;
        ?? r17;
        final String str6;
        final ma5 ma5Var4;
        final int i19;
        Object objS8;
        Object objS9;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objS10;
        boolean z6;
        Object objS11;
        ?? r18;
        sm9 sm9VarU;
        str.getClass();
        suVar.getClass();
        function1.getClass();
        ma5Var2.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1731187183);
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
            str3 = str;
        } else {
            str3 = str;
            if ((i2 & 6) == 0) {
                i4 = (qc5Var.g(str3) ? 4 : 2) | i2;
            } else {
                i4 = i2;
            }
        }
        if ((i3 & 2) == 0) {
            if ((i2 & 48) == 0) {
                i4 |= qc5Var.g(suVar) ? 32 : 16;
            }
            if ((i3 & 4) != 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                if (qc5Var.h(z)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    ma5Var3 = ma5Var;
                    if (qc5Var.i(ma5Var3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    if (qc5Var.i(function1)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i3 & 32) != 0) {
                    if ((i2 & 196608) == 0) {
                        if (qc5Var.i(ma5Var2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i4 |= i9;
                    }
                    i10 = i3 & 64;
                    if (i10 != 0) {
                        if ((1572864 & i2) == 0) {
                            str4 = str2;
                            if (qc5Var.g(str4)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i4 |= i11;
                        }
                        i12 = i3 & 128;
                        if (i12 != 0) {
                            i4 |= 12582912;
                            i13 = i;
                        } else {
                            i13 = i;
                            if ((i2 & 12582912) == 0) {
                                if (qc5Var.e(i13)) {
                                    i14 = 8388608;
                                } else {
                                    i14 = 4194304;
                                }
                                i4 |= i14;
                            }
                        }
                        if ((i4 & 4793491) == 4793490 || !qc5Var.G()) {
                            if (i6 != 0) {
                                ma5Var3 = null;
                            }
                            if (i10 != 0) {
                                str5 = null;
                            } else {
                                str5 = str4;
                            }
                            if (i12 != 0) {
                                i15 = 2;
                            } else {
                                i15 = i13;
                            }
                            StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                            StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                            qc5Var.e0(1050701154);
                            objS = qc5Var.S();
                            j48Var = s43.a;
                            if (objS == j48Var) {
                                objS = j.f(Boolean.FALSE);
                                qc5Var.o0(objS);
                            }
                            y68Var = (y68) objS;
                            qc5Var.q(false);
                            qc5Var.e0(1050703195);
                            objS2 = qc5Var.S();
                            r15 = qc5Var;
                            if (objS2 == j48Var) {
                                objS2 = j.d(((long) i15) * 60);
                                qc5 qc5Var2 = qc5Var;
                                qc5Var2.o0(objS2);
                                r15 = qc5Var2;
                            }
                            y58Var = (y58) objS2;
                            r15.q(false);
                            r15.e0(1050706231);
                            objS3 = r15.S();
                            if (objS3 == j48Var) {
                                objS3 = j.f(i15 + ":00");
                                r15.o0(objS3);
                            }
                            y68Var2 = (y68) objS3;
                            r15.q(false);
                            objS4 = r15.S();
                            if (objS4 == j48Var) {
                                b bVar = new b(xze.n(r15));
                                r15.o0(bVar);
                                objS4 = bVar;
                            }
                            xh3Var = ((b) objS4).a;
                            context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                            r15.e0(1050711882);
                            zI = r15.i(xh3Var);
                            objS5 = r15.S();
                            if (zI || objS5 == j48Var) {
                                objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                                r15.o0(objS5);
                            }
                            r15.q(false);
                            xze.f((bb5) objS5, r15, iic.a);
                            r15.e0(1050721428);
                            i16 = i4 & 7168;
                            if (i16 == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            objS6 = r15.S();
                            if (z2 || objS6 == j48Var) {
                                objS6 = new t69(2, ma5Var3);
                                r15.o0(objS6);
                            }
                            r15.q(false);
                            i17 = i4;
                            fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                            iw2 iw2VarA = hw2.a(kjd.c, mm5.A1, r15, 0);
                            iB = cjf.b(r15);
                            gx8 gx8VarM = r15.m();
                            r08 r08Var = r08.b;
                            Modifier modifierF = gjf.f(r15, r08Var);
                            m43.r.getClass();
                            f63Var = l43.b;
                            r15.i0();
                            if (r15.S) {
                                r15.l(f63Var);
                            } else {
                                r15.r0();
                            }
                            bjf.j(l43.f, r15, iw2VarA);
                            bjf.j(l43.e, r15, gx8VarM);
                            nrVar = l43.g;
                            if (r15.S || !rg6.d(r15.S(), Integer.valueOf(iB))) {
                                hh3.v(iB, r15, iB, nrVar);
                            }
                            bjf.j(l43.d, r15, modifierF);
                            r15.e0(1921668103);
                            if (z) {
                                r15.e0(1921669395);
                                if (i16 == 2048) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                objS11 = r15.S();
                                if (z6 || objS11 == j48Var) {
                                    objS11 = new t69(3, ma5Var3);
                                    r15.o0(objS11);
                                }
                                r6 = 0;
                                r15.q(false);
                                BackButtonKt.BackButton((ma5) objS11, r15, 0);
                            } else {
                                r6 = 0;
                            }
                            r15.q(r6);
                            PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                            BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                            OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                            String strH = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                            i6c i6cVarA = i6c.a(stytchTypography.getCaption(), tcf.b(stytchTheme.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                            r15.e0(1921688826);
                            objS7 = r15.S();
                            if (objS7 == j48Var) {
                                objS7 = new e53(y68Var, 9);
                                r15.o0(objS7);
                            }
                            r15.q(r6);
                            ?? r28 = r15;
                            c5c.b(strH, n5e.d(r08Var, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA, r28, 0, 0, 65020);
                            r16 = r28;
                            r16.q(true);
                            if (ResendableOTP$lambda$1(y68Var)) {
                                r16.e0(1050747740);
                                objS8 = r16.S();
                                if (objS8 == j48Var) {
                                    objS8 = new e53(y68Var, 10);
                                    r16.o0(objS8);
                                }
                                ma5 ma5Var5 = (ma5) objS8;
                                r16.q(r6);
                                String strI = j5f.i(r16, R.string.stytch_resend_code_title);
                                su styledText = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                                String strI2 = j5f.i(r16, R.string.stytch_button_cancel);
                                r16.e0(1050757404);
                                objS9 = r16.S();
                                if (objS9 == j48Var) {
                                    objS9 = new e53(y68Var, 11);
                                    r16.o0(objS9);
                                }
                                ma5 ma5Var6 = (ma5) objS9;
                                r16.q(r6);
                                String strI3 = j5f.i(r16, R.string.stytch_button_send_code);
                                r16.e0(1050761937);
                                if ((i17 & 458752) == 131072) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if ((i17 & 29360128) == 8388608) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                z5 = z4 | z3;
                                objS10 = r16.S();
                                if (!z5 || objS10 == j48Var) {
                                    int i20 = i15;
                                    objS10 = new x62(ma5Var2, i20, y58Var, y68Var, 3);
                                    i18 = i20;
                                    r16.o0(objS10);
                                } else {
                                    i18 = i15;
                                }
                                r16.q(false);
                                StytchAlertDialogKt.StytchAlertDialog(ma5Var5, strI, styledText, strI2, ma5Var6, strI3, (ma5) objS10, r16, 24582, 0);
                                r17 = r16;
                            } else {
                                i18 = i15;
                                r17 = r16;
                            }
                            ma5 ma5Var7 = ma5Var3;
                            str6 = str5;
                            ma5Var4 = ma5Var7;
                            i19 = i18;
                            r18 = r17;
                        } else {
                            qc5Var.Y();
                            ma5Var4 = ma5Var3;
                            i19 = i13;
                            str6 = str4;
                            r18 = qc5Var;
                        }
                        sm9VarU = r18.u();
                        if (sm9VarU != null) {
                            sm9VarU.d = new bb5() { // from class: ut9
                                @Override // defpackage.bb5
                                public final Object invoke(Object obj, Object obj2) {
                                    int iIntValue = ((Integer) obj2).intValue();
                                    return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                                }
                            };
                        }
                    }
                    i4 |= 1572864;
                    str4 = str2;
                    i12 = i3 & 128;
                    if (i12 != 0) {
                        i4 |= 12582912;
                        i13 = i;
                    } else {
                        i13 = i;
                        if ((i2 & 12582912) == 0) {
                            if (qc5Var.e(i13)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i4 |= i14;
                        }
                    }
                    if ((i4 & 4793491) == 4793490) {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme2 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography2 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var3 = qc5Var;
                            qc5Var3.o0(objS2);
                            r15 = qc5Var3;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar2 = new b(xze.n(r15));
                            r15.o0(bVar2);
                            objS4 = bVar2;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA2 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM2 = r15.m();
                        r08 r08Var2 = r08.b;
                        Modifier modifierF2 = gjf.f(r15, r08Var2);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA2);
                        bjf.j(l43.e, r15, gx8VarM2);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF2);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH2 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA2 = i6c.a(stytchTypography2.getCaption(), tcf.b(stytchTheme2.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r29 = r15;
                        c5c.b(strH2, n5e.d(r08Var2, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA2, r29, 0, 0, 65020);
                        r16 = r29;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var8 = (ma5) objS8;
                            r16.q(r6);
                            String strI4 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText2 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI5 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var9 = (ma5) objS9;
                            r16.q(r6);
                            String strI6 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i21 = i15;
                                objS10 = new x62(ma5Var2, i21, y58Var, y68Var, 3);
                                i18 = i21;
                                r16.o0(objS10);
                            } else {
                                int i22 = i15;
                                objS10 = new x62(ma5Var2, i22, y58Var, y68Var, 3);
                                i18 = i22;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var8, strI4, styledText2, strI5, ma5Var9, strI6, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var10 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var10;
                        i19 = i18;
                        r18 = r17;
                    } else {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme3 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography3 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var4 = qc5Var;
                            qc5Var4.o0(objS2);
                            r15 = qc5Var4;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar3 = new b(xze.n(r15));
                            r15.o0(bVar3);
                            objS4 = bVar3;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA3 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM3 = r15.m();
                        r08 r08Var3 = r08.b;
                        Modifier modifierF3 = gjf.f(r15, r08Var3);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA3);
                        bjf.j(l43.e, r15, gx8VarM3);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF3);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH3 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA3 = i6c.a(stytchTypography3.getCaption(), tcf.b(stytchTheme3.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r210 = r15;
                        c5c.b(strH3, n5e.d(r08Var3, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA3, r210, 0, 0, 65020);
                        r16 = r210;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var11 = (ma5) objS8;
                            r16.q(r6);
                            String strI7 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText3 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI8 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var12 = (ma5) objS9;
                            r16.q(r6);
                            String strI9 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i23 = i15;
                                objS10 = new x62(ma5Var2, i23, y58Var, y68Var, 3);
                                i18 = i23;
                                r16.o0(objS10);
                            } else {
                                int i24 = i15;
                                objS10 = new x62(ma5Var2, i24, y58Var, y68Var, 3);
                                i18 = i24;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var11, strI7, styledText3, strI8, ma5Var12, strI9, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var13 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var13;
                        i19 = i18;
                        r18 = r17;
                    }
                    sm9VarU = r18.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new bb5() { // from class: ut9
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                            }
                        };
                    }
                }
                i4 |= 196608;
                i10 = i3 & 64;
                if (i10 != 0) {
                    if ((1572864 & i2) == 0) {
                        str4 = str2;
                        if (qc5Var.g(str4)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 128;
                    if (i12 != 0) {
                        i4 |= 12582912;
                        i13 = i;
                    } else {
                        i13 = i;
                        if ((i2 & 12582912) == 0) {
                            if (qc5Var.e(i13)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i4 |= i14;
                        }
                    }
                    if ((i4 & 4793491) == 4793490) {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme4 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography4 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var5 = qc5Var;
                            qc5Var5.o0(objS2);
                            r15 = qc5Var5;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar4 = new b(xze.n(r15));
                            r15.o0(bVar4);
                            objS4 = bVar4;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA4 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM4 = r15.m();
                        r08 r08Var4 = r08.b;
                        Modifier modifierF4 = gjf.f(r15, r08Var4);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA4);
                        bjf.j(l43.e, r15, gx8VarM4);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF4);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH4 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA4 = i6c.a(stytchTypography4.getCaption(), tcf.b(stytchTheme4.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r211 = r15;
                        c5c.b(strH4, n5e.d(r08Var4, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA4, r211, 0, 0, 65020);
                        r16 = r211;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var14 = (ma5) objS8;
                            r16.q(r6);
                            String strI10 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText4 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI11 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var15 = (ma5) objS9;
                            r16.q(r6);
                            String strI12 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i25 = i15;
                                objS10 = new x62(ma5Var2, i25, y58Var, y68Var, 3);
                                i18 = i25;
                                r16.o0(objS10);
                            } else {
                                int i26 = i15;
                                objS10 = new x62(ma5Var2, i26, y58Var, y68Var, 3);
                                i18 = i26;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var14, strI10, styledText4, strI11, ma5Var15, strI12, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var16 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var16;
                        i19 = i18;
                        r18 = r17;
                    } else {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme5 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography5 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var6 = qc5Var;
                            qc5Var6.o0(objS2);
                            r15 = qc5Var6;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar5 = new b(xze.n(r15));
                            r15.o0(bVar5);
                            objS4 = bVar5;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA5 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM5 = r15.m();
                        r08 r08Var5 = r08.b;
                        Modifier modifierF5 = gjf.f(r15, r08Var5);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA5);
                        bjf.j(l43.e, r15, gx8VarM5);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF5);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH5 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA5 = i6c.a(stytchTypography5.getCaption(), tcf.b(stytchTheme5.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r212 = r15;
                        c5c.b(strH5, n5e.d(r08Var5, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA5, r212, 0, 0, 65020);
                        r16 = r212;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var17 = (ma5) objS8;
                            r16.q(r6);
                            String strI13 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText5 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI14 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var18 = (ma5) objS9;
                            r16.q(r6);
                            String strI15 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i27 = i15;
                                objS10 = new x62(ma5Var2, i27, y58Var, y68Var, 3);
                                i18 = i27;
                                r16.o0(objS10);
                            } else {
                                int i28 = i15;
                                objS10 = new x62(ma5Var2, i28, y58Var, y68Var, 3);
                                i18 = i28;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var17, strI13, styledText5, strI14, ma5Var18, strI15, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var19 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var19;
                        i19 = i18;
                        r18 = r17;
                    }
                    sm9VarU = r18.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new bb5() { // from class: ut9
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                            }
                        };
                    }
                }
                i4 |= 1572864;
                str4 = str2;
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                    i13 = i;
                } else {
                    i13 = i;
                    if ((i2 & 12582912) == 0) {
                        if (qc5Var.e(i13)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme6 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography6 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var7 = qc5Var;
                        qc5Var7.o0(objS2);
                        r15 = qc5Var7;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar6 = new b(xze.n(r15));
                        r15.o0(bVar6);
                        objS4 = bVar6;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA6 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM6 = r15.m();
                    r08 r08Var6 = r08.b;
                    Modifier modifierF6 = gjf.f(r15, r08Var6);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA6);
                    bjf.j(l43.e, r15, gx8VarM6);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF6);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH6 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA6 = i6c.a(stytchTypography6.getCaption(), tcf.b(stytchTheme6.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r213 = r15;
                    c5c.b(strH6, n5e.d(r08Var6, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA6, r213, 0, 0, 65020);
                    r16 = r213;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var110 = (ma5) objS8;
                        r16.q(r6);
                        String strI16 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText6 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI17 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var111 = (ma5) objS9;
                        r16.q(r6);
                        String strI18 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i29 = i15;
                            objS10 = new x62(ma5Var2, i29, y58Var, y68Var, 3);
                            i18 = i29;
                            r16.o0(objS10);
                        } else {
                            int i210 = i15;
                            objS10 = new x62(ma5Var2, i210, y58Var, y68Var, 3);
                            i18 = i210;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var110, strI16, styledText6, strI17, ma5Var111, strI18, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var112 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var112;
                    i19 = i18;
                    r18 = r17;
                } else {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme7 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography7 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var8 = qc5Var;
                        qc5Var8.o0(objS2);
                        r15 = qc5Var8;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar7 = new b(xze.n(r15));
                        r15.o0(bVar7);
                        objS4 = bVar7;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA7 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM7 = r15.m();
                    r08 r08Var7 = r08.b;
                    Modifier modifierF7 = gjf.f(r15, r08Var7);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA7);
                    bjf.j(l43.e, r15, gx8VarM7);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF7);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH7 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA7 = i6c.a(stytchTypography7.getCaption(), tcf.b(stytchTheme7.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r214 = r15;
                    c5c.b(strH7, n5e.d(r08Var7, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA7, r214, 0, 0, 65020);
                    r16 = r214;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var113 = (ma5) objS8;
                        r16.q(r6);
                        String strI19 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText7 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI110 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var114 = (ma5) objS9;
                        r16.q(r6);
                        String strI111 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i211 = i15;
                            objS10 = new x62(ma5Var2, i211, y58Var, y68Var, 3);
                            i18 = i211;
                            r16.o0(objS10);
                        } else {
                            int i212 = i15;
                            objS10 = new x62(ma5Var2, i212, y58Var, y68Var, 3);
                            i18 = i212;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var113, strI19, styledText7, strI110, ma5Var114, strI111, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var115 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var115;
                    i19 = i18;
                    r18 = r17;
                }
                sm9VarU = r18.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: ut9
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 3072;
            ma5Var3 = ma5Var;
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (qc5Var.i(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i3 & 32) != 0) {
                if ((i2 & 196608) == 0) {
                    if (qc5Var.i(ma5Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 64;
                if (i10 != 0) {
                    if ((1572864 & i2) == 0) {
                        str4 = str2;
                        if (qc5Var.g(str4)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 128;
                    if (i12 != 0) {
                        i4 |= 12582912;
                        i13 = i;
                    } else {
                        i13 = i;
                        if ((i2 & 12582912) == 0) {
                            if (qc5Var.e(i13)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i4 |= i14;
                        }
                    }
                    if ((i4 & 4793491) == 4793490) {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme8 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography8 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var9 = qc5Var;
                            qc5Var9.o0(objS2);
                            r15 = qc5Var9;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar8 = new b(xze.n(r15));
                            r15.o0(bVar8);
                            objS4 = bVar8;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA8 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM8 = r15.m();
                        r08 r08Var8 = r08.b;
                        Modifier modifierF8 = gjf.f(r15, r08Var8);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA8);
                        bjf.j(l43.e, r15, gx8VarM8);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF8);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH8 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA8 = i6c.a(stytchTypography8.getCaption(), tcf.b(stytchTheme8.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r215 = r15;
                        c5c.b(strH8, n5e.d(r08Var8, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA8, r215, 0, 0, 65020);
                        r16 = r215;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var116 = (ma5) objS8;
                            r16.q(r6);
                            String strI112 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText8 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI113 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var117 = (ma5) objS9;
                            r16.q(r6);
                            String strI114 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i213 = i15;
                                objS10 = new x62(ma5Var2, i213, y58Var, y68Var, 3);
                                i18 = i213;
                                r16.o0(objS10);
                            } else {
                                int i214 = i15;
                                objS10 = new x62(ma5Var2, i214, y58Var, y68Var, 3);
                                i18 = i214;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var116, strI112, styledText8, strI113, ma5Var117, strI114, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var118 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var118;
                        i19 = i18;
                        r18 = r17;
                    } else {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme9 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography9 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var10 = qc5Var;
                            qc5Var10.o0(objS2);
                            r15 = qc5Var10;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar9 = new b(xze.n(r15));
                            r15.o0(bVar9);
                            objS4 = bVar9;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA9 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM9 = r15.m();
                        r08 r08Var9 = r08.b;
                        Modifier modifierF9 = gjf.f(r15, r08Var9);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA9);
                        bjf.j(l43.e, r15, gx8VarM9);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF9);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH9 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA9 = i6c.a(stytchTypography9.getCaption(), tcf.b(stytchTheme9.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r216 = r15;
                        c5c.b(strH9, n5e.d(r08Var9, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA9, r216, 0, 0, 65020);
                        r16 = r216;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var119 = (ma5) objS8;
                            r16.q(r6);
                            String strI115 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText9 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI116 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var1110 = (ma5) objS9;
                            r16.q(r6);
                            String strI117 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i215 = i15;
                                objS10 = new x62(ma5Var2, i215, y58Var, y68Var, 3);
                                i18 = i215;
                                r16.o0(objS10);
                            } else {
                                int i216 = i15;
                                objS10 = new x62(ma5Var2, i216, y58Var, y68Var, 3);
                                i18 = i216;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var119, strI115, styledText9, strI116, ma5Var1110, strI117, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var1111 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var1111;
                        i19 = i18;
                        r18 = r17;
                    }
                    sm9VarU = r18.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new bb5() { // from class: ut9
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                            }
                        };
                    }
                }
                i4 |= 1572864;
                str4 = str2;
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                    i13 = i;
                } else {
                    i13 = i;
                    if ((i2 & 12582912) == 0) {
                        if (qc5Var.e(i13)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme10 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography10 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var11 = qc5Var;
                        qc5Var11.o0(objS2);
                        r15 = qc5Var11;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar10 = new b(xze.n(r15));
                        r15.o0(bVar10);
                        objS4 = bVar10;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA10 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM10 = r15.m();
                    r08 r08Var10 = r08.b;
                    Modifier modifierF10 = gjf.f(r15, r08Var10);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA10);
                    bjf.j(l43.e, r15, gx8VarM10);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF10);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH10 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA10 = i6c.a(stytchTypography10.getCaption(), tcf.b(stytchTheme10.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r217 = r15;
                    c5c.b(strH10, n5e.d(r08Var10, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA10, r217, 0, 0, 65020);
                    r16 = r217;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var1112 = (ma5) objS8;
                        r16.q(r6);
                        String strI118 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText10 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI119 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var1113 = (ma5) objS9;
                        r16.q(r6);
                        String strI1110 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i217 = i15;
                            objS10 = new x62(ma5Var2, i217, y58Var, y68Var, 3);
                            i18 = i217;
                            r16.o0(objS10);
                        } else {
                            int i218 = i15;
                            objS10 = new x62(ma5Var2, i218, y58Var, y68Var, 3);
                            i18 = i218;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var1112, strI118, styledText10, strI119, ma5Var1113, strI1110, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var1114 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var1114;
                    i19 = i18;
                    r18 = r17;
                } else {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme11 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography11 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var12 = qc5Var;
                        qc5Var12.o0(objS2);
                        r15 = qc5Var12;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar11 = new b(xze.n(r15));
                        r15.o0(bVar11);
                        objS4 = bVar11;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA11 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM11 = r15.m();
                    r08 r08Var11 = r08.b;
                    Modifier modifierF11 = gjf.f(r15, r08Var11);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA11);
                    bjf.j(l43.e, r15, gx8VarM11);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF11);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH11 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA11 = i6c.a(stytchTypography11.getCaption(), tcf.b(stytchTheme11.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r218 = r15;
                    c5c.b(strH11, n5e.d(r08Var11, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA11, r218, 0, 0, 65020);
                    r16 = r218;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var1115 = (ma5) objS8;
                        r16.q(r6);
                        String strI1111 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText11 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI1112 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var1116 = (ma5) objS9;
                        r16.q(r6);
                        String strI1113 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i219 = i15;
                            objS10 = new x62(ma5Var2, i219, y58Var, y68Var, 3);
                            i18 = i219;
                            r16.o0(objS10);
                        } else {
                            int i2110 = i15;
                            objS10 = new x62(ma5Var2, i2110, y58Var, y68Var, 3);
                            i18 = i2110;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var1115, strI1111, styledText11, strI1112, ma5Var1116, strI1113, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var1117 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var1117;
                    i19 = i18;
                    r18 = r17;
                }
                sm9VarU = r18.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: ut9
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 196608;
            i10 = i3 & 64;
            if (i10 != 0) {
                if ((1572864 & i2) == 0) {
                    str4 = str2;
                    if (qc5Var.g(str4)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                    i13 = i;
                } else {
                    i13 = i;
                    if ((i2 & 12582912) == 0) {
                        if (qc5Var.e(i13)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme12 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography12 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var13 = qc5Var;
                        qc5Var13.o0(objS2);
                        r15 = qc5Var13;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar12 = new b(xze.n(r15));
                        r15.o0(bVar12);
                        objS4 = bVar12;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA12 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM12 = r15.m();
                    r08 r08Var12 = r08.b;
                    Modifier modifierF12 = gjf.f(r15, r08Var12);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA12);
                    bjf.j(l43.e, r15, gx8VarM12);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF12);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH12 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA12 = i6c.a(stytchTypography12.getCaption(), tcf.b(stytchTheme12.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r219 = r15;
                    c5c.b(strH12, n5e.d(r08Var12, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA12, r219, 0, 0, 65020);
                    r16 = r219;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var1118 = (ma5) objS8;
                        r16.q(r6);
                        String strI1114 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText12 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI1115 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var1119 = (ma5) objS9;
                        r16.q(r6);
                        String strI1116 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i2111 = i15;
                            objS10 = new x62(ma5Var2, i2111, y58Var, y68Var, 3);
                            i18 = i2111;
                            r16.o0(objS10);
                        } else {
                            int i2112 = i15;
                            objS10 = new x62(ma5Var2, i2112, y58Var, y68Var, 3);
                            i18 = i2112;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var1118, strI1114, styledText12, strI1115, ma5Var1119, strI1116, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var11110 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var11110;
                    i19 = i18;
                    r18 = r17;
                } else {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme13 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography13 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var14 = qc5Var;
                        qc5Var14.o0(objS2);
                        r15 = qc5Var14;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar13 = new b(xze.n(r15));
                        r15.o0(bVar13);
                        objS4 = bVar13;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA13 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM13 = r15.m();
                    r08 r08Var13 = r08.b;
                    Modifier modifierF13 = gjf.f(r15, r08Var13);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA13);
                    bjf.j(l43.e, r15, gx8VarM13);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF13);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH13 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA13 = i6c.a(stytchTypography13.getCaption(), tcf.b(stytchTheme13.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r2110 = r15;
                    c5c.b(strH13, n5e.d(r08Var13, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA13, r2110, 0, 0, 65020);
                    r16 = r2110;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var11111 = (ma5) objS8;
                        r16.q(r6);
                        String strI1117 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText13 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI1118 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var11112 = (ma5) objS9;
                        r16.q(r6);
                        String strI1119 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i2113 = i15;
                            objS10 = new x62(ma5Var2, i2113, y58Var, y68Var, 3);
                            i18 = i2113;
                            r16.o0(objS10);
                        } else {
                            int i2114 = i15;
                            objS10 = new x62(ma5Var2, i2114, y58Var, y68Var, 3);
                            i18 = i2114;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var11111, strI1117, styledText13, strI1118, ma5Var11112, strI1119, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var11113 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var11113;
                    i19 = i18;
                    r18 = r17;
                }
                sm9VarU = r18.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: ut9
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 1572864;
            str4 = str2;
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
                i13 = i;
            } else {
                i13 = i;
                if ((i2 & 12582912) == 0) {
                    if (qc5Var.e(i13)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
            }
            if ((i4 & 4793491) == 4793490) {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme14 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography14 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var15 = qc5Var;
                    qc5Var15.o0(objS2);
                    r15 = qc5Var15;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar14 = new b(xze.n(r15));
                    r15.o0(bVar14);
                    objS4 = bVar14;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA14 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM14 = r15.m();
                r08 r08Var14 = r08.b;
                Modifier modifierF14 = gjf.f(r15, r08Var14);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA14);
                bjf.j(l43.e, r15, gx8VarM14);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF14);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH14 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA14 = i6c.a(stytchTypography14.getCaption(), tcf.b(stytchTheme14.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r2111 = r15;
                c5c.b(strH14, n5e.d(r08Var14, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA14, r2111, 0, 0, 65020);
                r16 = r2111;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var11114 = (ma5) objS8;
                    r16.q(r6);
                    String strI11110 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText14 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI11111 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var11115 = (ma5) objS9;
                    r16.q(r6);
                    String strI11112 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i2115 = i15;
                        objS10 = new x62(ma5Var2, i2115, y58Var, y68Var, 3);
                        i18 = i2115;
                        r16.o0(objS10);
                    } else {
                        int i2116 = i15;
                        objS10 = new x62(ma5Var2, i2116, y58Var, y68Var, 3);
                        i18 = i2116;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var11114, strI11110, styledText14, strI11111, ma5Var11115, strI11112, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var11116 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var11116;
                i19 = i18;
                r18 = r17;
            } else {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme15 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography15 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var16 = qc5Var;
                    qc5Var16.o0(objS2);
                    r15 = qc5Var16;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar15 = new b(xze.n(r15));
                    r15.o0(bVar15);
                    objS4 = bVar15;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA15 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM15 = r15.m();
                r08 r08Var15 = r08.b;
                Modifier modifierF15 = gjf.f(r15, r08Var15);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA15);
                bjf.j(l43.e, r15, gx8VarM15);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF15);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH15 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA15 = i6c.a(stytchTypography15.getCaption(), tcf.b(stytchTheme15.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r2112 = r15;
                c5c.b(strH15, n5e.d(r08Var15, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA15, r2112, 0, 0, 65020);
                r16 = r2112;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var11117 = (ma5) objS8;
                    r16.q(r6);
                    String strI11113 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText15 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI11114 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var11118 = (ma5) objS9;
                    r16.q(r6);
                    String strI11115 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i2117 = i15;
                        objS10 = new x62(ma5Var2, i2117, y58Var, y68Var, 3);
                        i18 = i2117;
                        r16.o0(objS10);
                    } else {
                        int i2118 = i15;
                        objS10 = new x62(ma5Var2, i2118, y58Var, y68Var, 3);
                        i18 = i2118;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var11117, strI11113, styledText15, strI11114, ma5Var11118, strI11115, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var11119 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var11119;
                i19 = i18;
                r18 = r17;
            }
            sm9VarU = r18.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: ut9
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                    }
                };
            }
        }
        i4 |= 48;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            if (qc5Var.h(z)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        i6 = i3 & 8;
        if (i6 != 0) {
            if ((i2 & 3072) == 0) {
                ma5Var3 = ma5Var;
                if (qc5Var.i(ma5Var3)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (qc5Var.i(function1)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i3 & 32) != 0) {
                if ((i2 & 196608) == 0) {
                    if (qc5Var.i(ma5Var2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 64;
                if (i10 != 0) {
                    if ((1572864 & i2) == 0) {
                        str4 = str2;
                        if (qc5Var.g(str4)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                    i12 = i3 & 128;
                    if (i12 != 0) {
                        i4 |= 12582912;
                        i13 = i;
                    } else {
                        i13 = i;
                        if ((i2 & 12582912) == 0) {
                            if (qc5Var.e(i13)) {
                                i14 = 8388608;
                            } else {
                                i14 = 4194304;
                            }
                            i4 |= i14;
                        }
                    }
                    if ((i4 & 4793491) == 4793490) {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme16 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography16 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var17 = qc5Var;
                            qc5Var17.o0(objS2);
                            r15 = qc5Var17;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar16 = new b(xze.n(r15));
                            r15.o0(bVar16);
                            objS4 = bVar16;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA16 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM16 = r15.m();
                        r08 r08Var16 = r08.b;
                        Modifier modifierF16 = gjf.f(r15, r08Var16);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA16);
                        bjf.j(l43.e, r15, gx8VarM16);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF16);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH16 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA16 = i6c.a(stytchTypography16.getCaption(), tcf.b(stytchTheme16.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r2113 = r15;
                        c5c.b(strH16, n5e.d(r08Var16, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA16, r2113, 0, 0, 65020);
                        r16 = r2113;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var111110 = (ma5) objS8;
                            r16.q(r6);
                            String strI11116 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText16 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI11117 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var111111 = (ma5) objS9;
                            r16.q(r6);
                            String strI11118 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i2119 = i15;
                                objS10 = new x62(ma5Var2, i2119, y58Var, y68Var, 3);
                                i18 = i2119;
                                r16.o0(objS10);
                            } else {
                                int i21110 = i15;
                                objS10 = new x62(ma5Var2, i21110, y58Var, y68Var, 3);
                                i18 = i21110;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var111110, strI11116, styledText16, strI11117, ma5Var111111, strI11118, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var111112 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var111112;
                        i19 = i18;
                        r18 = r17;
                    } else {
                        if (i6 != 0) {
                            ma5Var3 = null;
                        }
                        if (i10 != 0) {
                            str5 = null;
                        } else {
                            str5 = str4;
                        }
                        if (i12 != 0) {
                            i15 = 2;
                        } else {
                            i15 = i13;
                        }
                        StytchTheme stytchTheme17 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                        StytchTypography stytchTypography17 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                        qc5Var.e0(1050701154);
                        objS = qc5Var.S();
                        j48Var = s43.a;
                        if (objS == j48Var) {
                            objS = j.f(Boolean.FALSE);
                            qc5Var.o0(objS);
                        }
                        y68Var = (y68) objS;
                        qc5Var.q(false);
                        qc5Var.e0(1050703195);
                        objS2 = qc5Var.S();
                        r15 = qc5Var;
                        if (objS2 == j48Var) {
                            objS2 = j.d(((long) i15) * 60);
                            qc5 qc5Var18 = qc5Var;
                            qc5Var18.o0(objS2);
                            r15 = qc5Var18;
                        }
                        y58Var = (y58) objS2;
                        r15.q(false);
                        r15.e0(1050706231);
                        objS3 = r15.S();
                        if (objS3 == j48Var) {
                            objS3 = j.f(i15 + ":00");
                            r15.o0(objS3);
                        }
                        y68Var2 = (y68) objS3;
                        r15.q(false);
                        objS4 = r15.S();
                        if (objS4 == j48Var) {
                            b bVar17 = new b(xze.n(r15));
                            r15.o0(bVar17);
                            objS4 = bVar17;
                        }
                        xh3Var = ((b) objS4).a;
                        context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                        r15.e0(1050711882);
                        zI = r15.i(xh3Var);
                        objS5 = r15.S();
                        if (zI) {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        } else {
                            objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                            r15.o0(objS5);
                        }
                        r15.q(false);
                        xze.f((bb5) objS5, r15, iic.a);
                        r15.e0(1050721428);
                        i16 = i4 & 7168;
                        if (i16 == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objS6 = r15.S();
                        if (z2) {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        } else {
                            objS6 = new t69(2, ma5Var3);
                            r15.o0(objS6);
                        }
                        r15.q(false);
                        i17 = i4;
                        fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                        iw2 iw2VarA17 = hw2.a(kjd.c, mm5.A1, r15, 0);
                        iB = cjf.b(r15);
                        gx8 gx8VarM17 = r15.m();
                        r08 r08Var17 = r08.b;
                        Modifier modifierF17 = gjf.f(r15, r08Var17);
                        m43.r.getClass();
                        f63Var = l43.b;
                        r15.i0();
                        if (r15.S) {
                            r15.l(f63Var);
                        } else {
                            r15.r0();
                        }
                        bjf.j(l43.f, r15, iw2VarA17);
                        bjf.j(l43.e, r15, gx8VarM17);
                        nrVar = l43.g;
                        if (r15.S) {
                            hh3.v(iB, r15, iB, nrVar);
                        } else {
                            hh3.v(iB, r15, iB, nrVar);
                        }
                        bjf.j(l43.d, r15, modifierF17);
                        r15.e0(1921668103);
                        if (z) {
                            r15.e0(1921669395);
                            if (i16 == 2048) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objS11 = r15.S();
                            if (z6) {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            } else {
                                objS11 = new t69(3, ma5Var3);
                                r15.o0(objS11);
                            }
                            r6 = 0;
                            r15.q(false);
                            BackButtonKt.BackButton((ma5) objS11, r15, 0);
                        } else {
                            r6 = 0;
                        }
                        r15.q(r6);
                        PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                        BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                        OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                        String strH17 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                        i6c i6cVarA17 = i6c.a(stytchTypography17.getCaption(), tcf.b(stytchTheme17.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                        r15.e0(1921688826);
                        objS7 = r15.S();
                        if (objS7 == j48Var) {
                            objS7 = new e53(y68Var, 9);
                            r15.o0(objS7);
                        }
                        r15.q(r6);
                        ?? r2114 = r15;
                        c5c.b(strH17, n5e.d(r08Var17, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA17, r2114, 0, 0, 65020);
                        r16 = r2114;
                        r16.q(true);
                        if (ResendableOTP$lambda$1(y68Var)) {
                            r16.e0(1050747740);
                            objS8 = r16.S();
                            if (objS8 == j48Var) {
                                objS8 = new e53(y68Var, 10);
                                r16.o0(objS8);
                            }
                            ma5 ma5Var111113 = (ma5) objS8;
                            r16.q(r6);
                            String strI11119 = j5f.i(r16, R.string.stytch_resend_code_title);
                            su styledText17 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                            String strI111110 = j5f.i(r16, R.string.stytch_button_cancel);
                            r16.e0(1050757404);
                            objS9 = r16.S();
                            if (objS9 == j48Var) {
                                objS9 = new e53(y68Var, 11);
                                r16.o0(objS9);
                            }
                            ma5 ma5Var111114 = (ma5) objS9;
                            r16.q(r6);
                            String strI111111 = j5f.i(r16, R.string.stytch_button_send_code);
                            r16.e0(1050761937);
                            if ((i17 & 458752) == 131072) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if ((i17 & 29360128) == 8388608) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4 | z3;
                            objS10 = r16.S();
                            if (z5) {
                                int i21111 = i15;
                                objS10 = new x62(ma5Var2, i21111, y58Var, y68Var, 3);
                                i18 = i21111;
                                r16.o0(objS10);
                            } else {
                                int i21112 = i15;
                                objS10 = new x62(ma5Var2, i21112, y58Var, y68Var, 3);
                                i18 = i21112;
                                r16.o0(objS10);
                            }
                            r16.q(false);
                            StytchAlertDialogKt.StytchAlertDialog(ma5Var111113, strI11119, styledText17, strI111110, ma5Var111114, strI111111, (ma5) objS10, r16, 24582, 0);
                            r17 = r16;
                        } else {
                            i18 = i15;
                            r17 = r16;
                        }
                        ma5 ma5Var111115 = ma5Var3;
                        str6 = str5;
                        ma5Var4 = ma5Var111115;
                        i19 = i18;
                        r18 = r17;
                    }
                    sm9VarU = r18.u();
                    if (sm9VarU != null) {
                        sm9VarU.d = new bb5() { // from class: ut9
                            @Override // defpackage.bb5
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj2).intValue();
                                return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                            }
                        };
                    }
                }
                i4 |= 1572864;
                str4 = str2;
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                    i13 = i;
                } else {
                    i13 = i;
                    if ((i2 & 12582912) == 0) {
                        if (qc5Var.e(i13)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme18 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography18 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var19 = qc5Var;
                        qc5Var19.o0(objS2);
                        r15 = qc5Var19;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar18 = new b(xze.n(r15));
                        r15.o0(bVar18);
                        objS4 = bVar18;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA18 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM18 = r15.m();
                    r08 r08Var18 = r08.b;
                    Modifier modifierF18 = gjf.f(r15, r08Var18);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA18);
                    bjf.j(l43.e, r15, gx8VarM18);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF18);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH18 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA18 = i6c.a(stytchTypography18.getCaption(), tcf.b(stytchTheme18.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r2115 = r15;
                    c5c.b(strH18, n5e.d(r08Var18, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA18, r2115, 0, 0, 65020);
                    r16 = r2115;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var111116 = (ma5) objS8;
                        r16.q(r6);
                        String strI111112 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText18 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI111113 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var111117 = (ma5) objS9;
                        r16.q(r6);
                        String strI111114 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i21113 = i15;
                            objS10 = new x62(ma5Var2, i21113, y58Var, y68Var, 3);
                            i18 = i21113;
                            r16.o0(objS10);
                        } else {
                            int i21114 = i15;
                            objS10 = new x62(ma5Var2, i21114, y58Var, y68Var, 3);
                            i18 = i21114;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var111116, strI111112, styledText18, strI111113, ma5Var111117, strI111114, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var111118 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var111118;
                    i19 = i18;
                    r18 = r17;
                } else {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme19 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography19 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var110 = qc5Var;
                        qc5Var110.o0(objS2);
                        r15 = qc5Var110;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar19 = new b(xze.n(r15));
                        r15.o0(bVar19);
                        objS4 = bVar19;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA19 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM19 = r15.m();
                    r08 r08Var19 = r08.b;
                    Modifier modifierF19 = gjf.f(r15, r08Var19);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA19);
                    bjf.j(l43.e, r15, gx8VarM19);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF19);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH19 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA19 = i6c.a(stytchTypography19.getCaption(), tcf.b(stytchTheme19.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r2116 = r15;
                    c5c.b(strH19, n5e.d(r08Var19, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA19, r2116, 0, 0, 65020);
                    r16 = r2116;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var111119 = (ma5) objS8;
                        r16.q(r6);
                        String strI111115 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText19 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI111116 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var1111110 = (ma5) objS9;
                        r16.q(r6);
                        String strI111117 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i21115 = i15;
                            objS10 = new x62(ma5Var2, i21115, y58Var, y68Var, 3);
                            i18 = i21115;
                            r16.o0(objS10);
                        } else {
                            int i21116 = i15;
                            objS10 = new x62(ma5Var2, i21116, y58Var, y68Var, 3);
                            i18 = i21116;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var111119, strI111115, styledText19, strI111116, ma5Var1111110, strI111117, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var1111111 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var1111111;
                    i19 = i18;
                    r18 = r17;
                }
                sm9VarU = r18.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: ut9
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 196608;
            i10 = i3 & 64;
            if (i10 != 0) {
                if ((1572864 & i2) == 0) {
                    str4 = str2;
                    if (qc5Var.g(str4)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                    i13 = i;
                } else {
                    i13 = i;
                    if ((i2 & 12582912) == 0) {
                        if (qc5Var.e(i13)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme110 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography110 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var111 = qc5Var;
                        qc5Var111.o0(objS2);
                        r15 = qc5Var111;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar110 = new b(xze.n(r15));
                        r15.o0(bVar110);
                        objS4 = bVar110;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA110 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM110 = r15.m();
                    r08 r08Var110 = r08.b;
                    Modifier modifierF110 = gjf.f(r15, r08Var110);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA110);
                    bjf.j(l43.e, r15, gx8VarM110);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF110);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH110 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA110 = i6c.a(stytchTypography110.getCaption(), tcf.b(stytchTheme110.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r2117 = r15;
                    c5c.b(strH110, n5e.d(r08Var110, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA110, r2117, 0, 0, 65020);
                    r16 = r2117;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var1111112 = (ma5) objS8;
                        r16.q(r6);
                        String strI111118 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText110 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI111119 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var1111113 = (ma5) objS9;
                        r16.q(r6);
                        String strI1111110 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i21117 = i15;
                            objS10 = new x62(ma5Var2, i21117, y58Var, y68Var, 3);
                            i18 = i21117;
                            r16.o0(objS10);
                        } else {
                            int i21118 = i15;
                            objS10 = new x62(ma5Var2, i21118, y58Var, y68Var, 3);
                            i18 = i21118;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var1111112, strI111118, styledText110, strI111119, ma5Var1111113, strI1111110, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var1111114 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var1111114;
                    i19 = i18;
                    r18 = r17;
                } else {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme111 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography111 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var112 = qc5Var;
                        qc5Var112.o0(objS2);
                        r15 = qc5Var112;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar111 = new b(xze.n(r15));
                        r15.o0(bVar111);
                        objS4 = bVar111;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA111 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM111 = r15.m();
                    r08 r08Var111 = r08.b;
                    Modifier modifierF111 = gjf.f(r15, r08Var111);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA111);
                    bjf.j(l43.e, r15, gx8VarM111);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF111);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH111 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA111 = i6c.a(stytchTypography111.getCaption(), tcf.b(stytchTheme111.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r2118 = r15;
                    c5c.b(strH111, n5e.d(r08Var111, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA111, r2118, 0, 0, 65020);
                    r16 = r2118;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var1111115 = (ma5) objS8;
                        r16.q(r6);
                        String strI1111111 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText111 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI1111112 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var1111116 = (ma5) objS9;
                        r16.q(r6);
                        String strI1111113 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i21119 = i15;
                            objS10 = new x62(ma5Var2, i21119, y58Var, y68Var, 3);
                            i18 = i21119;
                            r16.o0(objS10);
                        } else {
                            int i211110 = i15;
                            objS10 = new x62(ma5Var2, i211110, y58Var, y68Var, 3);
                            i18 = i211110;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var1111115, strI1111111, styledText111, strI1111112, ma5Var1111116, strI1111113, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var1111117 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var1111117;
                    i19 = i18;
                    r18 = r17;
                }
                sm9VarU = r18.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: ut9
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 1572864;
            str4 = str2;
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
                i13 = i;
            } else {
                i13 = i;
                if ((i2 & 12582912) == 0) {
                    if (qc5Var.e(i13)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
            }
            if ((i4 & 4793491) == 4793490) {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme112 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography112 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var113 = qc5Var;
                    qc5Var113.o0(objS2);
                    r15 = qc5Var113;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar112 = new b(xze.n(r15));
                    r15.o0(bVar112);
                    objS4 = bVar112;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA112 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM112 = r15.m();
                r08 r08Var112 = r08.b;
                Modifier modifierF112 = gjf.f(r15, r08Var112);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA112);
                bjf.j(l43.e, r15, gx8VarM112);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF112);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH112 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA112 = i6c.a(stytchTypography112.getCaption(), tcf.b(stytchTheme112.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r2119 = r15;
                c5c.b(strH112, n5e.d(r08Var112, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA112, r2119, 0, 0, 65020);
                r16 = r2119;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var1111118 = (ma5) objS8;
                    r16.q(r6);
                    String strI1111114 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText112 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI1111115 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var1111119 = (ma5) objS9;
                    r16.q(r6);
                    String strI1111116 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i211111 = i15;
                        objS10 = new x62(ma5Var2, i211111, y58Var, y68Var, 3);
                        i18 = i211111;
                        r16.o0(objS10);
                    } else {
                        int i211112 = i15;
                        objS10 = new x62(ma5Var2, i211112, y58Var, y68Var, 3);
                        i18 = i211112;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var1111118, strI1111114, styledText112, strI1111115, ma5Var1111119, strI1111116, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var11111110 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var11111110;
                i19 = i18;
                r18 = r17;
            } else {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme113 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography113 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var114 = qc5Var;
                    qc5Var114.o0(objS2);
                    r15 = qc5Var114;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar113 = new b(xze.n(r15));
                    r15.o0(bVar113);
                    objS4 = bVar113;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA113 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM113 = r15.m();
                r08 r08Var113 = r08.b;
                Modifier modifierF113 = gjf.f(r15, r08Var113);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA113);
                bjf.j(l43.e, r15, gx8VarM113);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF113);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH113 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA113 = i6c.a(stytchTypography113.getCaption(), tcf.b(stytchTheme113.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r21110 = r15;
                c5c.b(strH113, n5e.d(r08Var113, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA113, r21110, 0, 0, 65020);
                r16 = r21110;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var11111111 = (ma5) objS8;
                    r16.q(r6);
                    String strI1111117 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText113 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI1111118 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var11111112 = (ma5) objS9;
                    r16.q(r6);
                    String strI1111119 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i211113 = i15;
                        objS10 = new x62(ma5Var2, i211113, y58Var, y68Var, 3);
                        i18 = i211113;
                        r16.o0(objS10);
                    } else {
                        int i211114 = i15;
                        objS10 = new x62(ma5Var2, i211114, y58Var, y68Var, 3);
                        i18 = i211114;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var11111111, strI1111117, styledText113, strI1111118, ma5Var11111112, strI1111119, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var11111113 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var11111113;
                i19 = i18;
                r18 = r17;
            }
            sm9VarU = r18.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: ut9
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                    }
                };
            }
        }
        i4 |= 3072;
        ma5Var3 = ma5Var;
        if ((i3 & 16) != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            if (qc5Var.i(function1)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i4 |= i8;
        }
        if ((i3 & 32) != 0) {
            if ((i2 & 196608) == 0) {
                if (qc5Var.i(ma5Var2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            i10 = i3 & 64;
            if (i10 != 0) {
                if ((1572864 & i2) == 0) {
                    str4 = str2;
                    if (qc5Var.g(str4)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                    i13 = i;
                } else {
                    i13 = i;
                    if ((i2 & 12582912) == 0) {
                        if (qc5Var.e(i13)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i4 |= i14;
                    }
                }
                if ((i4 & 4793491) == 4793490) {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme114 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography114 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var115 = qc5Var;
                        qc5Var115.o0(objS2);
                        r15 = qc5Var115;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar114 = new b(xze.n(r15));
                        r15.o0(bVar114);
                        objS4 = bVar114;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA114 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM114 = r15.m();
                    r08 r08Var114 = r08.b;
                    Modifier modifierF114 = gjf.f(r15, r08Var114);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA114);
                    bjf.j(l43.e, r15, gx8VarM114);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF114);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH114 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA114 = i6c.a(stytchTypography114.getCaption(), tcf.b(stytchTheme114.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r21111 = r15;
                    c5c.b(strH114, n5e.d(r08Var114, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA114, r21111, 0, 0, 65020);
                    r16 = r21111;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var11111114 = (ma5) objS8;
                        r16.q(r6);
                        String strI11111110 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText114 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI11111111 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var11111115 = (ma5) objS9;
                        r16.q(r6);
                        String strI11111112 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i211115 = i15;
                            objS10 = new x62(ma5Var2, i211115, y58Var, y68Var, 3);
                            i18 = i211115;
                            r16.o0(objS10);
                        } else {
                            int i211116 = i15;
                            objS10 = new x62(ma5Var2, i211116, y58Var, y68Var, 3);
                            i18 = i211116;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var11111114, strI11111110, styledText114, strI11111111, ma5Var11111115, strI11111112, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var11111116 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var11111116;
                    i19 = i18;
                    r18 = r17;
                } else {
                    if (i6 != 0) {
                        ma5Var3 = null;
                    }
                    if (i10 != 0) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    if (i12 != 0) {
                        i15 = 2;
                    } else {
                        i15 = i13;
                    }
                    StytchTheme stytchTheme115 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    StytchTypography stytchTypography115 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    qc5Var.e0(1050701154);
                    objS = qc5Var.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(Boolean.FALSE);
                        qc5Var.o0(objS);
                    }
                    y68Var = (y68) objS;
                    qc5Var.q(false);
                    qc5Var.e0(1050703195);
                    objS2 = qc5Var.S();
                    r15 = qc5Var;
                    if (objS2 == j48Var) {
                        objS2 = j.d(((long) i15) * 60);
                        qc5 qc5Var116 = qc5Var;
                        qc5Var116.o0(objS2);
                        r15 = qc5Var116;
                    }
                    y58Var = (y58) objS2;
                    r15.q(false);
                    r15.e0(1050706231);
                    objS3 = r15.S();
                    if (objS3 == j48Var) {
                        objS3 = j.f(i15 + ":00");
                        r15.o0(objS3);
                    }
                    y68Var2 = (y68) objS3;
                    r15.q(false);
                    objS4 = r15.S();
                    if (objS4 == j48Var) {
                        b bVar115 = new b(xze.n(r15));
                        r15.o0(bVar115);
                        objS4 = bVar115;
                    }
                    xh3Var = ((b) objS4).a;
                    context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                    r15.e0(1050711882);
                    zI = r15.i(xh3Var);
                    objS5 = r15.S();
                    if (zI) {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    } else {
                        objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                        r15.o0(objS5);
                    }
                    r15.q(false);
                    xze.f((bb5) objS5, r15, iic.a);
                    r15.e0(1050721428);
                    i16 = i4 & 7168;
                    if (i16 == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objS6 = r15.S();
                    if (z2) {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    } else {
                        objS6 = new t69(2, ma5Var3);
                        r15.o0(objS6);
                    }
                    r15.q(false);
                    i17 = i4;
                    fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                    iw2 iw2VarA115 = hw2.a(kjd.c, mm5.A1, r15, 0);
                    iB = cjf.b(r15);
                    gx8 gx8VarM115 = r15.m();
                    r08 r08Var115 = r08.b;
                    Modifier modifierF115 = gjf.f(r15, r08Var115);
                    m43.r.getClass();
                    f63Var = l43.b;
                    r15.i0();
                    if (r15.S) {
                        r15.l(f63Var);
                    } else {
                        r15.r0();
                    }
                    bjf.j(l43.f, r15, iw2VarA115);
                    bjf.j(l43.e, r15, gx8VarM115);
                    nrVar = l43.g;
                    if (r15.S) {
                        hh3.v(iB, r15, iB, nrVar);
                    } else {
                        hh3.v(iB, r15, iB, nrVar);
                    }
                    bjf.j(l43.d, r15, modifierF115);
                    r15.e0(1921668103);
                    if (z) {
                        r15.e0(1921669395);
                        if (i16 == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objS11 = r15.S();
                        if (z6) {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        } else {
                            objS11 = new t69(3, ma5Var3);
                            r15.o0(objS11);
                        }
                        r6 = 0;
                        r15.q(false);
                        BackButtonKt.BackButton((ma5) objS11, r15, 0);
                    } else {
                        r6 = 0;
                    }
                    r15.q(r6);
                    PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                    BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                    OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                    String strH115 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                    i6c i6cVarA115 = i6c.a(stytchTypography115.getCaption(), tcf.b(stytchTheme115.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                    r15.e0(1921688826);
                    objS7 = r15.S();
                    if (objS7 == j48Var) {
                        objS7 = new e53(y68Var, 9);
                        r15.o0(objS7);
                    }
                    r15.q(r6);
                    ?? r21112 = r15;
                    c5c.b(strH115, n5e.d(r08Var115, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA115, r21112, 0, 0, 65020);
                    r16 = r21112;
                    r16.q(true);
                    if (ResendableOTP$lambda$1(y68Var)) {
                        r16.e0(1050747740);
                        objS8 = r16.S();
                        if (objS8 == j48Var) {
                            objS8 = new e53(y68Var, 10);
                            r16.o0(objS8);
                        }
                        ma5 ma5Var11111117 = (ma5) objS8;
                        r16.q(r6);
                        String strI11111113 = j5f.i(r16, R.string.stytch_resend_code_title);
                        su styledText115 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                        String strI11111114 = j5f.i(r16, R.string.stytch_button_cancel);
                        r16.e0(1050757404);
                        objS9 = r16.S();
                        if (objS9 == j48Var) {
                            objS9 = new e53(y68Var, 11);
                            r16.o0(objS9);
                        }
                        ma5 ma5Var11111118 = (ma5) objS9;
                        r16.q(r6);
                        String strI11111115 = j5f.i(r16, R.string.stytch_button_send_code);
                        r16.e0(1050761937);
                        if ((i17 & 458752) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i17 & 29360128) == 8388608) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        z5 = z4 | z3;
                        objS10 = r16.S();
                        if (z5) {
                            int i211117 = i15;
                            objS10 = new x62(ma5Var2, i211117, y58Var, y68Var, 3);
                            i18 = i211117;
                            r16.o0(objS10);
                        } else {
                            int i211118 = i15;
                            objS10 = new x62(ma5Var2, i211118, y58Var, y68Var, 3);
                            i18 = i211118;
                            r16.o0(objS10);
                        }
                        r16.q(false);
                        StytchAlertDialogKt.StytchAlertDialog(ma5Var11111117, strI11111113, styledText115, strI11111114, ma5Var11111118, strI11111115, (ma5) objS10, r16, 24582, 0);
                        r17 = r16;
                    } else {
                        i18 = i15;
                        r17 = r16;
                    }
                    ma5 ma5Var11111119 = ma5Var3;
                    str6 = str5;
                    ma5Var4 = ma5Var11111119;
                    i19 = i18;
                    r18 = r17;
                }
                sm9VarU = r18.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: ut9
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            int iIntValue = ((Integer) obj2).intValue();
                            return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                        }
                    };
                }
            }
            i4 |= 1572864;
            str4 = str2;
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
                i13 = i;
            } else {
                i13 = i;
                if ((i2 & 12582912) == 0) {
                    if (qc5Var.e(i13)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
            }
            if ((i4 & 4793491) == 4793490) {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme116 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography116 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var117 = qc5Var;
                    qc5Var117.o0(objS2);
                    r15 = qc5Var117;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar116 = new b(xze.n(r15));
                    r15.o0(bVar116);
                    objS4 = bVar116;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA116 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM116 = r15.m();
                r08 r08Var116 = r08.b;
                Modifier modifierF116 = gjf.f(r15, r08Var116);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA116);
                bjf.j(l43.e, r15, gx8VarM116);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF116);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH116 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA116 = i6c.a(stytchTypography116.getCaption(), tcf.b(stytchTheme116.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r21113 = r15;
                c5c.b(strH116, n5e.d(r08Var116, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA116, r21113, 0, 0, 65020);
                r16 = r21113;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var111111110 = (ma5) objS8;
                    r16.q(r6);
                    String strI11111116 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText116 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI11111117 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var111111111 = (ma5) objS9;
                    r16.q(r6);
                    String strI11111118 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i211119 = i15;
                        objS10 = new x62(ma5Var2, i211119, y58Var, y68Var, 3);
                        i18 = i211119;
                        r16.o0(objS10);
                    } else {
                        int i2111110 = i15;
                        objS10 = new x62(ma5Var2, i2111110, y58Var, y68Var, 3);
                        i18 = i2111110;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var111111110, strI11111116, styledText116, strI11111117, ma5Var111111111, strI11111118, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var111111112 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var111111112;
                i19 = i18;
                r18 = r17;
            } else {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme117 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography117 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var118 = qc5Var;
                    qc5Var118.o0(objS2);
                    r15 = qc5Var118;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar117 = new b(xze.n(r15));
                    r15.o0(bVar117);
                    objS4 = bVar117;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA117 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM117 = r15.m();
                r08 r08Var117 = r08.b;
                Modifier modifierF117 = gjf.f(r15, r08Var117);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA117);
                bjf.j(l43.e, r15, gx8VarM117);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF117);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH117 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA117 = i6c.a(stytchTypography117.getCaption(), tcf.b(stytchTheme117.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r21114 = r15;
                c5c.b(strH117, n5e.d(r08Var117, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA117, r21114, 0, 0, 65020);
                r16 = r21114;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var111111113 = (ma5) objS8;
                    r16.q(r6);
                    String strI11111119 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText117 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI111111110 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var111111114 = (ma5) objS9;
                    r16.q(r6);
                    String strI111111111 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i2111111 = i15;
                        objS10 = new x62(ma5Var2, i2111111, y58Var, y68Var, 3);
                        i18 = i2111111;
                        r16.o0(objS10);
                    } else {
                        int i2111112 = i15;
                        objS10 = new x62(ma5Var2, i2111112, y58Var, y68Var, 3);
                        i18 = i2111112;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var111111113, strI11111119, styledText117, strI111111110, ma5Var111111114, strI111111111, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var111111115 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var111111115;
                i19 = i18;
                r18 = r17;
            }
            sm9VarU = r18.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: ut9
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                    }
                };
            }
        }
        i4 |= 196608;
        i10 = i3 & 64;
        if (i10 != 0) {
            if ((1572864 & i2) == 0) {
                str4 = str2;
                if (qc5Var.g(str4)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
                i13 = i;
            } else {
                i13 = i;
                if ((i2 & 12582912) == 0) {
                    if (qc5Var.e(i13)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i4 |= i14;
                }
            }
            if ((i4 & 4793491) == 4793490) {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme118 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography118 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var119 = qc5Var;
                    qc5Var119.o0(objS2);
                    r15 = qc5Var119;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar118 = new b(xze.n(r15));
                    r15.o0(bVar118);
                    objS4 = bVar118;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA118 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM118 = r15.m();
                r08 r08Var118 = r08.b;
                Modifier modifierF118 = gjf.f(r15, r08Var118);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA118);
                bjf.j(l43.e, r15, gx8VarM118);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF118);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH118 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA118 = i6c.a(stytchTypography118.getCaption(), tcf.b(stytchTheme118.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r21115 = r15;
                c5c.b(strH118, n5e.d(r08Var118, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA118, r21115, 0, 0, 65020);
                r16 = r21115;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var111111116 = (ma5) objS8;
                    r16.q(r6);
                    String strI111111112 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText118 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI111111113 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var111111117 = (ma5) objS9;
                    r16.q(r6);
                    String strI111111114 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i2111113 = i15;
                        objS10 = new x62(ma5Var2, i2111113, y58Var, y68Var, 3);
                        i18 = i2111113;
                        r16.o0(objS10);
                    } else {
                        int i2111114 = i15;
                        objS10 = new x62(ma5Var2, i2111114, y58Var, y68Var, 3);
                        i18 = i2111114;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var111111116, strI111111112, styledText118, strI111111113, ma5Var111111117, strI111111114, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var111111118 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var111111118;
                i19 = i18;
                r18 = r17;
            } else {
                if (i6 != 0) {
                    ma5Var3 = null;
                }
                if (i10 != 0) {
                    str5 = null;
                } else {
                    str5 = str4;
                }
                if (i12 != 0) {
                    i15 = 2;
                } else {
                    i15 = i13;
                }
                StytchTheme stytchTheme119 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                StytchTypography stytchTypography119 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                qc5Var.e0(1050701154);
                objS = qc5Var.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(Boolean.FALSE);
                    qc5Var.o0(objS);
                }
                y68Var = (y68) objS;
                qc5Var.q(false);
                qc5Var.e0(1050703195);
                objS2 = qc5Var.S();
                r15 = qc5Var;
                if (objS2 == j48Var) {
                    objS2 = j.d(((long) i15) * 60);
                    qc5 qc5Var1110 = qc5Var;
                    qc5Var1110.o0(objS2);
                    r15 = qc5Var1110;
                }
                y58Var = (y58) objS2;
                r15.q(false);
                r15.e0(1050706231);
                objS3 = r15.S();
                if (objS3 == j48Var) {
                    objS3 = j.f(i15 + ":00");
                    r15.o0(objS3);
                }
                y68Var2 = (y68) objS3;
                r15.q(false);
                objS4 = r15.S();
                if (objS4 == j48Var) {
                    b bVar119 = new b(xze.n(r15));
                    r15.o0(bVar119);
                    objS4 = bVar119;
                }
                xh3Var = ((b) objS4).a;
                context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
                r15.e0(1050711882);
                zI = r15.i(xh3Var);
                objS5 = r15.S();
                if (zI) {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                } else {
                    objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                    r15.o0(objS5);
                }
                r15.q(false);
                xze.f((bb5) objS5, r15, iic.a);
                r15.e0(1050721428);
                i16 = i4 & 7168;
                if (i16 == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objS6 = r15.S();
                if (z2) {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                } else {
                    objS6 = new t69(2, ma5Var3);
                    r15.o0(objS6);
                }
                r15.q(false);
                i17 = i4;
                fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
                iw2 iw2VarA119 = hw2.a(kjd.c, mm5.A1, r15, 0);
                iB = cjf.b(r15);
                gx8 gx8VarM119 = r15.m();
                r08 r08Var119 = r08.b;
                Modifier modifierF119 = gjf.f(r15, r08Var119);
                m43.r.getClass();
                f63Var = l43.b;
                r15.i0();
                if (r15.S) {
                    r15.l(f63Var);
                } else {
                    r15.r0();
                }
                bjf.j(l43.f, r15, iw2VarA119);
                bjf.j(l43.e, r15, gx8VarM119);
                nrVar = l43.g;
                if (r15.S) {
                    hh3.v(iB, r15, iB, nrVar);
                } else {
                    hh3.v(iB, r15, iB, nrVar);
                }
                bjf.j(l43.d, r15, modifierF119);
                r15.e0(1921668103);
                if (z) {
                    r15.e0(1921669395);
                    if (i16 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objS11 = r15.S();
                    if (z6) {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    } else {
                        objS11 = new t69(3, ma5Var3);
                        r15.o0(objS11);
                    }
                    r6 = 0;
                    r15.q(false);
                    BackButtonKt.BackButton((ma5) objS11, r15, 0);
                } else {
                    r6 = 0;
                }
                r15.q(r6);
                PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
                BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
                OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
                String strH119 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
                i6c i6cVarA119 = i6c.a(stytchTypography119.getCaption(), tcf.b(stytchTheme119.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
                r15.e0(1921688826);
                objS7 = r15.S();
                if (objS7 == j48Var) {
                    objS7 = new e53(y68Var, 9);
                    r15.o0(objS7);
                }
                r15.q(r6);
                ?? r21116 = r15;
                c5c.b(strH119, n5e.d(r08Var119, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA119, r21116, 0, 0, 65020);
                r16 = r21116;
                r16.q(true);
                if (ResendableOTP$lambda$1(y68Var)) {
                    r16.e0(1050747740);
                    objS8 = r16.S();
                    if (objS8 == j48Var) {
                        objS8 = new e53(y68Var, 10);
                        r16.o0(objS8);
                    }
                    ma5 ma5Var111111119 = (ma5) objS8;
                    r16.q(r6);
                    String strI111111115 = j5f.i(r16, R.string.stytch_resend_code_title);
                    su styledText119 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                    String strI111111116 = j5f.i(r16, R.string.stytch_button_cancel);
                    r16.e0(1050757404);
                    objS9 = r16.S();
                    if (objS9 == j48Var) {
                        objS9 = new e53(y68Var, 11);
                        r16.o0(objS9);
                    }
                    ma5 ma5Var1111111110 = (ma5) objS9;
                    r16.q(r6);
                    String strI111111117 = j5f.i(r16, R.string.stytch_button_send_code);
                    r16.e0(1050761937);
                    if ((i17 & 458752) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i17 & 29360128) == 8388608) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z4 | z3;
                    objS10 = r16.S();
                    if (z5) {
                        int i2111115 = i15;
                        objS10 = new x62(ma5Var2, i2111115, y58Var, y68Var, 3);
                        i18 = i2111115;
                        r16.o0(objS10);
                    } else {
                        int i2111116 = i15;
                        objS10 = new x62(ma5Var2, i2111116, y58Var, y68Var, 3);
                        i18 = i2111116;
                        r16.o0(objS10);
                    }
                    r16.q(false);
                    StytchAlertDialogKt.StytchAlertDialog(ma5Var111111119, strI111111115, styledText119, strI111111116, ma5Var1111111110, strI111111117, (ma5) objS10, r16, 24582, 0);
                    r17 = r16;
                } else {
                    i18 = i15;
                    r17 = r16;
                }
                ma5 ma5Var1111111111 = ma5Var3;
                str6 = str5;
                ma5Var4 = ma5Var1111111111;
                i19 = i18;
                r18 = r17;
            }
            sm9VarU = r18.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: ut9
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        int iIntValue = ((Integer) obj2).intValue();
                        return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                    }
                };
            }
        }
        i4 |= 1572864;
        str4 = str2;
        i12 = i3 & 128;
        if (i12 != 0) {
            i4 |= 12582912;
            i13 = i;
        } else {
            i13 = i;
            if ((i2 & 12582912) == 0) {
                if (qc5Var.e(i13)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i4 |= i14;
            }
        }
        if ((i4 & 4793491) == 4793490) {
            if (i6 != 0) {
                ma5Var3 = null;
            }
            if (i10 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i12 != 0) {
                i15 = 2;
            } else {
                i15 = i13;
            }
            StytchTheme stytchTheme1110 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography1110 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            qc5Var.e0(1050701154);
            objS = qc5Var.S();
            j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f(Boolean.FALSE);
                qc5Var.o0(objS);
            }
            y68Var = (y68) objS;
            qc5Var.q(false);
            qc5Var.e0(1050703195);
            objS2 = qc5Var.S();
            r15 = qc5Var;
            if (objS2 == j48Var) {
                objS2 = j.d(((long) i15) * 60);
                qc5 qc5Var1111 = qc5Var;
                qc5Var1111.o0(objS2);
                r15 = qc5Var1111;
            }
            y58Var = (y58) objS2;
            r15.q(false);
            r15.e0(1050706231);
            objS3 = r15.S();
            if (objS3 == j48Var) {
                objS3 = j.f(i15 + ":00");
                r15.o0(objS3);
            }
            y68Var2 = (y68) objS3;
            r15.q(false);
            objS4 = r15.S();
            if (objS4 == j48Var) {
                b bVar1110 = new b(xze.n(r15));
                r15.o0(bVar1110);
                objS4 = bVar1110;
            }
            xh3Var = ((b) objS4).a;
            context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
            r15.e0(1050711882);
            zI = r15.i(xh3Var);
            objS5 = r15.S();
            if (zI) {
                objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                r15.o0(objS5);
            } else {
                objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                r15.o0(objS5);
            }
            r15.q(false);
            xze.f((bb5) objS5, r15, iic.a);
            r15.e0(1050721428);
            i16 = i4 & 7168;
            if (i16 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS6 = r15.S();
            if (z2) {
                objS6 = new t69(2, ma5Var3);
                r15.o0(objS6);
            } else {
                objS6 = new t69(2, ma5Var3);
                r15.o0(objS6);
            }
            r15.q(false);
            i17 = i4;
            fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
            iw2 iw2VarA1110 = hw2.a(kjd.c, mm5.A1, r15, 0);
            iB = cjf.b(r15);
            gx8 gx8VarM1110 = r15.m();
            r08 r08Var1110 = r08.b;
            Modifier modifierF1110 = gjf.f(r15, r08Var1110);
            m43.r.getClass();
            f63Var = l43.b;
            r15.i0();
            if (r15.S) {
                r15.l(f63Var);
            } else {
                r15.r0();
            }
            bjf.j(l43.f, r15, iw2VarA1110);
            bjf.j(l43.e, r15, gx8VarM1110);
            nrVar = l43.g;
            if (r15.S) {
                hh3.v(iB, r15, iB, nrVar);
            } else {
                hh3.v(iB, r15, iB, nrVar);
            }
            bjf.j(l43.d, r15, modifierF1110);
            r15.e0(1921668103);
            if (z) {
                r15.e0(1921669395);
                if (i16 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objS11 = r15.S();
                if (z6) {
                    objS11 = new t69(3, ma5Var3);
                    r15.o0(objS11);
                } else {
                    objS11 = new t69(3, ma5Var3);
                    r15.o0(objS11);
                }
                r6 = 0;
                r15.q(false);
                BackButtonKt.BackButton((ma5) objS11, r15, 0);
            } else {
                r6 = 0;
            }
            r15.q(r6);
            PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
            BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
            OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
            String strH1110 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
            i6c i6cVarA1110 = i6c.a(stytchTypography1110.getCaption(), tcf.b(stytchTheme1110.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
            r15.e0(1921688826);
            objS7 = r15.S();
            if (objS7 == j48Var) {
                objS7 = new e53(y68Var, 9);
                r15.o0(objS7);
            }
            r15.q(r6);
            ?? r21117 = r15;
            c5c.b(strH1110, n5e.d(r08Var1110, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA1110, r21117, 0, 0, 65020);
            r16 = r21117;
            r16.q(true);
            if (ResendableOTP$lambda$1(y68Var)) {
                r16.e0(1050747740);
                objS8 = r16.S();
                if (objS8 == j48Var) {
                    objS8 = new e53(y68Var, 10);
                    r16.o0(objS8);
                }
                ma5 ma5Var1111111112 = (ma5) objS8;
                r16.q(r6);
                String strI111111118 = j5f.i(r16, R.string.stytch_resend_code_title);
                su styledText1110 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                String strI111111119 = j5f.i(r16, R.string.stytch_button_cancel);
                r16.e0(1050757404);
                objS9 = r16.S();
                if (objS9 == j48Var) {
                    objS9 = new e53(y68Var, 11);
                    r16.o0(objS9);
                }
                ma5 ma5Var1111111113 = (ma5) objS9;
                r16.q(r6);
                String strI1111111110 = j5f.i(r16, R.string.stytch_button_send_code);
                r16.e0(1050761937);
                if ((i17 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i17 & 29360128) == 8388608) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objS10 = r16.S();
                if (z5) {
                    int i2111117 = i15;
                    objS10 = new x62(ma5Var2, i2111117, y58Var, y68Var, 3);
                    i18 = i2111117;
                    r16.o0(objS10);
                } else {
                    int i2111118 = i15;
                    objS10 = new x62(ma5Var2, i2111118, y58Var, y68Var, 3);
                    i18 = i2111118;
                    r16.o0(objS10);
                }
                r16.q(false);
                StytchAlertDialogKt.StytchAlertDialog(ma5Var1111111112, strI111111118, styledText1110, strI111111119, ma5Var1111111113, strI1111111110, (ma5) objS10, r16, 24582, 0);
                r17 = r16;
            } else {
                i18 = i15;
                r17 = r16;
            }
            ma5 ma5Var1111111114 = ma5Var3;
            str6 = str5;
            ma5Var4 = ma5Var1111111114;
            i19 = i18;
            r18 = r17;
        } else {
            if (i6 != 0) {
                ma5Var3 = null;
            }
            if (i10 != 0) {
                str5 = null;
            } else {
                str5 = str4;
            }
            if (i12 != 0) {
                i15 = 2;
            } else {
                i15 = i13;
            }
            StytchTheme stytchTheme1111 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            StytchTypography stytchTypography1111 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            qc5Var.e0(1050701154);
            objS = qc5Var.S();
            j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f(Boolean.FALSE);
                qc5Var.o0(objS);
            }
            y68Var = (y68) objS;
            qc5Var.q(false);
            qc5Var.e0(1050703195);
            objS2 = qc5Var.S();
            r15 = qc5Var;
            if (objS2 == j48Var) {
                objS2 = j.d(((long) i15) * 60);
                qc5 qc5Var1112 = qc5Var;
                qc5Var1112.o0(objS2);
                r15 = qc5Var1112;
            }
            y58Var = (y58) objS2;
            r15.q(false);
            r15.e0(1050706231);
            objS3 = r15.S();
            if (objS3 == j48Var) {
                objS3 = j.f(i15 + ":00");
                r15.o0(objS3);
            }
            y68Var2 = (y68) objS3;
            r15.q(false);
            objS4 = r15.S();
            if (objS4 == j48Var) {
                b bVar1111 = new b(xze.n(r15));
                r15.o0(bVar1111);
                objS4 = bVar1111;
            }
            xh3Var = ((b) objS4).a;
            context = (Context) r15.k(AndroidCompositionLocals_androidKt.b);
            r15.e0(1050711882);
            zI = r15.i(xh3Var);
            objS5 = r15.S();
            if (zI) {
                objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                r15.o0(objS5);
            } else {
                objS5 = new ResendableOTPKt$ResendableOTP$1$1(xh3Var, y58Var, y68Var2, null);
                r15.o0(objS5);
            }
            r15.q(false);
            xze.f((bb5) objS5, r15, iic.a);
            r15.e0(1050721428);
            i16 = i4 & 7168;
            if (i16 == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            objS6 = r15.S();
            if (z2) {
                objS6 = new t69(2, ma5Var3);
                r15.o0(objS6);
            } else {
                objS6 = new t69(2, ma5Var3);
                r15.o0(objS6);
            }
            r15.q(false);
            i17 = i4;
            fte.a(z, (ma5) objS6, r15, (i4 >> 6) & 14, 0);
            iw2 iw2VarA1111 = hw2.a(kjd.c, mm5.A1, r15, 0);
            iB = cjf.b(r15);
            gx8 gx8VarM1111 = r15.m();
            r08 r08Var1111 = r08.b;
            Modifier modifierF1111 = gjf.f(r15, r08Var1111);
            m43.r.getClass();
            f63Var = l43.b;
            r15.i0();
            if (r15.S) {
                r15.l(f63Var);
            } else {
                r15.r0();
            }
            bjf.j(l43.f, r15, iw2VarA1111);
            bjf.j(l43.e, r15, gx8VarM1111);
            nrVar = l43.g;
            if (r15.S) {
                hh3.v(iB, r15, iB, nrVar);
            } else {
                hh3.v(iB, r15, iB, nrVar);
            }
            bjf.j(l43.d, r15, modifierF1111);
            r15.e0(1921668103);
            if (z) {
                r15.e0(1921669395);
                if (i16 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objS11 = r15.S();
                if (z6) {
                    objS11 = new t69(3, ma5Var3);
                    r15.o0(objS11);
                } else {
                    objS11 = new t69(3, ma5Var3);
                    r15.o0(objS11);
                }
                r6 = 0;
                r15.q(false);
                BackButtonKt.BackButton((ma5) objS11, r15, 0);
            } else {
                r6 = 0;
            }
            r15.q(r6);
            PageTitleKt.m114PageTitleY15OHEs(null, str3, 1, null, r15, (i17 << 3) & 112, 9);
            BodyTextKt.m108BodyTextY15OHEs((Modifier) null, StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_sent_confirmation, suVar), 0, (qv2) null, (Composer) r15, 0, 13);
            OTPEntryKt.OTPEntry(str5, function1, r15, ((i17 >> 18) & 14) | ((i17 >> 9) & 112), r6);
            String strH1111 = j5f.h(R.string.stytch_code_expiration_count_down, new Object[]{ResendableOTP$lambda$7(y68Var2)}, r15);
            i6c i6cVarA1111 = i6c.a(stytchTypography1111.getCaption(), tcf.b(stytchTheme1111.getSecondaryTextColor()), 0L, null, null, null, 0L, 0, 0L, null, null, 16777214);
            r15.e0(1921688826);
            objS7 = r15.S();
            if (objS7 == j48Var) {
                objS7 = new e53(y68Var, 9);
                r15.o0(objS7);
            }
            r15.q(r6);
            ?? r21118 = r15;
            c5c.b(strH1111, n5e.d(r08Var1111, (ma5) objS7), 0L, 0L, null, 0L, new c1c(5), 0L, 0, false, 0, 0, i6cVarA1111, r21118, 0, 0, 65020);
            r16 = r21118;
            r16.q(true);
            if (ResendableOTP$lambda$1(y68Var)) {
                r16.e0(1050747740);
                objS8 = r16.S();
                if (objS8 == j48Var) {
                    objS8 = new e53(y68Var, 10);
                    r16.o0(objS8);
                }
                ma5 ma5Var1111111115 = (ma5) objS8;
                r16.q(r6);
                String strI1111111111 = j5f.i(r16, R.string.stytch_resend_code_title);
                su styledText1111 = StringResourceStylerKt.getStyledText(context, R.string.stytch_passcode_resend_text, suVar);
                String strI1111111112 = j5f.i(r16, R.string.stytch_button_cancel);
                r16.e0(1050757404);
                objS9 = r16.S();
                if (objS9 == j48Var) {
                    objS9 = new e53(y68Var, 11);
                    r16.o0(objS9);
                }
                ma5 ma5Var1111111116 = (ma5) objS9;
                r16.q(r6);
                String strI1111111113 = j5f.i(r16, R.string.stytch_button_send_code);
                r16.e0(1050761937);
                if ((i17 & 458752) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i17 & 29360128) == 8388608) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z4 | z3;
                objS10 = r16.S();
                if (z5) {
                    int i2111119 = i15;
                    objS10 = new x62(ma5Var2, i2111119, y58Var, y68Var, 3);
                    i18 = i2111119;
                    r16.o0(objS10);
                } else {
                    int i21111110 = i15;
                    objS10 = new x62(ma5Var2, i21111110, y58Var, y68Var, 3);
                    i18 = i21111110;
                    r16.o0(objS10);
                }
                r16.q(false);
                StytchAlertDialogKt.StytchAlertDialog(ma5Var1111111115, strI1111111111, styledText1111, strI1111111112, ma5Var1111111116, strI1111111113, (ma5) objS10, r16, 24582, 0);
                r17 = r16;
            } else {
                i18 = i15;
                r17 = r16;
            }
            ma5 ma5Var1111111117 = ma5Var3;
            str6 = str5;
            ma5Var4 = ma5Var1111111117;
            i19 = i18;
            r18 = r17;
        }
        sm9VarU = r18.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: ut9
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return ResendableOTPKt.ResendableOTP$lambda$23(str, suVar, z, ma5Var4, function1, ma5Var2, str6, i19, i2, i3, (Composer) obj, iIntValue);
                }
            };
        }
    }

    private static final boolean ResendableOTP$lambda$1(y68 y68Var) {
        return ((Boolean) y68Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ResendableOTP$lambda$11$lambda$10(ma5 ma5Var) {
        if (ma5Var != null) {
            ma5Var.invoke();
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ResendableOTP$lambda$16$lambda$13$lambda$12(ma5 ma5Var) {
        if (ma5Var != null) {
            ma5Var.invoke();
        }
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ResendableOTP$lambda$16$lambda$15$lambda$14(y68 y68Var) {
        ResendableOTP$lambda$2(y68Var, true);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ResendableOTP$lambda$18$lambda$17(y68 y68Var) {
        ResendableOTP$lambda$2(y68Var, false);
        return iic.a;
    }

    private static final void ResendableOTP$lambda$2(y68 y68Var, boolean z) {
        y68Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ResendableOTP$lambda$20$lambda$19(y68 y68Var) {
        ResendableOTP$lambda$2(y68Var, false);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ResendableOTP$lambda$22$lambda$21(ma5 ma5Var, int i, y58 y58Var, y68 y68Var) {
        ma5Var.invoke();
        ResendableOTP$lambda$5(y58Var, ((long) i) * 60);
        ResendableOTP$lambda$2(y68Var, false);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic ResendableOTP$lambda$23(String str, su suVar, boolean z, ma5 ma5Var, Function1 function1, ma5 ma5Var2, String str2, int i, int i2, int i3, Composer composer, int i4) {
        ResendableOTP(str, suVar, z, ma5Var, function1, ma5Var2, str2, i, composer, bc3.h(i2 | 1), i3);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ResendableOTP$lambda$4(y58 y58Var) {
        return ((qbb) y58Var).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ResendableOTP$lambda$5(y58 y58Var, long j) {
        ((qbb) y58Var).m(j);
    }

    private static final String ResendableOTP$lambda$7(y68 y68Var) {
        return (String) y68Var.getValue();
    }
}
