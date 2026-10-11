/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.c;
import com.transsion.json.d;
import com.transsion.json.k;
import com.transsion.json.n;
import com.transsion.json.o;
import com.transsion.json.q;
import em.a;
import em.b;
import em.e;
import em.f;
import em.g;
import em.h;
import em.i;
import em.j;
import em.l;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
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
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class m {
    private final LinkedList a;
    private final LinkedList b;
    private final q c;
    private final Map d;
    private final Map e;

    public m() {
        HashMap<Class<Object>, Object> hashMap = new HashMap<Class<Object>, Object>();
        this.a = hashMap;
        hashMap = new HashMap<Class<Object>, Object>();
        this.b = hashMap;
        hashMap = new HashMap<Class<Object>, Object>();
        this.c = hashMap;
        this.e = hashMap = new HashMap<Class<Object>, Object>();
        this.d = hashMap = new HashMap<Class<Object>, Object>();
        Object object = new b();
        hashMap.put(Object.class, object);
        hashMap.put(Collection.class, object);
        super();
        hashMap.put(List.class, object);
        super();
        hashMap.put(Set.class, object);
        super();
        hashMap.put(Map.class, object);
        super();
        hashMap.put(Integer.class, object);
        object = Integer.TYPE;
        o o8 = new i();
        hashMap.put((Class<Object>)object, o8);
        object = new h();
        hashMap.put(Float.class, object);
        object = Float.TYPE;
        super();
        hashMap.put((Class<Object>)object, o8);
        object = new f();
        hashMap.put(Double.class, object);
        object = Double.TYPE;
        super();
        hashMap.put((Class<Object>)object, o8);
        object = new l();
        hashMap.put(Long.class, object);
        object = Long.TYPE;
        super();
        hashMap.put((Class<Object>)object, o8);
        object = new em.d();
        hashMap.put(Byte.class, object);
        object = Byte.TYPE;
        super();
        hashMap.put((Class<Object>)object, o8);
        object = new em.c();
        hashMap.put(Boolean.class, object);
        object = Boolean.TYPE;
        super();
        hashMap.put((Class<Object>)object, o8);
        object = new e();
        hashMap.put(Character.class, object);
        object = Character.TYPE;
        super();
        hashMap.put((Class<Object>)object, o8);
        object = new g();
        hashMap.put(Enum.class, object);
        object = new em.o();
        hashMap.put(String.class, object);
        object = new a();
        hashMap.put(Array.class, object);
        object = new j();
        hashMap.put(n.class, object);
    }

    private o c(Class clazz) {
        o object = (o)this.d.get(clazz);
        if (object == null && clazz != null) {
            for (Class<?> clazz2 : clazz.getInterfaces()) {
                o o8 = this.c(clazz2);
                if (o8 == null) continue;
                return o8;
            }
            Class clazz3 = clazz.getSuperclass();
            if (clazz3 != null) {
                clazz = clazz.getSuperclass();
                return this.c(clazz);
            }
            return null;
        }
        return object;
    }

    private Class g(Type object) {
        k k8 = null;
        if (object == null) {
            return null;
        }
        boolean bl = object instanceof Class;
        if (bl) {
            return (Class)object;
        }
        bl = object instanceof ParameterizedType;
        if (bl) {
            return (Class)((ParameterizedType)object).getRawType();
        }
        bl = object instanceof GenericArrayType;
        if (bl) {
            return Array.class;
        }
        bl = object instanceof WildcardType;
        if (bl) {
            return null;
        }
        bl = object instanceof TypeVariable;
        if (bl) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        q q8 = this.c;
        stringBuilder.append(q8);
        stringBuilder.append(":  Unknown type ");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        k8 = new k((String)object);
        throw k8;
    }

    private String m(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        char c9 = Character.toUpperCase(string2.charAt(0));
        stringBuilder.append(c9);
        string2 = string2.substring(1);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    private Type n(Type object, Type object2) {
        boolean bl = object instanceof Class;
        if (bl) {
            return object;
        }
        bl = object instanceof ParameterizedType;
        if (bl) {
            return object;
        }
        bl = object instanceof TypeVariable;
        if (bl) {
            return object2;
        }
        bl = object instanceof WildcardType;
        if (bl) {
            return object2;
        }
        boolean bl2 = object instanceof GenericArrayType;
        if (bl2) {
            return ((GenericArrayType)object).getGenericComponentType();
        }
        StringBuilder stringBuilder = new StringBuilder();
        q q8 = this.c;
        stringBuilder.append(q8);
        stringBuilder.append(":  Unknown generic type ");
        stringBuilder.append(object);
        stringBuilder.append(".");
        object = stringBuilder.toString();
        object2 = new k((String)object);
        throw object2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean p(Map map2, d object) {
        String string2 = ((d)object).b();
        boolean bl = map2.containsKey(string2);
        if (bl) return true;
        object = ((d)object).b();
        boolean bl2 = map2.containsKey(object = this.m((String)object));
        if (!bl2) return false;
        return true;
    }

    private o r(Class clazz) {
        Object object = this.e;
        q q8 = this.c;
        if ((object = (o)object.get(q8)) == null) {
            boolean bl;
            if (clazz != null && (bl = clazz.isArray())) {
                return (o)this.d.get(Array.class);
            }
            return this.c(clazz);
        }
        return object;
    }

    private Object s(Map map2, d object) {
        String string2 = ((d)object).b();
        if ((string2 = map2.get(string2)) == null) {
            object = ((d)object).b();
            object = this.m((String)object);
            string2 = map2.get(object);
        }
        return string2;
    }

    private Class t(Object object, Class clazz) {
        Object object2 = this.e;
        Object object3 = this.c;
        boolean bl = object2.containsKey(object3);
        object3 = null;
        if (!bl) {
            bl = object instanceof Map;
            if (bl) {
                object2 = object;
                object2 = (Map)object;
                object3 = this.h((Map)object2, null);
            }
            if ((clazz = this.f((Class)object3, clazz)) == null) {
                return object.getClass();
            }
            return clazz;
        }
        return null;
    }

    public m a(q q8, o o8) {
        this.e.put(q8, o8);
        return this;
    }

    public m b(Class clazz, o o8) {
        this.d.put(clazz, o8);
        return this;
    }

    public q d() {
        return this.c;
    }

    public Class e(q object) {
        object = (o)this.e.get(object);
        return null;
    }

    protected Class f(Class clazz, Class clazz2) {
        if (clazz != null && clazz2 != null) {
            boolean bl = clazz2.isAssignableFrom(clazz);
            if (!bl) {
                clazz = clazz2;
            }
            return clazz;
        }
        if (clazz2 != null) {
            return clazz2;
        }
        if (clazz != null) {
            return clazz;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected Class h(Map object, Class object2) {
        if (object2 != null) {
            return object2;
        }
        object2 = "class";
        if ((object = (String)object.get(object2)) == null) {
            return null;
        }
        try {
            object2 = Thread.currentThread();
            object2 = ((Thread)object2).getContextClassLoader();
            if (object2 == null) return Class.forName((String)object);
            return ((ClassLoader)object2).loadClass((String)object);
        }
        catch (ClassNotFoundException classNotFoundException) {}
        q q8 = this.c;
        Object[] objectArray = new Object[]{q8, object};
        object = String.format("%s:  Could not load %s", objectArray);
        k k8 = new k((String)object, classNotFoundException);
        throw k8;
    }

    public Object i(Object object) {
        return this.j(object, null);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object j(Object object, Type object2) {
        Throwable throwable2;
        block5: {
            Object object3;
            Serializable serializable = this.b;
            serializable.add(object);
            if (object == null) {
                this.b.removeLast();
                return null;
            }
            try {
                serializable = this.g((Type)object2);
                serializable = this.t(object, (Class)serializable);
                object3 = this.r((Class)serializable);
                if (object3 != null) {
                    object = object3.a(this, object, (Type)object2, (Class)serializable);
                    this.b.removeLast();
                    return object;
                }
            }
            catch (Throwable throwable2) {
                break block5;
            }
            {
                object2 = new StringBuilder();
                object3 = this.c;
                ((StringBuilder)object2).append(object3);
                object3 = ": + Could not find a suitable ObjectFactory for ";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(serializable);
                object2 = ((StringBuilder)object2).toString();
                object = new k((String)object2);
                throw object;
            }
        }
        this.b.removeLast();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object k(Map object, Object object2, Type object3) {
        Object object4;
        int n8;
        Object object5;
        int n9;
        block11: {
            IllegalAccessException illegalAccessException2;
            block10: {
                InvocationTargetException invocationTargetException2;
                block9: {
                    n9 = 0;
                    object5 = null;
                    n8 = 1;
                    try {
                        object4 = this.a;
                        ((LinkedList)object4).add(object2);
                        object4 = object2.getClass();
                        object4 = com.transsion.json.c.a((Class)object4);
                        object4 = object4 != null ? ((c)object4).c() : null;
                    }
                    catch (InvocationTargetException invocationTargetException2) {
                        break block9;
                    }
                    catch (IllegalAccessException illegalAccessException2) {
                        break block10;
                    }
                    break block11;
                }
                object3 = new StringBuilder();
                object5 = this.c;
                ((StringBuilder)object3).append(object5);
                ((StringBuilder)object3).append(":  Exception while trying to invoke setter method.");
                object3 = ((StringBuilder)object3).toString();
                object2 = new k((String)object3, invocationTargetException2);
                throw object2;
            }
            object5 = new StringBuilder();
            q q8 = this.c;
            ((StringBuilder)object5).append(q8);
            ((StringBuilder)object5).append(":  Could not access the no-arg constructor for ");
            object2 = object2.getClass().getName();
            ((StringBuilder)object5).append((String)object2);
            object2 = ((StringBuilder)object5).toString();
            object3 = new k((String)object2, illegalAccessException2);
            throw object3;
        }
        object4 = object4.iterator();
        while (true) {
            boolean bl;
            if (!(bl = object4.hasNext())) {
                object = this.a;
                return ((LinkedList)object).removeLast();
            }
            Object object6 = object4.next();
            boolean bl2 = this.p((Map)object, (d)(object6 = (d)object6));
            if (!bl2) continue;
            Object[] objectArray = this.s((Map)object, (d)object6);
            Object object7 = ((d)object6).p();
            boolean bl3 = (Boolean)object7;
            if (!bl3) continue;
            object7 = this.c;
            Object object8 = ((d)object6).e();
            ((q)object7).a((String)object8);
            object7 = ((d)object6).k();
            if (object7 != null) {
                object6 = ((Method)object7).getGenericParameterTypes();
                int n10 = ((Object)object6).length;
                if (n10 != n8) {
                    object3 = new StringBuilder();
                    object5 = this.c;
                    ((StringBuilder)object3).append(object5);
                    object5 = ":  Expected a single parameter for method ";
                    ((StringBuilder)object3).append((String)object5);
                    object5 = object2.getClass();
                    object5 = ((Class)object5).getName();
                    ((StringBuilder)object3).append((String)object5);
                    object5 = ".";
                    ((StringBuilder)object3).append((String)object5);
                    object5 = ((Method)object7).getName();
                    ((StringBuilder)object3).append((String)object5);
                    object5 = " but got ";
                    ((StringBuilder)object3).append((String)object5);
                    n9 = ((Object)object6).length;
                    ((StringBuilder)object3).append(n9);
                    object3 = ((StringBuilder)object3).toString();
                    object = new k((String)object3);
                    throw object;
                }
                object6 = object6[0];
                object8 = this.a;
                object8 = ((LinkedList)object8).getLast();
                object6 = this.n((Type)object6, (Type)object3);
                object6 = this.j(objectArray, (Type)object6);
                objectArray = new Object[n8];
                objectArray[0] = object6;
                ((Method)object7).invoke(object8, objectArray);
            } else if ((object6 = ((d)object6).g()) != null) {
                ((AccessibleObject)object6).setAccessible(n8 != 0);
                object7 = ((Field)object6).getGenericType();
                objectArray = this.j(objectArray, (Type)object7);
                ((Field)object6).set(object2, objectArray);
            }
            object6 = this.c;
            ((q)object6).d();
        }
    }

    public Object l(Map map2, Map map3, Type type2, Type type3) {
        boolean bl;
        this.b.add(map2);
        this.a.add(map3);
        Iterator iterator = map2.keySet().iterator();
        while (bl = iterator.hasNext()) {
            Object object = iterator.next();
            this.c.a("keys");
            Object object2 = this.j(object, type2);
            this.c.d();
            q q8 = this.c;
            String string2 = "values";
            q8.a(string2);
            object = map2.get(object);
            object = this.j(object, type3);
            q8 = this.c;
            q8.d();
            map3.put(object2, object);
        }
        this.a.removeLast();
        this.b.removeLast();
        return map3;
    }

    public Collection o(Collection object, Collection collection, Type object2) {
        Object object3;
        boolean bl = object2 instanceof ParameterizedType;
        if (bl) {
            object2 = ((ParameterizedType)object2).getActualTypeArguments();
            bl = false;
            object3 = null;
            object2 = object2[0];
        } else {
            object2 = null;
        }
        this.b.add(object);
        this.a.add(collection);
        object3 = this.d();
        String string2 = "values";
        ((q)object3).a(string2);
        object = object.iterator();
        while (bl = object.hasNext()) {
            object3 = object.next();
            object3 = this.j(object3, (Type)object2);
            collection.add(object3);
        }
        this.d().d();
        this.a.removeLast();
        this.b.removeLast();
        return collection;
    }

    public k q(Object object, Class object2) {
        q q8 = this.c;
        object = object.getClass().getName();
        object2 = ((Class)object2).getName();
        Object[] objectArray = new Object[]{q8, object, object2};
        object = String.format("%s:  Can not convert %s into %s", objectArray);
        k k8 = new k((String)object);
        return k8;
    }
}

