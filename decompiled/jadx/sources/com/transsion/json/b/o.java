package com.transsion.json.b;

/* compiled from: source */
public class o extends a {

    /* renamed from: a  reason: collision with root package name */
    protected final n f1867a;

    public o(n nVar) {
        this.f1867a = nVar;
    }

    public void a(Object obj) {
        b().t().addFirst(obj);
        this.f1867a.a(obj);
        b().t().removeFirst();
    }

    public Boolean a() {
        n nVar = this.f1867a;
        return Boolean.valueOf((nVar instanceof g) && ((g) nVar).a().booleanValue());
    }
}
