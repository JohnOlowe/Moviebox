/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.moviedetailapi.bean.Pager;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class FilmListResponse {
    public static final int $stable = 8;
    private final String desc;
    private final List items;
    private final String ops;
    private final Pager pager;

    public FilmListResponse() {
        this(null, null, null, null, 15, null);
    }

    public FilmListResponse(String string2, List list2, Pager pager, String string3) {
        this.desc = string2;
        this.items = list2;
        this.pager = pager;
        this.ops = string3;
    }

    public /* synthetic */ FilmListResponse(String string2, List list2, Pager pager, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            pager = null;
        }
        if ((n8 &= 8) != 0) {
            string3 = null;
        }
        this(string2, list2, pager, string3);
    }

    public static /* synthetic */ FilmListResponse copy$default(FilmListResponse filmListResponse, String string2, List list2, Pager pager, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = filmListResponse.desc;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = filmListResponse.items;
        }
        if ((n9 = n8 & 4) != 0) {
            pager = filmListResponse.pager;
        }
        if ((n8 &= 8) != 0) {
            string3 = filmListResponse.ops;
        }
        return filmListResponse.copy(string2, list2, pager, string3);
    }

    public final String component1() {
        return this.desc;
    }

    public final List component2() {
        return this.items;
    }

    public final Pager component3() {
        return this.pager;
    }

    public final String component4() {
        return this.ops;
    }

    public final FilmListResponse copy(String string2, List list2, Pager pager, String string3) {
        FilmListResponse filmListResponse = new FilmListResponse(string2, list2, pager, string3);
        return filmListResponse;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof FilmListResponse;
        if (!bl2) {
            return false;
        }
        object = (FilmListResponse)object;
        Object object2 = this.desc;
        Object object3 = ((FilmListResponse)object).desc;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object3 = ((FilmListResponse)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((FilmListResponse)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((FilmListResponse)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.desc;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pager;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Pager)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.desc;
        List list2 = this.items;
        Pager pager = this.pager;
        String string3 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilmListResponse(desc=");
        stringBuilder.append(string2);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", ops=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

