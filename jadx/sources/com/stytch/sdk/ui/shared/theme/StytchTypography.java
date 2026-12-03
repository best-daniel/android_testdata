package com.stytch.sdk.ui.shared.theme;

import com.stytch.sdk.R;
import defpackage.a65;
import defpackage.i6c;
import defpackage.oe9;
import defpackage.paf;
import defpackage.qg6;
import defpackage.qv2;
import defpackage.rg6;
import defpackage.w65;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchTypography {
    public static final int $stable = 0;
    private final i6c body;
    private final i6c body2;
    private final i6c buttonLabel;
    private final i6c caption;
    private final i6c labelText;
    private final i6c title;

    public StytchTypography(i6c i6cVar, i6c i6cVar2, i6c i6cVar3, i6c i6cVar4, i6c i6cVar5, i6c i6cVar6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        i6c i6cVar7;
        i6c i6cVar8;
        i6c i6cVar9;
        i6c i6cVar10;
        i6c i6cVar11;
        i6c i6cVar12;
        if ((i & 1) != 0) {
            List listAsList = Arrays.asList(qg6.c(R.font.ibm_plex_sans_regular));
            listAsList.getClass();
            a65 a65Var = new a65(listAsList);
            w65 w65Var = w65.d;
            i6cVar7 = new i6c(qv2.b, paf.e(24), w65Var, a65Var, null, 0L, null, 5, paf.e(30), null, null, 0, 16613336);
        } else {
            i6cVar7 = i6cVar;
        }
        if ((i & 2) != 0) {
            List listAsList2 = Arrays.asList(qg6.c(R.font.ibm_plex_sans_regular));
            listAsList2.getClass();
            a65 a65Var2 = new a65(listAsList2);
            w65 w65Var2 = w65.b;
            i6cVar8 = new i6c(qv2.b, paf.e(18), w65Var2, a65Var2, null, 0L, null, 5, paf.e(25), null, null, 0, 16613336);
        } else {
            i6cVar8 = i6cVar2;
        }
        if ((i & 4) != 0) {
            List listAsList3 = Arrays.asList(qg6.c(R.font.ibm_plex_sans_regular));
            listAsList3.getClass();
            a65 a65Var3 = new a65(listAsList3);
            w65 w65Var3 = w65.d;
            i6cVar9 = new i6c(qv2.b, paf.e(18), w65Var3, a65Var3, null, 0L, null, 3, paf.d(31.5d), null, null, 0, 16613336);
        } else {
            i6cVar9 = i6cVar3;
        }
        if ((i & 8) != 0) {
            List listAsList4 = Arrays.asList(qg6.c(R.font.ibm_plex_sans_regular));
            listAsList4.getClass();
            a65 a65Var4 = new a65(listAsList4);
            w65 w65Var4 = w65.b;
            i6cVar10 = new i6c(qv2.b, paf.e(16), w65Var4, a65Var4, null, 0L, null, 5, paf.e(20), null, null, 0, 16613336);
        } else {
            i6cVar10 = i6cVar4;
        }
        if ((i & 16) != 0) {
            List listAsList5 = Arrays.asList(qg6.c(R.font.roboto_regular));
            listAsList5.getClass();
            a65 a65Var5 = new a65(listAsList5);
            w65 w65Var5 = w65.c;
            i6cVar11 = new i6c(qv2.b, paf.e(14), w65Var5, a65Var5, null, paf.d(0.1d), null, 3, paf.e(20), null, null, 0, 16613208);
        } else {
            i6cVar11 = i6cVar5;
        }
        if ((i & 32) != 0) {
            List listAsList6 = Arrays.asList(qg6.c(R.font.roboto_regular));
            listAsList6.getClass();
            a65 a65Var6 = new a65(listAsList6);
            w65 w65Var6 = w65.b;
            i6cVar12 = new i6c(qv2.b, paf.e(12), w65Var6, a65Var6, null, 0L, null, 5, paf.e(16), null, null, 0, 16613336);
        } else {
            i6cVar12 = i6cVar6;
        }
        this(i6cVar7, i6cVar8, i6cVar9, i6cVar10, i6cVar11, i6cVar12);
    }

    public static /* synthetic */ StytchTypography copy$default(StytchTypography stytchTypography, i6c i6cVar, i6c i6cVar2, i6c i6cVar3, i6c i6cVar4, i6c i6cVar5, i6c i6cVar6, int i, Object obj) {
        if ((i & 1) != 0) {
            i6cVar = stytchTypography.title;
        }
        if ((i & 2) != 0) {
            i6cVar2 = stytchTypography.body;
        }
        if ((i & 4) != 0) {
            i6cVar3 = stytchTypography.buttonLabel;
        }
        if ((i & 8) != 0) {
            i6cVar4 = stytchTypography.caption;
        }
        if ((i & 16) != 0) {
            i6cVar5 = stytchTypography.body2;
        }
        if ((i & 32) != 0) {
            i6cVar6 = stytchTypography.labelText;
        }
        i6c i6cVar7 = i6cVar5;
        i6c i6cVar8 = i6cVar6;
        return stytchTypography.copy(i6cVar, i6cVar2, i6cVar3, i6cVar4, i6cVar7, i6cVar8);
    }

    public final i6c component1() {
        return this.title;
    }

    public final i6c component2() {
        return this.body;
    }

    public final i6c component3() {
        return this.buttonLabel;
    }

    public final i6c component4() {
        return this.caption;
    }

    public final i6c component5() {
        return this.body2;
    }

    public final i6c component6() {
        return this.labelText;
    }

    public final StytchTypography copy(i6c i6cVar, i6c i6cVar2, i6c i6cVar3, i6c i6cVar4, i6c i6cVar5, i6c i6cVar6) {
        i6cVar.getClass();
        i6cVar2.getClass();
        i6cVar3.getClass();
        i6cVar4.getClass();
        i6cVar5.getClass();
        i6cVar6.getClass();
        return new StytchTypography(i6cVar, i6cVar2, i6cVar3, i6cVar4, i6cVar5, i6cVar6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchTypography)) {
            return false;
        }
        StytchTypography stytchTypography = (StytchTypography) obj;
        return rg6.d(this.title, stytchTypography.title) && rg6.d(this.body, stytchTypography.body) && rg6.d(this.buttonLabel, stytchTypography.buttonLabel) && rg6.d(this.caption, stytchTypography.caption) && rg6.d(this.body2, stytchTypography.body2) && rg6.d(this.labelText, stytchTypography.labelText);
    }

    public final i6c getBody() {
        return this.body;
    }

    public final i6c getBody2() {
        return this.body2;
    }

    public final i6c getButtonLabel() {
        return this.buttonLabel;
    }

    public final i6c getCaption() {
        return this.caption;
    }

    public final i6c getLabelText() {
        return this.labelText;
    }

    public final i6c getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.labelText.hashCode() + oe9.f(this.body2, oe9.f(this.caption, oe9.f(this.buttonLabel, oe9.f(this.body, this.title.hashCode() * 31, 31), 31), 31), 31);
    }

    public String toString() {
        return "StytchTypography(title=" + this.title + ", body=" + this.body + ", buttonLabel=" + this.buttonLabel + ", caption=" + this.caption + ", body2=" + this.body2 + ", labelText=" + this.labelText + ")";
    }

    public StytchTypography(i6c i6cVar, i6c i6cVar2, i6c i6cVar3, i6c i6cVar4, i6c i6cVar5, i6c i6cVar6) {
        i6cVar.getClass();
        i6cVar2.getClass();
        i6cVar3.getClass();
        i6cVar4.getClass();
        i6cVar5.getClass();
        i6cVar6.getClass();
        this.title = i6cVar;
        this.body = i6cVar2;
        this.buttonLabel = i6cVar3;
        this.caption = i6cVar4;
        this.body2 = i6cVar5;
        this.labelText = i6cVar6;
    }

    public StytchTypography() {
        this(null, null, null, null, null, null, 63, null);
    }
}
