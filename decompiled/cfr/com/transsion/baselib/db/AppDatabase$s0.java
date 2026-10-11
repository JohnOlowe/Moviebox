/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import a4.d;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$s0
extends c {
    AppDatabase$s0() {
        super(50, 51);
    }

    public void a(d d9) {
        Intrinsics.h(d9, "database");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoCollectionId TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoId TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoPosition INTEGER");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoType TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoName TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoCollectionName TEXT");
        d9.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN subtitleIdType TEXT");
        d9.E("CREATE TABLE IF NOT EXISTS `ugc_collection_video_group` (`collectionId` TEXT NOT NULL, `ugcVideoIds` TEXT NOT NULL, PRIMARY KEY(`collectionId`))");
        d9.E("CREATE TABLE IF NOT EXISTS `ugc_video_detail_play` (`collectionId` TEXT NOT NULL, `ugcVideoId` TEXT NOT NULL, `progress` INTEGER NOT NULL, `title` TEXT, `coverUrl` TEXT, `thumbnail` TEXT, `position` INTEGER NOT NULL, `type` TEXT, `timeStamp` INTEGER NOT NULL, `subtitleSelectId` TEXT, `totalDuration` INTEGER, `subjectDurationSeconds` INTEGER, `averageHueLight` TEXT, `subjectType` INTEGER, `hasDelete` INTEGER NOT NULL, `playMode` TEXT NOT NULL, `downloadUrl` TEXT, `downloadResid` TEXT, `downloadFilePath` TEXT, `downloadSize` INTEGER NOT NULL, `lastAdStartTimeStamp` INTEGER, `lastAdEndTimeStamp` INTEGER, `rewardPlayed` INTEGER NOT NULL, `rewardUnlock` INTEGER NOT NULL, `rewardFree` INTEGER NOT NULL,`ops` TEXT,  PRIMARY KEY(`collectionId`))");
    }
}

