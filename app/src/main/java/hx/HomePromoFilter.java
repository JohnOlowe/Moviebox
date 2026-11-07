package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Locale;

import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;

/**
 * Strips the "Get Free Premium" / "Invite New Friends. Get Free Premium. Go" referral promo
 * from Home operating responses and cached MMKV feed payloads, suppresses the startup
 * "Create Study Profile" consume-judge prompt, and provides the region-agnostic empty
 * device-sessions fallback so "Link Devices" works in all regions.
 */
public final class HomePromoFilter {

    private static final String[] MMKV_OPERATING_KEYS = new String[]{
            "main_operating_data",
            "ugc_operating_data",
            "home_operating_data"
    };

    private HomePromoFilter() {}

    public static boolean isOperatingPath(String encodedPath) {
        if (encodedPath == null) return false;
        return encodedPath.endsWith("/tab-operating")
                || encodedPath.contains("/operating/tab-operating");
    }

    public static boolean isDeviceSessionsPath(String encodedPath) {
        return encodedPath != null && encodedPath.endsWith("/user-api/device-sessions");
    }

    public static boolean isKidsConsumeJudgeRequest(Request request) {
        if (request == null) return false;
        String path = request.url().encodedPath();
        if (path != null && (path.contains("consume-judge") || path.contains("consume_judge"))) {
            return true;
        }
        if (!"POST".equalsIgnoreCase(request.method())) return false;
        if (path == null || (!path.contains("kids") && !path.contains("consume"))) return false;
        try {
            RequestBody body = request.body();
            if (body == null || body.contentLength() > 4096) return false;
            Buffer buf = new Buffer();
            body.writeTo(buf);
            String utf8 = buf.readUtf8();
            return utf8.contains("USER_CONSUME_EDUCATION");
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static String emptyDeviceSessionsJson() {
        return "{\"code\":0,\"message\":\"OK\",\"data\":[]}";
    }

    public static String emptyKidsConsumeJudgeJson() {
        return "{\"code\":0,\"message\":\"OK\",\"data\":{\"list\":[]}}";
    }

    /**
     * Filters out "Get Free Premium" / "Invite New Friends" items from /tab-operating JSON
     * (and cached MainOperateData JSON where the list key is "items" or "operatingList"),
     * leaving all other Home banners and rows untouched.
     */
    public static String filterOperatingJson(String rawBody) {
        if (rawBody == null || rawBody.isEmpty()) return rawBody;
        String lower = rawBody.toLowerCase(Locale.ROOT);
        if (!lower.contains("free premium")
                && !lower.contains("invite new friends")
                && !lower.contains("invite-friends")
                && !lower.contains("fission_reward")) {
            return rawBody;
        }
        try {
            JSONObject root = new JSONObject(rawBody);
            boolean changed = false;
            changed |= filterListsInObject(root);
            JSONObject data = root.optJSONObject("data");
            if (data != null) {
                changed |= filterListsInObject(data);
            }
            return changed ? root.toString() : rawBody;
        } catch (Throwable ignored) {
            return rawBody;
        }
    }

    private static boolean filterListsInObject(JSONObject container) {
        boolean changed = false;
        for (String key : new String[]{"operatingList", "items", "ops"}) {
            JSONArray arr = container.optJSONArray(key);
            if (arr == null || arr.length() == 0) continue;
            JSONArray filtered = new JSONArray();
            boolean removedHere = false;
            for (int i = 0; i < arr.length(); i++) {
                Object elem = arr.opt(i);
                if (elem instanceof JSONObject && isFreePremiumPromoItem((JSONObject) elem)) {
                    removedHere = true;
                } else {
                    filtered.put(elem);
                }
            }
            if (removedHere) {
                try {
                    container.put(key, filtered);
                    changed = true;
                } catch (Throwable ignored) {}
            }
        }
        return changed;
    }

    static boolean isFreePremiumPromoItem(JSONObject item) {
        if (item == null) return false;
        String title = item.optString("title", "").trim().toLowerCase(Locale.ROOT);
        if (title.contains("get free premium") || title.contains("invite new friends")) {
            return true;
        }
        // Check nested banner / customData / deepLink / subjects / jumpUrl fields
        String dump = item.toString().toLowerCase(Locale.ROOT);
        if (dump.contains("invite-friends")
                || dump.contains("fission_reward")
                || dump.contains("invite new friends. get free premium")) {
            return true;
        }
        return false;
    }

    /**
     * Sanitizes any previously cached Home operating feed in MMKV so "Get Free Premium"
     * never flashes from disk cache before the network refresh completes.
     */
    public static void sanitizeCachedHomeData() {
        try {
            Object mmkv = resolveDefaultMmkv();
            if (mmkv == null) return;
            Method getStr = mmkv.getClass().getMethod("getString", String.class, String.class);
            Method putStr = mmkv.getClass().getMethod("putString", String.class, String.class);
            for (String key : MMKV_OPERATING_KEYS) {
                Object val = getStr.invoke(mmkv, key, null);
                if (val instanceof String && !((String) val).isEmpty()) {
                    String original = (String) val;
                    String cleaned = filterOperatingJson(original);
                    if (!original.equals(cleaned)) {
                        putStr.invoke(mmkv, key, cleaned);
                    }
                }
            }
        } catch (Throwable ignored) {}
    }

    /**
     * Suppresses the "Create Study Profile" / "Switch to Kids Mode" startup popup via both
     * KidsAccountManager methods and underlying MMKV timestamps.
     */
    public static void suppressStudyProfileStartupDialog() {
        long now = System.currentTimeMillis();
        try {
            Object mmkv = resolveDefaultMmkv();
            if (mmkv != null) {
                for (Method m : mmkv.getClass().getMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (("putLong".equals(m.getName()) || "t".equals(m.getName()))
                            && p.length == 2 && p[0] == String.class && p[1] == long.class) {
                        m.invoke(mmkv, "kids_create_dialog_dismiss_visitor", Long.valueOf(now));
                        m.invoke(mmkv, "kids_switch_dialog_dismiss_visitor", Long.valueOf(now));
                        break;
                    }
                }
            }
        } catch (Throwable ignored) {}
        try {
            Class<?> kamClass = Class.forName("com.transsion.baselib.kids.KidsAccountManager");
            Field aField = kamClass.getDeclaredField("a");
            aField.setAccessible(true);
            Object instance = aField.get(null);
            if (instance != null) {
                try {
                    Method k = kamClass.getDeclaredMethod("k");
                    k.setAccessible(true);
                    k.invoke(instance);
                } catch (Throwable ignored) {}
                try {
                    Method l = kamClass.getDeclaredMethod("l");
                    l.setAccessible(true);
                    l.invoke(instance);
                } catch (Throwable ignored) {}
            }
        } catch (Throwable ignored) {}
    }

    static Object resolveDefaultMmkv() {
        try {
            Class<?> launchClass = Class.forName("com.transsion.baselib.report.launch.b");
            Field aField = launchClass.getDeclaredField("a");
            aField.setAccessible(true);
            Object helper = aField.get(null);
            Method bMethod = launchClass.getDeclaredMethod("b");
            bMethod.setAccessible(true);
            return bMethod.invoke(helper);
        } catch (Throwable ignored) {
            return null;
        }
    }
}
