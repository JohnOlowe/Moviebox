/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.activity;

import bg.a;
import com.therouter.TheRouter;
import com.therouter.router.b;
import com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity;
import java.util.AbstractCollection;
import java.util.Iterator;

public class UGCVideoDetailActivity__TheRouter__Autowired {
    public static final String TAG = "Created by kymjs, and APT Version is 1.3.0.";
    public static final String THEROUTER_APT_VERSION = "1.3.0";

    public static void autowiredInject(Object object) {
        String string2 = "java.lang.String";
        boolean bl = object instanceof UGCVideoDetailActivity;
        if (bl) {
            boolean bl2;
            object = (UGCVideoDetailActivity)object;
            Iterator iterator = ((AbstractCollection)TheRouter.g()).iterator();
            while (bl2 = iterator.hasNext()) {
                int n8;
                Object object2;
                String string3;
                String string4;
                String string5;
                String string6;
                String string7;
                String string8;
                String string9;
                Object object3;
                Object object4;
                Object object5;
                block86: {
                    boolean bl3;
                    block85: {
                        block84: {
                            block83: {
                                block82: {
                                    block81: {
                                        block80: {
                                            block79: {
                                                block78: {
                                                    block77: {
                                                        block76: {
                                                            object5 = (a)iterator.next();
                                                            object4 = "boolean";
                                                            object3 = "boolean";
                                                            string9 = "ugc_without_history";
                                                            string8 = "";
                                                            string7 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                                            string6 = "withoutHistory";
                                                            string5 = "No desc.";
                                                            string4 = null;
                                                            string3 = null;
                                                            object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                                                            object4 = object5.a((String)object4, object, (b)object2);
                                                            object4 = (Boolean)object4;
                                                            if (object4 == null) break block76;
                                                            n8 = ((Boolean)object4).booleanValue();
                                                            try {
                                                                ((UGCVideoDetailActivity)object).s = n8;
                                                            }
                                                            catch (Exception exception) {
                                                                bl3 = TheRouter.m();
                                                                if (!bl3) break block76;
                                                                exception.printStackTrace();
                                                            }
                                                        }
                                                        object4 = "int";
                                                        object3 = "int";
                                                        string9 = "ugc_bottom_fragment_selected";
                                                        string8 = "";
                                                        string7 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                                        string6 = "bottomFragmentSelected";
                                                        string5 = "No desc.";
                                                        string4 = null;
                                                        string3 = null;
                                                        object2 = new b((String)object3, string9, 0, string8, string7, string6, false, string5);
                                                        object4 = object5.a((String)object4, object, (b)object2);
                                                        object4 = (Integer)object4;
                                                        if (object4 == null) break block77;
                                                        n8 = (Integer)object4;
                                                        try {
                                                            ((UGCVideoDetailActivity)object).r = n8;
                                                        }
                                                        catch (Exception exception) {
                                                            bl3 = TheRouter.m();
                                                            if (!bl3) break block77;
                                                            exception.printStackTrace();
                                                        }
                                                    }
                                                    string9 = "java.lang.String";
                                                    string4 = "collection_id";
                                                    string7 = "";
                                                    string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                                    string3 = "collectionId";
                                                    object2 = "No desc.";
                                                    string8 = null;
                                                    string5 = null;
                                                    object3 = object4;
                                                    object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                                                    object4 = object5.a(string2, object, (b)object4);
                                                    object4 = (String)object4;
                                                    if (object4 == null) break block78;
                                                    try {
                                                        ((UGCVideoDetailActivity)object).j = object4;
                                                    }
                                                    catch (Exception exception) {
                                                        bl3 = TheRouter.m();
                                                        if (!bl3) break block78;
                                                        exception.printStackTrace();
                                                    }
                                                }
                                                string9 = "java.lang.String";
                                                string4 = "from_opt_id";
                                                string7 = "";
                                                string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                                string3 = "fromOptId";
                                                object2 = "No desc.";
                                                string8 = null;
                                                string5 = null;
                                                object3 = object4;
                                                object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                                                object4 = object5.a(string2, object, (b)object4);
                                                object4 = (String)object4;
                                                if (object4 == null) break block79;
                                                try {
                                                    ((UGCVideoDetailActivity)object).n = object4;
                                                }
                                                catch (Exception exception) {
                                                    bl3 = TheRouter.m();
                                                    if (!bl3) break block79;
                                                    exception.printStackTrace();
                                                }
                                            }
                                            string9 = "java.lang.String";
                                            string4 = "id";
                                            string7 = "";
                                            string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                            string3 = "videoId";
                                            object2 = "No desc.";
                                            string8 = null;
                                            string5 = null;
                                            object3 = object4;
                                            object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                                            object4 = object5.a(string2, object, (b)object4);
                                            object4 = (String)object4;
                                            if (object4 == null) break block80;
                                            try {
                                                ((UGCVideoDetailActivity)object).i = object4;
                                            }
                                            catch (Exception exception) {
                                                bl3 = TheRouter.m();
                                                if (!bl3) break block80;
                                                exception.printStackTrace();
                                            }
                                        }
                                        string9 = "java.lang.String";
                                        string4 = "ops";
                                        string7 = "";
                                        string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                        string3 = "ops";
                                        object2 = "No desc.";
                                        string8 = null;
                                        string5 = null;
                                        object3 = object4;
                                        object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                                        object4 = object5.a(string2, object, (b)object4);
                                        object4 = (String)object4;
                                        if (object4 == null) break block81;
                                        try {
                                            ((UGCVideoDetailActivity)object).m = object4;
                                        }
                                        catch (Exception exception) {
                                            bl3 = TheRouter.m();
                                            if (!bl3) break block81;
                                            exception.printStackTrace();
                                        }
                                    }
                                    string9 = "java.lang.String";
                                    string4 = "parent_track_id";
                                    string7 = "";
                                    string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                    string3 = "previousPageTrackId";
                                    object2 = "No desc.";
                                    string8 = null;
                                    string5 = null;
                                    object3 = object4;
                                    object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                                    object4 = object5.a(string2, object, (b)object4);
                                    object4 = (String)object4;
                                    if (object4 == null) break block82;
                                    try {
                                        ((UGCVideoDetailActivity)object).q = object4;
                                    }
                                    catch (Exception exception) {
                                        bl3 = TheRouter.m();
                                        if (!bl3) break block82;
                                        exception.printStackTrace();
                                    }
                                }
                                string9 = "java.lang.String";
                                string4 = "parent_video_id";
                                string7 = "";
                                string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                                string3 = "previousPageVideoId";
                                object2 = "No desc.";
                                string8 = null;
                                string5 = null;
                                object3 = object4;
                                object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                                object4 = object5.a(string2, object, (b)object4);
                                object4 = (String)object4;
                                if (object4 == null) break block83;
                                try {
                                    ((UGCVideoDetailActivity)object).p = object4;
                                }
                                catch (Exception exception) {
                                    bl3 = TheRouter.m();
                                    if (!bl3) break block83;
                                    exception.printStackTrace();
                                }
                            }
                            string9 = "java.lang.String";
                            string4 = "subject_id";
                            string7 = "";
                            string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                            string3 = "subjectId";
                            object2 = "No desc.";
                            string8 = null;
                            string5 = null;
                            object3 = object4;
                            object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                            object4 = object5.a(string2, object, (b)object4);
                            object4 = (String)object4;
                            if (object4 == null) break block84;
                            try {
                                ((UGCVideoDetailActivity)object).k = object4;
                            }
                            catch (Exception exception) {
                                bl3 = TheRouter.m();
                                if (!bl3) break block84;
                                exception.printStackTrace();
                            }
                        }
                        string9 = "java.lang.String";
                        string4 = "tab_id";
                        string7 = "";
                        string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                        string3 = "homeTabId";
                        object2 = "No desc.";
                        string8 = null;
                        string5 = null;
                        object3 = object4;
                        object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                        object4 = object5.a(string2, object, (b)object4);
                        object4 = (String)object4;
                        if (object4 == null) break block85;
                        try {
                            ((UGCVideoDetailActivity)object).t = object4;
                        }
                        catch (Exception exception) {
                            bl3 = TheRouter.m();
                            if (!bl3) break block85;
                            exception.printStackTrace();
                        }
                    }
                    string9 = "java.lang.String";
                    string4 = "ugcCategory";
                    string7 = "";
                    string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                    string3 = "type";
                    object2 = "No desc.";
                    string8 = null;
                    string5 = null;
                    object3 = object4;
                    object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                    object4 = object5.a(string2, object, (b)object4);
                    object4 = (String)object4;
                    if (object4 == null) break block86;
                    try {
                        ((UGCVideoDetailActivity)object).l = object4;
                    }
                    catch (Exception exception) {
                        bl3 = TheRouter.m();
                        if (!bl3) break block86;
                        exception.printStackTrace();
                    }
                }
                string9 = "java.lang.String";
                string4 = "videoStyle";
                string7 = "";
                string6 = "com.transsion.ugcvideodetail.activity.UGCVideoDetailActivity";
                string3 = "pageStyle";
                object2 = "No desc.";
                string8 = null;
                string5 = null;
                object3 = object4;
                object4 = new b(string9, string4, 0, string7, string6, string3, false, (String)object2);
                object5 = object5.a(string2, object, (b)object4);
                if ((object5 = (String)object5) == null) continue;
                try {
                    ((UGCVideoDetailActivity)object).o = object5;
                }
                catch (Exception exception) {
                    n8 = TheRouter.m() ? 1 : 0;
                    if (n8 == 0) continue;
                    exception.printStackTrace();
                }
            }
        }
    }
}

