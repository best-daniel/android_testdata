package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.kfc;
import defpackage.s3a;
import defpackage.s7c;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class TimeFieldParser extends SDPParser {
    public TimeFieldParser(String str) {
        this.lexer = new a27(str);
    }

    private long getTime() throws ParseException {
        try {
            String strO = this.lexer.o();
            if (strO.length() > 18) {
                strO = strO.substring(strO.length() - 18);
            }
            return Long.parseLong(strO);
        } catch (NumberFormatException unused) {
            throw this.lexer.k();
        }
    }

    public kfc getTypedTime(String str) {
        kfc kfcVar = new kfc();
        if (str.endsWith("d")) {
            kfcVar.c = "d";
            kfcVar.d = Integer.parseInt(str.replace('d', ' ').trim());
            return kfcVar;
        }
        if (str.endsWith("h")) {
            kfcVar.c = "h";
            kfcVar.d = Integer.parseInt(str.replace('h', ' ').trim());
            return kfcVar;
        }
        if (str.endsWith("m")) {
            kfcVar.c = "m";
            kfcVar.d = Integer.parseInt(str.replace('m', ' ').trim());
            return kfcVar;
        }
        kfcVar.c = "s";
        if (str.endsWith("s")) {
            kfcVar.d = Integer.parseInt(str.replace('s', ' ').trim());
            return kfcVar;
        }
        kfcVar.d = Integer.parseInt(str.trim());
        return kfcVar;
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return timeField();
    }

    public s7c timeField() throws ParseException {
        try {
            this.lexer.n(116);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            s7c s7cVar = new s7c();
            s7cVar.c = getTime();
            this.lexer.i();
            s7cVar.d = getTime();
            return s7cVar;
        } catch (Exception unused) {
            throw this.lexer.k();
        }
    }
}
