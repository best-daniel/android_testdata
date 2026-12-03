package com.google.i18n.phonenumbers;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class NumberParseException extends Exception {
    public final int a;
    public final String b;

    public NumberParseException(int i, String str) {
        super(str);
        this.b = str;
        this.a = i;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Error type: ");
        int i = this.a;
        if (i == 1) {
            str = "INVALID_COUNTRY_CODE";
        } else if (i == 2) {
            str = "NOT_A_NUMBER";
        } else if (i == 3) {
            str = "TOO_SHORT_AFTER_IDD";
        } else if (i != 4) {
            str = i != 5 ? "null" : "TOO_LONG";
        } else {
            str = "TOO_SHORT_NSN";
        }
        sb.append(str);
        sb.append(". ");
        sb.append(this.b);
        return sb.toString();
    }
}
