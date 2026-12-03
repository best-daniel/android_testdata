package com.stytch.sdk.ui.shared.components;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import com.stytch.sdk.ui.shared.theme.StytchTypography;
import defpackage.a2a;
import defpackage.bc3;
import defpackage.c5c;
import defpackage.i6c;
import defpackage.iic;
import defpackage.m8b;
import defpackage.ma5;
import defpackage.mze;
import defpackage.ph;
import defpackage.qc5;
import defpackage.r08;
import defpackage.sm9;
import defpackage.su;
import defpackage.tcf;
import defpackage.xse;
import java.util.ArrayList;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchTextButtonKt {
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void StytchTextButton(Modifier modifier, final su suVar, Integer num, ma5 ma5Var, Composer composer, int i, int i2) {
        Modifier modifier2;
        int i3;
        Integer num2;
        ma5 ma5Var2;
        int i4;
        Modifier modifierD;
        final Integer num3;
        Integer num4;
        sm9 sm9VarU;
        suVar.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(949169372);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (qc5Var.g(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= qc5Var.g(suVar) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                num2 = num;
                i3 |= qc5Var.g(num2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                if ((i & 3072) == 0) {
                    ma5Var2 = ma5Var;
                    if (qc5Var.i(ma5Var2)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                    i3 |= i4;
                }
                if ((i3 & 1171) == 1170 || !qc5Var.G()) {
                    if (i5 != 0) {
                        modifierD = m8b.d(r08.b, 1.0f);
                    } else {
                        modifierD = modifier2;
                    }
                    if (i6 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    final StytchTypography stytchTypography = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                    final StytchTheme stytchTheme = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                    ma5 ma5Var3 = ma5Var2;
                    Modifier modifier3 = modifierD;
                    mze.b(ma5Var3, modifier3, false, null, null, null, xse.k(-937307495, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchTextButtonKt.StytchTextButton.2
                        public final void invoke(a2a a2aVar, Composer composer2, int i7) {
                            a2aVar.getClass();
                            if ((i7 & 17) == 16) {
                                qc5 qc5Var2 = (qc5) composer2;
                                if (qc5Var2.G()) {
                                    qc5Var2.Y();
                                    return;
                                }
                            }
                            su suVar2 = suVar;
                            i6c buttonLabel = stytchTypography.getButtonLabel();
                            Integer num5 = num3;
                            c5c.c(suVar2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(buttonLabel, tcf.b(num5 != null ? num5.intValue() : stytchTheme.getPrimaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), composer2, 0, 131070);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return iic.a;
                        }
                    }, qc5Var), qc5Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 112), 508);
                    num4 = num3;
                    modifier2 = modifier3;
                } else {
                    qc5Var.Y();
                    num4 = num2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new ph((Object) modifier2, (Object) suVar, (Object) num4, ma5Var, i, i2, 5);
                }
            }
            i3 |= 3072;
            ma5Var2 = ma5Var;
            if ((i3 & 1171) == 1170) {
                if (i5 != 0) {
                    modifierD = m8b.d(r08.b, 1.0f);
                } else {
                    modifierD = modifier2;
                }
                if (i6 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                final StytchTypography stytchTypography2 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme2 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                ma5 ma5Var4 = ma5Var2;
                Modifier modifier4 = modifierD;
                mze.b(ma5Var4, modifier4, false, null, null, null, xse.k(-937307495, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchTextButtonKt.StytchTextButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i7) {
                        a2aVar.getClass();
                        if ((i7 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        su suVar2 = suVar;
                        i6c buttonLabel = stytchTypography2.getButtonLabel();
                        Integer num5 = num3;
                        c5c.c(suVar2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(buttonLabel, tcf.b(num5 != null ? num5.intValue() : stytchTheme2.getPrimaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), composer2, 0, 131070);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 112), 508);
                num4 = num3;
                modifier2 = modifier4;
            } else {
                if (i5 != 0) {
                    modifierD = m8b.d(r08.b, 1.0f);
                } else {
                    modifierD = modifier2;
                }
                if (i6 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                final StytchTypography stytchTypography3 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme3 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                ma5 ma5Var5 = ma5Var2;
                Modifier modifier5 = modifierD;
                mze.b(ma5Var5, modifier5, false, null, null, null, xse.k(-937307495, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchTextButtonKt.StytchTextButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i7) {
                        a2aVar.getClass();
                        if ((i7 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        su suVar2 = suVar;
                        i6c buttonLabel = stytchTypography3.getButtonLabel();
                        Integer num5 = num3;
                        c5c.c(suVar2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(buttonLabel, tcf.b(num5 != null ? num5.intValue() : stytchTheme3.getPrimaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), composer2, 0, 131070);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 112), 508);
                num4 = num3;
                modifier2 = modifier5;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new ph((Object) modifier2, (Object) suVar, (Object) num4, ma5Var, i, i2, 5);
            }
        }
        i3 |= 384;
        num2 = num;
        if ((i2 & 8) != 0) {
            if ((i & 3072) == 0) {
                ma5Var2 = ma5Var;
                if (qc5Var.i(ma5Var2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) == 1170) {
                if (i5 != 0) {
                    modifierD = m8b.d(r08.b, 1.0f);
                } else {
                    modifierD = modifier2;
                }
                if (i6 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                final StytchTypography stytchTypography4 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme4 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                ma5 ma5Var6 = ma5Var2;
                Modifier modifier6 = modifierD;
                mze.b(ma5Var6, modifier6, false, null, null, null, xse.k(-937307495, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchTextButtonKt.StytchTextButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i7) {
                        a2aVar.getClass();
                        if ((i7 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        su suVar2 = suVar;
                        i6c buttonLabel = stytchTypography4.getButtonLabel();
                        Integer num5 = num3;
                        c5c.c(suVar2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(buttonLabel, tcf.b(num5 != null ? num5.intValue() : stytchTheme4.getPrimaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), composer2, 0, 131070);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 112), 508);
                num4 = num3;
                modifier2 = modifier6;
            } else {
                if (i5 != 0) {
                    modifierD = m8b.d(r08.b, 1.0f);
                } else {
                    modifierD = modifier2;
                }
                if (i6 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                final StytchTypography stytchTypography5 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
                final StytchTheme stytchTheme5 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
                ma5 ma5Var7 = ma5Var2;
                Modifier modifier7 = modifierD;
                mze.b(ma5Var7, modifier7, false, null, null, null, xse.k(-937307495, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchTextButtonKt.StytchTextButton.2
                    public final void invoke(a2a a2aVar, Composer composer2, int i7) {
                        a2aVar.getClass();
                        if ((i7 & 17) == 16) {
                            qc5 qc5Var2 = (qc5) composer2;
                            if (qc5Var2.G()) {
                                qc5Var2.Y();
                                return;
                            }
                        }
                        su suVar2 = suVar;
                        i6c buttonLabel = stytchTypography5.getButtonLabel();
                        Integer num5 = num3;
                        c5c.c(suVar2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(buttonLabel, tcf.b(num5 != null ? num5.intValue() : stytchTheme5.getPrimaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), composer2, 0, 131070);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return iic.a;
                    }
                }, qc5Var), qc5Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 112), 508);
                num4 = num3;
                modifier2 = modifier7;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new ph((Object) modifier2, (Object) suVar, (Object) num4, ma5Var, i, i2, 5);
            }
        }
        i3 |= 3072;
        ma5Var2 = ma5Var;
        if ((i3 & 1171) == 1170) {
            if (i5 != 0) {
                modifierD = m8b.d(r08.b, 1.0f);
            } else {
                modifierD = modifier2;
            }
            if (i6 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            final StytchTypography stytchTypography6 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            final StytchTheme stytchTheme6 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            ma5 ma5Var8 = ma5Var2;
            Modifier modifier8 = modifierD;
            mze.b(ma5Var8, modifier8, false, null, null, null, xse.k(-937307495, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchTextButtonKt.StytchTextButton.2
                public final void invoke(a2a a2aVar, Composer composer2, int i7) {
                    a2aVar.getClass();
                    if ((i7 & 17) == 16) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    su suVar2 = suVar;
                    i6c buttonLabel = stytchTypography6.getButtonLabel();
                    Integer num5 = num3;
                    c5c.c(suVar2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(buttonLabel, tcf.b(num5 != null ? num5.intValue() : stytchTheme6.getPrimaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), composer2, 0, 131070);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 112), 508);
            num4 = num3;
            modifier2 = modifier8;
        } else {
            if (i5 != 0) {
                modifierD = m8b.d(r08.b, 1.0f);
            } else {
                modifierD = modifier2;
            }
            if (i6 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            final StytchTypography stytchTypography7 = (StytchTypography) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTypography());
            final StytchTheme stytchTheme7 = (StytchTheme) qc5Var.k(CompositionLocalProvidersKt.getLocalStytchTheme());
            ma5 ma5Var9 = ma5Var2;
            Modifier modifier9 = modifierD;
            mze.b(ma5Var9, modifier9, false, null, null, null, xse.k(-937307495, new Function3() { // from class: com.stytch.sdk.ui.shared.components.StytchTextButtonKt.StytchTextButton.2
                public final void invoke(a2a a2aVar, Composer composer2, int i7) {
                    a2aVar.getClass();
                    if ((i7 & 17) == 16) {
                        qc5 qc5Var2 = (qc5) composer2;
                        if (qc5Var2.G()) {
                            qc5Var2.Y();
                            return;
                        }
                    }
                    su suVar2 = suVar;
                    i6c buttonLabel = stytchTypography7.getButtonLabel();
                    Integer num5 = num3;
                    c5c.c(suVar2, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, i6c.a(buttonLabel, tcf.b(num5 != null ? num5.intValue() : stytchTheme7.getPrimaryTextColor()), 0L, null, null, null, 0L, 3, 0L, null, null, 16744446), composer2, 0, 131070);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    invoke((a2a) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return iic.a;
                }
            }, qc5Var), qc5Var, ((i3 >> 9) & 14) | 805306368 | ((i3 << 3) & 112), 508);
            num4 = num3;
            modifier2 = modifier9;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ph((Object) modifier2, (Object) suVar, (Object) num4, ma5Var, i, i2, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchTextButton$lambda$0(Modifier modifier, String str, Integer num, ma5 ma5Var, int i, int i2, Composer composer, int i3) {
        StytchTextButton(modifier, str, num, ma5Var, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic StytchTextButton$lambda$1(Modifier modifier, su suVar, Integer num, ma5 ma5Var, int i, int i2, Composer composer, int i3) {
        StytchTextButton(modifier, suVar, num, ma5Var, composer, bc3.h(i | 1), i2);
        return iic.a;
    }

    public static final void StytchTextButton(Modifier modifier, String str, Integer num, ma5 ma5Var, Composer composer, int i, int i2) {
        int i3;
        ma5 ma5Var2;
        Modifier modifier2;
        Integer num2;
        str.getClass();
        ma5Var.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1425207610);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (qc5Var.g(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= qc5Var.g(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= qc5Var.g(num) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
            ma5Var2 = ma5Var;
        } else {
            ma5Var2 = ma5Var;
            if ((i & 3072) == 0) {
                i3 |= qc5Var.i(ma5Var2) ? 2048 : 1024;
            }
        }
        if ((i3 & 1171) == 1170 && qc5Var.G()) {
            qc5Var.Y();
            modifier2 = modifier;
            num2 = num;
        } else {
            if (i4 != 0) {
                modifier = m8b.d(r08.b, 1.0f);
            }
            Modifier modifier3 = modifier;
            Integer num3 = i5 != 0 ? null : num;
            StytchTextButton(modifier3, new su(6, str, (ArrayList) null), num3, ma5Var2, qc5Var, i3 & 8078, 0);
            modifier2 = modifier3;
            num2 = num3;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new ph((Object) modifier2, (Object) str, (Object) num2, ma5Var, i, i2, 6);
        }
    }
}
