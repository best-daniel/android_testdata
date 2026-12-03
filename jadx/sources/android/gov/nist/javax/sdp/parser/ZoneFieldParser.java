package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.b27;
import defpackage.f5d;
import defpackage.g5d;
import defpackage.kfc;
import defpackage.oua;
import defpackage.s3a;
import defpackage.u3a;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ZoneFieldParser extends SDPParser {
    public ZoneFieldParser(String str) {
        this.lexer = new a27(str);
    }

    public String getSign(String str) {
        return str.startsWith("-") ? "-" : "+";
    }

    public kfc getTypedTime(String str) {
        kfc kfcVar = new kfc();
        if (str.startsWith("-")) {
            str = str.replace('-', ' ');
        } else if (str.startsWith("+")) {
            str = str.replace('+', ' ');
        }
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
        return zoneField();
    }

    public g5d zoneField() throws ParseException {
        char cH;
        try {
            g5d g5dVar = new g5d();
            g5dVar.c = new u3a();
            this.lexer.n(122);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            while (this.lexer.c() && (cH = this.lexer.h(0)) != '\n' && cH != '\r') {
                f5d f5dVar = new f5d();
                this.lexer.n(4095);
                b27 b27Var = this.lexer;
                oua ouaVar = b27Var.d;
                b27Var.i();
                String strSubstring = ouaVar.b;
                if (strSubstring.length() > 18) {
                    strSubstring = strSubstring.substring(strSubstring.length() - 18);
                }
                f5dVar.c = Long.parseLong(strSubstring);
                this.lexer.n(4095);
                b27 b27Var2 = this.lexer;
                oua ouaVar2 = b27Var2.d;
                b27Var2.i();
                String sign = getSign(ouaVar2.b);
                kfc typedTime = getTypedTime(ouaVar2.b);
                f5dVar.d = sign;
                f5dVar.e = typedTime;
                g5dVar.c.add(f5dVar);
            }
            return g5dVar;
        } catch (Exception unused) {
            throw this.lexer.k();
        }
    }
}
