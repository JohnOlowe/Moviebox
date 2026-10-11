package com.transsion.moviedetail.staff;

import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.util.k;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.transsion.baselib.helper.a;
import com.transsion.moviedetailapi.bean.Staff;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private int f56253a = -1;

    /* renamed from: b  reason: collision with root package name */
    private int f56254b = -1;

    /* renamed from: c  reason: collision with root package name */
    private List f56255c;

    /* renamed from: d  reason: collision with root package name */
    private SparseArray f56256d = new SparseArray();

    /* renamed from: e  reason: collision with root package name */
    private HashSet f56257e = new HashSet();

    public final int a() {
        return this.f56253a;
    }

    public final int b() {
        return this.f56254b;
    }

    public final void c(int i11, long j11) {
        Staff staff;
        String str;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("reportBrowseEvent  staff----  position:");
            sb2.append(i11);
            sb2.append("  duration:");
            sb2.append(j11);
            List list = this.f56255c;
            String str2 = null;
            if (list != null) {
                staff = (Staff) list.get(i11);
            } else {
                staff = null;
            }
            HashSet hashSet = this.f56257e;
            if (staff != null) {
                str2 = staff.getStaffId();
            }
            if (hashSet.add(str2)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("item_type", "staff");
                if (staff == null || (str = staff.getStaffId()) == null) {
                    str = "";
                }
                linkedHashMap.put("staff_id", str);
                linkedHashMap.put(RequestParameters.POSITION, String.valueOf(i11));
                linkedHashMap.put("browse_duration", String.valueOf(j11));
                a.f52514a.e("staff_info", linkedHashMap);
            }
        } catch (Exception unused) {
        }
    }

    public final void d(int i11, int i12) {
        int i13 = this.f56253a;
        if (i13 != i11 || this.f56254b != i12) {
            if (i13 >= 0 && this.f56254b >= 0) {
                ArrayList<Number> arrayList = new ArrayList<>();
                IntIterator a11 = k.a(this.f56256d);
                while (a11.hasNext()) {
                    int intValue = ((Number) a11.next()).intValue();
                    if (i11 > intValue || intValue > i12) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        Object obj = this.f56256d.get(intValue);
                        Intrinsics.g(obj, "get(...)");
                        c(intValue, elapsedRealtime - ((Number) obj).longValue());
                        arrayList.add(Integer.valueOf(intValue));
                    }
                }
                for (Number intValue2 : arrayList) {
                    this.f56256d.remove(intValue2.intValue());
                }
                if (i11 <= i12) {
                    int i14 = i11;
                    while (true) {
                        if (this.f56256d.get(i14) == null) {
                            this.f56256d.put(i14, Long.valueOf(SystemClock.elapsedRealtime()));
                        }
                        if (i14 == i12) {
                            break;
                        }
                        i14++;
                    }
                }
            } else if (i11 <= i12) {
                int i15 = i11;
                while (true) {
                    this.f56256d.put(i15, Long.valueOf(SystemClock.elapsedRealtime()));
                    if (i15 == i12) {
                        break;
                    }
                    i15++;
                }
            }
            this.f56253a = i11;
            this.f56254b = i12;
        }
    }

    public final void e(List list) {
        this.f56255c = list;
    }
}
