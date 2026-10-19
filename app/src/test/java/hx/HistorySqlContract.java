package hx;

import org.json.JSONArray;
import org.json.JSONObject;

/** Exports the production SQL selectors for tests using Python's real SQLite engine. */
public final class HistorySqlContract {
    public static void main(String[] args) throws Exception {
        JSONObject out = new JSONObject();
        JSONArray predicates = new JSONArray();
        for (int rank = 1; rank <= 485; rank++) predicates.put(HistoryResources.rankPredicate(rank));
        out.put("rankPredicates", predicates);
        out.put("ownedPredicate", HistoryResources.ownedPredicate());
        out.put("native480Key", HistoryResources.duplicateKey("1913917475087862560", 2, 4, 480));
        out.put("native1080Key", HistoryResources.duplicateKey("4521954582964093432", 2, 4, 1080));
        System.out.println(out.toString());
    }
}
