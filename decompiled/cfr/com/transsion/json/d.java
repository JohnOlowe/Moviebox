/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.b.n;
import com.transsion.json.c;
import com.transsion.json.g;
import com.transsion.json.k;
import com.transsion.json.o;
import fm.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

public class d {
    private final String a;
    private String b;
    private final c c;
    private Class d;
    protected final Field e;
    protected Method f;
    protected Method g;
    protected final Map h;
    protected g i;
    protected g j;
    protected Boolean k;

    public d(String object, c object2) {
        HashMap hashMap;
        this.h = hashMap = new HashMap();
        boolean bl = false;
        hashMap = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.b = object;
        this.a = object;
        this.c = object2;
        this.e = object = ((c)object2).b((String)object);
        if (object != null && (bl = ((Field)object).isAnnotationPresent((Class<? extends Annotation>)(object2 = a.class)))) {
            object = (a)((Field)object).getAnnotation(object2);
            this.c((a)object);
        }
    }

    public d(Field object, c clazz) {
        Object object2 = new HashMap();
        this.h = object2;
        this.i = null;
        this.j = null;
        this.k = null;
        this.b = object2 = ((Field)object).getName();
        this.a = object2;
        this.c = clazz;
        this.e = object;
        clazz = ((Field)object).getType();
        this.d = clazz;
        clazz = a.class;
        boolean bl = ((Field)object).isAnnotationPresent(clazz);
        if (bl) {
            object = ((Field)object).getAnnotation(clazz);
            this.c((a)object);
        }
    }

    private void c(a object) {
        Object object2 = object.name();
        int n8 = ((String)object2).length();
        object2 = n8 > 0 ? object.name() : this.a;
        this.b = object2;
        object2 = object.transformer();
        Class<o> clazz = n.class;
        g g9 = null;
        if (object2 == clazz) {
            n8 = 0;
            object2 = null;
        } else {
            clazz = object.transformer();
            object2 = new g(clazz);
        }
        this.i = object2;
        object2 = object.objectFactory();
        clazz = o.class;
        if (object2 != clazz) {
            object2 = object.objectFactory();
            g9 = new g((Class)object2);
        }
        this.j = g9;
        this.k = object = Boolean.valueOf(object.include());
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object a(Object object) {
        void var1_4;
        block5: {
            AccessibleObject accessibleObject;
            try {
                accessibleObject = this.i();
                Object var3_7 = null;
                if (accessibleObject != null) {
                    return ((Method)accessibleObject).invoke(object, null);
                }
            }
            catch (IllegalAccessException illegalAccessException) {
                break block5;
            }
            catch (InvocationTargetException invocationTargetException) {
                break block5;
            }
            accessibleObject = this.e;
            if (accessibleObject != null) {
                return ((Field)accessibleObject).get(object);
            }
            return null;
        }
        CharSequence charSequence = new StringBuilder();
        charSequence.append("Error while reading property ");
        String string2 = this.d.getName();
        charSequence.append(string2);
        charSequence.append(".");
        string2 = this.a;
        charSequence.append(string2);
        charSequence = charSequence.toString();
        k k8 = new k((String)charSequence, (Throwable)var1_4);
        throw k8;
    }

    public String b() {
        return this.b;
    }

    public void d(Method method) {
        Class<?> clazz = method.getParameterTypes()[0];
        Class clazz2 = this.d;
        if (clazz2 == null) {
            this.d = clazz;
        }
        this.h.put(clazz, method);
        method.setAccessible(true);
    }

    public String e() {
        return this.a;
    }

    public void f(Method object) {
        boolean bl;
        Class<Object> clazz = this.d;
        boolean bl2 = true;
        if (clazz == null) {
            this.d = clazz = ((Method)object).getReturnType();
            this.f = object;
            ((AccessibleObject)object).setAccessible(bl2);
        } else {
            Class clazz2;
            clazz = ((Method)object).getReturnType();
            boolean bl3 = clazz.isAssignableFrom(clazz2 = this.d);
            if (bl3) {
                this.f = object;
                ((AccessibleObject)object).setAccessible(bl2);
            }
        }
        object = this.f;
        if (object != null && (bl = ((AccessibleObject)object).isAnnotationPresent(clazz = a.class))) {
            object = (a)this.f.getAnnotation(clazz);
            this.c((a)object);
        }
    }

    public Field g() {
        return this.e;
    }

    public Class h() {
        return this.d;
    }

    public Method i() {
        String string2;
        boolean bl;
        Object object = this.f;
        if (object == null && (object = this.c.e()) != null && (bl = ((c)(object = this.c.e())).h(string2 = this.a))) {
            object = this.c.e();
            string2 = this.a;
            return ((c)object).f(string2).i();
        }
        return this.f;
    }

    public n j() {
        Object object = this.i;
        object = object != null ? (n)((g)object).a() : null;
        return object;
    }

    public Method k() {
        Object object = this.g;
        if (object == null) {
            boolean bl;
            object = this.h;
            Object object2 = this.d;
            this.g = object = (Method)object.get(object2);
            if (object == null && (object = this.c.e()) != null && (bl = ((c)(object = this.c.e())).h((String)(object2 = this.a)))) {
                object = this.c.e();
                object2 = this.a;
                return ((c)object).f((String)object2).k();
            }
        }
        return this.g;
    }

    public Boolean l() {
        return this.k;
    }

    protected boolean m() {
        boolean bl;
        AccessibleObject accessibleObject = this.i();
        if (accessibleObject == null && (accessibleObject = this.k()) == null && !(bl = Modifier.isPublic(((Field)(accessibleObject = this.e)).getModifiers()))) {
            bl = true;
        } else {
            bl = false;
            accessibleObject = null;
        }
        return bl;
    }

    public Boolean n() {
        boolean bl;
        AccessibleObject accessibleObject = this.i();
        if (accessibleObject != null && !(bl = Modifier.isStatic(((Method)accessibleObject).getModifiers())) || (accessibleObject = this.e) != null && !(bl = Modifier.isStatic(((Field)accessibleObject).getModifiers())) && !(bl = Modifier.isTransient(((Field)(accessibleObject = this.e)).getModifiers()))) {
            bl = true;
        } else {
            bl = false;
            accessibleObject = null;
        }
        return bl;
    }

    public Boolean o() {
        boolean bl;
        Field field = this.e;
        if (field != null && (bl = Modifier.isTransient(field.getModifiers()))) {
            bl = true;
        } else {
            bl = false;
            field = null;
        }
        return bl;
    }

    public Boolean p() {
        boolean bl;
        AccessibleObject accessibleObject = this.k();
        if (accessibleObject == null && ((accessibleObject = this.e) == null || !(bl = Modifier.isPublic(((Field)accessibleObject).getModifiers())) || (bl = Modifier.isTransient(((Field)(accessibleObject = this.e)).getModifiers())))) {
            bl = false;
            accessibleObject = null;
        } else {
            bl = true;
        }
        return bl;
    }
}

