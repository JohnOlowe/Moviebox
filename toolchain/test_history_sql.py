#!/usr/bin/env python3
"""Regression contracts on actual SQLite, using SQL emitted by the production Java code.
All data is synthetic except two public catalog IDs/sizes from the diagnostic comparison.
No user database is loaded, modified, embedded, or imported by these tests or the app.
"""
import json
from pathlib import Path
import sqlite3
import subprocess
import sys
import tempfile
import unittest

CONTRACT = json.loads(subprocess.check_output(
    [sys.argv[1], '-cp', sys.argv[2], 'hx.HistorySqlContract'], text=True))


class HistorySqlTest(unittest.TestCase):
    def setUp(self):
        self.db = sqlite3.connect(':memory:', isolation_level=None)
        self.db.execute('''CREATE TABLE download_table (
            url TEXT NOT NULL PRIMARY KEY, resourceId TEXT, taskId TEXT, subjectId TEXT,
            se INTEGER, ep INTEGER, resolution INTEGER, status INTEGER, size INTEGER,
            progress INTEGER, path TEXT, readProgress INTEGER DEFAULT 0)''')
        self.db.executemany('INSERT INTO download_table VALUES (?,?,?,?,?,?,?,?,?,?,?,?)', [
            (f'http://127.0.0.1/stream.mp4?subjectId=subject{r}&histRank={r}&histEp=1',
             f'ported_res_{r}_1', f'ported_res_{r}_1', f'subject{r}', 0, 0, 1080, 5, 1000, 1000, f'/missing/{r}.mp4', 0)
            for r in range(1, 486)
        ])

    def tearDown(self):
        self.db.close()

    def test_every_rank_selects_only_its_own_rows(self):
        for rank, predicate in enumerate(CONTRACT['rankPredicates'], 1):
            rows = self.db.execute('SELECT resourceId FROM download_table WHERE ' + predicate).fetchall()
            self.assertEqual([(f'ported_res_{rank}_1',)], rows, f'rank {rank}')

    def test_reproduces_old_like_wildcard_bug_but_new_selector_does_not(self):
        wrong = self.db.execute("SELECT COUNT(*) FROM download_table WHERE resourceId LIKE 'ported_res_1_%'").fetchone()[0]
        self.assertGreater(wrong, 100)
        self.db.execute('DELETE FROM download_table WHERE ' + CONTRACT['rankPredicates'][0])
        self.assertEqual(484, self.db.execute('SELECT COUNT(*) FROM download_table').fetchone()[0])
        self.assertEqual(1, self.db.execute("SELECT COUNT(*) FROM download_table WHERE resourceId='ported_res_100_1'").fetchone()[0])

    def test_canonical_resource_id_still_has_precise_history_ownership(self):
        self.db.execute("UPDATE download_table SET resourceId='real-resource-1' WHERE taskId='ported_res_1_1'")
        rows = self.db.execute('SELECT resourceId FROM download_table WHERE ' + CONTRACT['rankPredicates'][0]).fetchall()
        self.assertEqual([('real-resource-1',)], rows)
        # If a native re-download replaces taskId, the URL still carries exact provenance.
        self.db.execute("UPDATE download_table SET taskId='native-uuid' WHERE resourceId='real-resource-1'")
        rows = self.db.execute('SELECT resourceId FROM download_table WHERE ' + CONTRACT['rankPredicates'][0]).fetchall()
        self.assertEqual([('real-resource-1',)], rows)

    def test_native_downloads_and_two_qualities_are_outside_history_cleanup(self):
        for rid, quality, size in [('1913917475087862560', 480, 113835470), ('4521954582964093432', 1080, 662829740)]:
            self.db.execute('INSERT INTO download_table VALUES (?,?,?,?,?,?,?,?,?,?,?,?)',
                            ('native-' + rid, rid, None, '5209002732488643616', 2, 4, quality, 5, size, size, '/native/' + rid, 1234))
        before = self.db.execute("SELECT * FROM download_table WHERE subjectId='5209002732488643616'").fetchall()
        self.db.execute('DELETE FROM download_table WHERE ' + CONTRACT['ownedPredicate'])
        self.assertEqual(before, self.db.execute('SELECT * FROM download_table').fetchall())
        self.assertNotEqual(CONTRACT['native480Key'], CONTRACT['native1080Key'])

    def test_transaction_failure_rolls_back_deletions(self):
        before = self.db.execute('SELECT * FROM download_table ORDER BY url').fetchall()
        self.db.execute('BEGIN')
        try:
            self.db.execute('DELETE FROM download_table WHERE ' + CONTRACT['rankPredicates'][0])
            self.db.execute("INSERT INTO download_table(url) VALUES (NULL)")
            self.fail("Expected a NOT NULL insert failure")
        except sqlite3.IntegrityError:
            self.db.execute('ROLLBACK')
        self.assertEqual(before, self.db.execute('SELECT * FROM download_table ORDER BY url').fetchall())

    def test_resource_id_lookup_and_file_existence_are_independent(self):
        # Contract used by native q(resourceId) + LocalVideoDetailInterceptor, not an Android UI test.
        self.db.execute("UPDATE download_table SET resourceId='catalog-1080' WHERE taskId='ported_res_1_1'")
        row = self.db.execute("SELECT status,path FROM download_table WHERE resourceId='catalog-1080'").fetchone()
        self.assertEqual(5, row[0])
        self.assertFalse(Path(row[1]).is_file())  # completed history -> Download again, not a new unchecked download
        with tempfile.TemporaryDirectory() as tmp:
            movie = Path(tmp) / 'existing.mp4'
            movie.write_bytes(b'test-only file-existence fixture')
            self.db.execute("UPDATE download_table SET path=? WHERE resourceId='catalog-1080'", (str(movie),))
            path = self.db.execute("SELECT path FROM download_table WHERE resourceId='catalog-1080'").fetchone()[0]
            self.assertTrue(Path(path).is_file())
            self.assertGreater(Path(path).stat().st_size, 0)


if __name__ == '__main__':
    unittest.main(argv=[sys.argv[0]], verbosity=2)
