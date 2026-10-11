package com.transsion.json;

import em.a;
import em.b;
import em.c;
import em.d;
import em.e;
import em.f;
import em.g;
import em.h;
import em.i;
import em.j;
import em.k;
import em.l;
import em.n;
import em.o;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: source */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final LinkedList f1915a = new LinkedList();

    /* renamed from: b  reason: collision with root package name */
    private final LinkedList f1916b = new LinkedList();

    /* renamed from: c  reason: collision with root package name */
    private final q f1917c = new q();

    /* renamed from: d  reason: collision with root package name */
    private final Map f1918d;

    /* renamed from: e  reason: collision with root package name */
    private final Map f1919e = new HashMap();

    public m() {
        HashMap hashMap = new HashMap();
        this.f1918d = hashMap;
        hashMap.put(Object.class, new b());
        hashMap.put(Collection.class, new k());
        hashMap.put(List.class, new k());
        hashMap.put(Set.class, new n());
        hashMap.put(Map.class, new em.m());
        hashMap.put(Integer.class, new i());
        hashMap.put(Integer.TYPE, new i());
        hashMap.put(Float.class, new h());
        hashMap.put(Float.TYPE, new h());
        hashMap.put(Double.class, new f());
        hashMap.put(Double.TYPE, new f());
        hashMap.put(Long.class, new l());
        hashMap.put(Long.TYPE, new l());
        hashMap.put(Byte.class, new d());
        hashMap.put(Byte.TYPE, new d());
        hashMap.put(Boolean.class, new c());
        hashMap.put(Boolean.TYPE, new c());
        hashMap.put(Character.class, new e());
        hashMap.put(Character.TYPE, new e());
        hashMap.put(Enum.class, new g());
        hashMap.put(String.class, new o());
        hashMap.put(Array.class, new a());
        hashMap.put(n.class, new j());
    }

    private o c(Class cls) {
        o oVar = (o) this.f1918d.get(cls);
        if (oVar != null || cls == null) {
            return oVar;
        }
        for (Class c11 : cls.getInterfaces()) {
            o c12 = c(c11);
            if (c12 != null) {
                return c12;
            }
        }
        if (cls.getSuperclass() != null) {
            return c(cls.getSuperclass());
        }
        return null;
    }

    private Class g(Type type) {
        if (type == null) {
            return null;
        }
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.class;
        }
        if ((type instanceof WildcardType) || (type instanceof TypeVariable)) {
            return null;
        }
        throw new k(this.f1917c + ":  Unknown type " + type);
    }

    private String m(String str) {
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    private Type n(Type type, Type type2) {
        if ((type instanceof Class) || (type instanceof ParameterizedType)) {
            return type;
        }
        if ((type instanceof TypeVariable) || (type instanceof WildcardType)) {
            return type2;
        }
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        throw new k(this.f1917c + ":  Unknown generic type " + type + ".");
    }

    private boolean p(Map map, d dVar) {
        if (map.containsKey(dVar.b()) || map.containsKey(m(dVar.b()))) {
            return true;
        }
        return false;
    }

    private o r(Class cls) {
        o oVar = (o) this.f1919e.get(this.f1917c);
        if (oVar != null) {
            return oVar;
        }
        if (cls == null || !cls.isArray()) {
            return c(cls);
        }
        return (o) this.f1918d.get(Array.class);
    }

    private Object s(Map map, d dVar) {
        Object obj = map.get(dVar.b());
        if (obj == null) {
            return map.get(m(dVar.b()));
        }
        return obj;
    }

    private Class t(Object obj, Class cls) {
        Class cls2 = null;
        if (this.f1919e.containsKey(this.f1917c)) {
            return null;
        }
        if (obj instanceof Map) {
            cls2 = h((Map) obj, (Class) null);
        }
        Class f11 = f(cls2, cls);
        if (f11 == null) {
            return obj.getClass();
        }
        return f11;
    }

    public m a(q qVar, o oVar) {
        this.f1919e.put(qVar, oVar);
        return this;
    }

    public m b(Class cls, o oVar) {
        this.f1918d.put(cls, oVar);
        return this;
    }

    public q d() {
        return this.f1917c;
    }

    public Class e(q qVar) {
        o oVar = (o) this.f1919e.get(qVar);
        return null;
    }

    /* access modifiers changed from: protected */
    public Class f(Class cls, Class cls2) {
        if (cls == null || cls2 == null) {
            if (cls2 != null) {
                return cls2;
            }
            if (cls != null) {
                return cls;
            }
            return null;
        } else if (cls2.isAssignableFrom(cls)) {
            return cls;
        } else {
            return cls2;
        }
    }

    /* access modifiers changed from: protected */
    public Class h(Map map, Class cls) {
        if (cls != null) {
            return cls;
        }
        String str = (String) map.get("class");
        if (str == null) {
            return null;
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                return contextClassLoader.loadClass(str);
            }
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new k(String.format("%s:  Could not load %s", new Object[]{this.f1917c, str}), e11);
        }
    }

    public Object i(Object obj) {
        return j(obj, (Type) null);
    }

    public Object j(Object obj, Type type) {
        this.f1916b.add(obj);
        if (obj == null) {
            this.f1916b.removeLast();
            return null;
        }
        try {
            Class t11 = t(obj, g(type));
            o r11 = r(t11);
            if (r11 != null) {
                return r11.a(this, obj, type, t11);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f1917c);
            sb2.append(": + Could not find a suitable ObjectFactory for ");
            sb2.append(t11);
            throw new k(sb2.toString());
        } finally {
            this.f1916b.removeLast();
        }
    }

    public Object k(Map map, Object obj, Type type) {
        Collection<d> collection;
        try {
            this.f1915a.add(obj);
            c a11 = c.a(obj.getClass());
            if (a11 != null) {
                collection = a11.c();
            } else {
                collection = null;
            }
            for (d dVar : collection) {
                if (p(map, dVar)) {
                    Object s11 = s(map, dVar);
                    if (dVar.p().booleanValue()) {
                        this.f1917c.a(dVar.e());
                        Method k11 = dVar.k();
                        if (k11 != null) {
                            Type[] genericParameterTypes = k11.getGenericParameterTypes();
                            if (genericParameterTypes.length == 1) {
                                Type type2 = genericParameterTypes[0];
                                k11.invoke(this.f1915a.getLast(), new Object[]{j(s11, n(type2, type))});
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(this.f1917c);
                                sb2.append(":  Expected a single parameter for method ");
                                sb2.append(obj.getClass().getName());
                                sb2.append(".");
                                sb2.append(k11.getName());
                                sb2.append(" but got ");
                                sb2.append(genericParameterTypes.length);
                                throw new k(sb2.toString());
                            }
                        } else {
                            Field g11 = dVar.g();
                            if (g11 != null) {
                                g11.setAccessible(true);
                                g11.set(obj, j(s11, g11.getGenericType()));
                            }
                        }
                        this.f1917c.d();
                    } else {
                        continue;
                    }
                }
            }
            return this.f1915a.removeLast();
        } catch (IllegalAccessException e11) {
            throw new k(this.f1917c + ":  Could not access the no-arg constructor for " + obj.getClass().getName(), e11);
        } catch (InvocationTargetException e12) {
            throw new k(this.f1917c + ":  Exception while trying to invoke setter method.", e12);
        }
    }

    public Object l(Map map, Map map2, Type type, Type type2) {
        this.f1916b.add(map);
        this.f1915a.add(map2);
        for (Object next : map.keySet()) {
            this.f1917c.a("keys");
            Object j11 = j(next, type);
            this.f1917c.d();
            this.f1917c.a("values");
            Object j12 = j(map.get(next), type2);
            this.f1917c.d();
            map2.put(j11, j12);
        }
        this.f1915a.removeLast();
        this.f1916b.removeLast();
        return map2;
    }

    public Collection o(Collection collection, Collection collection2, Type type) {
        Type type2;
        if (type instanceof ParameterizedType) {
            type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        } else {
            type2 = null;
        }
        this.f1916b.add(collection);
        this.f1915a.add(collection2);
        d().a("values");
        for (Object j11 : collection) {
            collection2.add(j(j11, type2));
        }
        d().d();
        this.f1915a.removeLast();
        this.f1916b.removeLast();
        return collection2;
    }

    public k q(Object obj, Class cls) {
        return new k(String.format("%s:  Can not convert %s into %s", new Object[]{this.f1917c, obj.getClass().getName(), cls.getName()}));
    }
}
