package android.gov.nist.javax.sdp.parser;

import android.javax.sdp.SdpException;
import defpackage.a27;
import defpackage.b27;
import defpackage.en8;
import defpackage.kp5;
import defpackage.s3a;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class OriginFieldParser extends SDPParser {
    public OriginFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public static void main(String[] strArr) throws ParseException {
        String[] strArr2 = {"o=- 45ec4ba1.1 45ec4ba1 in ip4 10.1.80.200\r\n", "o=- 4322650003578 0 IN IP4 192.53.18.122\r\n", "o=4855 12345678901234567890 12345678901234567890 IN IP4 166.35.224.216\n", "o=mh/andley 2890844526 2890842807 IN IP4 126.16.64.4\n", "o=UserB 2890844527 2890844527 IN IP4 everywhere.com\n", "o=UserA 2890844526 2890844526 IN IP4 here.com\n", "o=IFAXTERMINAL01 2890844527 2890844527 IN IP4 ift.here.com\n", "o=GATEWAY1 2890844527 2890844527 IN IP4 gatewayone.wcom.com\n", "o=- 2890844527 2890844527 IN IP4 gatewayone.wcom.com\n"};
        for (int i = 0; i < 9; i++) {
            en8 en8VarOriginField = new OriginFieldParser(strArr2[i]).originField();
            System.out.println("toParse :" + strArr2[i]);
            System.out.println("encoded: ".concat(en8VarOriginField.b()));
        }
    }

    public en8 originField() throws ParseException {
        try {
            en8 en8Var = new en8();
            this.lexer.n(111);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            this.lexer.n(4093);
            b27 b27Var = this.lexer;
            String str = b27Var.d.b;
            if (str == null) {
                throw new SdpException("The user parameter is null");
            }
            en8Var.c = str;
            b27Var.i();
            this.lexer.n(4095);
            String strSubstring = this.lexer.d.b;
            try {
                en8Var.g = Long.toString(Long.parseLong(strSubstring));
            } catch (NumberFormatException unused) {
                if (strSubstring.length() > 18) {
                    strSubstring = strSubstring.substring(strSubstring.length() - 18);
                }
                en8Var.g = strSubstring;
            }
            this.lexer.i();
            this.lexer.n(4095);
            String strSubstring2 = this.lexer.d.b;
            try {
                en8Var.X = Long.toString(Long.parseLong(strSubstring2));
            } catch (NumberFormatException unused2) {
                if (strSubstring2.length() > 18) {
                    strSubstring2 = strSubstring2.substring(strSubstring2.length() - 18);
                }
                en8Var.X = strSubstring2;
            }
            this.lexer.i();
            this.lexer.n(4095);
            b27 b27Var2 = this.lexer;
            en8Var.d = b27Var2.d.b;
            b27Var2.i();
            this.lexer.n(4095);
            b27 b27Var3 = this.lexer;
            en8Var.e = b27Var3.d.b;
            b27Var3.i();
            en8Var.f = new kp5(this.lexer.l()).a();
            return en8Var;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ParseException(String.valueOf(this.lexer.a), this.lexer.c);
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return originField();
    }
}
