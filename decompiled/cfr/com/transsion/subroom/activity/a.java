/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.home.bean.BottomTabItem;
import com.transsion.subroom.R$mipmap;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public final int a(BottomTabItem object) {
        int n8;
        block15: {
            block14: {
                int n9;
                int n10;
                if (object != null && (n10 = ((BottomTabItem)object).isLargeUiType()) == (n9 = 1)) {
                    String string2;
                    boolean bl = Intrinsics.c(object = ((BottomTabItem)object).getBtTabCode(), string2 = "COMMUNITY");
                    if (bl) {
                        return com.transsion.home.R$mipmap.ic_tab_big_community;
                    }
                    return R$mipmap.ic_tab_bottom_large_default;
                }
                if (object != null) {
                    object = ((BottomTabItem)object).getBtTabCode();
                } else {
                    n8 = 0;
                    object = null;
                }
                if (object == null) break block14;
                n10 = ((String)object).hashCode();
                switch (n10) {
                    default: {
                        break;
                    }
                    case 399530551: {
                        String string3 = "PREMIUM";
                        n8 = ((String)object).equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_premium_unactive;
                        break block15;
                    }
                    case 74472988: {
                        String string4 = "NOVEL";
                        n8 = ((String)object).equals(string4) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_novel_unactive;
                        break block15;
                    }
                    case 73725445: {
                        String string5 = "MUSIC";
                        n8 = ((String)object).equals(string5) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_music_unactive_dark;
                        break block15;
                    }
                    case 2223327: {
                        String string6 = "HOME";
                        n8 = ((String)object).equals(string6) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_home_unactive_dark;
                        break block15;
                    }
                    case 2456: {
                        String string7 = "ME";
                        n8 = ((String)object).equals(string7) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_me_unactive_dark;
                        break block15;
                    }
                    case -195667765: {
                        String string8 = "DOWNLOADS";
                        n8 = ((String)object).equals(string8) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_downloads_unactive_dark;
                        break block15;
                    }
                    case -1509822498: {
                        String string9 = "SHORTTV";
                        n8 = ((String)object).equals(string9) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_short_tv_unactive;
                        break block15;
                    }
                    case -1636482787: {
                        String string10 = "SUBSCRIPTION";
                        n8 = ((String)object).equals(string10) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_subscription_unactive;
                        break block15;
                    }
                }
            }
            n8 = 0;
            object = null;
        }
        return n8;
    }

    public final int b(BottomTabItem object) {
        int n8;
        block15: {
            block14: {
                int n9;
                int n10;
                if (object != null && (n10 = ((BottomTabItem)object).isLargeUiType()) == (n9 = 1)) {
                    String string2;
                    boolean bl = Intrinsics.c(object = ((BottomTabItem)object).getBtTabCode(), string2 = "COMMUNITY");
                    if (bl) {
                        return com.transsion.home.R$mipmap.ic_tab_big_community;
                    }
                    return R$mipmap.ic_tab_bottom_large_default;
                }
                if (object != null) {
                    object = ((BottomTabItem)object).getBtTabCode();
                } else {
                    n8 = 0;
                    object = null;
                }
                if (object == null) break block14;
                n10 = ((String)object).hashCode();
                switch (n10) {
                    default: {
                        break;
                    }
                    case 399530551: {
                        String string3 = "PREMIUM";
                        n8 = ((String)object).equals(string3) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_premium_activit;
                        break block15;
                    }
                    case 74472988: {
                        String string4 = "NOVEL";
                        n8 = ((String)object).equals(string4) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_novel_active;
                        break block15;
                    }
                    case 73725445: {
                        String string5 = "MUSIC";
                        n8 = ((String)object).equals(string5) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_music_active;
                        break block15;
                    }
                    case 2223327: {
                        String string6 = "HOME";
                        n8 = ((String)object).equals(string6) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_home_active;
                        break block15;
                    }
                    case 2456: {
                        String string7 = "ME";
                        n8 = ((String)object).equals(string7) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_me_active;
                        break block15;
                    }
                    case -195667765: {
                        String string8 = "DOWNLOADS";
                        n8 = ((String)object).equals(string8) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_downloads_active;
                        break block15;
                    }
                    case -1509822498: {
                        String string9 = "SHORTTV";
                        n8 = ((String)object).equals(string9) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_short_tv_active;
                        break block15;
                    }
                    case -1636482787: {
                        String string10 = "SUBSCRIPTION";
                        n8 = ((String)object).equals(string10) ? 1 : 0;
                        if (n8 == 0) break;
                        n8 = com.transsion.home.R$mipmap.ic_tab_subscription_active;
                        break block15;
                    }
                }
            }
            n8 = 0;
            object = null;
        }
        return n8;
    }
}

