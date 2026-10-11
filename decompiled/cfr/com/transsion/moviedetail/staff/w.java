/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.staff;

import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.util.k;
import com.transsion.baselib.helper.a;
import com.transsion.moviedetailapi.bean.Staff;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class w {
    private int a;
    private int b;
    private List c;
    private SparseArray d;
    private HashSet e;

    public w() {
        Cloneable cloneable;
        int n8;
        this.a = n8 = -1;
        this.b = n8;
        this.d = cloneable = new Cloneable();
        this.e = cloneable;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c(int n8, long l8) {
        Object object;
        LinkedHashMap<Object, String> linkedHashMap;
        Object object2;
        block28: {
            block27: {
                block26: {
                    boolean bl;
                    block25: {
                        block24: {
                            block23: {
                                try {
                                    object2 = new StringBuilder();
                                    linkedHashMap = "reportBrowseEvent  staff----  position:";
                                }
                                catch (Exception exception) {
                                    return;
                                }
                                ((StringBuilder)object2).append((String)((Object)linkedHashMap));
                                ((StringBuilder)object2).append(n8);
                                linkedHashMap = "  duration:";
                                ((StringBuilder)object2).append((String)((Object)linkedHashMap));
                                ((StringBuilder)object2).append(l8);
                                object2 = this.c;
                                bl = false;
                                linkedHashMap = null;
                                if (object2 == null) break block23;
                                object2 = object2.get(n8);
                                object2 = (Staff)object2;
                                break block24;
                            }
                            object2 = null;
                        }
                        object = this.e;
                        if (object2 == null) break block25;
                        linkedHashMap = ((Staff)object2).getStaffId();
                    }
                    bl = ((HashSet)object).add(linkedHashMap);
                    if (bl) break block26;
                    return;
                }
                linkedHashMap = new LinkedHashMap<Object, String>();
                object = "item_type";
                String string2 = "staff";
                linkedHashMap.put(object, string2);
                object = "staff_id";
                if (object2 == null) break block27;
                object2 = ((Staff)object2).getStaffId();
                if (object2 != null) break block28;
            }
            object2 = "";
        }
        linkedHashMap.put(object, (String)object2);
        object2 = "position";
        Object object3 = String.valueOf(n8);
        linkedHashMap.put(object2, (String)object3);
        object3 = "browse_duration";
        String string3 = String.valueOf(l8);
        linkedHashMap.put(object3, string3);
        object3 = com.transsion.baselib.helper.a.a;
        string3 = "staff_info";
        ((a)object3).e(string3, linkedHashMap);
    }

    public final void d(int n8, int n9) {
        int n10;
        int n11 = this.a;
        if (n11 == n8 && (n10 = this.b) == n9) {
            return;
        }
        if (n11 >= 0 && (n11 = this.b) >= 0) {
            Object object;
            int n12;
            Object object2 = new ArrayList();
            Object object3 = k.a(this.d);
            while ((n12 = object3.hasNext()) != 0) {
                object = (Number)object3.next();
                n12 = ((Number)object).intValue();
                if (n8 <= n12 && n12 <= n9) continue;
                long l8 = SystemClock.elapsedRealtime();
                Object object4 = this.d.get(n12);
                String string2 = "get(...)";
                Intrinsics.g(object4, string2);
                object4 = (Number)object4;
                long l9 = ((Number)object4).longValue();
                this.c(n12, l8 -= l9);
                object = n12;
                object2.add(object);
            }
            object2 = object2.iterator();
            while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object3 = (Number)object2.next();
                n10 = ((Number)object3).intValue();
                object = this.d;
                ((SparseArray)object).remove(n10);
            }
            if (n8 <= n9) {
                n11 = n8;
                while (true) {
                    if ((object3 = this.d.get(n11)) == null) {
                        object3 = this.d;
                        long l10 = SystemClock.elapsedRealtime();
                        object = l10;
                        ((SparseArray)object3).put(n11, object);
                    }
                    if (n11 != n9) {
                        ++n11;
                        continue;
                    }
                    break;
                }
            }
        } else if (n8 <= n9) {
            n11 = n8;
            while (true) {
                SparseArray sparseArray = this.d;
                long l11 = SystemClock.elapsedRealtime();
                Long l12 = l11;
                sparseArray.put(n11, l12);
                if (n11 == n9) break;
                ++n11;
            }
        }
        this.a = n8;
        this.b = n9;
    }

    public final void e(List list2) {
        this.c = list2;
    }
}

