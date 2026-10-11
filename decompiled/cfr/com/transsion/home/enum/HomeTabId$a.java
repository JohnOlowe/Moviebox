/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.enum;

import ak.g;
import ak.o;
import com.transsion.home.enum.HomeTabId;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class HomeTabId$a {
    private HomeTabId$a() {
    }

    public /* synthetic */ HomeTabId$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /*
     * WARNING - void declaration
     */
    private final int c() {
        void var2_7;
        Object object = g.a;
        boolean n8 = ((g)object).b();
        if (n8) {
            object = o.a;
            boolean bl = ((o)object).i();
            if (bl) {
                object = HomeTabId.UGC_Kids_Education;
                int n9 = ((HomeTabId)((Object)object)).getValue();
            } else {
                object = HomeTabId.UGC_Education;
                int n10 = ((HomeTabId)((Object)object)).getValue();
            }
        } else {
            object = HomeTabId.Education;
            int n11 = ((HomeTabId)((Object)object)).getValue();
        }
        return (int)var2_7;
    }

    public final void a(Integer n8) {
        if (n8 != null) {
            int n9 = n8;
            Set set = HomeTabId.access$getEducationList$cp();
            n8 = n9;
            set.add(n8);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final int b() {
        void var2_5;
        Object object = o.a;
        boolean n8 = ((o)object).i();
        if (n8) {
            object = HomeTabId.UGC_Kids_Animation;
            int n9 = ((HomeTabId)((Object)object)).getValue();
        } else {
            object = HomeTabId.Animation;
            int n10 = ((HomeTabId)((Object)object)).getValue();
        }
        return (int)var2_5;
    }

    /*
     * WARNING - void declaration
     */
    public final int d() {
        void var2_7;
        Object object = g.a;
        boolean n8 = ((g)object).b();
        if (n8) {
            object = o.a;
            boolean bl = ((o)object).i();
            if (bl) {
                object = HomeTabId.UGC_Kids_Movie;
                int n9 = ((HomeTabId)((Object)object)).getValue();
            } else {
                object = HomeTabId.UGC_Movie;
                int n10 = ((HomeTabId)((Object)object)).getValue();
            }
        } else {
            object = HomeTabId.Movie;
            int n11 = ((HomeTabId)((Object)object)).getValue();
        }
        return (int)var2_7;
    }

    /*
     * WARNING - void declaration
     */
    public final int e() {
        void var2_5;
        Object object = g.a;
        boolean n8 = ((g)object).b();
        if (n8) {
            object = HomeTabId.UGC_Music;
            int n9 = ((HomeTabId)((Object)object)).getValue();
        } else {
            object = HomeTabId.MusicOperate;
            int n10 = ((HomeTabId)((Object)object)).getValue();
        }
        return (int)var2_5;
    }

    /*
     * WARNING - void declaration
     */
    public final int f() {
        void var2_5;
        Object object = g.a;
        boolean n8 = ((g)object).b();
        if (n8) {
            object = HomeTabId.UGC_TVShow;
            int n9 = ((HomeTabId)((Object)object)).getValue();
        } else {
            object = HomeTabId.TVShow;
            int n10 = ((HomeTabId)((Object)object)).getValue();
        }
        return (int)var2_5;
    }

    /*
     * WARNING - void declaration
     */
    public final int g() {
        void var2_5;
        Object object = g.a;
        boolean n8 = ((g)object).b();
        if (n8) {
            object = HomeTabId.UGC_Trending;
            int n9 = ((HomeTabId)((Object)object)).getValue();
        } else {
            object = HomeTabId.Trending;
            int n10 = ((HomeTabId)((Object)object)).getValue();
        }
        return (int)var2_5;
    }

    public final boolean h(Integer n8, boolean n9) {
        Iterable iterable;
        boolean bl;
        int n10;
        boolean bl2 = true;
        if (n9 != 0) {
            boolean bl3;
            int n11;
            Object object = HomeTabId.Education;
            n9 = object.getValue();
            if (!(n8 != null && (n11 = n8.intValue()) == n9 || (bl3 = CollectionsKt.b0((Iterable)(object = (Iterable)HomeTabId.access$getEducationList$cp()), n8)))) {
                bl2 = false;
            }
            return bl2;
        }
        n9 = this.c();
        if (!(n8 != null && (n10 = n8.intValue()) == n9 || (bl = CollectionsKt.b0(iterable = (Iterable)HomeTabId.access$getEducationList$cp(), n8)))) {
            bl2 = false;
        }
        return bl2;
    }
}

