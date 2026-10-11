package com.transsion.mpush.core.db;

import androidx.room.InvalidationTracker;
import androidx.room.d0;
import androidx.room.util.o;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.push.PushConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mn.i;
import mn.j;
import mn.o;
import z3.b;

/* compiled from: source */
public final class PushDatabase_Impl extends PushDatabase {

    /* renamed from: s  reason: collision with root package name */
    private volatile mn.a f56372s;

    /* renamed from: t  reason: collision with root package name */
    private volatile j f56373t;

    public Set C() {
        return new HashSet();
    }

    /* access modifiers changed from: protected */
    public Map F() {
        HashMap hashMap = new HashMap();
        hashMap.put(mn.a.class, i.o());
        hashMap.put(j.class, o.g());
        return hashMap;
    }

    public mn.a j0() {
        mn.a aVar;
        if (this.f56372s != null) {
            return this.f56372s;
        }
        synchronized (this) {
            try {
                if (this.f56372s == null) {
                    this.f56372s = new i(this);
                }
                aVar = this.f56372s;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aVar;
    }

    public j k0() {
        j jVar;
        if (this.f56373t != null) {
            return this.f56373t;
        }
        synchronized (this) {
            try {
                if (this.f56373t == null) {
                    this.f56373t = new o(this);
                }
                jVar = this.f56373t;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jVar;
    }

    /* access modifiers changed from: protected */
    /* renamed from: m0 */
    public d0 r() {
        return new a(2, "6879119c203ebc050de023191e9ef136", "5b9d663bce9d2f7c2d3d3dbab0ef866e");
    }

    /* access modifiers changed from: protected */
    public InvalidationTracker q() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "msg_standard", "permanent_push_message");
    }

    public List v(Map map) {
        return new ArrayList();
    }

    /* compiled from: source */
    class a extends d0 {
        a(int i11, String str, String str2) {
            super(i11, str, str2);
        }

        public void a(b bVar) {
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS `msg_standard` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `message_id` TEXT, `title` TEXT, `desc` TEXT, `deep_link` TEXT, `image_list` TEXT, `push_time` TEXT, `source` TEXT, `style` TEXT, `type` TEXT, `receive_time` INTEGER NOT NULL, `msg_status` INTEGER NOT NULL, `show_time` INTEGER NOT NULL, `force_show` INTEGER NOT NULL, `has_screen_on` INTEGER NOT NULL, `extra_map` TEXT, `built_in` INTEGER NOT NULL, `permanent_msg_status` INTEGER NOT NULL)");
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS `permanent_push_message` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `deeplink` TEXT, `subject_id` TEXT, `image` TEXT, `title` TEXT)");
            z3.a.a(bVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            z3.a.a(bVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6879119c203ebc050de023191e9ef136')");
        }

        public void b(b bVar) {
            z3.a.a(bVar, "DROP TABLE IF EXISTS `msg_standard`");
            z3.a.a(bVar, "DROP TABLE IF EXISTS `permanent_push_message`");
        }

        public void g(b bVar) {
            PushDatabase_Impl.this.Q(bVar);
        }

        public void i(b bVar) {
            androidx.room.util.b.b(bVar);
        }

        public d0.a j(b bVar) {
            b bVar2 = bVar;
            HashMap hashMap = new HashMap(18);
            hashMap.put("id", new o.a("id", "INTEGER", true, 1, (String) null, 1));
            hashMap.put(PushConstants.EXTRA_PUSH_MESSAGE_ID, new o.a(PushConstants.EXTRA_PUSH_MESSAGE_ID, "TEXT", false, 0, (String) null, 1));
            hashMap.put(CampaignEx.JSON_KEY_TITLE, new o.a(CampaignEx.JSON_KEY_TITLE, "TEXT", false, 0, (String) null, 1));
            hashMap.put(CampaignEx.JSON_KEY_DESC, new o.a(CampaignEx.JSON_KEY_DESC, "TEXT", false, 0, (String) null, 1));
            hashMap.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, new o.a(CampaignEx.JSON_KEY_DEEP_LINK_URL, "TEXT", false, 0, (String) null, 1));
            hashMap.put(GifImagePreviewActivity.IMAGE_LIST, new o.a(GifImagePreviewActivity.IMAGE_LIST, "TEXT", false, 0, (String) null, 1));
            hashMap.put("push_time", new o.a("push_time", "TEXT", false, 0, (String) null, 1));
            hashMap.put(EventConstants.KEY_SOURCE, new o.a(EventConstants.KEY_SOURCE, "TEXT", false, 0, (String) null, 1));
            hashMap.put(TtmlNode.TAG_STYLE, new o.a(TtmlNode.TAG_STYLE, "TEXT", false, 0, (String) null, 1));
            hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, new o.a(NativeComponentConstants.KEY_COMPONENT_TYPE, "TEXT", false, 0, (String) null, 1));
            hashMap.put("receive_time", new o.a("receive_time", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("msg_status", new o.a("msg_status", "INTEGER", true, 0, (String) null, 1));
            hashMap.put(TrackingKey.SHOW_TIME, new o.a(TrackingKey.SHOW_TIME, "INTEGER", true, 0, (String) null, 1));
            hashMap.put("force_show", new o.a("force_show", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("has_screen_on", new o.a("has_screen_on", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("extra_map", new o.a("extra_map", "TEXT", false, 0, (String) null, 1));
            hashMap.put("built_in", new o.a("built_in", "INTEGER", true, 0, (String) null, 1));
            hashMap.put("permanent_msg_status", new o.a("permanent_msg_status", "INTEGER", true, 0, (String) null, 1));
            androidx.room.util.o oVar = new androidx.room.util.o("msg_standard", hashMap, new HashSet(0), new HashSet(0));
            androidx.room.util.o b11 = androidx.room.util.o.b(bVar2, "msg_standard");
            if (!oVar.equals(b11)) {
                return new d0.a(false, "msg_standard(com.transsion.mpush.api.LocalPushMessage).\n Expected:\n" + oVar + "\n Found:\n" + b11);
            }
            HashMap hashMap2 = new HashMap(5);
            hashMap2.put("id", new o.a("id", "INTEGER", true, 1, (String) null, 1));
            hashMap2.put("deeplink", new o.a("deeplink", "TEXT", false, 0, (String) null, 1));
            hashMap2.put("subject_id", new o.a("subject_id", "TEXT", false, 0, (String) null, 1));
            hashMap2.put("image", new o.a("image", "TEXT", false, 0, (String) null, 1));
            hashMap2.put(CampaignEx.JSON_KEY_TITLE, new o.a(CampaignEx.JSON_KEY_TITLE, "TEXT", false, 0, (String) null, 1));
            androidx.room.util.o oVar2 = new androidx.room.util.o("permanent_push_message", hashMap2, new HashSet(0), new HashSet(0));
            androidx.room.util.o b12 = androidx.room.util.o.b(bVar2, "permanent_push_message");
            if (oVar2.equals(b12)) {
                return new d0.a(true, (String) null);
            }
            return new d0.a(false, "permanent_push_message(com.transsion.mpush.api.PermanentPushMessage).\n Expected:\n" + oVar2 + "\n Found:\n" + b12);
        }

        public void f(b bVar) {
        }

        public void h(b bVar) {
        }
    }
}
