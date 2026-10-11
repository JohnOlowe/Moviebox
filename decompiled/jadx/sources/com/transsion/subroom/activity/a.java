package com.transsion.subroom.activity;

import com.transsion.home.R$mipmap;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.p000enum.BottomTabType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f66789a = new a();

    private a() {
    }

    public final int a(BottomTabItem bottomTabItem) {
        String str;
        if (bottomTabItem == null || !bottomTabItem.isLargeUiType()) {
            if (bottomTabItem != null) {
                str = bottomTabItem.getBtTabCode();
            } else {
                str = null;
            }
            if (str != null) {
                switch (str.hashCode()) {
                    case -1636482787:
                        if (str.equals(BottomTabType.TAB_CODE_SUBSCRIPTION)) {
                            return R$mipmap.ic_tab_subscription_unactive;
                        }
                        break;
                    case -1509822498:
                        if (str.equals(BottomTabType.TAB_CODE_SHORT_TV)) {
                            return R$mipmap.ic_tab_short_tv_unactive;
                        }
                        break;
                    case -195667765:
                        if (str.equals(BottomTabType.TAB_CODE_DOWNLOAD)) {
                            return R$mipmap.ic_tab_downloads_unactive_dark;
                        }
                        break;
                    case 2456:
                        if (str.equals(BottomTabType.TAB_CODE_ME)) {
                            return R$mipmap.ic_tab_me_unactive_dark;
                        }
                        break;
                    case 2223327:
                        if (str.equals(BottomTabType.TAB_CODE_HOME)) {
                            return R$mipmap.ic_tab_home_unactive_dark;
                        }
                        break;
                    case 73725445:
                        if (str.equals(BottomTabType.TAB_CODE_MUSIC)) {
                            return R$mipmap.ic_tab_music_unactive_dark;
                        }
                        break;
                    case 74472988:
                        if (str.equals(BottomTabType.TAB_CODE_NOVEL)) {
                            return R$mipmap.ic_tab_novel_unactive;
                        }
                        break;
                    case 399530551:
                        if (str.equals(BottomTabType.TAB_CODE_PREMIUM)) {
                            return R$mipmap.ic_tab_premium_unactive;
                        }
                        break;
                }
            }
            return 0;
        } else if (Intrinsics.c(bottomTabItem.getBtTabCode(), BottomTabType.TAB_CODE_COMMUNITY)) {
            return R$mipmap.ic_tab_big_community;
        } else {
            return com.transsion.subroom.R$mipmap.ic_tab_bottom_large_default;
        }
    }

    public final int b(BottomTabItem bottomTabItem) {
        String str;
        if (bottomTabItem == null || !bottomTabItem.isLargeUiType()) {
            if (bottomTabItem != null) {
                str = bottomTabItem.getBtTabCode();
            } else {
                str = null;
            }
            if (str != null) {
                switch (str.hashCode()) {
                    case -1636482787:
                        if (str.equals(BottomTabType.TAB_CODE_SUBSCRIPTION)) {
                            return R$mipmap.ic_tab_subscription_active;
                        }
                        break;
                    case -1509822498:
                        if (str.equals(BottomTabType.TAB_CODE_SHORT_TV)) {
                            return R$mipmap.ic_tab_short_tv_active;
                        }
                        break;
                    case -195667765:
                        if (str.equals(BottomTabType.TAB_CODE_DOWNLOAD)) {
                            return R$mipmap.ic_tab_downloads_active;
                        }
                        break;
                    case 2456:
                        if (str.equals(BottomTabType.TAB_CODE_ME)) {
                            return R$mipmap.ic_tab_me_active;
                        }
                        break;
                    case 2223327:
                        if (str.equals(BottomTabType.TAB_CODE_HOME)) {
                            return R$mipmap.ic_tab_home_active;
                        }
                        break;
                    case 73725445:
                        if (str.equals(BottomTabType.TAB_CODE_MUSIC)) {
                            return R$mipmap.ic_tab_music_active;
                        }
                        break;
                    case 74472988:
                        if (str.equals(BottomTabType.TAB_CODE_NOVEL)) {
                            return R$mipmap.ic_tab_novel_active;
                        }
                        break;
                    case 399530551:
                        if (str.equals(BottomTabType.TAB_CODE_PREMIUM)) {
                            return R$mipmap.ic_tab_premium_activit;
                        }
                        break;
                }
            }
            return 0;
        } else if (Intrinsics.c(bottomTabItem.getBtTabCode(), BottomTabType.TAB_CODE_COMMUNITY)) {
            return R$mipmap.ic_tab_big_community;
        } else {
            return com.transsion.subroom.R$mipmap.ic_tab_bottom_large_default;
        }
    }
}
