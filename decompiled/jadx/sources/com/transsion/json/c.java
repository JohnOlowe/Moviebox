package com.transsion.json;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: source */
public class c {

    /* renamed from: d  reason: collision with root package name */
    private static final ThreadLocal f1872d = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    private final Class f1873a;

    /* renamed from: b  reason: collision with root package name */
    private final c f1874b;

    /* renamed from: c  reason: collision with root package name */
    private Map f1875c;

    protected c(Class cls) {
        this.f1873a = cls;
        this.f1874b = a(cls.getSuperclass());
        g();
    }

    public static c a(Class cls) {
        ThreadLocal threadLocal = f1872d;
        if (threadLocal.get() == null) {
            threadLocal.set(new HashMap());
        }
        if (cls == null) {
            return null;
        }
        if (!((Map) threadLocal.get()).containsKey(cls)) {
            ((Map) threadLocal.get()).put(cls, new c(cls));
        }
        return (c) ((Map) threadLocal.get()).get(cls);
    }

    private void d(Map map, Map map2) {
        for (String str : map2.keySet()) {
            if (!map.containsKey(str)) {
                map.put(str, map2.get(str));
            }
        }
    }

    private void g() {
        this.f1875c = new TreeMap();
        for (Field field : this.f1873a.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) && !this.f1875c.containsKey(field.getName())) {
                this.f1875c.put(field.getName(), new d(field, this));
            }
        }
        for (Method method : this.f1873a.getDeclaredMethods()) {
            if (!Modifier.isStatic(method.getModifiers())) {
                int length = method.getParameterTypes().length;
                String name = method.getName();
                if (name.length() > 3 || name.startsWith("is")) {
                    if (length == 0) {
                        if (name.startsWith("get")) {
                            String i11 = i(name.substring(3));
                            if (!this.f1875c.containsKey(i11)) {
                                this.f1875c.put(i11, new d(i11, this));
                            }
                            ((d) this.f1875c.get(i11)).f(method);
                        } else if (name.startsWith("is")) {
                            String i12 = i(name.substring(2));
                            if (!this.f1875c.containsKey(i12)) {
                                this.f1875c.put(i12, new d(i12, this));
                            }
                            ((d) this.f1875c.get(i12)).f(method);
                        }
                    } else if (length == 1 && name.startsWith("set")) {
                        String i13 = i(name.substring(3));
                        if (!this.f1875c.containsKey(i13)) {
                            this.f1875c.put(i13, new d(i13, this));
                        }
                        ((d) this.f1875c.get(i13)).d(method);
                    }
                }
            }
        }
        Iterator it = this.f1875c.values().iterator();
        while (it.hasNext()) {
            if (((d) it.next()).m()) {
                it.remove();
            }
        }
    }

    private String i(String str) {
        if (str.length() < 2) {
            return str.toLowerCase();
        }
        if (Character.isUpperCase(str.charAt(0)) && Character.isUpperCase(str.charAt(1))) {
            return str;
        }
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

    /* access modifiers changed from: protected */
    public Field b(String str) {
        try {
            return this.f1873a.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    public Collection c() {
        TreeMap treeMap = new TreeMap(this.f1875c);
        for (c cVar = this.f1874b; cVar != null; cVar = cVar.f1874b) {
            d(treeMap, cVar.f1875c);
        }
        return treeMap.values();
    }

    public c e() {
        return this.f1874b;
    }

    public d f(String str) {
        for (c cVar = this; cVar != null; cVar = cVar.f1874b) {
            d dVar = (d) cVar.f1875c.get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    public boolean h(String str) {
        c cVar;
        if (this.f1875c.containsKey(str) || ((cVar = this.f1874b) != null && cVar.h(str))) {
            return true;
        }
        return false;
    }
}
