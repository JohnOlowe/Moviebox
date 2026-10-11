/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.d;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class c {
    private static final ThreadLocal d;
    private final Class a;
    private final c b;
    private Map c;

    static {
        ThreadLocal threadLocal;
        d = threadLocal = new ThreadLocal();
    }

    protected c(Class object) {
        this.a = object;
        this.b = object = com.transsion.json.c.a(((Class)object).getSuperclass());
        this.g();
    }

    public static c a(Class clazz) {
        ThreadLocal threadLocal = d;
        Object object = threadLocal.get();
        if (object == null) {
            object = new HashMap();
            threadLocal.set(object);
        }
        if (clazz == null) {
            return null;
        }
        object = (Map)threadLocal.get();
        boolean bl = object.containsKey(clazz);
        if (!bl) {
            object = (Map)threadLocal.get();
            c c9 = new c(clazz);
            object.put(clazz, c9);
        }
        return (c)((Map)threadLocal.get()).get(clazz);
    }

    private void d(Map map2, Map map3) {
        boolean bl;
        Iterator iterator = map3.keySet().iterator();
        while (bl = iterator.hasNext()) {
            String string2 = (String)iterator.next();
            boolean bl2 = map2.containsKey(string2);
            if (bl2) continue;
            Object v8 = map3.get(string2);
            map2.put(string2, v8);
        }
    }

    private void g() {
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        Object object4;
        Object object5 = new TreeMap();
        this.c = object5;
        object5 = this.a.getDeclaredFields();
        int n8 = ((Field[])object5).length;
        int n9 = 0;
        AccessibleObject accessibleObject = null;
        for (int i8 = 0; i8 < n8; ++i8) {
            object4 = object5[i8];
            bl = Modifier.isStatic(((Field)object4).getModifiers());
            if (bl || (bl = (object3 = this.c).containsKey(object2 = ((Field)object4).getName()))) continue;
            object3 = this.c;
            object2 = ((Field)object4).getName();
            object = new d((Field)object4, this);
            object3.put(object2, object);
        }
        object5 = this.a.getDeclaredMethods();
        n8 = ((AccessibleObject[])object5).length;
        while (n9 < n8) {
            accessibleObject = object5[n9];
            int n10 = Modifier.isStatic(((Method)accessibleObject).getModifiers());
            if (n10 == 0) {
                object4 = ((Method)accessibleObject).getParameterTypes();
                n10 = ((Class<?>[])object4).length;
                object3 = ((Method)accessibleObject).getName();
                int n11 = ((String)object3).length();
                object = "is";
                int n12 = 3;
                if (n11 > n12 || (n11 = (int)(((String)object3).startsWith((String)object) ? 1 : 0)) != 0) {
                    if (n10 == 0) {
                        object4 = "get";
                        n10 = ((String)object3).startsWith((String)object4) ? 1 : 0;
                        if (n10 != 0) {
                            object4 = ((String)object3).substring(n12);
                            object3 = this.c;
                            bl = object3.containsKey(object4 = this.i((String)object4));
                            if (!bl) {
                                object3 = this.c;
                                object2 = new d((String)object4, this);
                                object3.put(object4, object2);
                            }
                            object3 = this.c;
                            object4 = (d)object3.get(object4);
                            ((d)object4).f((Method)accessibleObject);
                        } else {
                            n10 = ((String)object3).startsWith((String)object) ? 1 : 0;
                            if (n10 != 0) {
                                n10 = 2;
                                object4 = ((String)object3).substring(n10);
                                object3 = this.c;
                                bl = object3.containsKey(object4 = this.i((String)object4));
                                if (!bl) {
                                    object3 = this.c;
                                    object2 = new d((String)object4, this);
                                    object3.put(object4, object2);
                                }
                                object3 = this.c;
                                object4 = (d)object3.get(object4);
                                ((d)object4).f((Method)accessibleObject);
                            }
                        }
                    } else {
                        n11 = 1;
                        if (n10 == n11 && (n10 = (int)(((String)object3).startsWith((String)(object4 = "set")) ? 1 : 0)) != 0) {
                            object4 = ((String)object3).substring(n12);
                            object3 = this.c;
                            bl = object3.containsKey(object4 = this.i((String)object4));
                            if (!bl) {
                                object3 = this.c;
                                object2 = new d((String)object4, this);
                                object3.put(object4, object2);
                            }
                            object3 = this.c;
                            object4 = (d)object3.get(object4);
                            ((d)object4).d((Method)accessibleObject);
                        }
                    }
                }
            }
            ++n9;
        }
        object5 = this.c.values().iterator();
        while ((n8 = (int)(object5.hasNext() ? 1 : 0)) != 0) {
            d d9 = (d)object5.next();
            n8 = d9.m() ? 1 : 0;
            if (n8 == 0) continue;
            object5.remove();
        }
    }

    private String i(String string2) {
        int n8;
        int n9 = string2.length();
        if (n9 < (n8 = 2)) {
            return string2.toLowerCase();
        }
        n9 = 0;
        n8 = Character.isUpperCase(string2.charAt(0)) ? 1 : 0;
        int n10 = 1;
        if (n8 != 0 && (n8 = (int)(Character.isUpperCase(string2.charAt(n10)) ? 1 : 0)) != 0) {
            return string2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        n9 = Character.toLowerCase(string2.charAt(0));
        stringBuilder.append((char)n9);
        string2 = string2.substring(n10);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    protected Field b(String string2) {
        Class clazz;
        try {
            clazz = this.a;
        }
        catch (NoSuchFieldException noSuchFieldException) {
            return null;
        }
        return clazz.getDeclaredField(string2);
    }

    public Collection c() {
        Object object = this.c;
        TreeMap treeMap = new TreeMap(object);
        object = this.b;
        while (object != null) {
            Map map2 = ((c)object).c;
            this.d(treeMap, map2);
            object = ((c)object).b;
        }
        return treeMap.values();
    }

    public c e() {
        return this.b;
    }

    public d f(String string2) {
        c c9 = this;
        while (c9 != null) {
            d d9 = (d)c9.c.get(string2);
            if (d9 != null) {
                return d9;
            }
            c9 = c9.b;
        }
        return null;
    }

    public boolean h(String string2) {
        boolean bl;
        Object object = this.c;
        boolean bl2 = object.containsKey(string2);
        if (!(bl2 || (object = this.b) != null && (bl = ((c)object).h(string2)))) {
            bl = false;
            string2 = null;
        } else {
            bl = true;
        }
        return bl;
    }
}

