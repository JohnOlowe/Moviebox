package com.transsion.json;

import com.transsion.json.b.n;
import fm.a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* compiled from: source */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f1876a;

    /* renamed from: b  reason: collision with root package name */
    private String f1877b;

    /* renamed from: c  reason: collision with root package name */
    private final c f1878c;

    /* renamed from: d  reason: collision with root package name */
    private Class f1879d;

    /* renamed from: e  reason: collision with root package name */
    protected final Field f1880e;

    /* renamed from: f  reason: collision with root package name */
    protected Method f1881f;

    /* renamed from: g  reason: collision with root package name */
    protected Method f1882g;

    /* renamed from: h  reason: collision with root package name */
    protected final Map f1883h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    protected g f1884i = null;

    /* renamed from: j  reason: collision with root package name */
    protected g f1885j = null;

    /* renamed from: k  reason: collision with root package name */
    protected Boolean f1886k = null;

    public d(String str, c cVar) {
        this.f1877b = str;
        this.f1876a = str;
        this.f1878c = cVar;
        Field b11 = cVar.b(str);
        this.f1880e = b11;
        if (b11 != null) {
            Class cls = a.class;
            if (b11.isAnnotationPresent(cls)) {
                c((a) b11.getAnnotation(cls));
            }
        }
    }

    private void c(a aVar) {
        String str;
        g gVar;
        if (aVar.name().length() > 0) {
            str = aVar.name();
        } else {
            str = this.f1876a;
        }
        this.f1877b = str;
        g gVar2 = null;
        if (aVar.transformer() == n.class) {
            gVar = null;
        } else {
            gVar = new g(aVar.transformer());
        }
        this.f1884i = gVar;
        if (aVar.objectFactory() != o.class) {
            gVar2 = new g(aVar.objectFactory());
        }
        this.f1885j = gVar2;
        this.f1886k = Boolean.valueOf(aVar.include());
    }

    public Object a(Object obj) {
        try {
            Method i11 = i();
            if (i11 != null) {
                return i11.invoke(obj, (Object[]) null);
            }
            Field field = this.f1880e;
            if (field != null) {
                return field.get(obj);
            }
            return null;
        } catch (InvocationTargetException e11) {
            e = e11;
            throw new k("Error while reading property " + this.f1879d.getName() + "." + this.f1876a, e);
        } catch (IllegalAccessException e12) {
            e = e12;
            throw new k("Error while reading property " + this.f1879d.getName() + "." + this.f1876a, e);
        }
    }

    public String b() {
        return this.f1877b;
    }

    public void d(Method method) {
        Class cls = method.getParameterTypes()[0];
        if (this.f1879d == null) {
            this.f1879d = cls;
        }
        this.f1883h.put(cls, method);
        method.setAccessible(true);
    }

    public String e() {
        return this.f1876a;
    }

    public void f(Method method) {
        if (this.f1879d == null) {
            this.f1879d = method.getReturnType();
            this.f1881f = method;
            method.setAccessible(true);
        } else if (method.getReturnType().isAssignableFrom(this.f1879d)) {
            this.f1881f = method;
            method.setAccessible(true);
        }
        Method method2 = this.f1881f;
        if (method2 != null) {
            Class cls = a.class;
            if (method2.isAnnotationPresent(cls)) {
                c((a) this.f1881f.getAnnotation(cls));
            }
        }
    }

    public Field g() {
        return this.f1880e;
    }

    public Class h() {
        return this.f1879d;
    }

    public Method i() {
        if (this.f1881f != null || this.f1878c.e() == null || !this.f1878c.e().h(this.f1876a)) {
            return this.f1881f;
        }
        return this.f1878c.e().f(this.f1876a).i();
    }

    public n j() {
        g gVar = this.f1884i;
        if (gVar != null) {
            return (n) gVar.a();
        }
        return null;
    }

    public Method k() {
        if (this.f1882g == null) {
            Method method = (Method) this.f1883h.get(this.f1879d);
            this.f1882g = method;
            if (method == null && this.f1878c.e() != null && this.f1878c.e().h(this.f1876a)) {
                return this.f1878c.e().f(this.f1876a).k();
            }
        }
        return this.f1882g;
    }

    public Boolean l() {
        return this.f1886k;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (i() == null && k() == null && !Modifier.isPublic(this.f1880e.getModifiers())) {
            return true;
        }
        return false;
    }

    public Boolean n() {
        boolean z10;
        Field field;
        Method i11 = i();
        if ((i11 == null || Modifier.isStatic(i11.getModifiers())) && ((field = this.f1880e) == null || Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(this.f1880e.getModifiers()))) {
            z10 = false;
        } else {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    public Boolean o() {
        boolean z10;
        Field field = this.f1880e;
        if (field == null || !Modifier.isTransient(field.getModifiers())) {
            z10 = false;
        } else {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    public Boolean p() {
        boolean z10;
        Field field;
        if (k() != null || ((field = this.f1880e) != null && Modifier.isPublic(field.getModifiers()) && !Modifier.isTransient(this.f1880e.getModifiers()))) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public d(Field field, c cVar) {
        String name = field.getName();
        this.f1877b = name;
        this.f1876a = name;
        this.f1878c = cVar;
        this.f1880e = field;
        this.f1879d = field.getType();
        Class cls = a.class;
        if (field.isAnnotationPresent(cls)) {
            c((a) field.getAnnotation(cls));
        }
    }
}
