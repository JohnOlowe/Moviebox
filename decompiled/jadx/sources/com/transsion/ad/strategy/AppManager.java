package com.transsion.ad.strategy;

import com.cloud.tmc.kernel.constants.TmcConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class AppManager {

    /* renamed from: a  reason: collision with root package name */
    public static final AppManager f51575a = new AppManager();

    /* renamed from: b  reason: collision with root package name */
    private static AppEnum f51576b;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/transsion/ad/strategy/AppManager$AppEnum;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "APP_MOVIE_BOX", "APP_NOVEL_HUB", "APP_WOW_FM", "APP_MB_TV", "APP_HOLA", "APP_GO_DRAMA", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum AppEnum {
        APP_MOVIE_BOX("movie_box"),
        APP_NOVEL_HUB("novel_hub"),
        APP_WOW_FM("wow_fm"),
        APP_MB_TV("movie_tv"),
        APP_HOLA(TmcConstants.START_FROM_HOLA),
        APP_GO_DRAMA("go_drama");
        
        private final String value;

        static {
            AppEnum[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        private AppEnum(String str) {
            this.value = str;
        }

        public static EnumEntries<AppEnum> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    private AppManager() {
    }

    public final String a() {
        String value;
        AppEnum appEnum = f51576b;
        if (appEnum != null && (value = appEnum.getValue()) != null) {
            return value;
        }
        String string = f.f51590a.c().getString("mmkv_key_app_name", "none");
        if (string == null) {
            return "default_null";
        }
        return string;
    }

    public final void b(AppEnum appEnum) {
        Intrinsics.h(appEnum, "app");
        f51576b = appEnum;
        f.f51590a.c().putString("mmkv_key_app_name", appEnum.getValue());
    }
}
