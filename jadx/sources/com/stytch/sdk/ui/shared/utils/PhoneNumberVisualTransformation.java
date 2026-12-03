package com.stytch.sdk.ui.shared.utils;

import android.telephony.PhoneNumberUtils;
import android.text.Selection;
import defpackage.ch0;
import defpackage.d50;
import defpackage.gy8;
import defpackage.ih1;
import defpackage.jv2;
import defpackage.qh8;
import defpackage.rcc;
import defpackage.rg6;
import defpackage.su;
import defpackage.yuc;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PhoneNumberVisualTransformation implements yuc {
    public static final int $stable = 0;
    private final d50 phoneNumberFormatter;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Transformation {
        private final String formatted;
        private final List<Integer> originalToTransformed;
        private final List<Integer> transformedToOriginal;

        public Transformation(String str, List<Integer> list, List<Integer> list2) {
            list.getClass();
            list2.getClass();
            this.formatted = str;
            this.originalToTransformed = list;
            this.transformedToOriginal = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Transformation copy$default(Transformation transformation, String str, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = transformation.formatted;
            }
            if ((i & 2) != 0) {
                list = transformation.originalToTransformed;
            }
            if ((i & 4) != 0) {
                list2 = transformation.transformedToOriginal;
            }
            return transformation.copy(str, list, list2);
        }

        public final String component1() {
            return this.formatted;
        }

        public final List<Integer> component2() {
            return this.originalToTransformed;
        }

        public final List<Integer> component3() {
            return this.transformedToOriginal;
        }

        public final Transformation copy(String str, List<Integer> list, List<Integer> list2) {
            list.getClass();
            list2.getClass();
            return new Transformation(str, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Transformation)) {
                return false;
            }
            Transformation transformation = (Transformation) obj;
            return rg6.d(this.formatted, transformation.formatted) && rg6.d(this.originalToTransformed, transformation.originalToTransformed) && rg6.d(this.transformedToOriginal, transformation.transformedToOriginal);
        }

        public final String getFormatted() {
            return this.formatted;
        }

        public final List<Integer> getOriginalToTransformed() {
            return this.originalToTransformed;
        }

        public final List<Integer> getTransformedToOriginal() {
            return this.transformedToOriginal;
        }

        public int hashCode() {
            String str = this.formatted;
            return this.transformedToOriginal.hashCode() + ch0.b((str == null ? 0 : str.hashCode()) * 31, 31, this.originalToTransformed);
        }

        public String toString() {
            String str = this.formatted;
            List<Integer> list = this.originalToTransformed;
            List<Integer> list2 = this.transformedToOriginal;
            StringBuilder sb = new StringBuilder("Transformation(formatted=");
            sb.append(str);
            sb.append(", originalToTransformed=");
            sb.append(list);
            sb.append(", transformedToOriginal=");
            return ih1.k(sb, list2, ")");
        }
    }

    public PhoneNumberVisualTransformation(String str) {
        str.getClass();
        gy8.e();
        this.phoneNumberFormatter = new d50(str);
    }

    private final String getFormattedNumber(char c, boolean z) {
        d50 d50Var = this.phoneNumberFormatter;
        return z ? d50Var.i(c, true) : d50Var.i(c, false);
    }

    private final Transformation reformat(CharSequence charSequence, int i) {
        d50 d50Var = this.phoneNumberFormatter;
        d50Var.getClass();
        d50Var.c.setLength(0);
        d50Var.d.setLength(0);
        d50Var.a.setLength(0);
        d50Var.m = 0;
        d50Var.b = "";
        d50Var.n.setLength(0);
        d50Var.p = "";
        d50Var.q.setLength(0);
        d50Var.e = true;
        d50Var.f = false;
        d50Var.g = false;
        d50Var.h = false;
        d50Var.r.clear();
        d50Var.o = false;
        if (!d50Var.l.equals(d50Var.k)) {
            d50Var.l = d50Var.f(d50Var.j);
        }
        int i2 = i - 1;
        String formattedNumber = null;
        int i3 = 0;
        char c = 0;
        int i4 = 0;
        boolean z = false;
        while (i3 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i3);
            int i5 = i4 + 1;
            if (PhoneNumberUtils.isNonSeparator(cCharAt)) {
                if (c != 0) {
                    formattedNumber = getFormattedNumber(c, z);
                    z = false;
                }
                c = cCharAt;
            }
            if (i4 == i2) {
                z = true;
            }
            i3++;
            i4 = i5;
        }
        if (c != 0) {
            formattedNumber = getFormattedNumber(c, z);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (formattedNumber != null) {
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i6 < formattedNumber.length()) {
                int i9 = i7 + 1;
                if (PhoneNumberUtils.isNonSeparator(formattedNumber.charAt(i6))) {
                    arrayList.add(Integer.valueOf(i7));
                } else {
                    i8++;
                }
                arrayList2.add(Integer.valueOf(Math.max(i7 - i8, 0)));
                i6++;
                i7 = i9;
            }
        }
        Integer num = (Integer) jv2.Y(arrayList);
        arrayList.add(Integer.valueOf(num != null ? num.intValue() + 1 : 0));
        Integer num2 = (Integer) jv2.Y(arrayList2);
        arrayList2.add(Integer.valueOf(num2 != null ? num2.intValue() + 1 : 0));
        return new Transformation(formattedNumber, arrayList, arrayList2);
    }

    @Override // defpackage.yuc
    public rcc filter(su suVar) {
        suVar.getClass();
        final Transformation transformationReformat = reformat(suVar, Selection.getSelectionEnd(suVar));
        String formatted = transformationReformat.getFormatted();
        if (formatted == null) {
            formatted = "";
        }
        return new rcc(new su(6, formatted, (ArrayList) null), new qh8() { // from class: com.stytch.sdk.ui.shared.utils.PhoneNumberVisualTransformation.filter.1
            @Override // defpackage.qh8
            public int originalToTransformed(int i) {
                return Math.max(transformationReformat.getOriginalToTransformed().get(i).intValue(), 0);
            }

            @Override // defpackage.qh8
            public int transformedToOriginal(int i) {
                return Math.max(transformationReformat.getTransformedToOriginal().get(i).intValue(), 0);
            }
        });
    }
}
