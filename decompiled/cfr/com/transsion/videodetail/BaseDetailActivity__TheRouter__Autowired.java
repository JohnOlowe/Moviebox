/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.videodetail.BaseDetailActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class BaseDetailActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        Object object2 = object;
        String string2 = "int";
        String string3 = "java.lang.String";
        String string4 = "boolean";
        boolean bl = object instanceof BaseDetailActivity;
        if (bl) {
            int n8;
            Object object3 = object;
            object3 = (BaseDetailActivity)object;
            object2 = TheRouter.g();
            Iterator iterator = ((AbstractCollection)object2).iterator();
            while ((n8 = iterator.hasNext()) != 0) {
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                String string10;
                String string11;
                String string12;
                Object object4;
                Object object5;
                block84: {
                    boolean bl2;
                    block83: {
                        block82: {
                            block81: {
                                block80: {
                                    block79: {
                                        block78: {
                                            block77: {
                                                block76: {
                                                    block75: {
                                                        object5 = object2 = iterator.next();
                                                        object5 = (a)object2;
                                                        object4 = "boolean";
                                                        string12 = "autoDownload";
                                                        string11 = "";
                                                        string10 = "com.transsion.videodetail.BaseDetailActivity";
                                                        string9 = "autoDownload";
                                                        string8 = "No desc.";
                                                        string7 = null;
                                                        string6 = null;
                                                        object2 = new b((String)object4, string12, 0, string11, string10, string9, false, string8);
                                                        object2 = object5.a(string4, object3, (b)object2);
                                                        object2 = (Boolean)object2;
                                                        if (object2 == null) break block75;
                                                        n8 = ((Boolean)object2).booleanValue();
                                                        try {
                                                            ((BaseDetailActivity)object3).k = n8;
                                                        }
                                                        catch (Exception exception) {
                                                            bl2 = TheRouter.m();
                                                            if (!bl2) break block75;
                                                            exception.printStackTrace();
                                                        }
                                                    }
                                                    string12 = "boolean";
                                                    string7 = "autoPlay";
                                                    string10 = "";
                                                    string9 = "com.transsion.videodetail.BaseDetailActivity";
                                                    string6 = "autoPlay";
                                                    string5 = "No desc.";
                                                    string11 = null;
                                                    string8 = null;
                                                    object4 = object2;
                                                    object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                                    object2 = object5.a(string4, object3, (b)object2);
                                                    object2 = (Boolean)object2;
                                                    if (object2 == null) break block76;
                                                    n8 = ((Boolean)object2).booleanValue();
                                                    try {
                                                        ((BaseDetailActivity)object3).l = n8;
                                                    }
                                                    catch (Exception exception) {
                                                        bl2 = TheRouter.m();
                                                        if (!bl2) break block76;
                                                        exception.printStackTrace();
                                                    }
                                                }
                                                string12 = "boolean";
                                                string7 = "isMusicFloatViewClick";
                                                string10 = "";
                                                string9 = "com.transsion.videodetail.BaseDetailActivity";
                                                string6 = "isMusicFloatViewClick";
                                                string5 = "No desc.";
                                                string11 = null;
                                                string8 = null;
                                                object4 = object2;
                                                object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                                object2 = object5.a(string4, object3, (b)object2);
                                                object2 = (Boolean)object2;
                                                if (object2 == null) break block77;
                                                n8 = ((Boolean)object2).booleanValue();
                                                try {
                                                    ((BaseDetailActivity)object3).s = n8;
                                                }
                                                catch (Exception exception) {
                                                    bl2 = TheRouter.m();
                                                    if (!bl2) break block77;
                                                    exception.printStackTrace();
                                                }
                                            }
                                            string12 = "boolean";
                                            string7 = "is_music_liked_fragment";
                                            string10 = "";
                                            string9 = "com.transsion.videodetail.BaseDetailActivity";
                                            string6 = "isMusicLikedFragment";
                                            string5 = "No desc.";
                                            string11 = null;
                                            string8 = null;
                                            object4 = object2;
                                            object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                            object2 = object5.a(string4, object3, (b)object2);
                                            object2 = (Boolean)object2;
                                            if (object2 == null) break block78;
                                            n8 = ((Boolean)object2).booleanValue();
                                            try {
                                                ((BaseDetailActivity)object3).r = n8;
                                            }
                                            catch (Exception exception) {
                                                bl2 = TheRouter.m();
                                                if (!bl2) break block78;
                                                exception.printStackTrace();
                                            }
                                        }
                                        string12 = "int";
                                        string7 = "episode";
                                        string10 = "";
                                        string9 = "com.transsion.videodetail.BaseDetailActivity";
                                        string6 = "targetEp";
                                        string5 = "No desc.";
                                        string11 = null;
                                        string8 = null;
                                        object4 = object2;
                                        object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                        object2 = object5.a(string2, object3, (b)object2);
                                        object2 = (Integer)object2;
                                        if (object2 == null) break block79;
                                        n8 = (Integer)object2;
                                        try {
                                            ((BaseDetailActivity)object3).q = n8;
                                        }
                                        catch (Exception exception) {
                                            bl2 = TheRouter.m();
                                            if (!bl2) break block79;
                                            exception.printStackTrace();
                                        }
                                    }
                                    string12 = "int";
                                    string7 = "season";
                                    string10 = "";
                                    string9 = "com.transsion.videodetail.BaseDetailActivity";
                                    string6 = "curSeason";
                                    string5 = "No desc.";
                                    string11 = null;
                                    string8 = null;
                                    object4 = object2;
                                    object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                    object2 = object5.a(string2, object3, (b)object2);
                                    object2 = (Integer)object2;
                                    if (object2 == null) break block80;
                                    n8 = (Integer)object2;
                                    try {
                                        ((BaseDetailActivity)object3).p = n8;
                                    }
                                    catch (Exception exception) {
                                        bl2 = TheRouter.m();
                                        if (!bl2) break block80;
                                        exception.printStackTrace();
                                    }
                                }
                                string12 = "int";
                                string7 = "yy_preload_id";
                                string10 = "";
                                string9 = "com.transsion.videodetail.BaseDetailActivity";
                                string6 = "preloadId";
                                string5 = "No desc.";
                                string11 = null;
                                string8 = null;
                                object4 = object2;
                                object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                                object2 = object5.a(string2, object3, (b)object2);
                                object2 = (Integer)object2;
                                if (object2 == null) break block81;
                                n8 = (Integer)object2;
                                try {
                                    ((BaseDetailActivity)object3).o = n8;
                                }
                                catch (Exception exception) {
                                    bl2 = TheRouter.m();
                                    if (!bl2) break block81;
                                    exception.printStackTrace();
                                }
                            }
                            string12 = "java.lang.String";
                            string7 = "id";
                            string10 = "";
                            string9 = "com.transsion.videodetail.BaseDetailActivity";
                            string6 = "id";
                            string5 = "No desc.";
                            string11 = null;
                            string8 = null;
                            object4 = object2;
                            object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                            object2 = object5.a(string3, object3, (b)object2);
                            object2 = (String)object2;
                            if (object2 == null) break block82;
                            try {
                                ((BaseDetailActivity)object3).i = object2;
                            }
                            catch (Exception exception) {
                                bl2 = TheRouter.m();
                                if (!bl2) break block82;
                                exception.printStackTrace();
                            }
                        }
                        string12 = "java.lang.String";
                        string7 = "module_name";
                        string10 = "";
                        string9 = "com.transsion.videodetail.BaseDetailActivity";
                        string6 = "moduleName";
                        string5 = "No desc.";
                        string11 = null;
                        string8 = null;
                        object4 = object2;
                        object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                        object2 = object5.a(string3, object3, (b)object2);
                        object2 = (String)object2;
                        if (object2 == null) break block83;
                        try {
                            ((BaseDetailActivity)object3).n = object2;
                        }
                        catch (Exception exception) {
                            bl2 = TheRouter.m();
                            if (!bl2) break block83;
                            exception.printStackTrace();
                        }
                    }
                    string12 = "java.lang.String";
                    string7 = "ops";
                    string10 = "";
                    string9 = "com.transsion.videodetail.BaseDetailActivity";
                    string6 = "ops";
                    string5 = "No desc.";
                    string11 = null;
                    string8 = null;
                    object4 = object2;
                    object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                    object2 = object5.a(string3, object3, (b)object2);
                    object2 = (String)object2;
                    if (object2 == null) break block84;
                    try {
                        ((BaseDetailActivity)object3).j = object2;
                    }
                    catch (Exception exception) {
                        bl2 = TheRouter.m();
                        if (!bl2) break block84;
                        exception.printStackTrace();
                    }
                }
                string12 = "java.lang.String";
                string7 = "resourceId";
                string10 = "";
                string9 = "com.transsion.videodetail.BaseDetailActivity";
                string6 = "autoPlayResourceId";
                string5 = "No desc.";
                string11 = null;
                string8 = null;
                object4 = object2;
                object2 = new b(string12, string7, 0, string10, string9, string6, false, string5);
                object2 = object5.a(string3, object3, (b)object2);
                if ((object2 = (String)object2) == null) continue;
                try {
                    ((BaseDetailActivity)object3).m = object2;
                }
                catch (Exception exception) {
                    boolean bl3 = TheRouter.m();
                    if (!bl3) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

