/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class PSReportUtil$PsDistributeSceneEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PSReportUtil$PsDistributeSceneEnum[] $VALUES;
    public static final /* enum */ PSReportUtil$PsDistributeSceneEnum PS_DISTRIBUTE_SCENE_ACTIVATE;
    public static final /* enum */ PSReportUtil$PsDistributeSceneEnum PS_DISTRIBUTE_SCENE_AD_PLAN;
    public static final /* enum */ PSReportUtil$PsDistributeSceneEnum PS_DISTRIBUTE_SCENE_APP_CENTER;
    public static final /* enum */ PSReportUtil$PsDistributeSceneEnum PS_DISTRIBUTE_SCENE_DOWNLOAD_CENTER_APP;
    public static final /* enum */ PSReportUtil$PsDistributeSceneEnum PS_DISTRIBUTE_SCENE_DOWNLOAD_INTERCEPT;
    private final String value;

    private static final /* synthetic */ PSReportUtil$PsDistributeSceneEnum[] $values() {
        PSReportUtil$PsDistributeSceneEnum pSReportUtil$PsDistributeSceneEnum = PS_DISTRIBUTE_SCENE_DOWNLOAD_INTERCEPT;
        pSReportUtil$PsDistributeSceneEnum = PS_DISTRIBUTE_SCENE_APP_CENTER;
        pSReportUtil$PsDistributeSceneEnum = PS_DISTRIBUTE_SCENE_DOWNLOAD_CENTER_APP;
        pSReportUtil$PsDistributeSceneEnum = PS_DISTRIBUTE_SCENE_AD_PLAN;
        pSReportUtil$PsDistributeSceneEnum = PS_DISTRIBUTE_SCENE_ACTIVATE;
        PSReportUtil$PsDistributeSceneEnum[] pSReportUtil$PsDistributeSceneEnumArray = new PSReportUtil$PsDistributeSceneEnum[]{pSReportUtil$PsDistributeSceneEnum, pSReportUtil$PsDistributeSceneEnum, pSReportUtil$PsDistributeSceneEnum, pSReportUtil$PsDistributeSceneEnum, pSReportUtil$PsDistributeSceneEnum};
        return pSReportUtil$PsDistributeSceneEnumArray;
    }

    static {
        Enum[] enumArray = new PSReportUtil$PsDistributeSceneEnum("PS_DISTRIBUTE_SCENE_DOWNLOAD_INTERCEPT", 0, "download_intercept");
        PS_DISTRIBUTE_SCENE_DOWNLOAD_INTERCEPT = enumArray;
        enumArray = new PSReportUtil$PsDistributeSceneEnum("PS_DISTRIBUTE_SCENE_APP_CENTER", 1, "app_center");
        PS_DISTRIBUTE_SCENE_APP_CENTER = enumArray;
        enumArray = new PSReportUtil$PsDistributeSceneEnum("PS_DISTRIBUTE_SCENE_DOWNLOAD_CENTER_APP", 2, "download_center_app");
        PS_DISTRIBUTE_SCENE_DOWNLOAD_CENTER_APP = enumArray;
        enumArray = new PSReportUtil$PsDistributeSceneEnum("PS_DISTRIBUTE_SCENE_AD_PLAN", 3, "ad_plan");
        PS_DISTRIBUTE_SCENE_AD_PLAN = enumArray;
        enumArray = new PSReportUtil$PsDistributeSceneEnum("PS_DISTRIBUTE_SCENE_ACTIVATE", 4, "ps_activate");
        PS_DISTRIBUTE_SCENE_ACTIVATE = enumArray;
        enumArray = PSReportUtil$PsDistributeSceneEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private PSReportUtil$PsDistributeSceneEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PSReportUtil$PsDistributeSceneEnum valueOf(String string2) {
        return Enum.valueOf(PSReportUtil$PsDistributeSceneEnum.class, string2);
    }

    public static PSReportUtil$PsDistributeSceneEnum[] values() {
        return (PSReportUtil$PsDistributeSceneEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

