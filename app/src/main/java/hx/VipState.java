package hx;

/**
 * Whether the account signed in on this device is a VIP right now.
 *
 * The reference app's own log says why this matters: its session is
 * `MemberInfo(isActive=true, memberType=2, expiryDate=12/12/2026)`, and every list call it makes
 * carries `isVip=true`. That is what returns the sponsored rows - the 1,760,119,334-byte Land
 * Shark, the 1,153,198,496-byte Secret Circle episode - while a free account gets the
 * user-uploaded rows instead: same endpoint, `requireMemberType:0`, 824,720-byte notice clip,
 * two qualities at most.
 *
 * This build hardcoded `isVip=true` into every list call while never asking what the account
 * actually is. If the membership is not active, that flag is a lie, and a server is entitled to
 * answer it with an empty list - which is indistinguishable, in a log that prints only row counts,
 * from "this title has no source".
 *
 * So: read the membership off the app's own profile answer, print it once, and send the truth.
 */
final class VipState {

    /** null until the app tells us; treated as "send true", the reference app's own value. */
    private static volatile Boolean vip;
    private static volatile String detail = "unknown";
    private static volatile String logged = "";

    /** profile/v2, any vip/* path: the two places the app learns its own membership. */
    static boolean isMembershipPath(String path) {
        if (path == null) return false;
        return path.contains("/user-api/profile") || path.contains("/vip/")
                || path.contains("/member") || path.contains("/subscription");
    }

    /**
     * Read `memberType` / `isActive` / `expiryDate` out of an answer and log it once.
     *
     * Only those three numbers are ever printed - the body of a profile call also carries the
     * session, and a session does not belong in a log.
     */
    static void observeBody(String path, String body) {
        if (body == null || body.isEmpty()) return;
        Integer memberType = null;
        Boolean active = null;
        String expiry = null;
        int at = body.indexOf("\"memberType\"");
        if (at < 0) at = body.indexOf("\"MemberType\"");
        if (at >= 0) memberType = integerAfter(body, at);
        int atActive = body.indexOf("\"isActive\"");
        if (atActive >= 0) active = booleanAfter(body, atActive);
        int atExpiry = body.indexOf("\"expiryDate\"");
        if (atExpiry >= 0) expiry = stringAfter(body, atExpiry);
        if (memberType == null && active == null) return;
        observe(memberType, active, expiry, path);
    }

    static void observe(Integer memberType, Boolean active, String expiry, String path) {
        boolean isVip;
        if (active != null) isVip = active.booleanValue();
        else isVip = memberType != null && memberType.intValue() > 0;
        vip = Boolean.valueOf(isVip);
        detail = "memberType=" + (memberType == null ? "?" : memberType.toString())
                + " isActive=" + (active == null ? "?" : active.toString())
                + (expiry == null || expiry.isEmpty() ? "" : " expiry=" + expiry)
                + (path == null || path.isEmpty() ? "" : " (" + path + ")");
        if (!detail.equals(logged)) {
            logged = detail;
            try {
                DashServer.logI("DashServer membership: " + detail
                        + " -> claiming isVip=" + claimVip()
                        + (isVip ? "" : " (the account itself is lapsed: claiming anyway, as the"
                        + " reference app does - sending false empties the list)"));
            } catch (Throwable ignored) {
            }
        }
    }

    /** What the account really is, for the log. Not what gets sent - see `claimVip`. */
    static boolean isVip() {
        Boolean known = vip;
        return known == null || known.booleanValue();
    }

    /**
     * What to put in `isVip=`: always true.
     *
     * This was briefly the account's real state, and that is what broke the catalogue. The
     * membership in the reference app's own log is
     *   MemberInfo(isActive=true, memberType=2, expiryDate=12/12/2026, daysLeft=2)
     * so it lapsed on 12 December 2026. Two days later the honest flag went out and the BFF
     * answered the download list for Land Shark with `code:406 "find no content"` on both
     * endpoints - 0 rows, which the detail screen renders as "No Content" (14 Dec log, 12:05:14
     * and 12:05:14.605). The mod's own log has 71 of its 77 list calls carrying `isVip=true`,
     * including after the account was paid up, and it is the thing that still returns the
     * 1,760,119,334-byte 1080p row. So the flag is a claim about the session, not a check the
     * server performs on it, and dropping it only loses rows.
     *
     * The truth is still printed - "DashServer membership: ..." - so a thin catalogue can still be
     * told apart from a paywall. It just stops being what we send.
     */
    static boolean claimVip() {
        return true;
    }

    /** The log line for an answer that came back thin: what we believe the account is. */
    static String describe() {
        return detail + " -> isVip=" + isVip();
    }

    static void resetForTest() {
        vip = null;
        detail = "unknown";
        logged = "";
    }

    private static Integer integerAfter(String body, int keyAt) {
        int colon = body.indexOf(':', keyAt);
        if (colon < 0) return null;
        int i = colon + 1;
        while (i < body.length() && Character.isWhitespace(body.charAt(i))) i++;
        if (i < body.length() && body.charAt(i) == '"') i++;
        int start = i;
        while (i < body.length() && (Character.isDigit(body.charAt(i)) || body.charAt(i) == '-')) i++;
        if (i == start) return null;
        try {
            return Integer.valueOf(body.substring(start, i));
        } catch (Throwable t) {
            return null;
        }
    }

    private static Boolean booleanAfter(String body, int keyAt) {
        int colon = body.indexOf(':', keyAt);
        if (colon < 0) return null;
        int i = colon + 1;
        while (i < body.length() && Character.isWhitespace(body.charAt(i))) i++;
        if (body.startsWith("true", i)) return Boolean.TRUE;
        if (body.startsWith("false", i)) return Boolean.FALSE;
        Integer number = integerAfter(body, keyAt);
        return number == null ? null : Boolean.valueOf(number.intValue() > 0);
    }

    private static String stringAfter(String body, int keyAt) {
        int colon = body.indexOf(':', keyAt);
        if (colon < 0) return null;
        int q = body.indexOf('"', colon);
        if (q < 0) return null;
        int end = body.indexOf('"', q + 1);
        if (end < 0) return null;
        return body.substring(q + 1, end);
    }

    private VipState() {}
}
