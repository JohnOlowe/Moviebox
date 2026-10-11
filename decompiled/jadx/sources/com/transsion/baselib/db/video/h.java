package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class h implements PlaybackRecordDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52414a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52415b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f52416c = new b();

    /* renamed from: d  reason: collision with root package name */
    private final e f52417d = new c();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `playback_record_table` (`subjectId`,`se`,`ep`,`lastAdStartTimeStamp`,`lastAdEndTimeStamp`,`rewardUnlock`) VALUES (?,?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, PlaybackRecordTable playbackRecordTable) {
            if (playbackRecordTable.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, playbackRecordTable.getSubjectId());
            }
            eVar.c(2, (long) playbackRecordTable.getSe());
            eVar.c(3, (long) playbackRecordTable.getEp());
            eVar.c(4, playbackRecordTable.getLastAdStartTimeStamp());
            eVar.c(5, playbackRecordTable.getLastAdEndTimeStamp());
            eVar.c(6, playbackRecordTable.getRewardUnlock() ? 1 : 0);
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "DELETE FROM `playback_record_table` WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, PlaybackRecordTable playbackRecordTable) {
            if (playbackRecordTable.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, playbackRecordTable.getSubjectId());
            }
            eVar.c(2, (long) playbackRecordTable.getEp());
            eVar.c(3, (long) playbackRecordTable.getSe());
        }
    }

    /* compiled from: source */
    class c extends e {
        c() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `playback_record_table` SET `subjectId` = ?,`se` = ?,`ep` = ?,`lastAdStartTimeStamp` = ?,`lastAdEndTimeStamp` = ?,`rewardUnlock` = ? WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, PlaybackRecordTable playbackRecordTable) {
            if (playbackRecordTable.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, playbackRecordTable.getSubjectId());
            }
            eVar.c(2, (long) playbackRecordTable.getSe());
            eVar.c(3, (long) playbackRecordTable.getEp());
            eVar.c(4, playbackRecordTable.getLastAdStartTimeStamp());
            eVar.c(5, playbackRecordTable.getLastAdEndTimeStamp());
            eVar.c(6, playbackRecordTable.getRewardUnlock() ? 1 : 0);
            if (playbackRecordTable.getSubjectId() == null) {
                eVar.g(7);
            } else {
                eVar.j(7, playbackRecordTable.getSubjectId());
            }
            eVar.c(8, (long) playbackRecordTable.getEp());
            eVar.c(9, (long) playbackRecordTable.getSe());
        }
    }

    public h(RoomDatabase roomDatabase) {
        this.f52414a = roomDatabase;
    }

    public static List h() {
        return Collections.emptyList();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v0, resolved type: com.transsion.baselib.db.video.PlaybackRecordTable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: com.transsion.baselib.db.video.PlaybackRecordTable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: com.transsion.baselib.db.video.PlaybackRecordTable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: com.transsion.baselib.db.video.PlaybackRecordTable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: com.transsion.baselib.db.video.PlaybackRecordTable} */
    /* JADX WARNING: type inference failed for: r9v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.PlaybackRecordTable i(java.lang.String r19, int r20, int r21, z3.b r22) {
        /*
            r0 = r19
            java.lang.String r1 = "SELECT * FROM playback_record_table WHERE subjectId = ? AND se = ? AND ep = ? LIMIT 1"
            r2 = r22
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0014
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r0 = move-exception
            goto L_0x0085
        L_0x0014:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0017:
            r0 = 2
            r3 = r20
            long r3 = (long) r3     // Catch:{ all -> 0x0011 }
            r1.c(r0, r3)     // Catch:{ all -> 0x0011 }
            r0 = 3
            r3 = r21
            long r3 = (long) r3     // Catch:{ all -> 0x0011 }
            r1.c(r0, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r0 = "subjectId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "se"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "ep"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "lastAdStartTimeStamp"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "lastAdEndTimeStamp"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "rewardUnlock"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            boolean r8 = r1.A0()     // Catch:{ all -> 0x0011 }
            r9 = 0
            if (r8 == 0) goto L_0x0081
            boolean r8 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r8 == 0) goto L_0x0058
        L_0x0056:
            r11 = r9
            goto L_0x005d
        L_0x0058:
            java.lang.String r9 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            goto L_0x0056
        L_0x005d:
            long r8 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r12 = (int) r8     // Catch:{ all -> 0x0011 }
            long r3 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r13 = (int) r3     // Catch:{ all -> 0x0011 }
            long r14 = r1.getLong(r5)     // Catch:{ all -> 0x0011 }
            long r16 = r1.getLong(r6)     // Catch:{ all -> 0x0011 }
            long r3 = r1.getLong(r7)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r3     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0079
        L_0x0076:
            r18 = r2
            goto L_0x007b
        L_0x0079:
            r2 = 0
            goto L_0x0076
        L_0x007b:
            com.transsion.baselib.db.video.PlaybackRecordTable r9 = new com.transsion.baselib.db.video.PlaybackRecordTable     // Catch:{ all -> 0x0011 }
            r10 = r9
            r10.<init>(r11, r12, r13, r14, r16, r18)     // Catch:{ all -> 0x0011 }
        L_0x0081:
            r1.close()
            return r9
        L_0x0085:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.h.i(java.lang.String, int, int, z3.b):com.transsion.baselib.db.video.PlaybackRecordTable");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit j(PlaybackRecordTable playbackRecordTable, z3.b bVar) {
        this.f52415b.d(bVar, playbackRecordTable);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit k(PlaybackRecordTable playbackRecordTable, z3.b bVar) {
        this.f52417d.c(bVar, playbackRecordTable);
        return Unit.f74408a;
    }

    public Object a(String str, int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52414a, true, false, new f(str, i11, i12), continuation);
    }

    public Object b(PlaybackRecordTable playbackRecordTable, Continuation continuation) {
        return PlaybackRecordDao.DefaultImpls.a(this, playbackRecordTable, continuation);
    }

    public Object c(PlaybackRecordTable playbackRecordTable, Continuation continuation) {
        playbackRecordTable.getClass();
        return androidx.room.util.b.f(this.f52414a, false, true, new g(this, playbackRecordTable), continuation);
    }

    public Object d(PlaybackRecordTable playbackRecordTable, Continuation continuation) {
        playbackRecordTable.getClass();
        return androidx.room.util.b.f(this.f52414a, false, true, new e(this, playbackRecordTable), continuation);
    }
}
