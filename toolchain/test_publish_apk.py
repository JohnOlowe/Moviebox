#!/usr/bin/env python3
"""Exercise the real publisher against isolated local Git remotes.

These are Git/workflow tests: tiny fake APKs and mocked APK-verification tools avoid
shipping Android tooling or binaries in fixtures. Actual APK validation is still
performed by build.sh and publish-apk.sh against the signed production artifact.
"""
import os
from pathlib import Path
import shutil
import subprocess
import tempfile
import unittest

ROOT = Path(__file__).resolve().parent.parent
BRANCH = subprocess.check_output(
    ['git', 'symbolic-ref', '--quiet', '--short', 'HEAD'], cwd=ROOT, text=True).strip()


class PublishApkTest(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory(prefix='moviebox-publisher-')
        root = Path(self.tmp.name)
        self.work = root / 'source'
        self.remote = root / 'remote.git'
        self.vendor = root / 'vendor'
        self.work.mkdir()
        self.vendor.mkdir()
        self.env = dict(os.environ, ANDROID_VENDOR=str(self.vendor),
                        GIT_CONFIG_GLOBAL='/dev/null', GIT_CONFIG_NOSYSTEM='1',
                        GIT_AUTHOR_NAME='Publisher test', GIT_COMMITTER_NAME='Publisher test',
                        GIT_AUTHOR_EMAIL='test@example.invalid', GIT_COMMITTER_EMAIL='test@example.invalid')
        for key in ['GIT_DIR', 'GIT_WORK_TREE', 'GIT_INDEX_FILE', 'GIT_OBJECT_DIRECTORY',
                    'GIT_ALTERNATE_OBJECT_DIRECTORIES']:
            self.env.pop(key, None)
        self.run_cmd(['git', 'init', '--initial-branch', BRANCH, str(self.work)])
        self.run_cmd(['git', 'init', '--bare', '--initial-branch', BRANCH, str(self.remote)])
        self.git('remote', 'add', 'origin', str(self.remote))
        self.git('config', 'commit.gpgsign', 'false')
        self.git('config', 'core.hooksPath', '/dev/null')
        shutil.copy2(ROOT / 'publish-apk.sh', self.work / 'publish-apk.sh')
        (self.work / '.gitignore').write_text('*.apk\napp/build/\n')
        (self.work / 'source.txt').write_text('source version one\n')
        tools = self.work / 'toolchain'
        tools.mkdir()
        (tools / 'verify_apk.py').write_text('''import os, subprocess
if os.environ.get('TEST_CONCURRENT_COMMIT'):
    subprocess.check_call(['git', '--git-dir=' + os.environ['TEST_REMOTE_GIT'],
        'update-ref', 'refs/heads/' + os.environ['TEST_BRANCH'], os.environ['TEST_CONCURRENT_COMMIT']])
''')
        aapt = self.vendor / 'aapt2'
        aapt.write_text('''#!/bin/sh
printf '%s\\n' "package: name='com.example.fixture' versionCode='1' versionName='test'" "sdkVersion:'23'"
''')
        aapt.chmod(0o755)
        self.apk = self.work / 'app/build/outputs/apk/debug/app-debug.apk'
        self.apk.parent.mkdir(parents=True)
        self.apk.write_bytes(b'not an Android APK: Git-only fixture version 1\n')
        self.git('add', '.')
        self.git('commit', '-m', 'Initial source')
        self.source = self.git('rev-parse', 'HEAD').strip()
        self.git('push', 'origin', BRANCH)

    def tearDown(self):
        self.tmp.cleanup()

    def run_cmd(self, args, *, check=True, extra_env=None, input=None):
        result = subprocess.run(args, cwd=self.work, env=dict(self.env, **(extra_env or {})),
                                text=True, input=input, stdout=subprocess.PIPE, stderr=subprocess.STDOUT)
        if check and result.returncode:
            self.fail(f'{args} failed ({result.returncode}):\n{result.stdout}')
        return result

    def git(self, *args):
        return self.run_cmd(['git', *args]).stdout

    def bare(self, *args):
        return self.run_cmd(['git', '--git-dir=' + str(self.remote), *args]).stdout

    def publish(self, *, success=True, extra_env=None):
        result = self.run_cmd(['bash', 'publish-apk.sh'], check=False, extra_env=extra_env)
        if success:
            self.assertEqual(0, result.returncode, result.stdout)
        else:
            self.assertNotEqual(0, result.returncode, result.stdout)
        return result.stdout

    def remote_tip(self):
        return self.bare('rev-parse', 'refs/heads/' + BRANCH).strip()

    def other_source_commit(self):
        parent = self.remote_tip()
        tree = self.bare('rev-parse', parent + '^{tree}').strip()
        return self.bare('commit-tree', tree, '-p', parent, '-m', 'Other source work').strip()

    def test_first_publish_preserves_source_and_local_refs(self):
        self.publish()
        tip = self.remote_tip()
        self.assertEqual(self.source, self.bare('rev-parse', tip + '^').strip())
        self.assertEqual(self.source, self.git('rev-parse', 'HEAD').strip())
        self.assertEqual([], self.git('ls-files', '*.apk').splitlines())
        self.assertEqual(self.apk.read_text(), self.bare('show', tip + ':MovieBox-debug.apk'))
        self.assertEqual(1, len(self.bare('log', '--format=%H', tip, '--', 'MovieBox-debug.apk').splitlines()))
        # The publisher's /tmp object directory is already removed: refs must still be usable.
        self.assertEqual('commit', self.git('cat-file', '-t', 'refs/remotes/origin/' + BRANCH).strip())
        self.git('fsck', '--no-dangling')
        self.assertEqual('', self.git('status', '--porcelain'))

    def test_republish_replaces_only_artifact_and_keeps_both_source_commits(self):
        self.publish()
        first = self.remote_tip()
        (self.work / 'source.txt').write_text('source version two\n')
        self.git('add', 'source.txt')
        self.git('commit', '-m', 'Second source revision')
        second_source = self.git('rev-parse', 'HEAD').strip()
        self.apk.write_bytes(b'not an Android APK: Git-only fixture version 2\n')
        self.publish()
        tip = self.remote_tip()
        self.assertEqual(second_source, self.bare('rev-parse', tip + '^').strip())
        history = self.bare('rev-list', tip).splitlines()
        self.assertIn(self.source, history)
        self.assertIn(second_source, history)
        self.assertNotIn(first, history)
        self.assertEqual(3, len(history))
        self.assertEqual(1, len(self.bare('log', '--format=%H', tip, '--', 'MovieBox-debug.apk').splitlines()))
        self.git('fsck', '--no-dangling')

    def test_uncommitted_source_cannot_be_published(self):
        (self.work / 'source.txt').write_text('uncommitted source\n')
        output = self.publish(success=False)
        self.assertIn('commit source changes first', output)
        self.assertEqual(self.source, self.remote_tip())

    def test_inherited_built_apk_history_is_rejected(self):
        (self.work / 'MovieBox-debug.apk').write_bytes(b'old build in source history')
        self.git('add', '-f', 'MovieBox-debug.apk')
        self.git('commit', '-m', 'Incorrectly tracked built APK')
        self.git('rm', '--cached', 'MovieBox-debug.apk')
        self.git('commit', '-m', 'Remove from index but not ancestry')
        output = self.publish(success=False)
        self.assertIn('already in source ancestry', output)
        self.assertEqual(self.source, self.remote_tip())

    def test_unrelated_remote_source_commit_is_not_overwritten(self):
        other = self.other_source_commit()
        self.bare('update-ref', 'refs/heads/' + BRANCH, other)
        output = self.publish(success=False)
        self.assertIn('refusing to replace remote source changes', output)
        self.assertEqual(other, self.remote_tip())

    def test_force_with_lease_protects_update_during_verification(self):
        other = self.other_source_commit()
        self.publish(success=False, extra_env={
            'TEST_CONCURRENT_COMMIT': other, 'TEST_REMOTE_GIT': str(self.remote), 'TEST_BRANCH': BRANCH})
        self.assertEqual(other, self.remote_tip())
        self.assertEqual(self.source, self.git('rev-parse', 'HEAD').strip())


if __name__ == '__main__':
    unittest.main(verbosity=2)
