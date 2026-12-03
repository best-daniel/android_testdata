package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.s3a;
import defpackage.sk4;
import defpackage.tk4;
import defpackage.wk4;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class EmailFieldParser extends SDPParser {
    public EmailFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public wk4 emailField() throws ParseException {
        try {
            this.lexer.n(101);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            wk4 wk4Var = new wk4();
            wk4Var.c = new tk4();
            tk4 tk4Var = new tk4();
            String strL = this.lexer.l();
            tk4Var.c = getDisplayName(strL.trim());
            tk4Var.d = getEmail(strL);
            wk4Var.c = tk4Var;
            return wk4Var;
        } catch (Exception unused) {
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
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

    public sk4 getEmail(String str) {
        sk4 sk4Var = new sk4();
        try {
            int iIndexOf = str.indexOf("(");
            if (iIndexOf != -1) {
                String strSubstring = str.substring(0, iIndexOf);
                int iIndexOf2 = strSubstring.indexOf("@");
                if (iIndexOf2 != -1) {
                    sk4Var.c = strSubstring.substring(0, iIndexOf2);
                    sk4Var.d = strSubstring.substring(iIndexOf2 + 1).trim();
                    return sk4Var;
                }
            } else {
                int iIndexOf3 = str.indexOf("<");
                int iIndexOf4 = str.indexOf(">");
                if (iIndexOf3 != -1) {
                    String strSubstring2 = str.substring(iIndexOf3 + 1, iIndexOf4);
                    int iIndexOf5 = strSubstring2.indexOf("@");
                    if (iIndexOf5 != -1) {
                        sk4Var.c = strSubstring2.substring(0, iIndexOf5);
                        sk4Var.d = strSubstring2.substring(iIndexOf5 + 1).trim();
                        return sk4Var;
                    }
                } else {
                    int iIndexOf6 = str.indexOf("@");
                    str.indexOf("\n");
                    if (iIndexOf6 != -1) {
                        sk4Var.c = str.substring(0, iIndexOf6);
                        sk4Var.d = str.substring(iIndexOf6 + 1).trim();
                    }
                }
            }
            return sk4Var;
        } catch (Exception e) {
            e.printStackTrace();
            return sk4Var;
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return emailField();
    }
}
