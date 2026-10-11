package com.transsion.json.b;

import com.transsion.json.c;
import com.transsion.json.d;
import com.transsion.json.f;
import com.transsion.json.h;
import com.transsion.json.q;
import com.transsion.json.u;
import java.util.Collection;

/* compiled from: source */
public class l extends a {
    public void a(Object obj) {
        Collection<d> collection;
        h b11 = b();
        q x10 = b11.x();
        f z10 = b11.z();
        try {
            if (!z10.contains(obj)) {
                b11.f(new f(z10));
                b11.z().add(obj);
                c a11 = c.a(c(obj));
                u H = b11.H();
                if (a11 != null) {
                    collection = a11.c();
                } else {
                    collection = null;
                }
                for (d dVar : collection) {
                    x10.a(dVar.e());
                    if (b11.n(dVar) && dVar.n().booleanValue()) {
                        Object a12 = dVar.a(obj);
                        if (!b11.z().contains(a12)) {
                            n a13 = b11.a(dVar, a12);
                            if (!(a13 instanceof g) || !((g) a13).a().booleanValue()) {
                                if (H.e()) {
                                    b11.E();
                                }
                                H.d();
                                b11.u(dVar.b());
                            }
                            H.b(dVar.b());
                            a13.a(a12);
                        }
                    }
                    x10.d();
                }
                b11.D();
                b11.f((f) b11.z().a());
                return;
            }
            u A = b().A();
            if (A != null) {
                A.a();
            }
        } catch (InstantiationException e11) {
            e11.printStackTrace();
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
        }
    }

    /* access modifiers changed from: protected */
    public Class c(Object obj) {
        return obj.getClass();
    }
}
