package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.b27;
import defpackage.is9;
import defpackage.kfc;
import defpackage.oua;
import defpackage.s3a;
import defpackage.u3a;
import java.text.ParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class RepeatFieldParser extends SDPParser {
    public RepeatFieldParser(String str) {
        this.lexer = new a27(str);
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
        return repeatField();
    }

    public is9 repeatField() throws ParseException {
        char cH;
        try {
            this.lexer.n(114);
            this.lexer.i();
            this.lexer.n(61);
            this.lexer.i();
            is9 is9Var = new is9();
            is9Var.e = new u3a();
            this.lexer.n(4095);
            b27 b27Var = this.lexer;
            oua ouaVar = b27Var.d;
            b27Var.i();
            is9Var.c = getTypedTime(ouaVar.b);
            this.lexer.n(4095);
            b27 b27Var2 = this.lexer;
            oua ouaVar2 = b27Var2.d;
            b27Var2.i();
            is9Var.d = getTypedTime(ouaVar2.b);
            while (this.lexer.c() && (cH = this.lexer.h(0)) != '\n' && cH != '\r') {
                this.lexer.n(4095);
                b27 b27Var3 = this.lexer;
                oua ouaVar3 = b27Var3.d;
                b27Var3.i();
                is9Var.e.add(getTypedTime(ouaVar3.b));
            }
            return is9Var;
        } catch (Exception unused) {
            throw this.lexer.k();
        }
    }
}
