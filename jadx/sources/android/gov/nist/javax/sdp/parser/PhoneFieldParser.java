package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.dy8;
import defpackage.s3a;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class PhoneFieldParser extends SDPParser {
    public PhoneFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public String getDisplayName(String str) {
        try {
            int iIndexOf = str.indexOf("(");
            int iIndexOf2 = str.indexOf(")");
            if (iIndexOf != -1) {
                return str.substring(iIndexOf + 1, iIndexOf2);
            }
            int iIndexOf3 = str.indexOf("<");
            if (iIndexOf3 != -1) {
                return str.substring(0, iIndexOf3);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getPhoneNumber(String str) throws ParseException {
        try {
            int iIndexOf = str.indexOf("(");
            if (iIndexOf != -1) {
                return str.substring(0, iIndexOf).trim();
            }
            int iIndexOf2 = str.indexOf("<");
            return iIndexOf2 != -1 ? str.substring(iIndexOf2 + 1, str.indexOf(">")) : str.trim();
        } catch (Exception unused) {
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return phoneField();
    }

    public dy8 phoneField() throws ParseException {
        try {
            this.lexer.n(112);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            dy8 dy8Var = new dy8();
            String strL = this.lexer.l();
            dy8Var.c = getDisplayName(strL.trim());
            dy8Var.d = getPhoneNumber(strL);
            return dy8Var;
        } catch (Exception unused) {
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
    }
}
