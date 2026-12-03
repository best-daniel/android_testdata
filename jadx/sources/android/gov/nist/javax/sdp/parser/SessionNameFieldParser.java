package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.s3a;
import defpackage.y0b;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class SessionNameFieldParser extends SDPParser {
    public SessionNameFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public static void main(String[] strArr) throws ParseException {
        String[] strArr2 = {"s=SDP Seminar \n", "s= Session SDP\n"};
        for (int i = 0; i < 2; i++) {
            System.out.println("encoded: ".concat(new SessionNameFieldParser(strArr2[i]).sessionNameField().b()));
        }
    }

    @Override // android.gov.nist.javax.sdp.parser.SDPParser
    public s3a parse() {
        return sessionNameField();
    }

    public y0b sessionNameField() throws ParseException {
        try {
            this.lexer.n(115);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            y0b y0bVar = new y0b();
            String strL = this.lexer.l();
            y0bVar.c = strL == null ? "" : strL.trim();
            return y0bVar;
        } catch (Exception unused) {
            throw this.lexer.k();
        }
    }
}
